package com.alfawebdev.myplayer

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.media3.common.Player
import kotlinx.coroutines.delay

/** Shared favourites, so the list, the mini player and the full player always agree. */
object Favourites {
    var ids by mutableStateOf<Set<String>>(emptySet())
        private set
    private var loaded = false

    fun load(context: Context) {
        if (loaded) return
        loaded = true
        ids = context.getSharedPreferences("music", Context.MODE_PRIVATE)
            .getStringSet("favourites", emptySet()).orEmpty().toSet()
    }

    fun toggle(context: Context, id: String) {
        ids = if (id in ids) ids - id else ids + id
        context.getSharedPreferences("music", Context.MODE_PRIVATE).edit().putStringSet("favourites", ids).apply()
    }
}

/** The mini player lives above the footer on every tab, like a Google app. */
@Composable
fun GlobalPlayer() {
    val context = LocalContext.current
    val controller = rememberMusicController()
    var ui by remember { mutableStateOf(PlayerUi()) }
    var showNowPlaying by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(Unit) { Favourites.load(context) }

    DisposableEffect(controller) {
        val listener = object : Player.Listener {
            override fun onEvents(player: Player, events: Player.Events) {
                ui = player.snapshot()
            }
        }
        controller?.let {
            ui = it.snapshot()
            it.addListener(listener)
        }
        onDispose { controller?.removeListener(listener) }
    }
    LaunchedEffect(controller, ui.playing) {
        while (controller != null && ui.playing) {
            ui = controller.snapshot()
            delay(500)
        }
    }

    AnimatedVisibility(
        visible = controller != null && ui.id != null,
        enter = slideInVertically { it } + fadeIn(),
        exit = slideOutVertically { it } + fadeOut(),
    ) {
        controller?.let { MiniPlayer(ui = ui, player = it, onOpen = { showNowPlaying = true }) }
    }

    if (showNowPlaying && controller != null && ui.id != null) {
        NowPlayingSheet(
            ui = ui,
            player = controller,
            favourite = ui.id in Favourites.ids,
            onFavourite = { ui.id?.let { Favourites.toggle(context, it) } },
            onDismiss = { showNowPlaying = false },
        )
    }
}
