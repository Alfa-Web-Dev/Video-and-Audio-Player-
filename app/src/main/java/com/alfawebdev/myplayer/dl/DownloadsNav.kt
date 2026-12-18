package com.alfawebdev.myplayer.dl

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
object DownloadsRoute : NavKey

fun EntryProviderScope<NavKey>.downloadsNavGraph() {
    entry<DownloadsRoute> { DownloadsScreen() }
}
