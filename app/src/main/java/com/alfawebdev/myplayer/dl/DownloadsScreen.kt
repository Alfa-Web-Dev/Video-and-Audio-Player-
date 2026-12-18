package com.alfawebdev.myplayer.dl

import android.annotation.SuppressLint
import android.app.Activity
import android.content.ClipboardManager
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import android.view.View
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.AssistChip
import androidx.compose.ui.focus.onFocusChanged
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import dev.anilbeesetti.nextplayer.core.ui.components.NextTopAppBar
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import coil3.compose.AsyncImage
import dev.anilbeesetti.nextplayer.core.ui.R as UiR
import dev.anilbeesetti.nextplayer.core.ui.components.BindTopLevelFab
import dev.anilbeesetti.nextplayer.core.ui.components.EmptyState
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.components.TopLevelFabKey
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons

private fun normalise(input: String): String {
    val text = input.trim()
    return when {
        text.startsWith("http://") || text.startsWith("https://") -> text
        text.contains(' ') || !text.contains('.') ->
            "https://www.google.com/search?q=" + Uri.encode(text)
        else -> "https://$text"
    }
}

@SuppressLint("SetJavaScriptEnabled")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DownloadsScreen() {
    val context = LocalContext.current
    var startUrl by rememberSaveable { mutableStateOf<String?>(null) }
    var currentUrl by rememberSaveable { mutableStateOf("") }
    var field by rememberSaveable { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var progress by remember { mutableStateOf(0f) }
    var canGoBack by remember { mutableStateOf(false) }
    var web by remember { mutableStateOf<WebView?>(null) }
    var showSave by remember { mutableStateOf(false) }
    var showQueue by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf(false) }

    fun go(input: String) {
        if (input.isBlank()) return
        val target = normalise(input)
        if (web == null) startUrl = target else web?.loadUrl(target)
        field = target
    }

    var fullscreen by remember { mutableStateOf<View?>(null) }
    val fullscreenCallback = remember { arrayOfNulls<WebChromeClient.CustomViewCallback>(1) }
    val savedOrientation = remember { intArrayOf(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED) }
    fun activity(): Activity? {
        var c: Context? = context
        while (c is ContextWrapper) {
            if (c is Activity) return c
            c = c.baseContext
        }
        return null
    }
    fun exitFullscreen() {
        val view = fullscreen ?: return
        val act = activity()
        if (act != null) {
            (act.window.decorView as ViewGroup).removeView(view)
            WindowCompat.getInsetsController(act.window, act.window.decorView).show(WindowInsetsCompat.Type.systemBars())
            act.requestedOrientation = savedOrientation[0]
        }
        fullscreen = null
        fullscreenCallback[0]?.onCustomViewHidden()
        fullscreenCallback[0] = null
    }
    fun enterFullscreen(view: View, callback: WebChromeClient.CustomViewCallback) {
        val act = activity() ?: run { callback.onCustomViewHidden(); return }
        if (fullscreen != null) { callback.onCustomViewHidden(); return }
        fullscreen = view
        fullscreenCallback[0] = callback
        view.setBackgroundColor(android.graphics.Color.BLACK)
        (act.window.decorView as ViewGroup).addView(
            view,
            ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT),
        )
        WindowCompat.getInsetsController(act.window, act.window.decorView).apply {
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            hide(WindowInsetsCompat.Type.systemBars())
        }
        savedOrientation[0] = act.requestedOrientation
        act.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
    }

    BackHandler(enabled = canGoBack && fullscreen == null) { web?.goBack() }

    val canSave = startUrl != null && currentUrl.startsWith("http")
    if (canSave) {
        BindTopLevelFab(key = TopLevelFabKey.DOWNLOADS, icon = NextIcons.Download) { showSave = true }
    }

    BackHandler(enabled = fullscreen != null) { exitFullscreen() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainer),
    ) {
        NextTopAppBar(
            title = {
                OutlinedTextField(
                    value = if (editing) field else (if (currentUrl.isBlank()) field else Uri.parse(currentUrl).host.orEmpty().removePrefix("www.")),
                    onValueChange = { field = it; editing = true },
                    modifier = Modifier.fillMaxWidth().onFocusChanged { if (it.isFocused && !editing) { editing = true; field = currentUrl.ifBlank { field } } },
                    placeholder = { Text("Search or paste a link", maxLines = 1, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)) },
                    leadingIcon = { Icon(NextIcons.Globe, contentDescription = null) },
                    trailingIcon = {
                        if (startUrl != null) {
                            IconButton(onClick = { if (loading) web?.stopLoading() else web?.reload() }) {
                                Icon(if (loading) NextIcons.Close else NextIcons.Refresh, contentDescription = null)
                            }
                        }
                    },
                    singleLine = true,
                    shape = CircleShape,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Go),
                    keyboardActions = KeyboardActions(onGo = { editing = false; go(field) }),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                    ),
                )
            },
            navigationIcon = {
                if (canGoBack) {
                    FilledTonalIconButton(onClick = { web?.goBack() }) {
                        Icon(NextIcons.ArrowBack, contentDescription = "Back")
                    }
                }
            },
            actions = {
                IconButton(onClick = { showQueue = true }) {
                    Icon(NextIcons.Download, contentDescription = "Downloads")
                }
            },
        )

        Box(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(bottom = LocalNavigationBottomPadding.current)
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(MaterialTheme.colorScheme.background),
        ) {
            val initial = startUrl
            if (initial == null) {
                Column(Modifier.fillMaxSize()) {
                    Box(Modifier.weight(1f)) {
                        EmptyState(
                            icon = NextIcons.Download,
                            illustration = UiR.drawable.illus_download,
                            title = "Browse and save",
                            subtitle = "Search or paste a link. When a page has a video, tap the download button.",
                        )
                    }
                    Row(
                        Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        AssistChip(onClick = {
                            val clip = (context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager)
                                .primaryClip?.getItemAt(0)?.text?.toString().orEmpty()
                            if (clip.isBlank()) Toast.makeText(context, "Nothing copied yet", Toast.LENGTH_SHORT).show() else go(clip)
                        }, label = { Text("Paste link") })
                        buildList {
                            add("Google" to "google.com")
                            if (!dev.anilbeesetti.nextplayer.BuildConfig.PLAY_BUILD) add("YouTube" to "m.youtube.com")
                            add("Instagram" to "instagram.com")
                            add("Facebook" to "facebook.com")
                            add("Vimeo" to "vimeo.com")
                            add("Dailymotion" to "dailymotion.com")
                        }.forEach { (name, host) ->
                            AssistChip(onClick = { go(host) }, label = { Text(name) })
                        }
                    }
                }
            } else {
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { ctx ->
                        WebView(ctx).apply {
                            layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            settings.mediaPlaybackRequiresUserGesture = true
                            webViewClient = object : WebViewClient() {
                                override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
                                    loading = true
                                    currentUrl = url
                                    canGoBack = view.canGoBack()
                                }

                                override fun onPageFinished(view: WebView, url: String) {
                                    loading = false
                                    currentUrl = url
                                    canGoBack = view.canGoBack()
                                }
                            }
                            webChromeClient = object : WebChromeClient() {
                                override fun onProgressChanged(view: WebView, newProgress: Int) {
                                    progress = newProgress / 100f
                                }

                                override fun onShowCustomView(view: View, callback: CustomViewCallback) {
                                    enterFullscreen(view, callback)
                                }

                                override fun onHideCustomView() {
                                    exitFullscreen()
                                }
                            }
                            web = this
                            loadUrl(initial)
                        }
                    },
                    onRelease = { exitFullscreen(); it.destroy(); web = null },
                )
                if (loading) {
                    LinearWavyProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().height(6.dp))
                }
            }
        }
    }

    if (showSave) {
        SaveSheet(url = currentUrl, onDismiss = { showSave = false }, onStarted = {
            showSave = false
            showQueue = true
        })
    }
    if (showQueue) {
        QueueSheet(onDismiss = { showQueue = false })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SaveSheet(url: String, onDismiss: () -> Unit, onStarted: () -> Unit) {
    val context = LocalContext.current
    var page by remember { mutableStateOf<PageInfo?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    var attempt by remember { mutableStateOf(0) }
    var quality by remember { mutableStateOf(Quality.P720) }

    LaunchedEffect(url, attempt) {
        page = null
        error = null
        if (DownloadEngine.isBlocked(url)) {
            error = "Saving from this site isn't supported."
            return@LaunchedEffect
        }
        runCatching { DownloadEngine.info(context, url) }
            .onSuccess { page = it }
            .onFailure { error = "No downloadable video found on this page." }
    }

    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            val info = page
            when {
                error != null -> {
                    Text(error!!, style = MaterialTheme.typography.titleMedium)
                    if (!DownloadEngine.isBlocked(url)) TextButton(onClick = { attempt++ }) { Text("Try again") }
                }
                info == null -> Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    CircularProgressIndicator(Modifier.size(28.dp))
                    Text("Looking for a video…", style = MaterialTheme.typography.titleMedium)
                }
                else -> {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model = info.thumbnail,
                            contentDescription = null,
                            modifier = Modifier.size(width = 112.dp, height = 64.dp).background16(),
                        )
                        Column {
                            Text(info.title, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleMedium)
                            if (info.durationSeconds > 0) {
                                Text("%d:%02d".format(info.durationSeconds / 60, info.durationSeconds % 60), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                    Quality.entries.forEach { q ->
                        Row(
                            Modifier.fillMaxWidth().clickable { quality = q }.padding(vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            RadioButton(selected = quality == q, onClick = { quality = q })
                            Text(q.label, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                    Button(
                        onClick = {
                            DownloadEngine.start(context, url, info, quality)
                            onStarted()
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                    ) { Text("Download") }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun Modifier.background16(): Modifier = this
    .clip(RoundedCornerShape(12.dp))
    .background(MaterialTheme.colorScheme.surfaceContainerHighest)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun QueueSheet(onDismiss: () -> Unit) {
    val context = LocalContext.current
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)) {
        val tasks = DownloadEngine.tasks
        if (tasks.isEmpty()) {
            Box(Modifier.fillMaxWidth().height(320.dp)) {
                EmptyState(
                    icon = NextIcons.Download,
                    illustration = UiR.drawable.illus_download,
                    title = "No downloads yet",
                    subtitle = "Videos you save will show up here.",
                )
            }
        } else {
            LazyColumn(Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
                items(tasks, key = { it.id }) { task ->
                    ListItem(
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                        leadingContent = {
                            AsyncImage(
                                model = task.thumbnail,
                                contentDescription = null,
                                modifier = Modifier.size(56.dp).background16(),
                            )
                        },
                        headlineContent = { Text(task.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        supportingContent = {
                            when (task.status) {
                                TaskStatus.RUNNING -> LinearWavyProgressIndicator(
                                    progress = { task.progress },
                                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                                )
                                TaskStatus.DONE -> Text("Saved to your library")
                                TaskStatus.CANCELLED -> Text("Cancelled")
                                TaskStatus.FAILED -> Text(task.message, maxLines = 2)
                            }
                        },
                        trailingContent = {
                            when (task.status) {
                                TaskStatus.RUNNING -> IconButton(onClick = { DownloadEngine.cancel(task) }) {
                                    Icon(NextIcons.Close, contentDescription = "Cancel")
                                }
                                TaskStatus.DONE -> TextButton(onClick = {
                                    task.uri?.let { uri ->
                                        val open = Intent(Intent.ACTION_VIEW)
                                            .setDataAndType(uri, if (task.audio) "audio/*" else "video/*")
                                            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                        runCatching { context.startActivity(open) }
                                            .onFailure { Toast.makeText(context, "Can't open this file", Toast.LENGTH_SHORT).show() }
                                    }
                                }) { Text("Open") }
                                else -> {}
                            }
                        },
                    )
                }
            }
        }
    }
}
