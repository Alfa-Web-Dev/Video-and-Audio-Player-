package com.alfawebdev.myplayer.dl

import android.Manifest
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil3.compose.AsyncImage
import dev.anilbeesetti.nextplayer.core.ui.designsystem.NextIcons
import java.io.File
import kotlinx.coroutines.launch

private fun sizeText(b: Long): String = when {
    b <= 0 -> ""
    b >= 1_000_000_000 -> "%.1f GB".format(b / 1e9)
    else -> "%.0f MB".format(b / 1e6)
}

private fun playUri(context: Context, uri: Uri, audio: Boolean, title: String) {
    val i = Intent(Intent.ACTION_VIEW)
        .setClassName(context, "dev.anilbeesetti.nextplayer.feature.player.PlayerActivity")
        .setDataAndType(uri, if (audio) "audio/*" else "video/*")
        .putExtra("title", title)
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    runCatching { context.startActivity(i) }
}

/** The Downloads tab: paste a link, see the queue, open or delete finished files, reach the private folder. */
@Composable
fun DownloadsTab(bottomPadding: androidx.compose.ui.unit.Dp) {
    val context = LocalContext.current
    val items by DownloadCenter.items.collectAsState()
    val ready by DlEngine.ready.collectAsState()
    val engineError by DlEngine.error.collectAsState()
    var sheet by remember { mutableStateOf(false) }
    var vault by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize()) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { sheet = true }, modifier = Modifier.weight(1f)) {
                Icon(NextIcons.Download, contentDescription = null)
                Text("Paste link", modifier = Modifier.padding(start = 8.dp))
            }
            FilledTonalButton(onClick = { vault = true }, modifier = Modifier.weight(1f)) {
                Icon(NextIcons.Check, contentDescription = null)
                Text("Private", modifier = Modifier.padding(start = 8.dp))
            }
        }
        when {
            engineError != null -> Text(engineError!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp))
            !ready -> Row(Modifier.padding(horizontal = 16.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(Modifier.size(16.dp), strokeWidth = 2.dp)
                Text("  Starting the download engine…", style = MaterialTheme.typography.bodySmall)
            }
        }
        if (items.isEmpty()) {
            dev.anilbeesetti.nextplayer.core.ui.components.EmptyState(
                icon = NextIcons.Download,
                illustration = dev.anilbeesetti.nextplayer.core.ui.R.drawable.illus_download,
                title = "No downloads yet",
                subtitle = "Open a site in Browse and tap Download, or paste a link above.",
            ) {}
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = bottomPadding + 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) { items(items.reversed(), key = { it.id }) { DownloadRow(it) } }
        }
    }
    if (sheet) LinkSheet(null) { sheet = false }
    if (vault) VaultDialog { vault = false }
}

