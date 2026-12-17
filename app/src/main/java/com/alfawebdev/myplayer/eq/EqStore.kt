package com.alfawebdev.myplayer.eq

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** Current equalizer settings, shared by the player and the screen, and saved between launches. */
object EqStore {
    private val state = MutableStateFlow(AudioEffectsSettings())
    val settings: StateFlow<AudioEffectsSettings> = state

    private fun prefs(context: Context) = context.getSharedPreferences("equalizer", Context.MODE_PRIVATE)

    fun load(context: Context) {
        val p = prefs(context)
        val bands = p.getString("bands", null)?.split(",")?.mapNotNull { it.toIntOrNull() }.orEmpty()
        state.value = AudioEffectsSettings(
            equalizerEnabled = p.getBoolean("enabled", false),
            bandLevelsDb = List(EqualizerDsp.BAND_COUNT) { bands.getOrElse(it) { 0 } },
            bassBoostEnabled = p.getInt("bass", 0) > 0,
            bassBoostStrength = p.getInt("bass", 0),
            virtualizerEnabled = p.getInt("surround", 0) > 0,
            virtualizerStrength = p.getInt("surround", 0),
            loudnessEnabled = p.getInt("loudness", 0) > 0,
            loudnessGainMb = p.getInt("loudness", 0),
        )
    }

    fun set(context: Context, value: AudioEffectsSettings) {
        state.value = value
        prefs(context).edit()
            .putBoolean("enabled", value.equalizerEnabled)
            .putString("bands", value.bandLevelsDb.joinToString(","))
            .putInt("bass", value.bassBoostStrength)
            .putInt("surround", value.virtualizerStrength)
            .putInt("loudness", value.loudnessGainMb)
            .apply()
    }
}
