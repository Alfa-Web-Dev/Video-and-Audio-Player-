package com.alfawebdev.myplayer

import android.app.PendingIntent
import android.content.Intent
import androidx.media3.exoplayer.audio.AudioSink
import androidx.media3.exoplayer.DefaultRenderersFactory
import com.alfawebdev.myplayer.eq.EqualizerAudioSink
import com.alfawebdev.myplayer.eq.EqStore
import android.content.Context
import androidx.media3.common.Player
import android.os.Looper
import android.os.Handler
import dev.anilbeesetti.nextplayer.MainActivity
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.DefaultMediaNotificationProvider
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import com.google.common.util.concurrent.Futures
import com.google.common.util.concurrent.ListenableFuture

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
/** Keeps music playing when the app is in the background. */
class MusicService : MediaSessionService() {
    private var session: MediaSession? = null
    private var exoPlayer: ExoPlayer? = null
    private val handler = Handler(Looper.getMainLooper())
    private val sleep = Runnable {
        exoPlayer?.pause()
        sleepAt = 0L
    }

    /** Pauses the music after [minutes]; 0 cancels the timer. */
    fun setSleepTimer(minutes: Int) {
        handler.removeCallbacks(sleep)
        sleepAt = 0L
        if (minutes > 0) {
            sleepAt = System.currentTimeMillis() + minutes * 60_000L
            handler.postDelayed(sleep, minutes * 60_000L)
        }
    }

    companion object {
        var instance: MusicService? = null
            private set
        var sleepAt = 0L
            private set
    }

    override fun onCreate() {
        super.onCreate()
        setMediaNotificationProvider(
            DefaultMediaNotificationProvider.Builder(this).setNotificationId(2001).build()
        )
        EqStore.load(this)
        val renderers = object : DefaultRenderersFactory(this) {
            override fun buildAudioSink(
                context: Context,
                enableFloatOutput: Boolean,
                enableAudioTrackPlaybackParams: Boolean,
            ): AudioSink? = super.buildAudioSink(context, enableFloatOutput, enableAudioTrackPlaybackParams)
                ?.let { EqualizerAudioSink(it, EqStore.settings) }
        }
        val player = ExoPlayer.Builder(this, renderers)
            .setAudioAttributes(AudioAttributes.DEFAULT, true)
            .setHandleAudioBecomingNoisy(true)
            .setWakeMode(C.WAKE_MODE_LOCAL)
            .build()
        exoPlayer = player
        instance = this
        QueueStore.restore(this, player)
        player.addListener(object : Player.Listener {
            override fun onEvents(player: Player, events: Player.Events) {
                if (events.containsAny(
                        Player.EVENT_IS_PLAYING_CHANGED,
                        Player.EVENT_MEDIA_ITEM_TRANSITION,
                        Player.EVENT_TIMELINE_CHANGED,
                        Player.EVENT_POSITION_DISCONTINUITY,
                    )
                ) {
                    QueueStore.save(this@MusicService, player)
                }
            }
        })
        val open = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java).putExtra(EXTRA_OPEN_MUSIC, true)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        session = MediaSession.Builder(this, player)
            .setId("music")
            .setSessionActivity(open)
            .setCallback(object : MediaSession.Callback {
                // The media id holds the song's address, so rebuild each item from it.
                override fun onAddMediaItems(
                    mediaSession: MediaSession,
                    controller: MediaSession.ControllerInfo,
                    mediaItems: MutableList<MediaItem>
                ): ListenableFuture<MutableList<MediaItem>> = Futures.immediateFuture(
                    mediaItems.map { it.buildUpon().setUri(it.mediaId).build() }.toMutableList()
                )
            })
            .build()
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo) = session

    override fun onDestroy() {
        handler.removeCallbacks(sleep)
        sleepAt = 0L
        instance = null
        exoPlayer?.let { QueueStore.save(this, it) }
        exoPlayer = null
        session?.let {
            it.player.release()
            it.release()
        }
        session = null
        super.onDestroy()
    }
}
