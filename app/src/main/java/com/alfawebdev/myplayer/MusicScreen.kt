package com.alfawebdev.myplayer

import android.Manifest
import android.content.ComponentName
import android.content.Context
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.FocusRequester
import android.content.SharedPreferences
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.fadeOut
import androidx.compose.animation.fadeIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import coil3.compose.AsyncImage
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

const val EXTRA_OPEN_MUSIC = "com.alfawebdev.myplayer.OPEN_MUSIC"

private enum class Library(val label: String) {
    SONGS("Songs"), ALBUMS("Albums"), ARTISTS("Artists"), FOLDERS("Folders"), FAVOURITES("Favourites")
}

enum class SortBy(val label: String) {
    TITLE("Title"), ARTIST("Artist"), NEWEST("Date added"), LONGEST("Duration")
}

/** What the player is doing right now. A new value redraws the player UI. */
data class PlayerUi(
    val id: String? = null,
    val title: String = "",
    val artist: String = "",
    val artwork: Uri? = null,
    val playing: Boolean = false,
    val position: Long = 0L,
    val duration: Long = 0L,
    val shuffle: Boolean = false,
    val repeat: Int = Player.REPEAT_MODE_OFF,
    val speed: Float = 1f,
    val queueSize: Int = 0,
)

private fun Player.snapshot() = PlayerUi(
    id = currentMediaItem?.mediaId,
    title = currentMediaItem?.mediaMetadata?.title?.toString().orEmpty(),
    artist = currentMediaItem?.mediaMetadata?.artist?.toString().orEmpty(),
    artwork = currentMediaItem?.mediaMetadata?.artworkUri,
    playing = playWhenReady && playbackState != Player.STATE_ENDED,
    position = currentPosition.coerceAtLeast(0L),
    duration = duration.coerceAtLeast(0L),
    shuffle = shuffleModeEnabled,
    repeat = repeatMode,
    speed = playbackParameters.speed,
    queueSize = mediaItemCount,
)

/** Search and sort choices, shared between the Home top bar and the song list. */
class MusicUiState(private val prefs: SharedPreferences) {
    var searching by mutableStateOf(false)
    var sortBy by mutableStateOf(SortBy.entries.getOrElse(prefs.getInt("sort", 0)) { SortBy.TITLE })
        private set
    var hideShort by mutableStateOf(prefs.getBoolean("hide_short", false))
        private set

    fun sort(option: SortBy) {
        sortBy = option
        prefs.edit().putInt("sort", option.ordinal).apply()
    }

    fun toggleShort() {
        hideShort = !hideShort
        prefs.edit().putBoolean("hide_short", hideShort).apply()
    }
}

@Composable
fun rememberMusicUiState(): MusicUiState {
    val context = LocalContext.current
    return remember { MusicUiState(context.getSharedPreferences("music", Context.MODE_PRIVATE)) }
}

@Composable
fun MusicActions(state: MusicUiState) {
    var sortMenu by remember { mutableStateOf(false) }
    IconButton(onClick = { state.searching = true }) {
        Icon(NextIcons.MusicSearch, contentDescription = "Search")
    }
    Box {
        IconButton(onClick = { sortMenu = true }) {
            Icon(NextIcons.MusicSort, contentDescription = "Sort")
        }
        DropdownMenu(expanded = sortMenu, onDismissRequest = { sortMenu = false }) {
            SortBy.entries.forEach { option ->
                DropdownMenuItem(
                    text = { Text(if (option == state.sortBy) "✓ ${option.label}" else option.label) },
                    onClick = {
                        state.sort(option)
                        sortMenu = false
                    },
                )
            }
            DropdownMenuItem(
                text = { Text(if (state.hideShort) "✓ Hide clips under 30 s" else "Hide clips under 30 s") },
                onClick = {
                    state.toggleShort()
                    sortMenu = false
                },
            )
        }
    }
}