@Composable
private fun DownloadRow(d: DownloadItem) {
    val context = LocalContext.current
    var confirm by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.width(96.dp).height(54.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.surfaceContainerHighest)) {
                    if (d.thumbnail != null) AsyncImage(d.thumbnail, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                }
                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                    Text(d.title, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                    Text(
                        listOf(d.presetLabel, sizeText(d.sizeBytes)).filter { it.isNotBlank() }.joinToString(" · "),
                        style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            when (d.status) {
                Status.RUNNING, Status.QUEUED -> {
                    LinearProgressIndicator(progress = { d.progress }, modifier = Modifier.fillMaxWidth().padding(top = 10.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            if (d.status == Status.QUEUED) "Waiting…" else "${(d.progress * 100).toInt()}%  ${d.eta}",
                            style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(1f),
                        )
                        TextButton(onClick = { DownloadCenter.cancel(d.id) }) { Text("Cancel") }
                    }
                }
                Status.DONE -> Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Saved in Downloads/${DlSettings.folder.value}", style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(1f))
                    d.savedUri?.let { u ->
                        TextButton(onClick = { playUri(context, Uri.parse(u), d.audioOnly, d.title) }) { Text("Play") }
                        TextButton(onClick = {
                            if (PrivateVault.moveIn(context, Uri.parse(u))) DownloadCenter.remove(d.id, false)
                        }) { Text("Make private") }
                    }
                    TextButton(onClick = { confirm = true }) { Text("Delete") }
                }
                Status.FAILED, Status.CANCELLED -> Column {
                    Text(
                        if (d.status == Status.FAILED) (d.error ?: "Download failed") else "Cancelled",
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                    Row {
                        TextButton(onClick = { DownloadCenter.retry(context, d.id) }) { Text("Retry") }
                        TextButton(onClick = { DownloadCenter.remove(d.id, false) }) { Text("Remove") }
                    }
                }
            }
        }
    }
    if (confirm) androidx.compose.material3.AlertDialog(
        onDismissRequest = { confirm = false },
        title = { Text("Delete download?") },
        text = { Text("The file will be removed from your phone.") },
        confirmButton = { TextButton(onClick = { DownloadCenter.remove(d.id, true); confirm = false }) { Text("Delete") } },
        dismissButton = { TextButton(onClick = { confirm = false }) { Text("Keep") } },
    )
}

/** Paste a link (or arrive with one from a card), pick the quality, and queue it. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LinkSheet(initialUrl: String?, hits: List<MediaHit> = emptyList(), onDismiss: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val repo = remember { DownloadRepository(context.applicationContext) }
    var url by remember { mutableStateOf(initialUrl.orEmpty()) }
    var busy by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var result by remember { mutableStateOf<FetchResult?>(null) }
    val ready by DlEngine.ready.collectAsState()
    val notif = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}

    fun fetch() {
        if (url.isBlank()) return
        busy = true; error = null; result = null
        scope.launch {
            try {
                result = repo.fetchInfo(url.trim())
            } catch (t: Throwable) {
                error = DownloadService.friendlyError(t)
            }
            busy = false
        }
    }
    fun queue(block: () -> Unit) {
        if (Build.VERSION.SDK_INT >= 33) notif.launch(Manifest.permission.POST_NOTIFICATIONS)
        block()
        onDismiss()
    }
    LaunchedEffect(ready) { if (initialUrl != null && ready && result == null && !busy) fetch() }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(Modifier.padding(horizontal = 20.dp).padding(bottom = 24.dp)) {
            Text("Download", style = MaterialTheme.typography.titleLarge)
            OutlinedTextField(
                value = url, onValueChange = { url = it }, singleLine = true,
                placeholder = { Text("Paste a video or audio link") },
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                shape = RoundedCornerShape(16.dp),
            )
            Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = {
                    val cm = context.getSystemService(ClipboardManager::class.java)
                    cm.primaryClip?.getItemAt(0)?.text?.toString()?.let { url = it.trim() }
                }) { Text("Paste") }
                Button(onClick = { fetch() }, enabled = !busy && url.isNotBlank() && ready) { Text(if (ready) "Get qualities" else "Engine starting…") }
            }
            if (hits.isNotEmpty()) {
                Text("Found on this page", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 12.dp))
                Row(Modifier.horizontalScroll(androidx.compose.foundation.rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    hits.forEach { h -> androidx.compose.material3.AssistChip(onClick = { url = h.url; fetch() }, label = { Text(h.name, maxLines = 1) }) }
                }
            }
            if (busy) Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 12.dp)) }
            when (val r = result) {
                is FetchResult.Single -> {
                    Text(r.info.title, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(top = 16.dp))
                    LazyColumn(Modifier.height(280.dp)) {
                        items(r.info.presets, key = { it.id }) { p ->
                            Row(
                                Modifier.fillMaxWidth().clickable { queue { DownloadCenter.enqueue(context, url.trim(), r.info, p) } }.padding(vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(p.label, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                                Text(sizeText(p.sizeBytes), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            HorizontalDivider()
                        }
                    }
                }
                is FetchResult.Playlist -> {
                    Text("${r.info.title} · ${r.info.entries.size} videos", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 16.dp))
                    LazyColumn(Modifier.height(280.dp)) {
                        items(PLAYLIST_PRESETS, key = { it.id }) { p ->
                            Row(
                                Modifier.fillMaxWidth().clickable { queue { DownloadCenter.enqueuePlaylist(context, r.info.entries, p) } }.padding(vertical = 14.dp),
                            ) { Text("All videos · ${p.label}", style = MaterialTheme.typography.bodyLarge) }
                            HorizontalDivider()
                        }
                    }
                }
                null -> {}
            }
        }
    }
}

/** Private folder: set a PIN once, then add files, play them and delete them. */
@Composable
fun VaultDialog(onClose: () -> Unit) {
    val context = LocalContext.current
    var unlocked by remember { mutableStateOf(false) }
    val files = remember { mutableStateListOf<File>() }
    fun reload() { files.clear(); files.addAll(PrivateVault.files(context)) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris ->
        uris.forEach { PrivateVault.add(context, it) }
        reload()
    }
    var viewing by remember { mutableStateOf<File?>(null) }

    Dialog(onDismissRequest = onClose, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
            Column(Modifier.fillMaxSize().padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onClose) { Icon(NextIcons.ArrowBack, contentDescription = "Back") }
                    Text("Private folder", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                    if (unlocked) TextButton(onClick = { picker.launch(arrayOf("*/*")) }) { Text("Add files") }
                }
                if (!unlocked) {
                    PinGate { unlocked = true; reload() }
                } else if (files.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Nothing here yet.\nAdd files, or use \"Make private\" on a download.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(files, key = { it.absolutePath }) { f ->
                            Card(Modifier.fillMaxWidth().clickable {
                                val ext = f.extension.lowercase()
                                when {
                                    ext in setOf("jpg", "jpeg", "png", "webp", "gif", "heic") -> viewing = f
                                    else -> playUri(context, Uri.fromFile(f), ext in setOf("mp3", "m4a", "aac", "ogg", "opus", "flac", "wav"), f.name)
                                }
                            }) {
                                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text(f.name, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                        Text(sizeText(f.length()), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    TextButton(onClick = { PrivateVault.remove(f); reload() }) { Text("Delete") }
                                }
                            }
                        }
                    }
                }
            }
            viewing?.let { f ->
                Box(Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Color.Black).clickable { viewing = null }, contentAlignment = Alignment.Center) {
                    AsyncImage(f, null, Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
                }
            }
        }
    }
}

