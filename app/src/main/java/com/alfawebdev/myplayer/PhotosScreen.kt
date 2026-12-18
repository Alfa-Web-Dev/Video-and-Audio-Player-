package com.alfawebdev.myplayer

import android.Manifest
import android.app.Activity
import android.content.ContentUris
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.text.format.DateUtils
import android.text.format.Formatter
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import coil3.compose.AsyncImage
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import dev.anilbeesetti.nextplayer.core.ui.components.LocalNavigationBottomPadding
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import me.saket.telephoto.zoomable.coil3.ZoomableAsyncImage

data class Photo(
    val uri: Uri,
    val name: String,
    val albumId: Long,
    val album: String,
    val time: Long,
    val size: Long,
    val width: Int,
    val height: Int,
)

/** Shared between the Home top bar and the photo grid. */
class PhotosUiState {
    var albums by mutableStateOf(false)
    var searching by mutableStateOf(false)
    var query by mutableStateOf("")
}

@Composable
fun rememberPhotosUiState(): PhotosUiState = remember { PhotosUiState() }

@Composable
fun PhotoActions(state: PhotosUiState) {
    IconButton(onClick = { state.searching = true }) {
        Icon(imageVector = NextIcons.MusicSearch, contentDescription = "Search")
    }
    IconButton(onClick = { state.albums = !state.albums }) {
        Icon(
            imageVector = if (state.albums) NextIcons.PhotoSection else NextIcons.PhotoAlbums,
            contentDescription = if (state.albums) "All photos" else "Albums",
        )
    }
}

/** The Photos section of the Home screen. */
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun PhotosSection(state: PhotosUiState) {
    val context = LocalContext.current
    val permission = rememberPermissionState(
        if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_IMAGES
        else Manifest.permission.READ_EXTERNAL_STORAGE,
    )
    val granted = permission.status.isGranted
    var photos by remember { mutableStateOf<List<Photo>?>(null) }
    var refresh by remember { mutableIntStateOf(0) }
    var album by rememberSaveable { mutableStateOf<Long?>(null) }
    var viewing by rememberSaveable { mutableStateOf<Int?>(null) }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { refresh++ }
    LaunchedEffect(granted, refresh) {
        if (granted) photos = withContext(Dispatchers.IO) { loadPhotos(context) }
    }
    BackHandler(enabled = state.searching) {
        state.searching = false
        state.query = ""
    }
    BackHandler(enabled = album != null && !state.searching) { album = null }

    val bottom = PaddingValues(bottom = LocalNavigationBottomPadding.current + 16.dp)
    val all = photos
    when {
        !granted -> Message("See your photos here") {
            Button(onClick = { permission.launchPermissionRequest() }) { Text("Allow access") }
        }
        all == null -> Message("Loading photos…")
        all.isEmpty() -> Message("No photos yet")
        else -> {
            val needle = state.query.trim()
            val shown = all
                .filter { album == null || it.albumId == album }
                .filter { needle.isEmpty() || it.name.contains(needle, true) || it.album.contains(needle, true) }
            val albumsPage = state.albums && album == null && !state.searching
            AnimatedContent(
                targetState = albumsPage,
                transitionSpec = { (fadeIn() + scaleIn(initialScale = 0.96f)) togetherWith fadeOut() },
                label = "photos",
            ) { showAlbums ->
                if (showAlbums) {
                    AlbumGrid(all, bottom) { album = it }
                } else {
                    PhotoGrid(
                        photos = shown,
                        title = album?.let { shown.firstOrNull()?.album },
                        padding = bottom,
                        onBack = { album = null },
                        onOpen = { viewing = it },
                    )
                }
            }
            viewing?.let { start ->
                if (shown.isNotEmpty()) {
                    PhotoViewer(
                        photos = shown,
                        start = start.coerceIn(0, shown.lastIndex),
                        onDeleted = { refresh++ },
                        onDismiss = { viewing = null },
                    )
                }
            }
        }
    }
}

@Composable
private fun Message(text: String, action: @Composable () -> Unit = {}) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
    ) {
        Box(
            modifier = Modifier
                .size(96.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                NextIcons.PhotoSection,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
            )
        }
        Text(text, style = MaterialTheme.typography.titleMedium)
        action()
    }
}

@Composable
private fun PhotoGrid(
    photos: List<Photo>,
    title: String?,
    padding: PaddingValues,
    onBack: () -> Unit,
    onOpen: (Int) -> Unit,
) {
    val days = remember(photos) { photos.withIndex().groupBy { dayLabel(it.value.time) } }
    LazyVerticalGrid(
        columns = GridCells.Adaptive(112.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = padding,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        if (title != null) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) { Icon(NextIcons.MusicBack, contentDescription = "Back") }
                    Text(title, style = MaterialTheme.typography.titleLarge)
                }
            }
        }
        days.forEach { (day, inDay) ->
            item(key = day, span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    day,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(start = 16.dp, top = 20.dp, bottom = 10.dp),
                )
            }
            items(inDay, key = { it.value.uri.toString() }) { (index, photo) ->
                AsyncImage(
                    model = photo.uri,
                    contentDescription = photo.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .animateItem()
                        .aspectRatio(1f)
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                        .clickable { onOpen(index) },
                )
            }
        }
    }
}

