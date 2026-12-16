package com.bytedance.sdk.openadsdk.ev;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public class xi {
    private static void nf(WebView r4) {
        r4.removeJavascriptInterface("searchBoxJavaBridge_");     // Catch: Throwable -> L4
        r4.removeJavascriptInterface("accessibility");     // Catch: Throwable -> L4
        r4.removeJavascriptInterface("accessibilityTraversal");     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcK3T9VuiQW0IVXpPg==", "SesgmhW5Q8aWS8RenhiwPHLgOZARumjEhVnkXIoU", 18);
        no.qam("WebViewSettings", "removeJavascriptInterfacesSafe error", th);
    }

    private static void qam(WebSettings r4) {
        r4.setMediaPlaybackRequiresUserGesture(false);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcK3T9VuiQW0IVXpPg==", "WuIhmhSRbMOJS+dRjQiXIU/mIoAXiXrCkm3STpgEsi0=", 29);
        no.qam("WebViewSettings", "allowMediaPlayWithoutUserGesture error", th);
    }

    public static void qam(WebView r9) {
        if (r9 == null) goto L40;
        nf(r9);
        WebSettings r4 = r9.getSettings();
        qam(r4);
        if (r4 != null) goto L8;
        return;
    L8:
        boolean r5 = true;
        r4.setJavaScriptEnabled(true);     // Catch: Throwable -> L11
    L36:
        r4.setSupportZoom(false);     // Catch: Throwable -> L16
    L18:
        r4.setLoadWithOverviewMode(true);
        r4.setUseWideViewPort(true);
        r4.setDomStorageEnabled(true);
        r4.setAllowFileAccess(false);
        r4.setBlockNetworkImage(false);
        r4.setDisplayZoomControls(false);
        int r7 = Build.VERSION.SDK_INT;
        r4.setAllowFileAccessFromFileURLs(false);
        r4.setAllowUniversalAccessFromFileURLs(false);
        r4.setSavePassword(false);
        if (r7 >= 28) goto L34;
        r5 = false;
    L34:
        if (r5 == true) goto L27;
        r9.setLayerType(0, null);     // Catch: Throwable -> L25
    L33:
    L31:
        r9.getSettings().setMixedContentMode(0);
        return;
    L27:
        if (r5 == false) goto L31;
        r9.setLayerType(2, null);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcK3T9VuiQW0IVXpPg==", "SOs5", 78);
        no.qam("WebViewSettings", "setLayerType error", th);
    L16:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcK3T9VuiQW0IVXpPg==", "SOs5", 54);
        no.qam("WebViewSettings", "setSupportZoom error", th);
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcK3T9VuiQW0IVXpPg==", "SOs5", 48);
        no.qam("WebViewSettings", "setJavaScriptEnabled error", th);
        goto L36
    }
}
