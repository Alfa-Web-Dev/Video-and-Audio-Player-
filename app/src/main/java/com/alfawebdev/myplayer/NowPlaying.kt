package com.alfawebdev.myplayer

import android.content.Context
import android.widget.Toast
import com.alfawebdev.myplayer.eq.EqualizerSheet
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.scale
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import dev.anilbeesetti.nextplayer.core.ui.components.SpinningBlob
import dev.anilbeesetti.nextplayer.core.ui.components.WavySeekBar
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.media3.common.Player
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons

private fun Player.togglePlay(playing: Boolean) {
    if (playing) {
        pause()
    } else {
        if (playbackState == Player.STATE_ENDED) seekTo(0L)
        prepare()
        play()
    }
}

/** The small banner above the bottom bar. */
@Composable
fun MiniPlayer(ui: PlayerUi, player: Player, onOpen: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(28.dp))
            .clickable(onClick = onOpen),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Artwork(ui.artwork, 48.dp)
            Column(modifier = Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(ui.title, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleSmall)
                Text(ui.artist, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
            }
            Control(if (ui.playing) NextIcons.MusicPause else NextIcons.Play, "Play or pause") {
                player.togglePlay(ui.playing)
            }
            Control(NextIcons.MusicSkipNext, "Next") { player.seekToNext() }
        }
        LinearProgressIndicator(
            progress = { if (ui.duration > 0) ui.position.toFloat() / ui.duration else 0f },
            modifier = Modifier.fillMaxWidth().height(2.dp),
        )
    }
}

/** Full screen player with seek bar, queue and audio tools. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NowPlayingSheet(
    ui: PlayerUi,
    player: Player,
    favourite: Boolean,
    onFavourite: () -> Unit,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    var drag by remember { mutableStateOf<Float?>(null) }
    var showQueue by remember { mutableStateOf(false) }
    var speedMenu by remember { mutableStateOf(false) }
    var sleepMenu by remember { mutableStateOf(false) }
    var showEqualizer by remember { mutableStateOf(false) }
    if (showEqualizer) EqualizerSheet(onDismiss = { showEqualizer = false })

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (showQueue) {
                Queue(ui, player, Modifier.height(280.dp))
            } else {
                val scale by animateFloatAsState(if (ui.playing) 1f else 0.85f, label = "artwork")
                Box(modifier = Modifier.size(320.dp).scale(scale), contentAlignment = Alignment.Center) {
                    SpinningBlob(320.dp, MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
                    Artwork(ui.artwork, 260.dp)
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(ui.title, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleLarge)
                    Text(ui.artist, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodyMedium)
                }
                Control(
                    if (favourite) NextIcons.MusicFavorite else NextIcons.MusicFavoriteBorder,
                    "Favourite",
                    favourite,
                    onFavourite,
                )
            }
            WavySeekBar(
                value = drag ?: ui.position.toFloat().coerceAtMost(ui.duration.toFloat()),
                max = ui.duration.toFloat(),
                playing = ui.playing,
                onValueChange = { drag = it },
                onValueChangeFinished = {
                    drag?.let { player.seekTo(it.toLong()) }
                    drag = null
                },
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(time(drag?.toLong() ?: ui.position), style = MaterialTheme.typography.labelMedium)
                Text(time(ui.duration), style = MaterialTheme.typography.labelMedium)
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Control(NextIcons.MusicShuffle, "Shuffle", ui.shuffle) { player.shuffleModeEnabled = !ui.shuffle }
                Control(NextIcons.MusicSkipPrevious, "Previous") { player.seekToPrevious() }
                FilledIconButton(onClick = { player.togglePlay(ui.playing) }, modifier = Modifier.size(72.dp)) {
                    Icon(
                        imageVector = if (ui.playing) NextIcons.MusicPause else NextIcons.Play,
                        contentDescription = "Play or pause",
                        modifier = Modifier.size(36.dp),
                    )
                }
                Control(NextIcons.MusicSkipNext, "Next") { player.seekToNext() }
                Control(
                    if (ui.repeat == Player.REPEAT_MODE_ONE) NextIcons.MusicRepeatOne else NextIcons.MusicRepeat,
                    "Repeat",
                    ui.repeat != Player.REPEAT_MODE_OFF,
                ) {
                    player.repeatMode = when (ui.repeat) {
                        Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL
                        Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE
                        else -> Player.REPEAT_MODE_OFF
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                Box {
                    Control(NextIcons.MusicSpeed, "Speed ${ui.speed}x", ui.speed != 1f) { speedMenu = true }
                    DropdownMenu(expanded = speedMenu, onDismissRequest = { speedMenu = false }) {
                        listOf(0.5f, 0.75f, 1f, 1.25f, 1.5f, 2f).forEach { speed ->
                            DropdownMenuItem(
                                text = { Text(if (speed == ui.speed) "✓ ${speed}x" else "${speed}x") },
                                onClick = {
                                    player.setPlaybackSpeed(speed)
                                    speedMenu = false
                                },
                            )
                        }
                    }
                }
                Box {
                    Control(NextIcons.MusicSleep, "Sleep timer", MusicService.sleepAt > System.currentTimeMillis()) {
                        sleepMenu = true
                    }
                    DropdownMenu(expanded = sleepMenu, onDismissRequest = { sleepMenu = false }) {
                        listOf(0, 15, 30, 45, 60).forEach { minutes ->
                            DropdownMenuItem(
                                text = { Text(if (minutes == 0) "Timer off" else "Stop after $minutes min") },
                                onClick = {
                                    MusicService.instance?.setSleepTimer(minutes)
                                    toast(context, if (minutes == 0) "Sleep timer off" else "Music stops in $minutes min")
                                    sleepMenu = false
                                },
                            )
                        }
                    }
                }
                Control(NextIcons.MusicEqualizer, "Equalizer") { showEqualizer = true }
                Control(NextIcons.MusicQueue, "Queue", showQueue) { showQueue = !showQueue }
            }
        }
    }
}

@Composable
private fun Queue(ui: PlayerUi, player: Player, modifier: Modifier) {
    LazyColumn(modifier = modifier.fillMaxWidth()) {
        items(player.mediaItemCount) { index ->
            if (index < player.mediaItemCount) {
                val item = player.getMediaItemAt(index)
                ListItem(
                    modifier = Modifier.clickable {
                        player.seekTo(index, 0L)
                        player.play()
                    },
                    colors = ListItemDefaults.colors(
                        containerColor = if (item.mediaId == ui.id) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerLow
                        },
                    ),
                    headlineContent = {
                        Text("${item.mediaMetadata.title ?: ""}", maxLines = 1, overflow = TextOverflow.Ellipsis)
                    },
                    supportingContent = { Text("${item.mediaMetadata.artist ?: ""}", maxLines = 1) },
                    trailingContent = {
                        IconButton(onClick = { player.removeMediaItem(index) }) {
                            Icon(NextIcons.MusicClose, contentDescription = "Remove from queue")
                        }
                    },
                )
            }
        }
    }
}

@Composable
private fun Control(icon: ImageVector, label: String, selected: Boolean = false, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
        )
    }
}

private fun toast(context: Context, text: String) = Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
