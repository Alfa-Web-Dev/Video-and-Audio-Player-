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
    /** PeerTube videos can be played natively: this is the page of the video on its own server. */
    val peerTubeUrl: String? = null,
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

    class Category(val label: String, val dailymotion: String?, val sepia: Int?)

    val categories = listOf(
        Category("For you", null, null),
        Category("Music", "music", 1),
        Category("Sports", "sport", 5),
        Category("News", "news", 11),
        Category("Gaming", "videogames", 7),
        Category("Comedy", "fun", 9),
        Category("Tech", "tech", 15),
        Category("Travel", "travel", 6),
        Category("Films", "shortfilms", 2),
    )

    /** Every source loads on its own, so one being down never empties the feed. */
    suspend fun load(query: String, category: Category): List<ExploreItem> = withContext(Dispatchers.IO) {
        coroutineScope {
            val q = query.trim()
            val jobs = listOf(
                async { runCatching { dailymotion(q, category) }.getOrDefault(emptyList()) },
                async { runCatching { peertube(q, category) }.getOrDefault(emptyList()) },
                async { runCatching { youtube(q, category) }.getOrDefault(emptyList()) },
                async { if (q.isEmpty() && category.dailymotion == null) runCatching { curated() }.getOrDefault(emptyList()) else emptyList() },
            )
            val lists = jobs.map { it.await() }
            buildList {
                var i = 0
                while (lists.any { i < it.size }) {
                    lists.forEach { if (i < it.size) add(it[i]) }
                    i++
                }
            }
        }
    }

    private fun dailymotion(q: String, c: Category): List<ExploreItem> {
        val sb = StringBuilder("https://api.dailymotion.com/videos?fields=id,title,thumbnail_480_url,duration,owner.screenname")
        sb.append("&limit=24&family_filter=true&languages=hi,en")
        if (q.isNotEmpty()) sb.append("&search=").append(Uri.encode(q)).append("&sort=relevance") else sb.append("&sort=trending")
        c.dailymotion?.let { sb.append("&channel=").append(it) }
        val list = JSONObject(get(sb.toString())).getJSONArray("list")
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

    /** Searches the whole PeerTube network at once through Sepia Search. */
    private fun peertube(q: String, c: Category): List<ExploreItem> {
        val sb = StringBuilder("https://sepiasearch.org/api/v1/search/videos?count=24&nsfw=false&languageOneOf=hi&languageOneOf=en")
        sb.append("&search=").append(Uri.encode(q))
        sb.append(if (q.isEmpty()) "&sort=-trending" else "&sort=-match")
        c.sepia?.let { sb.append("&categoryOneOf=").append(it) }
        val data = JSONObject(get(sb.toString())).getJSONArray("data")
        return (0 until data.length()).mapNotNull {
            val o = data.getJSONObject(it)
            val page = o.optString("url").ifBlank { return@mapNotNull null }
            ExploreItem(
                id = "pt_" + o.getString("uuid"),
                title = o.getString("name"),
                thumbnail = o.optString("thumbnailUrl").ifBlank { null },
                durationSeconds = o.optInt("duration"),
                source = "PeerTube",
                embedUrl = o.optString("embedUrl").ifBlank { null },
                peerTubeUrl = page,
            )
        }
    }

    /** Resolves a PeerTube page to a direct stream (mp4 or HLS) that the app's own player can play. */
    suspend fun peerTubeStream(pageUrl: String): String? = withContext(Dispatchers.IO) {
        runCatching {
            val u = Uri.parse(pageUrl)
            val uuid = u.lastPathSegment ?: return@runCatching null
            val api = "${u.scheme}://${u.host}/api/v1/videos/$uuid"
            val o = JSONObject(get(api))
            val files = o.optJSONArray("files")
            var best: String? = null
            var bestRes = -1
            if (files != null) {
                for (i in 0 until files.length()) {
                    val f = files.getJSONObject(i)
                    val res = f.optJSONObject("resolution")?.optInt("id") ?: 0
                    val ok = res in 1..1080
                    if (ok && res > bestRes) { bestRes = res; best = f.optString("fileUrl") }
                }
            }
            best ?: o.optJSONArray("streamingPlaylists")?.optJSONObject(0)?.optString("playlistUrl")?.ifBlank { null }
        }.getOrNull()
    }

    private fun isoSeconds(iso: String): Int {
        val m = Regex("""PT(?:(\d+)H)?(?:(\d+)M)?(?:(\d+)S)?""").matchEntire(iso) ?: return 0
        val (h, mi, s) = m.destructured
        return (h.toIntOrNull() ?: 0) * 3600 + (mi.toIntOrNull() ?: 0) * 60 + (s.toIntOrNull() ?: 0)
    }

    private fun youtube(q: String, c: Category): List<ExploreItem> {
        val key = BuildConfig.YT_API_KEY
        if (key.isBlank()) return emptyList()
        val items: org.json.JSONArray
        if (q.isEmpty()) {
            val cat = mapOf("Music" to 10, "Sports" to 17, "Gaming" to 20, "Comedy" to 23, "News" to 25, "Tech" to 28, "Travel" to 19, "Films" to 1)[c.label]
            val url = "https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&chart=mostPopular&regionCode=IN&maxResults=24&key=$key" +
                (cat?.let { "&videoCategoryId=$it" } ?: "")
            items = JSONObject(get(url)).getJSONArray("items")
        } else {
            val ids = JSONObject(get("https://www.googleapis.com/youtube/v3/search?part=id&type=video&videoEmbeddable=true&maxResults=20&q=${Uri.encode(q)}&key=$key"))
                .getJSONArray("items")
            val joined = (0 until ids.length()).joinToString(",") { ids.getJSONObject(it).getJSONObject("id").getString("videoId") }
            items = JSONObject(get("https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&id=$joined&key=$key")).getJSONArray("items")
        }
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
