package com.alfawebdev.myplayer.explore

import android.net.Uri
import dev.anilbeesetti.nextplayer.BuildConfig
import java.net.HttpURLConnection
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

/** One card in the feed. Either a ready player page ([embedUrl]), an embed snippet ([html]) or a stream resolved on tap. */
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
    /** Internet Archive items are played natively from their mp4 file. */
    val archiveId: String? = null,
)

enum class ExploreTab(val label: String) { MOVIES("Movies"), SONGS("Songs"), SERIES("Series"), DOWNLOADS("Downloads") }

/** The public page of the video, which the downloader understands. */
val ExploreItem.pageUrl: String?
    get() = when {
        id.startsWith("yt_") -> "https://www.youtube.com/watch?v=" + id.removePrefix("yt_")
        id.startsWith("dm_") -> "https://www.dailymotion.com/video/" + id.removePrefix("dm_")
        peerTubeUrl != null -> peerTubeUrl
        archiveId != null -> "https://archive.org/details/$archiveId"
        else -> null
    }

class Country(val name: String, val region: String, val lang: String, val langName: String)

/** A horizontal shelf on the home screen. Each one loads on its own. */
class RowSpec(val title: String, val load: suspend () -> List<ExploreItem>)

/** Where the curated Instagram / Facebook / X posts come from: a plain JSON file in the repo. */
private const val CURATED_URL =
    "https://raw.githubusercontent.com/Alfa-Web-Dev/Video-and-Audio-Player-/main/explore.json"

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

    val countries = listOf(
        Country("India", "IN", "hi", "Hindi"),
        Country("India · Tamil", "IN", "ta", "Tamil"),
        Country("India · Telugu", "IN", "te", "Telugu"),
        Country("India · Punjabi", "IN", "pa", "Punjabi"),
        Country("United States", "US", "en", "English"),
        Country("United Kingdom", "GB", "en", "English"),
        Country("South Korea", "KR", "ko", "Korean"),
        Country("Japan", "JP", "ja", "Japanese"),
        Country("Turkey", "TR", "tr", "Turkish"),
        Country("Spain", "ES", "es", "Spanish"),
        Country("Mexico", "MX", "es", "Spanish"),
        Country("France", "FR", "fr", "French"),
        Country("Germany", "DE", "de", "German"),
        Country("Brazil", "BR", "pt", "Portuguese"),
        Country("Pakistan", "PK", "ur", "Urdu"),
        Country("Bangladesh", "BD", "bn", "Bengali"),
        Country("Indonesia", "ID", "id", "Indonesian"),
        Country("Nigeria", "NG", "en", "English"),
    )

    fun countryNamed(name: String?): Country = countries.firstOrNull { it.name == name } ?: countries.first()

    /** Search suggestions as you type. */
    suspend fun suggest(q: String): List<String> = withContext(Dispatchers.IO) {
        runCatching {
            val arr = JSONArray(get("https://suggestqueries.google.com/complete/search?client=firefox&ds=yt&q=${Uri.encode(q)}"))
            val l = arr.getJSONArray(1)
            (0 until minOf(l.length(), 6)).map { l.getString(it) }
        }.getOrDefault(emptyList())
    }

    private fun merge(vararg lists: List<ExploreItem>): List<ExploreItem> {
        val seen = HashSet<String>()
        val out = ArrayList<ExploreItem>()
        var i = 0
        while (lists.any { i < it.size }) {
            lists.forEach { l -> if (i < l.size && seen.add(l[i].id)) out.add(l[i]) }
            i++
        }
        return out
    }

    private suspend fun <T> safe(block: suspend () -> List<T>): List<T> = runCatching { block() }.getOrDefault(emptyList())

    fun rowSpecs(tab: ExploreTab, c: Country): List<RowSpec> = when (tab) {
        ExploreTab.DOWNLOADS -> emptyList()
        ExploreTab.MOVIES -> listOf(
            RowSpec("Full movies · ${c.langName}") {
                coroutineScope {
                    val y = async { safe { ytSearch("${c.langName} full movie", c, long = true) } }
                    val d = async { safe { dailymotion("full movie", null, c, longerThan = 60) } }
                    merge(y.await(), d.await())
                }
            },
            RowSpec("Classic cinema") { safe { archive(null, c) }.ifEmpty { safe { archive(null, null) } } },
            RowSpec("Trailers") {
                coroutineScope {
                    val y = async { safe { ytSearch("${c.langName} movie trailer", c) } }
                    val d = async { safe { dailymotion("movie trailer", null, c) } }
                    merge(y.await(), d.await())
                }
            },
            RowSpec("Short films") {
                coroutineScope {
                    val d = async { safe { dailymotion(null, "shortfilms", c) } }
                    val p = async { safe { peertube("", c, 2) } }
                    merge(d.await(), p.await())
                }
            },
        )
        ExploreTab.SONGS -> listOf(
            RowSpec("Trending in ${c.name}") {
                coroutineScope {
                    val y = async { safe { ytPopular(c, 10) } }
                    val d = async { safe { dailymotion(null, "music", c) } }
                    merge(y.await(), d.await())
                }
            },
            RowSpec("New ${c.langName} songs") {
                coroutineScope {
                    val y = async { safe { ytSearch("${c.langName} new songs", c) } }
                    val d = async { safe { dailymotion("new songs", null, c) } }
                    merge(y.await(), d.await())
                }
            },
            RowSpec("Old is gold") {
                coroutineScope {
                    val y = async { safe { ytSearch("${c.langName} classic old songs", c) } }
                    val d = async { safe { dailymotion("classic songs", null, c) } }
                    merge(y.await(), d.await())
                }
            },
            RowSpec("Live & acoustic") {
                coroutineScope {
                    val d = async { safe { dailymotion("live acoustic session", null, c) } }
                    val p = async { safe { peertube("live music", c, 1) } }
                    merge(d.await(), p.await())
                }
            },
        )
        ExploreTab.SERIES -> listOf(
            RowSpec("Full episodes · ${c.langName}") {
                coroutineScope {
                    val d = async { safe { dailymotion(null, "tv", c, longerThan = 15) } }
                    val y = async { safe { ytSearch("${c.langName} full episode", c, long = true) } }
                    merge(d.await(), y.await())
                }
            },
            RowSpec("Web series") {
                coroutineScope {
                    val d = async { safe { dailymotion("web series episode", null, c, longerThan = 10) } }
                    val y = async { safe { ytSearch("${c.langName} web series", c) } }
                    merge(d.await(), y.await())
                }
            },
            RowSpec("Anime & animation") { safe { dailymotion("anime episode", null, c, longerThan = 10) } },
            RowSpec("Documentaries") {
                coroutineScope {
                    val d = async { safe { dailymotion("documentary", null, c, longerThan = 30) } }
                    val p = async { safe { peertube("documentary", c, null) } }
                    merge(d.await(), p.await())
                }
            },
            RowSpec("From your community") { safe { withContext(Dispatchers.IO) { curated() } } },
        )
    }

    /** Free-text search across every source, in the language of the selected country. */
    suspend fun search(query: String, c: Country): List<ExploreItem> = withContext(Dispatchers.IO) {
        coroutineScope {
            val q = query.trim()
            val d = async { safe { dailymotion(q, null, c) } }
            val y = async { safe { ytSearch(q, c) } }
            val p = async { safe { peertube(q, c, null) } }
            val a = async { safe { archive(q, null) } }
            merge(y.await(), d.await(), p.await(), a.await())
        }
    }

    private suspend fun dailymotion(q: String?, channel: String?, c: Country, longerThan: Int? = null): List<ExploreItem> = withContext(Dispatchers.IO) {
        val sb = StringBuilder("https://api.dailymotion.com/videos?fields=id,title,thumbnail_480_url,duration&limit=20&family_filter=true")
        sb.append("&languages=").append(c.lang)
        if (!q.isNullOrEmpty()) sb.append("&search=").append(Uri.encode(q)).append("&sort=relevance") else sb.append("&sort=trending")
        channel?.let { sb.append("&channel=").append(it) }
        longerThan?.let { sb.append("&longer_than=").append(it) }
        val list = JSONObject(get(sb.toString())).getJSONArray("list")
        (0 until list.length()).map {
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
    private suspend fun peertube(q: String, c: Country, category: Int?): List<ExploreItem> = withContext(Dispatchers.IO) {
        val sb = StringBuilder("https://sepiasearch.org/api/v1/search/videos?count=20&nsfw=false&languageOneOf=${c.lang}&languageOneOf=en")
        sb.append("&search=").append(Uri.encode(q))
        sb.append(if (q.isEmpty()) "&sort=-trending" else "&sort=-match")
        category?.let { sb.append("&categoryOneOf=").append(it) }
        val data = JSONObject(get(sb.toString())).getJSONArray("data")
        (0 until data.length()).mapNotNull {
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

    /** Public-domain feature films from the Internet Archive, played from their mp4 files. */
    private suspend fun archive(q: String?, c: Country?): List<ExploreItem> = withContext(Dispatchers.IO) {
        val filter = StringBuilder("collection:feature_films AND mediatype:movies")
        if (!q.isNullOrEmpty()) filter.append(" AND title:(").append(q.replace("\"", "")).append(")")
        if (c != null && c.lang != "en") filter.append(" AND language:(").append(c.langName).append(")")
        val url = "https://archive.org/advancedsearch.php?q=${Uri.encode(filter.toString())}&fl[]=identifier&fl[]=title&rows=20&page=1&output=json&sort[]=downloads+desc"
        val docs = JSONObject(get(url)).getJSONObject("response").getJSONArray("docs")
        (0 until docs.length()).map {
            val o = docs.getJSONObject(it)
            val id = o.getString("identifier")
            ExploreItem(
                id = "ia_$id",
                title = o.optString("title", id),
                thumbnail = "https://archive.org/services/img/$id",
                durationSeconds = 0,
                source = "Public domain",
                archiveId = id,
            )
        }
    }

    suspend fun archiveStream(id: String): String? = withContext(Dispatchers.IO) {
        runCatching {
            val files = JSONObject(get("https://archive.org/metadata/$id")).optJSONArray("files") ?: JSONArray()
            val mp4 = (0 until files.length()).map { files.getJSONObject(it) }
                .filter { it.optString("name").endsWith(".mp4", true) && it.optString("size").toLongOrNull() != null }
                .sortedBy { it.optString("size").toLong() }
            val pick = mp4.lastOrNull { it.optString("size").toLong() < 900_000_000L } ?: mp4.firstOrNull() ?: return@runCatching null
            "https://archive.org/download/$id/" + Uri.encode(pick.getString("name"), "/")
        }.getOrNull()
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

    private suspend fun ytSearch(q: String, c: Country, long: Boolean = false): List<ExploreItem> = withContext(Dispatchers.IO) {
        val key = BuildConfig.YT_API_KEY
        if (key.isBlank()) return@withContext emptyList()
        val url = "https://www.googleapis.com/youtube/v3/search?part=snippet&type=video&videoEmbeddable=true&maxResults=20" +
            "&regionCode=${c.region}&relevanceLanguage=${c.lang}&q=${Uri.encode(q)}&key=$key" +
            (if (long) "&videoDuration=long" else "")
        val items = JSONObject(get(url)).getJSONArray("items")
        (0 until items.length()).map {
            val o = items.getJSONObject(it)
            val id = o.getJSONObject("id").getString("videoId")
            ytItem(id, o.getJSONObject("snippet").getString("title"), 0)
        }
    }

    private suspend fun ytPopular(c: Country, category: Int): List<ExploreItem> = withContext(Dispatchers.IO) {
        val key = BuildConfig.YT_API_KEY
        if (key.isBlank()) return@withContext emptyList()
        val url = "https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&chart=mostPopular&regionCode=${c.region}&maxResults=20&videoCategoryId=$category&key=$key"
        val items = JSONObject(get(url)).getJSONArray("items")
        (0 until items.length()).map {
            val o = items.getJSONObject(it)
            ytItem(o.getString("id"), o.getJSONObject("snippet").getString("title"), isoSeconds(o.getJSONObject("contentDetails").optString("duration")))
        }
    }

    private fun ytItem(id: String, title: String, seconds: Int) = ExploreItem(
        id = "yt_$id",
        title = android.text.Html.fromHtml(title, android.text.Html.FROM_HTML_MODE_LEGACY).toString(),
        thumbnail = "https://i.ytimg.com/vi/$id/hqdefault.jpg",
        durationSeconds = seconds,
        source = "YouTube",
        embedUrl = "https://www.youtube.com/embed/$id?autoplay=1&playsinline=1&rel=0",
    )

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
