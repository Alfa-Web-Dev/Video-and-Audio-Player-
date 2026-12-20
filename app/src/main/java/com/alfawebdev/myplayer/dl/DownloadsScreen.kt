package com.alfawebdev.myplayer.dl

import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import coil3.compose.AsyncImage
import dev.anilbeesetti.nextplayer.core.ui.R as UiR
import dev.anilbeesetti.nextplayer.core.ui.components.BindTopLevelBottomBarVisible
import dev.anilbeesetti.nextplayer.core.ui.components.BindTopLevelFab
import dev.anilbeesetti.nextplayer.core.ui.components.EmptyState
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.components.NextTopAppBar
import dev.anilbeesetti.nextplayer.core.ui.components.TopLevelFabKey
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DownloadsScreen() {
    val context = LocalContext.current
    LaunchedEffect(Unit) { Browser.ensureTab(context) }
    DisposableEffect(Unit) {
        Browser.attach(context)
        Browser.tabs.forEach { it.web.onResume() }
        onDispose {
            Browser.tabs.forEach { it.web.onPause() }
            Browser.immersive = false
            Browser.detach(context)
        }
    }
    val tab = Browser.current ?: return

    var field by remember(tab.id) { mutableStateOf("") }
    var editing by remember(tab.id) { mutableStateOf(false) }
    var showSave by remember { mutableStateOf(false) }
    var showQueue by remember { mutableStateOf(false) }
    var showTabs by remember { mutableStateOf(false) }
    var menu by remember { mutableStateOf(false) }
    val started = tab.url.isNotBlank()
    val immersive = Browser.immersive

    fun go(input: String) {
        if (input.isBlank()) return
        val target = normaliseInput(input)
        tab.url = target
        tab.web.loadUrl(target)
        field = target
        editing = false
    }

    BindTopLevelBottomBarVisible(visible = !immersive && (!started || tab.barVisible))
    LaunchedEffect(immersive) { Browser.activity?.let { Browser.hideSystemBars(it, immersive) } }
    BackHandler(enabled = Browser.customView != null) { Browser.exitFullscreen() }
    BackHandler(enabled = immersive && Browser.customView == null) { Browser.immersive = false }
    BackHandler(enabled = tab.canGoBack && !immersive && Browser.customView == null) { tab.web.goBack() }

    if (started && tab.url.startsWith("http") && !immersive) {
        BindTopLevelFab(key = TopLevelFabKey.DOWNLOADS, icon = NextIcons.Download) { showSave = true }
    }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainer)) {
        if (!immersive) {
            NextTopAppBar(
                title = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                            .padding(start = 14.dp, end = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(NextIcons.Globe, contentDescription = null, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        Box(Modifier.weight(1f).padding(horizontal = 12.dp), contentAlignment = Alignment.CenterStart) {
                            val shown = if (editing) field else if (started) Uri.parse(tab.url).host.orEmpty().removePrefix("www.") else field
                            if (shown.isEmpty()) {
                                Text("Search or paste a link", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f), maxLines = 1)
                            }
                            BasicTextField(
                                value = shown,
                                onValueChange = { field = it; editing = true },
                                modifier = Modifier.fillMaxWidth().onFocusChanged {
                                    if (it.isFocused && !editing) { editing = true; field = tab.url }
                                    if (!it.isFocused) editing = false
                                },
                                singleLine = true,
                                textStyle = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSurface),
                                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Go),
                                keyboardActions = KeyboardActions(onGo = { go(field) }),
                            )
                        }
                        if (started) {
                            IconButton(onClick = { if (tab.loading) tab.web.stopLoading() else tab.web.reload() }, modifier = Modifier.size(38.dp)) {
                                Icon(if (tab.loading) NextIcons.Close else NextIcons.Refresh, contentDescription = null, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                },
                navigationIcon = {
                    // Tab switcher, like Chrome: a small rounded square with the tab count.
                    Box(
                        modifier = Modifier.padding(start = 4.dp).size(40.dp).clip(RoundedCornerShape(12.dp)).clickable { showTabs = true },
                        contentAlignment = Alignment.Center,
                    ) {
                        val outline = MaterialTheme.colorScheme.onSurfaceVariant
                        androidx.compose.foundation.Canvas(Modifier.size(24.dp)) {
                            drawRoundRect(
                                color = outline,
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(7.dp.toPx()),
                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx()),
                            )
                        }
                        Text(Browser.tabs.size.toString(), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface)
                    }
                },
                actions = {
                    Box {
                        IconButton(onClick = { menu = true }) { Icon(NextIcons.MusicMore, contentDescription = "More") }
                        DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                            dev.anilbeesetti.nextplayer.core.ui.components.LocalSectionNav.current
                                .filter { it.id != "downloads" }
                                .forEach { item ->
                                    DropdownMenuItem(
                                        text = { Text(item.label) },
                                        leadingIcon = { Icon(item.icon, contentDescription = null) },
                                        onClick = { menu = false; item.onClick() },
                                    )
                                }
                            androidx.compose.material3.HorizontalDivider()
                            DropdownMenuItem(text = { Text("New tab") }, onClick = { menu = false; Browser.newTab(context) })
                            DropdownMenuItem(text = { Text("Downloads") }, onClick = { menu = false; showQueue = true })
                            DropdownMenuItem(text = { Text(if (tab.desktop) "Mobile site" else "Desktop site") }, onClick = { menu = false; Browser.setDesktop(tab, !tab.desktop) })
                            DropdownMenuItem(text = { Text("Full screen") }, onClick = { menu = false; Browser.immersive = true })
                        }
                    }
                },
            )
        }

        Box(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(bottom = if (immersive || (started && !tab.barVisible)) 0.dp else LocalNavigationBottomPadding.current)
                .clip(RoundedCornerShape(topStart = if (immersive) 0.dp else 24.dp, topEnd = if (immersive) 0.dp else 24.dp))
                .background(MaterialTheme.colorScheme.background),
        ) {
            if (!started) {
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
                        }.forEach { (name, host) -> AssistChip(onClick = { go(host) }, label = { Text(name) }) }
                    }
                }
            } else {
                androidx.compose.runtime.key(tab.id) {
                    AndroidView(
                        modifier = Modifier.fillMaxSize(),
                        factory = { _ ->
                            (tab.web.parent as? android.view.ViewGroup)?.removeView(tab.web)
                            tab.web
                        },
                        onRelease = { (it.parent as? android.view.ViewGroup)?.removeView(it) },
                    )
                }
                if (tab.loading) {
                    LinearWavyProgressIndicator(progress = { tab.progress }, modifier = Modifier.fillMaxWidth().height(6.dp))
                }
                if (immersive) {
                    FilledTonalButton(
                        onClick = { Browser.immersive = false },
                        modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding().padding(8.dp),
                    ) { Text("Exit full screen") }
                }
            }
        }
    }

    if (showSave) {
        SaveSheet(url = tab.url, hits = tab.media.toList(), onDismiss = { showSave = false }, onStarted = {
            showSave = false
            showQueue = true
        })
    }
    if (showQueue) QueueSheet(onDismiss = { showQueue = false })
    if (showTabs) TabsSheet(onDismiss = { showTabs = false })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TabsSheet(onDismiss: () -> Unit) {
    val context = LocalContext.current
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 24.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("${Browser.tabs.size} tabs", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                FilledTonalButton(onClick = { Browser.newTab(context); onDismiss() }) { Text("New tab") }
            }
            Spacer(Modifier.height(8.dp))
            LazyColumn {
                items(Browser.tabs.size) { i ->
                    val t = Browser.tabs[i]
                    val selected = i == Browser.active
                    ListItem(
                        modifier = Modifier
                            .padding(vertical = 2.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { Browser.active = i; onDismiss() },
                        colors = ListItemDefaults.colors(
                            containerColor = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
                        ),
                        leadingContent = { Icon(NextIcons.Globe, contentDescription = null) },
                        headlineContent = {
                            Text(t.title.ifBlank { if (t.url.isBlank()) "New tab" else Uri.parse(t.url).host.orEmpty() }, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        },
                        supportingContent = { Text(t.url.ifBlank { "Start page" }, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        trailingContent = {
                            IconButton(onClick = {
                                Browser.close(i)
                                if (Browser.tabs.isEmpty()) Browser.newTab(context)
                            }) { Icon(NextIcons.Close, contentDescription = "Close tab") }
                        },
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SaveSheet(url: String, hits: List<MediaHit>, onDismiss: () -> Unit, onStarted: () -> Unit) {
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
            .onFailure { e ->
                val detail = (e.javaClass.simpleName + ": " + e.message.orEmpty().lineSequence().firstOrNull { it.isNotBlank() }.orEmpty()).take(220)
                error = "Couldn't find a video on this page." + if (detail.isNotEmpty()) "\n\n$detail" else ""
            }
    }

    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (hits.isNotEmpty()) {
                Text("Found on this page", style = MaterialTheme.typography.titleMedium)
                hits.forEach { hit ->
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(hit.name, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                        FilledTonalButton(onClick = {
                            DownloadEngine.startDirect(context, hit, url)
                            onStarted()
                        }) { Text("Download") }
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
            val info = page
            when {
                error != null -> {
                    Text(error!!, style = MaterialTheme.typography.titleMedium)
                    if (hits.isNotEmpty()) Text("You can still save the files found above.", style = MaterialTheme.typography.bodyMedium)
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
