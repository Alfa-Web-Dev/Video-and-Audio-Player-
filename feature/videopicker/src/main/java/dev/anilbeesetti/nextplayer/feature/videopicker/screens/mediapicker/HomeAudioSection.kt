package dev.anilbeesetti.nextplayer.feature.videopicker.screens.mediapicker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf

/** Audio content shown next to the videos on the Home screen. */
class HomeAudioSection(
    val openRequested: Boolean,
    val onOpened: () -> Unit,
    /** True while the audio search page is open; it brings its own header. */
    val searching: Boolean,
    val actions: @Composable () -> Unit,
    val content: @Composable () -> Unit,
)

val LocalHomeAudioSection = compositionLocalOf<HomeAudioSection?> { null }
