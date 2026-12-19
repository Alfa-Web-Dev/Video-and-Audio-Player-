package com.alfawebdev.myplayer.dl

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.MutableContextWrapper
import android.content.pm.ActivityInfo
import android.graphics.Bitmap
import android.net.Uri
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

private val mediaPattern = Regex("""\.(mp4|webm|mkv|mov|m4v|3gp|mp3|m4a|aac|ogg|wav|flac|m3u8)$""")

private const val DESKTOP_UA =
    "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Safari/537.36"

class MediaHit(val url: String, val name: String)

class BrowserTab(val id: Int, val web: WebView) {
    val media = mutableStateListOf<MediaHit>()
    var barVisible by mutableStateOf(true)
    var url by mutableStateOf("")
    var title by mutableStateOf("")
    var loading by mutableStateOf(false)
    var progress by mutableFloatStateOf(0f)
    var canGoBack by mutableStateOf(false)
    var desktop by mutableStateOf(false)
}

/** Tabs live for the whole process, so switching footer tabs never loses a page. */
object Browser {
    val tabs = mutableStateListOf<BrowserTab>()
    var active by mutableIntStateOf(0)
    var customView by mutableStateOf<View?>(null)
        private set
    var immersive by mutableStateOf(false)

    private var nextId = 1
    private var customCallback: WebChromeClient.CustomViewCallback? = null
    private var savedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
    var activity: Activity? = null

    val current: BrowserTab? get() = tabs.getOrNull(active)

    fun ensureTab(context: Context) {
        if (tabs.isEmpty()) newTab(context)
    }

    fun newTab(context: Context, url: String? = null) {
        val tab = BrowserTab(nextId++, createWebView(context.applicationContext))
        tabs.add(tab)
        active = tabs.lastIndex
        tab.web.setTabCallbacks(tab)
        tab.web.setOnScrollChangeListener { _, _, y, _, oldY ->
            if (y > oldY + 12) tab.barVisible = false else if (y < oldY - 12 || y < 40) tab.barVisible = true
        }
        if (url != null) {
            tab.url = url
            tab.web.loadUrl(url)
        }
    }

    fun close(index: Int) {
        val tab = tabs.getOrNull(index) ?: return
        (tab.web.parent as? ViewGroup)?.removeView(tab.web)
        tab.web.destroy()
        tabs.removeAt(index)
        active = active.coerceAtMost(tabs.lastIndex).coerceAtLeast(0)
    }

    fun setDesktop(tab: BrowserTab, on: Boolean) {
        tab.desktop = on
        tab.web.settings.apply {
            userAgentString = if (on) DESKTOP_UA else null
            useWideViewPort = on
            loadWithOverviewMode = on
        }
        tab.web.reload()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun createWebView(app: Context): WebView = WebView(MutableContextWrapper(app)).apply {
        layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.mediaPlaybackRequiresUserGesture = true
        settings.javaScriptCanOpenWindowsAutomatically = true
    }

    private fun WebView.setTabCallbacks(tab: BrowserTab) {
        webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                val scheme = request.url.scheme.orEmpty()
                return scheme != "http" && scheme != "https" // keep "open in app" prompts out
            }

            override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest): android.webkit.WebResourceResponse? {
                val u = request.url.toString()
                val path = request.url.path.orEmpty().lowercase()
                if (mediaPattern.containsMatchIn(path)) {
                    val name = Uri.decode(path.substringAfterLast('/')).ifBlank { "video" }
                    android.os.Handler(android.os.Looper.getMainLooper()).post {
                        if (tab.media.none { it.url == u } && tab.media.size < 12) tab.media.add(MediaHit(u, name))
                    }
                }
                return null
            }

            override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
                if (tab.url.substringBefore('#') != url.substringBefore('#')) tab.media.clear()
                tab.loading = true
                tab.url = url
                tab.canGoBack = view.canGoBack()
            }

            override fun onPageFinished(view: WebView, url: String) {
                tab.loading = false
                tab.url = url
                tab.title = view.title.orEmpty()
                tab.canGoBack = view.canGoBack()
            }
        }
        webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView, newProgress: Int) {
                tab.progress = newProgress / 100f
            }

            override fun onShowCustomView(view: View, callback: CustomViewCallback) {
                enterFullscreen(view, callback)
            }

            override fun onHideCustomView() {
                exitFullscreen()
            }
        }
    }

    private fun enterFullscreen(view: View, callback: WebChromeClient.CustomViewCallback) {
        val act = activity
        if (act == null || customView != null) {
            callback.onCustomViewHidden()
            return
        }
        customView = view
        customCallback = callback
        view.setBackgroundColor(android.graphics.Color.BLACK)
        (act.window.decorView as ViewGroup).addView(
            view,
            ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT),
        )
        hideSystemBars(act, true)
        savedOrientation = act.requestedOrientation
        act.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
    }

    fun exitFullscreen() {
        val view = customView ?: return
        val act = activity
        if (act != null) {
            (act.window.decorView as ViewGroup).removeView(view)
            hideSystemBars(act, immersive)
            act.requestedOrientation = savedOrientation
        }
        customView = null
        customCallback?.onCustomViewHidden()
        customCallback = null
    }

    fun hideSystemBars(act: Activity, hide: Boolean) {
        val controller = WindowCompat.getInsetsController(act.window, act.window.decorView)
        if (hide) {
            controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            controller.hide(WindowInsetsCompat.Type.systemBars())
        } else {
            controller.show(WindowInsetsCompat.Type.systemBars())
        }
    }

    fun attach(context: Context) {
        var c: Context? = context
        while (c is ContextWrapper) {
            if (c is Activity) { activity = c; break }
            c = c.baseContext
        }
        tabs.forEach { (it.web.context as? MutableContextWrapper)?.baseContext = activity ?: context.applicationContext }
    }

    fun detach(context: Context) {
        tabs.forEach {
            (it.web.parent as? ViewGroup)?.removeView(it.web)
            (it.web.context as? MutableContextWrapper)?.baseContext = context.applicationContext
        }
        exitFullscreen()
        activity = null
    }
}

fun normaliseInput(input: String): String {
    val text = input.trim()
    return when {
        text.startsWith("http://") || text.startsWith("https://") -> text
        text.contains(' ') || !text.contains('.') -> "https://www.google.com/search?q=" + Uri.encode(text)
        else -> "https://$text"
    }
}
