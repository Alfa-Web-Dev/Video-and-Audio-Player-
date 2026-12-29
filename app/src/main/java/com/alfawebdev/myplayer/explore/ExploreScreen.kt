package com.alfawebdev.myplayer.explore

import android.annotation.SuppressLint
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil3.compose.AsyncImage
import com.alfawebdev.myplayer.dl.DownloadsTab
import com.alfawebdev.myplayer.dl.LinkSheet
import dev.anilbeesetti.nextplayer.core.ui.R as UiR
import dev.anilbeesetti.nextplayer.core.ui.components.AppSearchTopBar
import dev.anilbeesetti.nextplayer.core.ui.components.EmptyState
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.components.LocalSectionNav
import dev.anilbeesetti.nextplayer.core.ui.components.NextTopAppBar
import dev.anilbeesetti.nextplayer.core.ui.components.SectionTitle
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private object Feed {
    var tab by mutableStateOf(ExploreTab.MOVIES)
    var country by mutableStateOf<Country?>(null)
    var query by mutableStateOf("")
    var results by mutableStateOf<List<ExploreItem>?>(null)
    val rows = mutableStateMapOf<String, List<ExploreItem>>()
}

private fun rowKey(tab: ExploreTab, c: Country, s: RowSpec) = "${tab.name}|${c.name}|${s.title}"

