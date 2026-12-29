package com.alfawebdev.myplayer.dl

import android.content.ClipboardManager
import android.content.Context
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.components.LocalSectionNav
import dev.anilbeesetti.nextplayer.core.ui.components.NextTopAppBar
import dev.anilbeesetti.nextplayer.core.ui.components.SectionTitle
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons

private class Site(val name: String, val url: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

private val SITES = listOf(
    Site("YouTube", "https://m.youtube.com", NextIcons.Player),
    Site("Instagram", "https://www.instagram.com", NextIcons.PhotoSection),
    Site("Facebook", "https://m.facebook.com", NextIcons.Globe),
    Site("X", "https://x.com", NextIcons.Globe),
    Site("TikTok", "https://www.tiktok.com", NextIcons.Video),
    Site("Dailymotion", "https://www.dailymotion.com", NextIcons.Movie),
    Site("Vimeo", "https://vimeo.com", NextIcons.Video),
    Site("Reddit", "https://www.reddit.com", NextIcons.Globe),
    Site("Pinterest", "https://www.pinterest.com", NextIcons.Image),
    Site("Twitch", "https://m.twitch.tv", NextIcons.Player),
    Site("SoundCloud", "https://m.soundcloud.com", NextIcons.Audio),
    Site("Google", "https://www.google.com", NextIcons.MusicSearch),
)

/** Downloader: an in-app browser with site shortcuts plus the queue. A download button appears on every page. */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DownloaderScreen() {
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

    var section by rememberSaveable { mutableIntStateOf(0) }
    var field by remember(tab.id) { mutableStateOf("") }
    var editing by remember(tab.id) { mutableStateOf(false) }
    var showTabs by remember { mutableStateOf(false) }
    var menu by remember { mutableStateOf(false) }
    var sheetUrl by remember { mutableStateOf<String?>(null) }
    var sheetOpen by remember { mutableStateOf(false) }
    val started = tab.url.startsWith("http")
    val immersive = Browser.immersive
    val browsing = started && section == 0
    val settings = LocalSectionNav.current.firstOrNull { it.id == "settings" }

    fun go(input: String) {
        if (input.isBlank()) return
        val target = normaliseInput(input)
        section = 0
        tab.url = target
        tab.web.loadUrl(target)
        field = target
        editing = false
    }
    fun home() {
        tab.url = ""
        tab.web.loadUrl("about:blank")
        tab.web.clearHistory()
    }

    dev.anilbeesetti.nextplayer.core.ui.components.BindTopLevelBottomBarVisible(visible = !browsing)
    LaunchedEffect(immersive) { Browser.activity?.let { Browser.hideSystemBars(it, immersive) } }
    BackHandler(enabled = Browser.customView != null) { Browser.exitFullscreen() }
    BackHandler(enabled = immersive && Browser.customView == null) { Browser.immersive = false }
    BackHandler(enabled = browsing && !immersive && Browser.customView == null) { if (tab.canGoBack) tab.web.goBack() else home() }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainer)) {
            if (!immersive) {
                if (browsing) {
                    NextTopAppBar(
                        title = {
                            Row(
                                modifier = Modifier.fillMaxWidth().height(46.dp).clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.surfaceContainerHigh).padding(start = 14.dp, end = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(NextIcons.Globe, contentDescription = null, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                Box(Modifier.weight(1f).padding(horizontal = 12.dp), contentAlignment = Alignment.CenterStart) {
                                    val shown = if (editing) field else Uri.parse(tab.url).host.orEmpty().removePrefix("www.")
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
                                IconButton(onClick = { if (tab.loading) tab.web.stopLoading() else tab.web.reload() }, modifier = Modifier.size(38.dp)) {
                                    Icon(if (tab.loading) NextIcons.Close else NextIcons.Refresh, contentDescription = null, modifier = Modifier.size(20.dp))
                                }
                            }
                        },
                        navigationIcon = {
                            Box(
                                modifier = Modifier.padding(start = 4.dp).size(40.dp).clip(RoundedCornerShape(12.dp)).clickable { showTabs = true },
                                contentAlignment = Alignment.Center,
                            ) {
                                val outline = MaterialTheme.colorScheme.onSurfaceVariant
                                Canvas(Modifier.size(24.dp)) {
                                    drawRoundRect(
                                        color = outline,
                                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(7.dp.toPx()),
                                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx()),
                                    )
                                }
                                Text(Browser.tabs.size.toString(), style = MaterialTheme.typography.labelMedium)
                            }
                        },
                        actions = {
                            Box {
                                IconButton(onClick = { menu = true }) { Icon(NextIcons.MusicMore, contentDescription = "More") }
                                DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                                    DropdownMenuItem(text = { Text("Home") }, onClick = { menu = false; home() })
                                    DropdownMenuItem(text = { Text("New tab") }, onClick = { menu = false; Browser.newTab(context) })
                                    DropdownMenuItem(text = { Text("Downloads") }, onClick = { menu = false; section = 1 })
                                    DropdownMenuItem(text = { Text(if (tab.desktop) "Mobile site" else "Desktop site") }, onClick = { menu = false; Browser.setDesktop(tab, !tab.desktop) })
                                    DropdownMenuItem(text = { Text("Full screen") }, onClick = { menu = false; Browser.immersive = true })
                                    settings?.let { item -> DropdownMenuItem(text = { Text("Settings") }, onClick = { menu = false; item.onClick() }) }
                                }
                            }
                        },
                    )
                } else {
                    NextTopAppBar(
                        title = { SectionTitle(appName = "My Player", subtitle = "Downloader", currentId = "downloads") },
                        actions = {
                            settings?.let { IconButton(onClick = it.onClick) { Icon(NextIcons.Settings, contentDescription = "Settings") } }
                        },
                    )
                }
            }

            Column(
                Modifier.weight(1f).fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = if (immersive) 0.dp else 24.dp, topEnd = if (immersive) 0.dp else 24.dp))
                    .background(MaterialTheme.colorScheme.background),
            ) {
                if (!browsing) {
                    PrimaryTabRow(selectedTabIndex = section, containerColor = androidx.compose.ui.graphics.Color.Transparent) {
                        Tab(selected = section == 0, onClick = { section = 0 }, text = { Text("Browse") })
                        Tab(selected = section == 1, onClick = { section = 1 }, text = { Text("Downloads") })
                    }
                }
                Box(Modifier.weight(1f).fillMaxWidth()) {
                    when {
                        browsing -> {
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
                            if (tab.loading) LinearWavyProgressIndicator(progress = { tab.progress }, modifier = Modifier.fillMaxWidth().height(6.dp))
                            if (immersive) {
                                FilledTonalButton(
                                    onClick = { Browser.immersive = false },
                                    modifier = Modifier.align(Alignment.TopEnd).statusBarsPadding().padding(8.dp),
                                ) { Text("Exit full screen") }
                            } else {
                                ExtendedFloatingActionButton(
                                    onClick = { sheetUrl = tab.url; sheetOpen = true },
                                    icon = { Icon(NextIcons.Download, contentDescription = null) },
                                    text = { Text(if (tab.media.isEmpty()) "Download" else "Download (${tab.media.size})") },
                                    modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
                                )
                            }
                        }
                        section == 1 -> DownloadsTab(LocalNavigationBottomPadding.current)
                        else -> StartPage(
                            onOpen = { go(it) },
                            onDownload = { sheetUrl = it; sheetOpen = true },
                            bottom = LocalNavigationBottomPadding.current,
                        )
                    }
                }
            }
        }
    }

    if (sheetOpen) {
        val url = sheetUrl
        LinkSheet(url, if (url == tab.url) tab.media.toList() else emptyList()) { sheetOpen = false }
    }
    if (showTabs) TabsSheet(onDismiss = { showTabs = false })
}

