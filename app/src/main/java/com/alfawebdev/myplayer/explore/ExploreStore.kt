package com.alfawebdev.myplayer.explore

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.mutableStateListOf
import org.json.JSONArray
import org.json.JSONObject

/** Watch history and recent searches, kept on the phone. */
object ExploreStore {
    private lateinit var prefs: SharedPreferences
    val history = mutableStateListOf<ExploreItem>()
    val recents = mutableStateListOf<String>()

    fun init(context: Context) {
        if (::prefs.isInitialized) return
        prefs = context.applicationContext.getSharedPreferences("explore_store", Context.MODE_PRIVATE)
        runCatching {
            val a = JSONArray(prefs.getString("history", "[]"))
            for (i in 0 until a.length()) {
                val o = a.getJSONObject(i)
                history.add(
                    ExploreItem(
                        id = o.getString("id"), title = o.getString("title"),
                        thumbnail = o.optString("thumb").ifBlank { null }, durationSeconds = o.optInt("dur"),
                        source = o.optString("source"), embedUrl = o.optString("embed").ifBlank { null },
                        peerTubeUrl = o.optString("pt").ifBlank { null }, archiveId = o.optString("ia").ifBlank { null },
                    ),
                )
            }
        }
        runCatching {
            val a = JSONArray(prefs.getString("recents", "[]"))
            for (i in 0 until a.length()) recents.add(a.getString(i))
        }
    }

    fun played(item: ExploreItem) {
        if (item.html != null) return
        history.removeAll { it.id == item.id }
        history.add(0, item)
        while (history.size > 30) history.removeAt(history.lastIndex)
        saveHistory()
    }

    fun clearHistory() { history.clear(); saveHistory() }

    private fun saveHistory() {
        val a = JSONArray()
        history.forEach {
            a.put(
                JSONObject().put("id", it.id).put("title", it.title).put("thumb", it.thumbnail ?: "").put("dur", it.durationSeconds)
                    .put("source", it.source).put("embed", it.embedUrl ?: "").put("pt", it.peerTubeUrl ?: "").put("ia", it.archiveId ?: ""),
            )
        }
        prefs.edit().putString("history", a.toString()).apply()
    }

    fun searched(q: String) {
        val t = q.trim()
        if (t.isEmpty()) return
        recents.removeAll { it.equals(t, true) }
        recents.add(0, t)
        while (recents.size > 10) recents.removeAt(recents.lastIndex)
        saveRecents()
    }

    fun forget(q: String) { recents.remove(q); saveRecents() }
    fun clearRecents() { recents.clear(); saveRecents() }
    private fun saveRecents() { prefs.edit().putString("recents", JSONArray(recents.toList()).toString()).apply() }
}