/** The Audio section of the Home screen. */
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MusicSection(state: MusicUiState) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("music", Context.MODE_PRIVATE) }
    val permission = rememberPermissionState(
        if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_AUDIO
        else Manifest.permission.READ_EXTERNAL_STORAGE,
    )
    val granted = permission.status.isGranted
    val controller = rememberMusicController()
    var songs by remember { mutableStateOf<List<Song>?>(null) }
    var favourites by remember { mutableStateOf(prefs.getStringSet("favourites", emptySet()).orEmpty().toSet()) }
    var library by rememberSaveable { mutableStateOf(Library.ALBUMS) }
    var group by rememberSaveable { mutableStateOf<String?>(null) }
    var query by rememberSaveable { mutableStateOf("") }
    val searching = state.searching
    val focus = remember { FocusRequester() }
    // The Home list always shows every song; the other views belong to the search page.
    val view = if (searching) library else Library.SONGS
    var showNowPlaying by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(granted) {
        if (granted) songs = withContext(Dispatchers.IO) { loadSongs(context) }
    }

    var ui by remember { mutableStateOf(PlayerUi()) }
    DisposableEffect(controller) {
        val listener = object : Player.Listener {
            override fun onEvents(player: Player, events: Player.Events) {
                ui = player.snapshot()
            }
        }
        controller?.let {
            ui = it.snapshot()
            it.addListener(listener)
        }
        onDispose { controller?.removeListener(listener) }
    }
    LaunchedEffect(controller, ui.playing) {
        while (controller != null && ui.playing) {
            ui = controller.snapshot()
            delay(500)
        }
    }

    fun toggleFavourite(uri: String) {
        favourites = if (uri in favourites) favourites - uri else favourites + uri
        prefs.edit().putStringSet("favourites", favourites).apply()
    }

    val all = songs.orEmpty().filter { !state.hideShort || it.duration >= 30_000 }.let { list ->
        when (state.sortBy) {
            SortBy.TITLE -> list.sortedBy { it.title.lowercase() }
            SortBy.ARTIST -> list.sortedBy { it.artist.lowercase() }
            SortBy.NEWEST -> list.sortedByDescending { it.added }
            SortBy.LONGEST -> list.sortedByDescending { it.duration }
        }
    }
    val groupOf: ((Song) -> String)? = when (view) {
        Library.ALBUMS -> { song -> song.album }
        Library.ARTISTS -> { song -> song.artist }
        Library.FOLDERS -> { song -> song.folder }
        else -> null
    }
    val visible = all.filter { song ->
        (view != Library.FAVOURITES || song.uri in favourites) &&
            (groupOf == null || group == null || groupOf(song) == group) &&
            (!searching || query.isBlank() || listOf(song.title, song.artist, song.album, song.folder).any { it.contains(query.trim(), true) })
    }
    val showGroups = groupOf != null && group == null

    fun play(list: List<Song>, index: Int, shuffle: Boolean = false) {
        controller?.run {
            if (shuffle) shuffleModeEnabled = true
            setMediaItems(list.map { it.toMediaItem() }, index, 0L)
            prepare()
            play()
        }
    }

    fun closeSearch() {
        state.searching = false
        query = ""
        group = null
    }

    BackHandler(enabled = searching) { if (group != null) group = null else closeSearch() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = LocalNavigationBottomPadding.current),
    ) {
        if (searching) {
            LaunchedEffect(Unit) { focus.requestFocus() }
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 4.dp, end = 12.dp, top = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = { closeSearch() }) {
                    Icon(NextIcons.MusicBack, contentDescription = "Back")
                }
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.weight(1f).focusRequester(focus),
                    singleLine = true,
                    shape = RoundedCornerShape(28.dp),
                    placeholder = { Text("Search music") },
                    trailingIcon = if (query.isEmpty()) {
                        null
                    } else {
                        {
                            IconButton(onClick = { query = "" }) {
                                Icon(NextIcons.MusicClose, contentDescription = "Clear")
                            }
                        }
                    },
                )
            }
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Library.entries.forEach { option ->
                    FilterChip(
                        selected = library == option,
                        onClick = {
                            library = option
                            group = null
                        },
                        label = { Text(option.label) },
                    )
                }
            }
        }

        Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            when {
                !granted -> Button(onClick = { permission.launchPermissionRequest() }) {
                    Text("Allow access to music")
                }
                songs == null -> Text("Loading songs…")
                visible.isEmpty() -> Text(
                    if (view == Library.FAVOURITES) "No favourites yet" else "No songs found",
                )
                showGroups -> LazyColumn(modifier = Modifier.fillMaxSize()) {
                    val groups = visible.groupBy(groupOf!!).toList().sortedBy { it.first.lowercase() }
                    items(groups) { (name, inside) ->
                        ListItem(
                            modifier = Modifier.clickable { group = name },
                            colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.background),
                            leadingContent = { Artwork(inside.first().artwork, 52.dp) },
                            headlineContent = { Text(name, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            supportingContent = { Text("${inside.size} songs") },
                        )
                    }
                }
                else -> LazyColumn(modifier = Modifier.fillMaxSize()) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (group != null) {
                                IconButton(onClick = { group = null }) {
                                    Icon(NextIcons.MusicBack, contentDescription = "Back")
                                }
                            }
                            Text(
                                text = group ?: "${visible.size} songs",
                                style = MaterialTheme.typography.titleSmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            IconButton(onClick = { play(visible, visible.indices.random(), shuffle = true) }) {
                                Icon(NextIcons.MusicShuffle, contentDescription = "Shuffle all")
                            }
                        }
                    }
                    itemsIndexed(visible, key = { _, song -> song.uri }) { index, song ->
                        SongRow(
                            modifier = Modifier.animateItem(),
                            song = song,
                            current = ui.id == song.uri,
                            favourite = song.uri in favourites,
                            onPlay = { play(visible, index) },
                            onPlayNext = {
                                controller?.run {
                                    val at = if (mediaItemCount == 0) 0 else currentMediaItemIndex + 1
                                    addMediaItem(at, song.toMediaItem())
                                    prepare()
                                }
                            },
                            onAddToQueue = {
                                controller?.run {
                                    addMediaItem(song.toMediaItem())
                                    prepare()
                                }
                            },
                            onFavourite = { toggleFavourite(song.uri) },
                            onShare = { share(context, song) },
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = controller != null && ui.id != null,
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut(),
        ) {
            controller?.let { MiniPlayer(ui = ui, player = it, onOpen = { showNowPlaying = true }) }
        }
    }

    if (showNowPlaying && controller != null && ui.id != null) {
        NowPlayingSheet(
            ui = ui,
            player = controller,
            favourite = ui.id in favourites,
            onFavourite = { ui.id?.let(::toggleFavourite) },
            onDismiss = { showNowPlaying = false },
        )
    }
}