@Composable
private fun AlbumGrid(photos: List<Photo>, padding: PaddingValues, onOpen: (Long) -> Unit) {
    val albums = remember(photos) { photos.groupBy { it.albumId }.values.toList() }
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 16.dp,
            bottom = padding.calculateBottomPadding(),
        ),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        items(albums, key = { it.first().albumId }) { inside ->
            Column(modifier = Modifier.clickable { onOpen(inside.first().albumId) }) {
                AsyncImage(
                    model = inside.first().uri,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                )
                Text(
                    inside.first().album,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 8.dp, start = 4.dp),
                )
                Text(
                    "${inside.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
        }
    }
}

@Composable
private fun PhotoViewer(photos: List<Photo>, start: Int, onDeleted: () -> Unit, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val pager = rememberPagerState(initialPage = start) { photos.size }
    var chrome by remember { mutableStateOf(true) }
    var details by remember { mutableStateOf(false) }
    val delete = rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) {
        if (it.resultCode == Activity.RESULT_OK) onDeleted()
    }
    val photo = photos[pager.currentPage.coerceIn(0, photos.lastIndex)]

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false),
    ) {
        Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
            HorizontalPager(state = pager, modifier = Modifier.fillMaxSize()) { page ->
                ZoomableAsyncImage(
                    model = photos.getOrNull(page)?.uri,
                    contentDescription = photos.getOrNull(page)?.name,
                    modifier = Modifier.fillMaxSize(),
                    onClick = { chrome = !chrome },
                )
            }
            AnimatedVisibility(visible = chrome, enter = fadeIn(), exit = fadeOut()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Black.copy(alpha = 0.5f))
                        .statusBarsPadding()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ViewerButton(NextIcons.MusicBack, "Back", onDismiss)
                    Text(
                        dayLabel(photo.time),
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f).padding(start = 8.dp),
                    )
                    ViewerButton(NextIcons.PhotoInfo, "Details") { details = true }
                    ViewerButton(NextIcons.PhotoShare, "Share") {
                        val intent = Intent(Intent.ACTION_SEND)
                            .setType("image/*")
                            .putExtra(Intent.EXTRA_STREAM, photo.uri)
                            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                        context.startActivity(Intent.createChooser(intent, photo.name))
                    }
                    if (Build.VERSION.SDK_INT >= 30) {
                        ViewerButton(NextIcons.PhotoDelete, "Delete") {
                            val request = MediaStore.createDeleteRequest(context.contentResolver, listOf(photo.uri))
                            delete.launch(IntentSenderRequest.Builder(request.intentSender).build())
                        }
                    }
                }
            }
        }
        if (details) {
            AlertDialog(
                onDismissRequest = { details = false },
                confirmButton = { TextButton(onClick = { details = false }) { Text("Close") } },
                title = { Text("Details") },
                text = {
                    Text(
                        "${photo.name}\n\n${photo.width} × ${photo.height}\n" +
                            "${Formatter.formatShortFileSize(context, photo.size)}\n${photo.album}",
                    )
                },
            )
        }
    }
}

@Composable
private fun ViewerButton(icon: ImageVector, label: String, onClick: () -> Unit) {
    IconButton(onClick = onClick) { Icon(icon, contentDescription = label, tint = Color.White) }
}

private fun dayLabel(time: Long): String = when {
    DateUtils.isToday(time) -> "Today"
    DateUtils.isToday(time + DateUtils.DAY_IN_MILLIS) -> "Yesterday"
    else -> java.text.DateFormat.getDateInstance(java.text.DateFormat.MEDIUM).format(java.util.Date(time))
}

private fun loadPhotos(context: Context): List<Photo> {
    val photos = mutableListOf<Photo>()
    val columns = arrayOf(
        MediaStore.Images.Media._ID,
        MediaStore.Images.Media.DISPLAY_NAME,
        MediaStore.Images.Media.BUCKET_ID,
        MediaStore.Images.Media.BUCKET_DISPLAY_NAME,
        MediaStore.Images.Media.DATE_TAKEN,
        MediaStore.Images.Media.DATE_ADDED,
        MediaStore.Images.Media.SIZE,
        MediaStore.Images.Media.WIDTH,
        MediaStore.Images.Media.HEIGHT,
    )
    context.contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, columns, null, null, null)?.use { c ->
        while (c.moveToNext()) {
            val taken = c.getLong(4)
            photos += Photo(
                uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, c.getLong(0)),
                name = c.getString(1) ?: "Photo",
                albumId = c.getLong(2),
                album = c.getString(3) ?: "Storage",
                time = if (taken > 0) taken else c.getLong(5) * 1000,
                size = c.getLong(6),
                width = c.getInt(7),
                height = c.getInt(8),
            )
        }
    }
    return photos.sortedByDescending { it.time }
}
