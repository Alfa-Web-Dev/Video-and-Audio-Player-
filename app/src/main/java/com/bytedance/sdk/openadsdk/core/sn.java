package com.bytedance.sdk.openadsdk.core;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public class sn {
    public static void qam(WebView r4) {
        if (r4 != null) goto L13;
        return;
    L13:
        r4.setWebChromeClient(null);     // Catch: Exception -> L10
        r4.setWebViewClient(null);     // Catch: Exception -> L10
        ViewParent r3 = r4.getParent();     // Catch: Exception -> L10
        if ((r3 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r3).removeView(r4);     // Catch: Exception -> L10
    L8:
        r4.removeAllViews();     // Catch: Exception -> L10
        r4.destroy();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "bOsvowq5fvOXT9ZWiQM=", "WOIolBGLbMW2Q9JKox+ELUj6P5oa", 38);
    }
}
