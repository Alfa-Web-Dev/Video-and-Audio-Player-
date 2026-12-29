package com.alfawebdev.myplayer.dl

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow

/** Downloader preferences. Defaults match the proven engine setup. */
object DlSettings {
    private lateinit var prefs: SharedPreferences

    val embedMetadata = MutableStateFlow(true)
    val wifiOnly = MutableStateFlow(false)
    val folder = MutableStateFlow("My Player")
    val concurrent = MutableStateFlow(3)
    val fastMode = MutableStateFlow(true)
    val compatible = MutableStateFlow(true)
    val speedLimit = MutableStateFlow("")
    val autoUpdateEngine = MutableStateFlow(true)

    fun init(context: Context) {
        prefs = context.getSharedPreferences("dl_settings", Context.MODE_PRIVATE)
        wifiOnly.value = prefs.getBoolean("wifi", false)
        concurrent.value = prefs.getInt("concurrent", 3)
    }

    fun setWifiOnly(v: Boolean) { wifiOnly.value = v; prefs.edit().putBoolean("wifi", v).apply() }
    fun setConcurrent(v: Int) { val n = v.coerceIn(1, 5); concurrent.value = n; prefs.edit().putInt("concurrent", n).apply() }
    fun lastEngineUpdate(): Long = prefs.getLong("engine_update", 0L)
    fun setLastEngineUpdate(v: Long) { prefs.edit().putLong("engine_update", v).apply() }

    fun options() = DownloadOptions(
        embedMetadata = embedMetadata.value,
        folder = folder.value,
        fastMode = fastMode.value,
        compatible = compatible.value,
        speedLimit = speedLimit.value,
    )
}
