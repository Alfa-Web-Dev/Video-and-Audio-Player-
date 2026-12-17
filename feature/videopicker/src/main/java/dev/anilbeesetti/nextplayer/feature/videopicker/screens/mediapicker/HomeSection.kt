package dev.anilbeesetti.nextplayer.feature.videopicker.screens.mediapicker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.vector.ImageVector

/** A library shown on the Home screen next to the videos, such as audio or photos. */
class HomeSection(
    val id: String,
    val label: String,
    val icon: ImageVector,
    /** True while the section shows its own full header, such as a search page. */
    val searching: Boolean = false,
    val actions: @Composable () -> Unit,
    val content: @Composable () -> Unit,
)

class HomeSections(
    val extras: List<HomeSection>,
    val requested: String?,
    val onRequestHandled: () -> Unit,
)

val LocalHomeSections = compositionLocalOf<HomeSections?> { null }
