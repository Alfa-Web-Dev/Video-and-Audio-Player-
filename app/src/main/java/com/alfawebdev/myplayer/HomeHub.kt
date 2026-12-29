package com.alfawebdev.myplayer

import android.content.Context
import android.provider.MediaStore
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.alfawebdev.myplayer.dl.DownloadCenter
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private class Counts(val video: Int = 0, val audio: Int = 0, val photos: Int = 0, val folders: List<Pair<String, Int>> = emptyList())

private fun count(context: Context, uri: android.net.Uri): Int =
    runCatching { context.contentResolver.query(uri, arrayOf(MediaStore.MediaColumns._ID), null, null, null)?.use { it.count } ?: 0 }.getOrDefault(0)

private fun load(context: Context): Counts {
    val folders = runCatching {
        val map = HashMap<String, Int>()
        context.contentResolver.query(
            MediaStore.Video.Media.EXTERNAL_CONTENT_URI, arrayOf(MediaStore.Video.Media.BUCKET_DISPLAY_NAME), null, null, null,
        )?.use { c -> while (c.moveToNext()) c.getString(0)?.let { map[it] = (map[it] ?: 0) + 1 } }
        map.entries.sortedByDescending { it.value }.take(8).map { it.key to it.value }
    }.getOrDefault(emptyList())
    return Counts(
        video = count(context, MediaStore.Video.Media.EXTERNAL_CONTENT_URI),
        audio = count(context, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI),
        photos = count(context, MediaStore.Images.Media.EXTERNAL_CONTENT_URI),
        folders = folders,
    )
}

private val Pink = Color(0xFFFF4D79)
private val Blue = Color(0xFF5B8CFF)
private val Yellow = Color(0xFFFFC857)
private val Green = Color(0xFF3DDC97)
private val Orange = Color(0xFFFF8A4C)
private val Violet = Color(0xFFA06BFF)

/** The first screen: six big tiles for everything the app does, then your most used folders. */
@Composable
fun HomeHub(onOpen: (String) -> Unit) {
    val context = LocalContext.current
    var counts by remember { mutableStateOf(Counts()) }
    LaunchedEffect(Unit) { counts = withContext(Dispatchers.IO) { load(context) } }
    Favourites.load(context)
    val downloads by DownloadCenter.items.collectAsState()

    val tiles = listOf(
        Tile("Video", "${counts.video} files", NextIcons.Player, Pink, "video"),
        Tile("Audio", "${counts.audio} files", NextIcons.Audio, Blue, "audio"),
        Tile("Photos", "${counts.photos} files", NextIcons.PhotoSection, Green, "photos"),
        Tile("Downloader", "${downloads.count { it.status == com.alfawebdev.myplayer.dl.Status.DONE }} saved", NextIcons.Download, Orange, "downloads"),
        Tile("Favourites", "${Favourites.ids.size} songs", NextIcons.MusicFavorite, Yellow, "audio"),
        Tile("Playlists", "Your mixes", NextIcons.Playlist, Violet, "playlists"),
    )
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = LocalNavigationBottomPadding.current + 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(tiles.chunked(2)) { pair ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                pair.forEach { t -> TileCard(t, Modifier.weight(1f)) { onOpen(t.target) } }
            }
        }
        if (counts.folders.isNotEmpty()) {
            item {
                Text(
                    "Frequently used", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 12.dp, start = 4.dp),
                )
            }
            item {
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(MaterialTheme.colorScheme.surfaceContainer)) {
                    val palette = listOf(Orange, Yellow, Blue, Green, Pink, Violet)
                    counts.folders.forEachIndexed { i, (name, n) ->
                        Row(
                            Modifier.fillMaxWidth().clickable { onOpen("video") }.padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(NextIcons.Folder, contentDescription = null, tint = palette[i % palette.size], modifier = Modifier.size(34.dp))
                            Column(Modifier.weight(1f).padding(start = 16.dp)) {
                                Text(name, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                                Text("$n files", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        if (i < counts.folders.lastIndex) HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant)
                    }
                }
            }
        }
    }
}

private class Tile(val title: String, val sub: String, val icon: ImageVector, val tint: Color, val target: String)

@Composable
private fun TileCard(t: Tile, modifier: Modifier, onClick: () -> Unit) {
    Column(
        modifier.height(132.dp).clip(RoundedCornerShape(24.dp)).background(MaterialTheme.colorScheme.surfaceContainer)
            .clickable(onClick = onClick).padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Box(Modifier.size(44.dp).clip(CircleShape).background(t.tint.copy(alpha = 0.16f)), contentAlignment = Alignment.Center) {
            Icon(t.icon, contentDescription = null, tint = t.tint, modifier = Modifier.size(26.dp))
        }
        Column {
            Text(t.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(t.sub, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