@Composable
fun ExploreScreen() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val prefs = remember { context.getSharedPreferences("explore", android.content.Context.MODE_PRIVATE) }
    if (Feed.country == null) Feed.country = ExploreData.countryNamed(prefs.getString("country", null))
    ExploreStore.init(context)
    val country = Feed.country!!
    val tab = Feed.tab

    var attempt by remember { mutableStateOf(0) }
    var searching by remember { mutableStateOf(Feed.query.isNotEmpty()) }
    var playing by remember { mutableStateOf<ExploreItem?>(null) }
    var opening by remember { mutableStateOf(false) }
    var menu by remember { mutableStateOf(false) }
    var dlUrl by remember { mutableStateOf<String?>(null) }
    var suggestions by remember { mutableStateOf<List<String>>(emptyList()) }
    val scope = androidx.compose.runtime.rememberCoroutineScope()
    val settings = LocalSectionNav.current.firstOrNull { it.id == "settings" }
    val specs = remember(tab, country) { ExploreData.rowSpecs(tab, country) }

    LaunchedEffect(tab, country, attempt) {
        if (attempt > 0) specs.forEach { Feed.rows.remove(rowKey(tab, country, it)) }
        coroutineScope {
            specs.forEach { s ->
                val k = rowKey(tab, country, s)
                if (k !in Feed.rows) launch { Feed.rows[k] = runCatching { s.load() }.getOrDefault(emptyList()) }
            }
        }
    }
    LaunchedEffect(Feed.query, country) {
        if (Feed.query.isBlank()) {
            Feed.results = emptyList()
            return@LaunchedEffect
        }
        Feed.results = null
        delay(450)
        suggestions = ExploreData.suggest(Feed.query)
        Feed.results = ExploreData.search(Feed.query, country)
        if (Feed.results?.isNotEmpty() == true) ExploreStore.searched(Feed.query)
    }

    fun play(item: ExploreItem) {
        ExploreStore.played(item)
        if (item.peerTubeUrl == null && item.archiveId == null) {
            playing = item
            return
        }
        opening = true
        scope.launch {
            val stream = item.peerTubeUrl?.let { ExploreData.peerTubeStream(it) }
                ?: item.archiveId?.let { ExploreData.archiveStream(it) }
            opening = false
            if (stream != null) {
                val intent = android.content.Intent(android.content.Intent.ACTION_VIEW)
                    .setClassName(context, "dev.anilbeesetti.nextplayer.feature.player.PlayerActivity")
                    .setDataAndType(android.net.Uri.parse(stream), "video/*")
                    .putExtra("title", item.title)
                runCatching { context.startActivity(intent) }.onFailure { if (item.embedUrl != null) playing = item }
            } else if (item.embedUrl != null) {
                playing = item
            }
        }
    }

    BackHandler(enabled = searching) {
        searching = false
        Feed.query = ""
    }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainer)) {
        if (searching) {
            AppSearchTopBar(
                query = Feed.query,
                onQueryChange = { Feed.query = it },
                placeholder = "Search movies, songs, series",
                onBack = { searching = false; Feed.query = "" },
            )
        } else {
            NextTopAppBar(
                title = { SectionTitle(appName = "My Player", subtitle = "Explore", currentId = "downloads") },
                actions = {
                    IconButton(onClick = { searching = true }) { Icon(NextIcons.MusicSearch, contentDescription = "Search") }
                    settings?.let {
                        IconButton(onClick = it.onClick) { Icon(NextIcons.Settings, contentDescription = "Settings") }
                    }
                },
            )
        }
        Column(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(MaterialTheme.colorScheme.background),
        ) {
            if (!searching) {
                PrimaryTabRow(selectedTabIndex = tab.ordinal, containerColor = Color.Transparent) {
                    ExploreTab.entries.forEach { t ->
                        Tab(selected = t == tab, onClick = { Feed.tab = t }, text = { Text(t.label) })
                    }
                }
            }
            if (searching || tab != ExploreTab.DOWNLOADS) Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Box {
                    AssistChip(
                        onClick = { menu = true },
                        label = { Text(country.name) },
                        leadingIcon = { Icon(NextIcons.Globe, contentDescription = null) },
                        trailingIcon = { Icon(NextIcons.MusicDown, contentDescription = null) },
                    )
                    DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                        ExploreData.countries.forEach { c ->
                            DropdownMenuItem(
                                text = { Text(c.name) },
                                trailingIcon = { if (c == country) Icon(NextIcons.Check, contentDescription = null) },
                                onClick = {
                                    Feed.country = c
                                    prefs.edit().putString("country", c.name).apply()
                                    menu = false
                                },
                            )
                        }
                    }
                }
            }
            Box(Modifier.weight(1f).fillMaxWidth()) {
                val bottom = 24.dp + LocalNavigationBottomPadding.current
                if (!searching && tab == ExploreTab.DOWNLOADS) {
                    DownloadsTab(bottom)
                } else if (searching) {
                    val res = Feed.results
                    when {
                        Feed.query.isBlank() && ExploreStore.recents.isNotEmpty() -> LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = bottom)) {
                            item {
                                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text("Recent searches", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                                    androidx.compose.material3.TextButton(onClick = { ExploreStore.clearRecents() }) { Text("Clear") }
                                }
                            }
                            items(ExploreStore.recents.toList(), key = { it }) { q ->
                                Row(Modifier.fillMaxWidth().clickable { Feed.query = q }.padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(NextIcons.MusicSearch, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(q, modifier = Modifier.weight(1f).padding(start = 16.dp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    IconButton(onClick = { ExploreStore.forget(q) }) { Icon(NextIcons.Close, contentDescription = "Remove") }
                                }
                            }
                        }
                        res == null -> Loading()
                        res.isEmpty() -> EmptyState(
                            icon = NextIcons.Globe,
                            illustration = UiR.drawable.illus_video,
                            title = if (Feed.query.isBlank()) "Search anything" else "No results",
                            subtitle = if (Feed.query.isBlank()) "Movies, songs and series from all over the world." else "Try a different search.",
                        ) {}
                        else -> LazyColumn(
                            Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = bottom),
                            verticalArrangement = Arrangement.spacedBy(20.dp),
                        ) {
                            if (suggestions.isNotEmpty()) item("sug") {
                                Row(Modifier.horizontalScroll(androidx.compose.foundation.rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    suggestions.forEach { q -> androidx.compose.material3.SuggestionChip(onClick = { Feed.query = q }, label = { Text(q) }) }
                                }
                            }
                            items(res, key = { it.id }) { Wide(it, { dlUrl = it.pageUrl }) { play(it) } }
                        }
                    }
                } else {
                    val loaded = specs.map { Feed.rows[rowKey(tab, country, it)] }
                    val hero = loaded.firstNotNullOfOrNull { r -> r?.firstOrNull { it.thumbnail != null } }
                    if (loaded.all { it != null && it.isEmpty() }) {
                        EmptyState(
                            icon = NextIcons.Globe,
                            illustration = UiR.drawable.illus_video,
                            title = "Nothing to show",
                            subtitle = "Check your connection and try again.",
                        ) { Button(onClick = { attempt++ }) { Text("Retry") } }
                    } else {
                        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = bottom), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                            if (hero != null) item(key = "hero") { Hero(hero) { play(hero) } }
                            if (ExploreStore.history.isNotEmpty()) item(key = "history") {
                                Column {
                                    Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text("Recently watched", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                        androidx.compose.material3.TextButton(onClick = { ExploreStore.clearHistory() }) { Text("Clear") }
                                    }
                                    LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                        items(ExploreStore.history.toList(), key = { "h" + it.id }) { Poster(it, { dlUrl = it.pageUrl }) { play(it) } }
                                    }
                                }
                            }
                            specs.forEachIndexed { i, s ->
                                val list = loaded[i]
                                if (list == null) {
                                    item(key = "s$i") { RowSkeleton(s.title) }
                                } else if (list.isNotEmpty()) {
                                    item(key = "r$i-${country.name}-${tab.name}") {
                                        Column {
                                            Text(
                                                s.title,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                                            )
                                            LazyRow(
                                                contentPadding = PaddingValues(horizontal = 16.dp),
                                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                            ) { items(list, key = { it.id }) { Poster(it, { dlUrl = it.pageUrl }) { play(it) } } }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (opening) {
                    Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
    playing?.let { PlayerDialog(it) { playing = null } }
    dlUrl?.let { LinkSheet(it) { dlUrl = null } }
}

@Composable
private fun DlButton(item: ExploreItem, onDownload: () -> Unit, modifier: Modifier) {
    if (item.pageUrl == null) return
    FilledTonalIconButton(
        onClick = onDownload,
        modifier = modifier.padding(4.dp).size(32.dp),
    ) { Icon(NextIcons.Download, contentDescription = "Download", modifier = Modifier.size(18.dp)) }
}

@Composable
private fun Loading() = Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }

@Composable
private fun RowSkeleton(title: String) {
    Column {
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp))
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(3) {
                Box(Modifier.width(168.dp).aspectRatio(16f / 9f).clip(RoundedCornerShape(12.dp)).background(MaterialTheme.colorScheme.surfaceContainerHigh))
            }
        }
    }
}

private fun duration(t: Int) = if (t >= 3600) "%d:%02d:%02d".format(t / 3600, t % 3600 / 60, t % 60) else "%d:%02d".format(t / 60, t % 60)

@Composable
private fun Thumb(item: ExploreItem, modifier: Modifier, corner: Int) {
    Box(
        modifier.clip(RoundedCornerShape(corner.dp)).background(MaterialTheme.colorScheme.surfaceContainerHighest),
        contentAlignment = Alignment.Center,
    ) {
        if (item.thumbnail != null) {
            AsyncImage(item.thumbnail, contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        } else {
            Icon(NextIcons.Movie, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (item.durationSeconds > 0) {
            Text(
                duration(item.durationSeconds),
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                modifier = Modifier.align(Alignment.BottomEnd).padding(6.dp)
                    .clip(RoundedCornerShape(6.dp)).background(Color.Black.copy(alpha = 0.7f)).padding(horizontal = 6.dp, vertical = 2.dp),
            )
        }
    }
}

@Composable
private fun Poster(item: ExploreItem, onDownload: () -> Unit, onClick: () -> Unit) {
    Column(Modifier.width(168.dp).clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick)) {
        Box {
            Thumb(item, Modifier.fillMaxWidth().aspectRatio(16f / 9f), 12)
            DlButton(item, onDownload, Modifier.align(Alignment.TopEnd))
        }
        Text(
            item.title,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 8.dp, start = 2.dp, end = 2.dp),
        )
        Text(
            item.source,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 2.dp, top = 2.dp),
        )
    }
}

@Composable
private fun Hero(item: ExploreItem, onPlay: () -> Unit) {
    Box(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().aspectRatio(16f / 9f)
            .clip(RoundedCornerShape(24.dp)).clickable(onClick = onPlay),
    ) {
        AsyncImage(item.thumbnail, contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f)))))
        Column(Modifier.align(Alignment.BottomStart).padding(16.dp)) {
            Text(item.title, style = MaterialTheme.typography.titleLarge, color = Color.White, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Row(Modifier.padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Button(onClick = onPlay) {
                    Icon(NextIcons.Play, contentDescription = null)
                    Text("Play", modifier = Modifier.padding(start = 4.dp))
                }
                Text(item.source, style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.8f), modifier = Modifier.padding(start = 12.dp))
            }
        }
    }
}

