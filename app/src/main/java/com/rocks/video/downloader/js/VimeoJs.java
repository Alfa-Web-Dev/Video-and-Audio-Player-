package com.rocks.video.downloader.js;

import android.webkit.WebView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import q1.a;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/rocks/video/downloader/js/VimeoJs;", "", "<init>", "()V", "", "d", "Landroid/webkit/WebView;", "webView", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/webkit/WebView;)V", "", "Ljava/lang/String;", "script", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VimeoJs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final VimeoJs f77140a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f77141b;

    static {
        f77140a = new VimeoJs();
        f77141b = "";
    }

    private VimeoJs() {
    }

    public static /* synthetic */ void a(WebView r3) {
        c(r3);
    }

    private static final void c(WebView r3) {
        r3.evaluateJavascript(f77141b, null);
    }

    public final void b(final WebView r3) {
        if (f77141b.length() != 0) goto L5;
        d();
    L5:
        if (r3 == null) goto L8;
        r3.post(new a(r3));
        return;
    }

    public final void d() {
        f77141b = "(function() {\n    try {\n        var result = [];\n        var config = window.playerConfig;\n        if (!config) {\n            window.VimeoDownloader.onVimeoVideosFound('[]');\n            return;\n        }\n        var files = config.request && config.request.files;\n        if (files && files.progressive && files.progressive.length > 0) {\n            // Sort by height descending\n            var prog = files.progressive.slice().sort(function(a,b){ return (b.height||0)-(a.height||0); });\n            for (var i = 0; i < prog.length; i++) {\n                var p = prog[i];\n                if (p.url) {\n                    result.push({\n                        url: p.url,\n                        quality: p.quality || '',\n                        height: p.height || 0\n                    });\n                }\n            }\n        }\n        // Don't push HLS here — config interception handles it server-side\n        window.VimeoDownloader.onVimeoVideosFound(JSON.stringify(result));\n    } catch(e) {\n        window.VimeoDownloader.onVimeoVideosFound('[]');\n    }\n})();";
    }
}
