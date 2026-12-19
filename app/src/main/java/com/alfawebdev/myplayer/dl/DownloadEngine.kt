package com.alfawebdev.myplayer.dl

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.yausername.ffmpeg.FFmpeg
import com.yausername.youtubedl_android.YoutubeDL
import com.yausername.youtubedl_android.YoutubeDLRequest
import java.io.File
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

enum class Quality(val label: String, val audio: Boolean, val selector: String) {
    BEST("Best available", false, "bv*+ba/b"),
    P1080("1080p", false, "bv*[height<=1080]+ba/b[height<=1080]/b"),
    P720("720p", false, "bv*[height<=720]+ba/b[height<=720]/b"),
    P480("480p", false, "bv*[height<=480]+ba/b[height<=480]/b"),
    MP3("Audio · MP3", true, "ba/b"),
    M4A("Audio · M4A", true, "ba[ext=m4a]/ba/b"),
}

class PageInfo(val title: String, val thumbnail: String?, val durationSeconds: Int)

enum class TaskStatus { RUNNING, DONE, FAILED, CANCELLED }

class DownloadTask(val id: String, val title: String, val thumbnail: String?, val audio: Boolean) {
    var progress by mutableFloatStateOf(0f)
    var status by mutableStateOf(TaskStatus.RUNNING)
    var message by mutableStateOf("")
    var uri by mutableStateOf<Uri?>(null)
}

object DownloadEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val initLock = Mutex()
    private var ready = false

    val tasks = mutableStateListOf<DownloadTask>()

    // Play policy and the site's own terms do not allow saving from these.
    private val blocked = listOf("youtube.com", "youtu.be", "youtube-nocookie.com", "googlevideo.com")

    fun isBlocked(url: String): Boolean {
        if (!dev.anilbeesetti.nextplayer.BuildConfig.PLAY_BUILD) return false
        val host = runCatching { Uri.parse(url).host.orEmpty().lowercase() }.getOrDefault("")
        return blocked.any { host == it || host.endsWith(".$it") }
    }

    private suspend fun ensureReady(context: Context) = initLock.withLock {
        if (!ready) {
            withContext(Dispatchers.IO) {
                val app = context.applicationContext
                YoutubeDL.getInstance().init(app)
                FFmpeg.getInstance().init(app)
            }
            ready = true
            // Sites change often; keep the extractor fresh in the background.
            scope.launch { runCatching { YoutubeDL.getInstance().updateYoutubeDL(context.applicationContext, YoutubeDL.UpdateChannel._STABLE) } }
        }
    }

    suspend fun info(context: Context, url: String): PageInfo {
        ensureReady(context)
        return withContext(Dispatchers.IO) {
            val info = YoutubeDL.getInstance().getInfo(url)
            PageInfo(
                title = info.title ?: "Video",
                thumbnail = info.thumbnail,
                durationSeconds = info.duration,
            )
        }
    }

    fun start(context: Context, url: String, page: PageInfo, quality: Quality) {
        val app = context.applicationContext
        val task = DownloadTask(UUID.randomUUID().toString(), page.title, page.thumbnail, quality.audio)
        tasks.add(0, task)
        scope.launch {
            val dir = File(app.cacheDir, "dl/${task.id}").apply { mkdirs() }
            try {
                ensureReady(app)
                val request = YoutubeDLRequest(url).apply {
                    addOption("-f", quality.selector)
                    addOption("--no-playlist")
                    addOption("-o", "${dir.absolutePath}/%(title).80s.%(ext)s")
                    if (quality.audio) {
                        addOption("-x")
                        addOption("--audio-format", if (quality == Quality.MP3) "mp3" else "m4a")
                    } else {
                        addOption("--merge-output-format", "mp4")
                    }
                }
                YoutubeDL.getInstance().execute(request, task.id) { progress, _, _ ->
                    if (progress >= 0f) task.progress = progress / 100f
                }
                val file = dir.listFiles()?.filter { it.isFile && !it.name.endsWith(".part") }?.maxByOrNull { it.length() }
                    ?: error("Nothing was downloaded")
                task.uri = saveToLibrary(app, file, quality.audio)
                task.progress = 1f
                task.status = TaskStatus.DONE
            } catch (e: Throwable) {
                if (task.status != TaskStatus.CANCELLED) {
                    task.status = TaskStatus.FAILED
                    task.message = "${e.javaClass.simpleName}: ${e.message.orEmpty().lineSequence().firstOrNull { it.isNotBlank() }.orEmpty()}".take(160)
                }
            } finally {
                dir.deleteRecursively()
            }
        }
    }

    @Volatile private var directCancel = emptySet<String>()

    fun startDirect(context: Context, hit: MediaHit, pageUrl: String) {
        if (hit.url.substringBefore('?').lowercase().endsWith(".m3u8")) {
            start(context, hit.url, PageInfo(hit.name.removeSuffix(".m3u8"), null, 0), Quality.BEST)
            return
        }
        val app = context.applicationContext
        val ext = hit.name.substringAfterLast('.', "mp4").lowercase()
        val audio = ext in setOf("mp3", "m4a", "aac", "ogg", "wav", "flac")
        val task = DownloadTask(UUID.randomUUID().toString(), hit.name, null, audio)
        tasks.add(0, task)
        scope.launch {
            val dir = File(app.cacheDir, "dl/${task.id}").apply { mkdirs() }
            try {
                val file = File(dir, hit.name.replace(Regex("[^A-Za-z0-9._ -]"), "_").take(100))
                val conn = (java.net.URL(hit.url).openConnection() as java.net.HttpURLConnection).apply {
                    connectTimeout = 15000
                    readTimeout = 30000
                    setRequestProperty("User-Agent", android.webkit.WebSettings.getDefaultUserAgent(app))
                    setRequestProperty("Referer", pageUrl)
                    android.webkit.CookieManager.getInstance().getCookie(hit.url)?.let { setRequestProperty("Cookie", it) }
                }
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
        runCatching { YoutubeDL.getInstance().destroyProcessById(task.id) }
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
