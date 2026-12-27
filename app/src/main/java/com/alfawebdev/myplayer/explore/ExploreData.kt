package com.alfawebdev.myplayer.explore

import android.net.Uri
import dev.anilbeesetti.nextplayer.BuildConfig
import java.net.HttpURLConnection
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import org.json.JSONObject

/** One card in the feed. Either a ready player page ([embedUrl]) or an embed snippet ([html]). */
class ExploreItem(
    val id: String,
    val title: String,
    val thumbnail: String?,
    val durationSeconds: Int,
    val source: String,
    val embedUrl: String? = null,
    val html: String? = null,
)

/** Where the curated Instagram / Facebook / X posts come from: a plain JSON file in the repo. */
private const val CURATED_URL =
    "https://raw.githubusercontent.com/Alfa-Web-Dev/Video-and-Audio-Player-/main/explore.json"
private const val PEERTUBE = "https://framatube.org"

object ExploreData {
    private fun get(url: String): String {
        val conn = (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = 10000
            readTimeout = 15000
            setRequestProperty("User-Agent", "MyPlayer/1.0")
        }
        if (conn.responseCode !in 200..299) error("HTTP ${conn.responseCode}")
        return conn.inputStream.bufferedReader().use { it.readText() }
    }

    /** Every source loads on its own, so one being down never empties the feed. */
    suspend fun load(): List<ExploreItem> = withContext(Dispatchers.IO) {
        coroutineScope {
            val jobs = listOf(
                async { runCatching { dailymotion() }.getOrDefault(emptyList()) },
                async { runCatching { peertube() }.getOrDefault(emptyList()) },
                async { runCatching { youtube() }.getOrDefault(emptyList()) },
                async { runCatching { curated() }.getOrDefault(emptyList()) },
            )
            val lists = jobs.map { it.await() }
            // Interleave so no single source fills the top of the feed.
            buildList {
                var i = 0
                while (lists.any { i < it.size }) {
                    lists.forEach { if (i < it.size) add(it[i]) }
                    i++
                }
            }
        }
    }

    private fun dailymotion(): List<ExploreItem> {
        val url = "https://api.dailymotion.com/videos?fields=id,title,thumbnail_480_url,duration,owner.screenname" +
            "&sort=trending&limit=24&family_filter=true"
        val list = JSONObject(get(url)).getJSONArray("list")
        return (0 until list.length()).map {
            val o = list.getJSONObject(it)
            ExploreItem(
                id = "dm_" + o.getString("id"),
                title = o.getString("title"),
                thumbnail = o.optString("thumbnail_480_url").ifBlank { null },
                durationSeconds = o.optInt("duration"),
                source = "Dailymotion",
                embedUrl = "https://www.dailymotion.com/embed/video/${o.getString("id")}?autoplay=1",
            )
        }
    }

    private fun peertube(): List<ExploreItem> {
        val data = JSONObject(get("$PEERTUBE/api/v1/videos?sort=-trending&count=24&nsfw=false")).getJSONArray("data")
        return (0 until data.length()).map {
            val o = data.getJSONObject(it)
            ExploreItem(
                id = "pt_" + o.getString("uuid"),
                title = o.getString("name"),
                thumbnail = PEERTUBE + o.optString("thumbnailPath"),
                durationSeconds = o.optInt("duration"),
                source = "PeerTube",
                embedUrl = "$PEERTUBE/videos/embed/${o.getString("uuid")}?autoplay=1",
            )
        }
    }

    private fun isoSeconds(iso: String): Int {
        val m = Regex("""PT(?:(\d+)H)?(?:(\d+)M)?(?:(\d+)S)?""").matchEntire(iso) ?: return 0
        val (h, mi, s) = m.destructured
        return (h.toIntOrNull() ?: 0) * 3600 + (mi.toIntOrNull() ?: 0) * 60 + (s.toIntOrNull() ?: 0)
    }

    private fun youtube(): List<ExploreItem> {
        val key = BuildConfig.YT_API_KEY
        if (key.isBlank()) return emptyList()
        val url = "https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&chart=mostPopular" +
            "&regionCode=IN&maxResults=24&key=$key"
        val items = JSONObject(get(url)).getJSONArray("items")
        return (0 until items.length()).map {
            val o = items.getJSONObject(it)
            val sn = o.getJSONObject("snippet")
            val id = o.getString("id")
            ExploreItem(
                id = "yt_$id",
                title = sn.getString("title"),
                thumbnail = "https://i.ytimg.com/vi/$id/hqdefault.jpg",
                durationSeconds = isoSeconds(o.getJSONObject("contentDetails").optString("duration")),
                source = "YouTube",
                embedUrl = "https://www.youtube.com/embed/$id?autoplay=1&playsinline=1&rel=0",
            )
        }
    }

    private fun curated(): List<ExploreItem> {
        val posts = JSONObject(get(CURATED_URL)).optJSONArray("posts") ?: return emptyList()
        return (0 until posts.length()).mapNotNull {
            val o = posts.getJSONObject(it)
            val link = o.optString("url")
            val platform = o.optString("platform").lowercase()
            val html = embedHtml(platform, link) ?: return@mapNotNull null
            ExploreItem(
                id = "cu_$it",
                title = o.optString("title").ifBlank { Uri.parse(link).host.orEmpty().removePrefix("www.") },
                thumbnail = o.optString("thumbnail").ifBlank { null },
                durationSeconds = 0,
                source = platform.replaceFirstChar { c -> c.uppercase() },
                html = html,
            )
        }
    }

    private fun embedHtml(platform: String, link: String): String? = when (platform) {
        "instagram" ->
            """<blockquote class="instagram-media" data-instgrm-permalink="$link" data-instgrm-version="14" style="width:100%;margin:0"></blockquote><script async src="https://www.instagram.com/embed.js"></script>"""
        "twitter", "x" ->
            """<blockquote class="twitter-tweet" data-theme="dark"><a href="${link.replace("x.com", "twitter.com")}"></a></blockquote><script async src="https://platform.twitter.com/widgets.js"></script>"""
        "facebook" -> {
            val kind = if (Regex("/(videos|reel|watch)").containsMatchIn(link)) "video" else "post"
            """<iframe src="https://www.facebook.com/plugins/$kind.php?href=${Uri.encode(link)}&show_text=false&width=500" style="border:none;width:100%;height:600px" allowfullscreen></iframe>"""
        }
        else -> null
    }
}
