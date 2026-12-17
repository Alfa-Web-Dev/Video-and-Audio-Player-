package com.alfawebdev.myplayer

import android.Manifest
import android.app.Activity
import android.content.ComponentName
import android.content.ContentUris
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.common.util.RepeatModeUtil
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import androidx.media3.ui.PlayerControlView
import com.google.common.util.concurrent.ListenableFuture
import kotlin.concurrent.thread

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
class MusicActivity : Activity() {
    private lateinit var header: TextView
    private lateinit var list: ListView
    private lateinit var controls: PlayerControlView
    private var future: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private var songs = emptyList<MediaItem>()

    private val permission =
        if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_AUDIO
        else Manifest.permission.READ_EXTERNAL_STORAGE

    private val listener = object : Player.Listener {
        override fun onMediaMetadataChanged(mediaMetadata: MediaMetadata) = showTitle()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        header = TextView(this).apply {
            textSize = 20f
            setPadding(40, 32, 40, 32)
            setOnClickListener { if (!hasAccess()) requestPermissions(arrayOf(permission), 1) }
        }
        list = ListView(this)
        controls = PlayerControlView(this).apply {
            showTimeoutMs = 0
            setShowShuffleButton(true)
            setRepeatToggleModes(
                RepeatModeUtil.REPEAT_TOGGLE_MODE_ONE or RepeatModeUtil.REPEAT_TOGGLE_MODE_ALL
            )
        }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            fitsSystemWindows = true
            addView(header)
            addView(list, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
            addView(controls)
        })
        list.setOnItemClickListener { _, _, i, _ ->
            controller?.run {
                setMediaItems(songs, i, 0L)
                prepare()
                play()
            }
        }
        if (!hasAccess()) requestPermissions(arrayOf(permission), 1)
    }

    override fun onStart() {
        super.onStart()
        val token = SessionToken(this, ComponentName(this, MusicService::class.java))
        val pending = MediaController.Builder(this, token).buildAsync()
        future = pending
        pending.addListener({
            if (future === pending && !pending.isCancelled) {
                controller = pending.get().also {
                    it.addListener(listener)
                    controls.player = it
                }
                showTitle()
            }
        }, { runOnUiThread(it) })
        if (hasAccess()) load() else showTitle()
    }

    override fun onStop() {
        controls.player = null
        controller?.removeListener(listener)
        controller = null
        future?.let { MediaController.releaseFuture(it) }
        future = null
        super.onStop()
    }

    override fun onRequestPermissionsResult(code: Int, names: Array<out String>, results: IntArray) {
        if (hasAccess()) load()
    }

    private fun hasAccess() = checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED

    private fun showTitle() {
        header.text = when {
            !hasAccess() -> "Tap to allow music access"
            else -> controller?.mediaMetadata?.title ?: "Songs"
        }
    }

    private fun load() {
        thread {
            val found = mutableListOf<MediaItem>()
            val columns = arrayOf(
                MediaStore.Audio.Media._ID,
                MediaStore.Audio.Media.TITLE,
                MediaStore.Audio.Media.ARTIST
            )
            contentResolver.query(
                MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, columns,
                "${MediaStore.Audio.Media.IS_MUSIC} != 0", null,
                "${MediaStore.Audio.Media.TITLE} COLLATE NOCASE"
            )?.use { c ->
                while (c.moveToNext()) {
                    val uri = ContentUris.withAppendedId(
                        MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, c.getLong(0)
                    )
                    val info = MediaMetadata.Builder()
                        .setTitle(c.getString(1) ?: "Song")
                        .setArtist(c.getString(2))
                        .build()
                    found += MediaItem.Builder().setMediaId(uri.toString()).setMediaMetadata(info).build()
                }
            }
            runOnUiThread {
                songs = found
                list.adapter = ArrayAdapter(
                    this, android.R.layout.simple_list_item_1,
                    found.map { "${it.mediaMetadata.title}\n${it.mediaMetadata.artist ?: ""}" }
                )
                showTitle()
                if (found.isEmpty()) header.text = "No songs found"
            }
        }
    }
}
