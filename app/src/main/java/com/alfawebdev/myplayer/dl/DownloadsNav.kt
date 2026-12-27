package com.alfawebdev.myplayer.dl

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.alfawebdev.myplayer.explore.ExploreScreen
import kotlinx.serialization.Serializable

// Route name kept from the old Downloads tab so saved navigation state stays valid.
@Serializable
object DownloadsRoute : NavKey

fun EntryProviderScope<NavKey>.downloadsNavGraph() {
    entry<DownloadsRoute> { ExploreScreen() }
}
