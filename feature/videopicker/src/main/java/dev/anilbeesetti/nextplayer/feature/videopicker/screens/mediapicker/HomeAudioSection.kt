package dev.anilbeesetti.nextplayer.feature.videopicker.screens.mediapicker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf

/** Audio content shown next to the videos on the Home screen. */
class HomeAudioSection(
    val openRequested: Boolean,
    val onOpened: () -> Unit,
    val content: @Composable (setPlayAll: (() -> Unit) -> Unit) -> Unit,
)

val LocalHomeAudioSection = compositionLocalOf<HomeAudioSection?> { null }
