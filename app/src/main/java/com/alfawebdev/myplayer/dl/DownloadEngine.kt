package com.alfawebdev.myplayer.dl

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.webkit.CookieManager
import android.webkit.WebSettings
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

enum class TaskStatus { RUNNING, DONE, FAILED, CANCELLED }

class DownloadTask(val id: String, val title: String, val thumbnail: String?, val audio: Boolean) {
    var progress by mutableFloatStateOf(0f)
    var status by mutableStateOf(TaskStatus.RUNNING)
    var message by mutableStateOf("")
    var uri by mutableStateOf<Uri?>(null)
}

/** Saves the media files the browser spotted on a page. No third-party extractor, so the app stays small. */
object DownloadEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    val tasks = mutableStateListOf<DownloadTask>()

    fun startDirect(context: Context, hit: MediaHit, pageUrl: String) {
        val app = context.applicationContext
        val ext = hit.name.substringAfterLast('.', "mp4").lowercase()
        val audio = ext in setOf("mp3", "m4a", "aac", "ogg", "wav", "flac")
        val task = DownloadTask(UUID.randomUUID().toString(), hit.name, null, audio)
        tasks.add(0, task)
        scope.launch {
            val dir = File(app.cacheDir, "dl/${task.id}").apply { mkdirs() }
            try {
                val file = File(dir, hit.name.replace(Regex("[^A-Za-z0-9._ -]"), "_").take(100))
                val conn = (URL(hit.url).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 15000
                    readTimeout = 30000
                    setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(app))
                    setRequestProperty("Referer", pageUrl)
                    CookieManager.getInstance().getCookie(hit.url)?.let { setRequestProperty("Cookie", it) }
                }
                if (conn.responseCode !in 200..299) error("Server said ${conn.responseCode}")
                conn.inputStream.use { input ->
                    val total = conn.contentLengthLong
                    file.outputStream().use { out ->
                        val buf = ByteArray(64 * 1024)
                        var done = 0L
                        while (true) {
                            if (task.status == TaskStatus.CANCELLED) error("Cancelled")
                            val n = input.read(buf)
                            if (n < 0) break
                            out.write(buf, 0, n)
                            done += n
                            if (total > 0) task.progress = done.toFloat() / total
                        }
                    }
                }
                task.uri = saveToLibrary(app, file, audio)
                task.progress = 1f
                task.status = TaskStatus.DONE
            } catch (e: Throwable) {
                if (task.status != TaskStatus.CANCELLED) {
                    task.status = TaskStatus.FAILED
                    task.message = "${e.javaClass.simpleName}: ${e.message.orEmpty()}".take(160)
                }
            } finally {
                dir.deleteRecursively()
            }
        }
    }

    fun cancel(task: DownloadTask) {
        task.status = TaskStatus.CANCELLED
    }

    private fun mimeOf(file: File, audio: Boolean): String = when (file.extension.lowercase()) {
        "mp3" -> "audio/mpeg"
        "m4a" -> "audio/mp4"
        "webm" -> if (audio) "audio/webm" else "video/webm"
        "mkv" -> "video/x-matroska"
        else -> if (audio) "audio/*" else "video/mp4"
    }

    private fun saveToLibrary(context: Context, file: File, audio: Boolean): Uri? {
        val resolver = context.contentResolver
        val collection = if (audio) {
            MediaStore.Audio.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
        } else {
            MediaStore.Video.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
        }
        val values = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, file.name)
            put(MediaStore.MediaColumns.MIME_TYPE, mimeOf(file, audio))
            if (Build.VERSION.SDK_INT >= 29) {
                put(
                    MediaStore.MediaColumns.RELATIVE_PATH,
                    (if (audio) Environment.DIRECTORY_MUSIC else Environment.DIRECTORY_MOVIES) + "/Downloads",
                )
                put(MediaStore.MediaColumns.IS_PENDING, 1)
            }
        }
        val target = resolver.insert(collection, values) ?: return null
        resolver.openOutputStream(target)?.use { out -> file.inputStream().use { it.copyTo(out) } }
        if (Build.VERSION.SDK_INT >= 29) {
            resolver.update(target, ContentValues().apply { put(MediaStore.MediaColumns.IS_PENDING, 0) }, null, null)
        }
        return target
    }
}
