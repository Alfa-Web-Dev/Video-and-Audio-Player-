package com.alfawebdev.myplayer.dl

import android.app.Application
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.yausername.ffmpeg.FFmpeg
import com.yausername.youtubedl_android.YoutubeDL
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/** Starts the on-device yt-dlp + ffmpeg engine once, the same way the proven setup does it. */
object DlEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val _ready = MutableStateFlow(false)
    val ready: StateFlow<Boolean> = _ready
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun start(app: Application) {
        DlSettings.init(app)
        DownloadCenter.init(app)
        DownloadService.createChannels(app)
        scope.launch {
            try {
                YoutubeDL.getInstance().init(app)
                FFmpeg.getInstance().init(app)
                _ready.value = true
            } catch (t: Throwable) {
                _error.value = "Engine failed to start: ${t.message}"
            }
            maybeUpdate(app)
        }
    }

    /** Refreshes yt-dlp at most once a day so downloads keep working when sites change. */
    private fun maybeUpdate(app: Application) {
        if (!_ready.value || !DlSettings.autoUpdateEngine.value) return
        val now = System.currentTimeMillis()
        if (now - DlSettings.lastEngineUpdate() < 24L * 60 * 60 * 1000) return
        if (DownloadCenter.hasActive()) return
        val cm = app.getSystemService(ConnectivityManager::class.java)
        val caps = cm.getNetworkCapabilities(cm.activeNetwork)
        if (DlSettings.wifiOnly.value && caps != null && !caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)) return
        runCatching { YoutubeDL.getInstance().updateYoutubeDL(app, YoutubeDL.UpdateChannel.STABLE) }
            .onSuccess { DlSettings.setLastEngineUpdate(now) }
    }
}
