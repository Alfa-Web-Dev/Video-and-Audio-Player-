package com.alfawebdev.myplayer

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import org.json.JSONArray
import org.json.JSONObject

data class Song(
    val uri: String,
    val title: String,
    val artist: String,
    val album: String,
    val folder: String,
    val artwork: Uri,
    val duration: Long,
    val added: Long,
) {
    fun toMediaItem(): MediaItem = mediaItem(uri, title, artist, album, artwork.toString())
}

private fun mediaItem(uri: String, title: String, artist: String, album: String, artwork: String): MediaItem =
    MediaItem.Builder()
        .setMediaId(uri)
        .setUri(uri)
        .setMediaMetadata(
            MediaMetadata.Builder()
                .setTitle(title)
                .setArtist(artist)
                .setAlbumTitle(album)
                .setArtworkUri(Uri.parse(artwork))
                .build(),
        )
        .build()

@Suppress("DEPRECATION")
fun loadSongs(context: Context): List<Song> {
    val songs = mutableListOf<Song>()
    val columns = arrayOf(
        MediaStore.Audio.Media._ID,
        MediaStore.Audio.Media.TITLE,
        MediaStore.Audio.Media.ARTIST,
        MediaStore.Audio.Media.ALBUM,
        MediaStore.Audio.Media.ALBUM_ID,
        MediaStore.Audio.Media.DATA,
        MediaStore.Audio.Media.DURATION,
        MediaStore.Audio.Media.DATE_ADDED,
    )
    context.contentResolver.query(
        MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
        columns,
        "${MediaStore.Audio.Media.IS_MUSIC} != 0",
        null,
        null,
    )?.use { c ->
        val albumArt = Uri.parse("content://media/external/audio/albumart")
        while (c.moveToNext()) {
            val uri = ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, c.getLong(0))
            songs += Song(
                uri = uri.toString(),
                title = c.getString(1) ?: "Song",
                artist = c.getString(2)?.takeUnless { it == MediaStore.UNKNOWN_STRING } ?: "Unknown artist",
                album = c.getString(3) ?: "Unknown album",
                artwork = ContentUris.withAppendedId(albumArt, c.getLong(4)),
                folder = c.getString(5)?.substringBeforeLast('/')?.substringAfterLast('/') ?: "Storage",
                duration = c.getLong(6),
                added = c.getLong(7),
            )
        }
    }
    return songs
}

/** Remembers the last queue so the mini player is still there next time. */
object QueueStore {
    private fun prefs(context: Context) = context.getSharedPreferences("music_queue", Context.MODE_PRIVATE)

    fun save(context: Context, player: Player) {
        if (player.mediaItemCount == 0) return
        val items = JSONArray()
        for (i in 0 until player.mediaItemCount) {
            val item = player.getMediaItemAt(i)
            val info = item.mediaMetadata
            items.put(
                JSONObject()
                    .put("uri", item.mediaId)
                    .put("title", info.title?.toString().orEmpty())
                    .put("artist", info.artist?.toString().orEmpty())
                    .put("album", info.albumTitle?.toString().orEmpty())
                    .put("art", info.artworkUri?.toString().orEmpty()),
            )
        }
        prefs(context).edit()
            .putString("items", items.toString())
            .putInt("index", player.currentMediaItemIndex)
            .putLong("position", player.currentPosition)
            .apply()
    }

    fun restore(context: Context, player: Player) {
        val saved = prefs(context).getString("items", null) ?: return
        runCatching {
            val array = JSONArray(saved)
            val items = (0 until array.length()).map {
                val o = array.getJSONObject(it)
                mediaItem(
                    o.getString("uri"), o.getString("title"), o.getString("artist"),
                    o.getString("album"), o.getString("art"),
                )
            }
            val index = prefs(context).getInt("index", 0).coerceIn(0, items.lastIndex)
            player.setMediaItems(items, index, prefs(context).getLong("position", 0L))
            player.prepare()
        }
    }
}
