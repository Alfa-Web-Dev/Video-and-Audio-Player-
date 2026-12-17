package com.alfawebdev.myplayer

import android.Manifest
import android.content.ComponentName
import android.content.ContentUris
import android.content.Context
import android.os.Build
import android.provider.MediaStore
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import androidx.navigation3.runtime.NavKey
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import dev.anilbeesetti.nextplayer.core.ui.R
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.components.NextTopAppBar
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable

const val EXTRA_OPEN_MUSIC = "com.alfawebdev.myplayer.OPEN_MUSIC"

/** The Music tab in the bottom bar. */
@Serializable
data object MusicRoute : NavKey

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MusicScreen() {
    val context = LocalContext.current
    val permission = rememberPermissionState(
        if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_AUDIO
        else Manifest.permission.READ_EXTERNAL_STORAGE,
    )
    val granted = permission.status.isGranted
    val controller = rememberMusicController()
    var songs by remember { mutableStateOf<List<MediaItem>?>(null) }

    LaunchedEffect(granted) {
        if (granted) songs = withContext(Dispatchers.IO) { loadSongs(context) }
    }

    // Redraw the screen whenever the player changes.
    var version by remember { mutableIntStateOf(0) }
    DisposableEffect(controller) {
        val listener = object : Player.Listener {
            override fun onEvents(player: Player, events: Player.Events) {
                version++
            }
        }
        controller?.addListener(listener)
        onDispose { controller?.removeListener(listener) }
    }
    val current = version.let { controller?.currentMediaItem }

    Scaffold(
        topBar = { NextTopAppBar(title = stringResource(R.string.music)) },
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = padding.calculateTopPadding())
                .padding(bottom = LocalNavigationBottomPadding.current),
        ) {
            val list = songs
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                when {
                    !granted -> Button(onClick = { permission.launchPermissionRequest() }) {
                        Text("Allow access to music")
                    }
                    list == null -> Text("Loading songs…")
                    list.isEmpty() -> Text("No songs found")
                    else -> LazyColumn(modifier = Modifier.fillMaxSize()) {
                        itemsIndexed(list) { index, song ->
                            val playing = current?.mediaId == song.mediaId
                            ListItem(
                                modifier = Modifier.clickable {
                                    controller?.run {
                                        setMediaItems(list, index, 0L)
                                        prepare()
                                        play()
                                    }
                                },
                                colors = ListItemDefaults.colors(
                                    containerColor =
                                    if (playing) MaterialTheme.colorScheme.secondaryContainer
                                    else MaterialTheme.colorScheme.surfaceContainer,
                                ),
                                leadingContent = { Icon(NextIcons.Audio, contentDescription = null) },
                                headlineContent = {
                                    Text("${song.mediaMetadata.title}", maxLines = 1, overflow = TextOverflow.Ellipsis)
                                },
                                supportingContent = {
                                    Text("${song.mediaMetadata.artist ?: "Unknown artist"}", maxLines = 1)
                                },
                            )
                        }
                    }
                }
            }
            if (controller != null && current != null) NowPlaying(controller)
        }
    }
}

@Composable
private fun NowPlaying(player: MediaController) {
    Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp)) {
        Text(
            text = "${player.mediaMetadata.title ?: ""}",
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            ControlButton(NextIcons.MusicShuffle, "Shuffle", player.shuffleModeEnabled) {
                player.shuffleModeEnabled = !player.shuffleModeEnabled
            }
            ControlButton(NextIcons.MusicSkipPrevious, "Previous") { player.seekToPrevious() }
            val playing = player.playWhenReady && player.playbackState != Player.STATE_ENDED
            ControlButton(if (playing) NextIcons.MusicPause else NextIcons.Play, "Play or pause") {
                when {
                    playing -> player.pause()
                    player.playbackState == Player.STATE_ENDED -> {
                        player.seekTo(0L)
                        player.play()
                    }
                    else -> {
                        player.prepare()
                        player.play()
                    }
                }
            }
            ControlButton(NextIcons.MusicSkipNext, "Next") { player.seekToNext() }
            val one = player.repeatMode == Player.REPEAT_MODE_ONE
            ControlButton(
                icon = if (one) NextIcons.MusicRepeatOne else NextIcons.MusicRepeat,
                label = "Repeat",
                selected = player.repeatMode != Player.REPEAT_MODE_OFF,
            ) {
                player.repeatMode = when (player.repeatMode) {
                    Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL
                    Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE
                    else -> Player.REPEAT_MODE_OFF
                }
            }
        }
    }
}

@Composable
private fun ControlButton(icon: ImageVector, label: String, selected: Boolean = false, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
        )
    }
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

private fun loadSongs(context: Context): List<MediaItem> {
    val songs = mutableListOf<MediaItem>()
    val columns = arrayOf(
        MediaStore.Audio.Media._ID,
        MediaStore.Audio.Media.TITLE,
        MediaStore.Audio.Media.ARTIST,
    )
    context.contentResolver.query(
        MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
        columns,
        "${MediaStore.Audio.Media.IS_MUSIC} != 0",
        null,
        "${MediaStore.Audio.Media.TITLE} COLLATE NOCASE",
    )?.use { cursor ->
        while (cursor.moveToNext()) {
            val uri = ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, cursor.getLong(0))
            val info = MediaMetadata.Builder()
                .setTitle(cursor.getString(1) ?: "Song")
                .setArtist(cursor.getString(2))
                .build()
            songs += MediaItem.Builder().setMediaId(uri.toString()).setMediaMetadata(info).build()
        }
    }
    return songs
}