@Composable
private fun PinGate(onUnlocked: () -> Unit) {
    val context = LocalContext.current
    val hasPin = remember { PrivateVault.hasPin(context) }
    var pin by remember { mutableStateOf("") }
    var again by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxWidth().padding(top = 48.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(if (hasPin) "Enter your PIN" else "Create a PIN (4 to 8 digits)", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            pin, { if (it.length <= 8 && it.all(Char::isDigit)) pin = it }, singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            modifier = Modifier.padding(top = 16.dp).width(220.dp), shape = RoundedCornerShape(16.dp),
        )
        if (!hasPin) OutlinedTextField(
            again, { if (it.length <= 8 && it.all(Char::isDigit)) again = it }, singleLine = true,
            label = { Text("Repeat PIN") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            modifier = Modifier.padding(top = 12.dp).width(220.dp), shape = RoundedCornerShape(16.dp),
        )
        error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp)) }
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            if (hasPin) {
                if (PrivateVault.check(context, pin)) onUnlocked() else error = "Wrong PIN"
            } else when {
                pin.length < 4 -> error = "Use at least 4 digits"
                pin != again -> error = "The PINs do not match"
                else -> { PrivateVault.setPin(context, pin); onUnlocked() }
            }
        }) { Text(if (hasPin) "Unlock" else "Create PIN") }
    }
}