@Composable
private fun StartPage(onOpen: (String) -> Unit, onDownload: (String?) -> Unit, bottom: androidx.compose.ui.unit.Dp) {
    val context = LocalContext.current
    var text by remember { mutableStateOf("") }
    val copied = remember {
        runCatching {
            context.getSystemService(ClipboardManager::class.java).primaryClip?.getItemAt(0)?.text?.toString()?.trim()
        }.getOrNull()?.takeIf { it.startsWith("http") }
    }
    LazyColumn(contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = bottom + 24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        item {
            androidx.compose.foundation.Image(
                painter = androidx.compose.ui.res.painterResource(dev.anilbeesetti.nextplayer.core.ui.R.drawable.illus_download),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(150.dp),
            )
        }
        item {
            Row(
                Modifier.fillMaxWidth().height(56.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surfaceContainerHigh).padding(start = 18.dp, end = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(NextIcons.Download, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Box(Modifier.weight(1f).padding(horizontal = 12.dp), contentAlignment = Alignment.CenterStart) {
                    if (text.isEmpty()) Text("Search or paste a link", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f), style = MaterialTheme.typography.bodyLarge)
                    BasicTextField(
                        value = text, onValueChange = { text = it }, singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSurface),
                        cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Go),
                        keyboardActions = KeyboardActions(onGo = { onOpen(text) }),
                    )
                }
                IconButton(
                    onClick = { onOpen(text) },
                    modifier = Modifier.size(44.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary),
                ) { Icon(NextIcons.MusicSearch, contentDescription = "Go", tint = MaterialTheme.colorScheme.onPrimary) }
            }
        }
        if (copied != null) item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                Row(Modifier.padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Link copied", style = MaterialTheme.typography.labelLarge)
                        Text(copied, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
                    }
                    TextButton(onClick = { onDownload(copied) }) { Text("Download") }
                }
            }
        }
        item { Text("Sites", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold) }
        items(SITES.chunked(4)) { rowSites ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                rowSites.forEach { s ->
                    Column(
                        Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).clickable { onOpen(s.url) }.padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Box(
                            Modifier.size(56.dp).clip(CircleShape).background(MaterialTheme.colorScheme.secondaryContainer),
                            contentAlignment = Alignment.Center,
                        ) { Icon(s.icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer, modifier = Modifier.size(28.dp)) }
                        Text(s.name, style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 6.dp))
                    }
                }
                repeat(4 - rowSites.size) { Spacer(Modifier.weight(1f)) }
            }
        }
        item {
            Text(
                "Open a site, find a video and tap Download. Only save content you own or have permission to keep.",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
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
                        modifier = Modifier.padding(vertical = 2.dp).clip(RoundedCornerShape(16.dp)).clickable { Browser.active = i; onDismiss() },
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
