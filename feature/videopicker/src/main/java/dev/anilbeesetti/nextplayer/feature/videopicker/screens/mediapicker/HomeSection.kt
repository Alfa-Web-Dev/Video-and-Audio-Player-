package dev.anilbeesetti.nextplayer.feature.videopicker.screens.mediapicker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.vector.ImageVector

/** A library shown on the Home screen next to the videos, such as audio or photos. */
class HomeSection(
    val id: String,
    val label: String,
    val icon: ImageVector,
    /** Shown in place of the normal top bar while the section is searching. */
    val searchBar: (@Composable () -> Unit)? = null,
    val actions: @Composable () -> Unit,
    val content: @Composable () -> Unit,
)

class HomeSections(
    val extras: List<HomeSection>,
    val requested: String?,
    val onRequestHandled: () -> Unit,
)

val LocalHomeSections = compositionLocalOf<HomeSections?> { null }