@Composable
private fun Wide(item: ExploreItem, onDownload: () -> Unit, onClick: () -> Unit) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick)) {
        Box {
            Thumb(item, Modifier.fillMaxWidth().aspectRatio(16f / 9f), 16)
            DlButton(item, onDownload, Modifier.align(Alignment.TopEnd))
        }
        Text(
            item.title,
            style = MaterialTheme.typography.titleMedium,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 10.dp, start = 4.dp, end = 4.dp),
        )
        Text(
            item.source,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 4.dp, top = 2.dp),
        )
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun PlayerDialog(item: ExploreItem, onClose: () -> Unit) {
    var web by remember { mutableStateOf<WebView?>(null) }
    BackHandler(onBack = onClose)
    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false),
    ) {
        Box(Modifier.fillMaxSize().background(Color.Black)) {
            AndroidView(
                modifier = Modifier.fillMaxSize().statusBarsPadding(),
                factory = { ctx ->
                    val root = FrameLayout(ctx)
                    val view = WebView(ctx).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.mediaPlaybackRequiresUserGesture = false
                        setBackgroundColor(android.graphics.Color.BLACK)
                        webViewClient = WebViewClient()
                        webChromeClient = object : WebChromeClient() {
                            var custom: View? = null
                            var callback: CustomViewCallback? = null
                            override fun onShowCustomView(v: View, cb: CustomViewCallback) {
                                custom = v
                                callback = cb
                                this@apply.visibility = View.GONE
                                root.addView(v, ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
                            }

                            override fun onHideCustomView() {
                                custom?.let { root.removeView(it) }
                                custom = null
                                callback?.onCustomViewHidden()
                                this@apply.visibility = View.VISIBLE
                            }
                        }
                        val direct = item.embedUrl != null && item.html == null && !item.embedUrl.contains("youtube.com")
                        if (direct) {
                            loadUrl(item.embedUrl!!)
                            return@apply
                        }
                        val page = item.html?.let {
                            """<html><head><meta name="viewport" content="width=device-width,initial-scale=1"></head><body style="margin:0;background:#000;display:flex;justify-content:center">$it</body></html>"""
                        } ?: """<html><head><meta name="viewport" content="width=device-width,initial-scale=1"><style>html,body{margin:0;height:100%;background:#000}iframe{border:0;width:100%;height:100%}</style></head><body><iframe src="${item.embedUrl}" allow="autoplay; fullscreen; encrypted-media; picture-in-picture" allowfullscreen referrerpolicy="strict-origin-when-cross-origin"></iframe></body></html>"""
                        loadDataWithBaseURL("https://myplayer.app/", page, "text/html", "utf-8", null)
                    }
                    root.addView(view, ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
                    web = view
                    root
                },
                onRelease = { web?.destroy(); web = null },
            )
            FilledTonalIconButton(
                onClick = onClose,
                modifier = Modifier.align(Alignment.TopStart).statusBarsPadding().padding(8.dp),
            ) { Icon(NextIcons.ArrowBack, contentDescription = "Close") }
        }
    }
}