@Composable
private fun SongRow(
    modifier: Modifier,
    song: Song,
    current: Boolean,
    favourite: Boolean,
    onPlay: () -> Unit,
    onPlayNext: () -> Unit,
    onAddToQueue: () -> Unit,
    onFavourite: () -> Unit,
    onShare: () -> Unit,
) {
    var menu by remember { mutableStateOf(false) }
    ListItem(
        modifier = modifier
            .padding(horizontal = 8.dp, vertical = 2.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onPlay),
        colors = ListItemDefaults.colors(
            containerColor = if (current) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.background
            },
        ),
        leadingContent = { Artwork(song.artwork, 52.dp) },
        headlineContent = { Text(song.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        supportingContent = {
            Text("${song.artist} • ${time(song.duration)}", maxLines = 1, overflow = TextOverflow.Ellipsis)
        },
        trailingContent = {
            Box {
                IconButton(onClick = { menu = true }) {
                    Icon(NextIcons.MusicMore, contentDescription = "More")
                }
                DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                    listOf(
                        "Play next" to onPlayNext,
                        "Add to queue" to onAddToQueue,
                        (if (favourite) "Remove from favourites" else "Add to favourites") to onFavourite,
                        "Share" to onShare,
                    ).forEach { (label, action) ->
                        DropdownMenuItem(
                            text = { Text(label) },
                            onClick = {
                                menu = false
                                action()
                            },
                        )
                    }
                }
            }
        },
    )
}

@Composable
fun Artwork(uri: Uri?, size: Dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(size / 8))
            .background(MaterialTheme.colorScheme.surfaceContainerHighest),
        contentAlignment = Alignment.Center,
    ) {
        Icon(NextIcons.Audio, contentDescription = null, modifier = Modifier.size(size / 2))
        AsyncImage(
            model = uri,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
    }
}

fun time(ms: Long): String {
    val seconds = ms / 1000
    return "%d:%02d".format(seconds / 60, seconds % 60)
}

private fun share(context: Context, song: Song) {
    val intent = Intent(Intent.ACTION_SEND)
        .setType("audio/*")
        .putExtra(Intent.EXTRA_STREAM, Uri.parse(song.uri))
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    context.startActivity(Intent.createChooser(intent, song.title))
}

@Composable
private fun rememberMusicController(): MediaController? {
    val context = LocalContext.current.applicationContext
    var controller by remember { mutableStateOf<MediaController?>(null) }
    DisposableEffect(context) {
        val token = SessionToken(context, ComponentName(context, MusicService::class.java))
        val future = MediaController.Builder(context, token).buildAsync()
        future.addListener(
            { if (!future.isCancelled) controller = future.get() },
            ContextCompat.getMainExecutor(context),
        )
        onDispose {
            controller = null
            MediaController.releaseFuture(future)
        }
    }
    return controller
}
