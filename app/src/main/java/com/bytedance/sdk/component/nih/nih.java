package com.bytedance.sdk.component.nih;

import android.webkit.WebSettings;
import com.bytedance.sdk.component.utils.vpf;

/* JADX INFO: loaded from: classes2.dex */
public class nih {
    public static void qam(qgq r5) {
        qgq.lej r3 = r5.getScene();     // Catch: Throwable -> L23
        r5.setSupportZoom(false);     // Catch: Throwable -> L23
        r5.setDisplayZoomControls(false);     // Catch: Throwable -> L23
        r5.setBuiltInZoomControls(false);     // Catch: Throwable -> L23
        r5.setSupportMultipleWindows(false);     // Catch: Throwable -> L23
        r5.setAllowFileAccess(false);     // Catch: Throwable -> L23
        r5.setSavePassword(false);     // Catch: Throwable -> L23
        r5.setWebViewClient(new qgq.qam());     // Catch: Throwable -> L23
        r5.setVerticalScrollBarEnabled(false);     // Catch: Throwable -> L23
        r5.setHorizontalScrollBarEnabled(false);     // Catch: Throwable -> L23
        r5.setMixedContentMode(0);     // Catch: Throwable -> L23
        r5.setDomStorageEnabled(true);     // Catch: Throwable -> L23
        r5.setLayerType(0, null);     // Catch: Throwable -> L23
        r5.setMediaPlaybackRequiresUserGesture(false);     // Catch: Throwable -> L23
        r5.setUseWideViewPort(true);     // Catch: Throwable -> L23
        r5.setLoadWithOverviewMode(true);     // Catch: Throwable -> L23
        if (r3 != qgq.lej.qam) goto L6;
    L20:
        r5.setJavaScriptCanOpenWindowsAutomatically(true);     // Catch: Throwable -> L23
        r5.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);     // Catch: Throwable -> L23
        r5.setDatabaseEnabled(true);     // Catch: Throwable -> L23
    L21:
        vpf.qam("WebViewSettingsHelper", "initConfig: apply webview settings success for scene = ".concat(String.valueOf(r3)));     // Catch: Throwable -> L23
        return;
    L6:
        if (r3 == qgq.lej.nf) goto L20;
        if (r3 == qgq.lej.lej) goto L20;
        if (r3 == qgq.lej.xi) goto L20;
        if (r3 != qgq.lej.oe) goto L16;
        r5.setLayerType(2, null);     // Catch: Throwable -> L23
        goto L21
    L16:
        if (r3 != qgq.lej.qgq) goto L18;
        r5.setJavaScriptCanOpenWindowsAutomatically(true);     // Catch: Throwable -> L23
        r5.setSupportZoom(true);     // Catch: Throwable -> L23
        r5.setBuiltInZoomControls(true);     // Catch: Throwable -> L23
        r5.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);     // Catch: Throwable -> L23
        r5.setDatabaseEnabled(true);     // Catch: Throwable -> L23
        goto L21
    L18:
        vpf.qam("WebViewSettingsHelper", "initConfig: no special settings for scene = ".concat(String.valueOf(r3)));     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5sYpC9e+g==", "bOsvowq5fvSFXsNUghazAF7iPZAR", "UuAkgSCzZ8GJTQ==", 67);
        th.getMessage();
    }
}
