package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public class hvj {
    private static boolean lej;
    private static boolean nf;
    private static final ConcurrentHashMap<String, qam> qam = null;

    private static class qam {
        private int jdl;
        private final ArrayList<WebView> lej;
        public final int nf;
        public final HashSet<String> qam;
        private final String sh;

        public qam(String r4, JSONObject r5) {
            this.qam = new HashSet();
            this.lej = new ArrayList();
            this.sh = r4;
            this.nf = r5.optInt("max_count");
            JSONArray r6 = r5.optJSONArray("scene");
            if (r6 == null) goto L11;
            int r3 = 0;
        L6:
            if (r3 >= r6.length()) goto L11;
            String r7 = r6.optString(r3);
            if (TextUtils.isEmpty(r7) == true) goto L10;
            this.qam.add(r7);
        L10:
            r3 = r3 + 1;
        L11:
            this.jdl = r5.optInt("reuse_max_count", this.jdl);
        }

        public int lej() {
            return this.lej.size();
        }

        public WebView nf() {
            if (this.lej.isEmpty() == false) goto L7;
            return null;
        L7:
            return this.lej.remove(0);
        }

        public boolean qam(WebView r5) {
            if (r5 != null) goto L5;
        L31:
            return false;
        L5:
            if (this.lej.size() >= this.nf) goto L31;
            if (this.lej.contains(r5) == true) goto L31;
            Context r3 = r5.getContext();
            if ((r3 instanceof MutableContextWrapper) == false) goto L31;
            ((MutableContextWrapper) r3).setBaseContext(r3.getApplicationContext());
            if ((r5 instanceof com.bytedance.sdk.component.nih.wc) == true) goto L14;
        L26:
            ViewParent r4 = r5.getParent();
            if ((r4 instanceof ViewGroup) == false) goto L29;
            ((ViewGroup) r4).removeView(r5);
        L29:
            this.lej.add(r5);
            vpf.qam("WebViewObjectAllocators", "put: poolType=" + this.sh + ", added " + r5 + ", pool size is " + this.lej.size());
            return true;
        L14:
            if (hvj.qam() == false) goto L25;
            com.bytedance.sdk.component.nih.wc r6 = (com.bytedance.sdk.component.nih.wc) r5;
            if (r6.qam() == false) goto L18;
        L24:
            return false;
        L18:
            if (r6.sh() == true) goto L24;
            if (this.jdl <= 0) goto L25;
            if (r6.getReuseCount() >= this.jdl) goto L24;
        L25:
            ((com.bytedance.sdk.component.nih.wc) r5).setRecycled(true);
            goto L26
        }

        public String toString() {
            return super.toString();
        }

        public HashSet<String> qam() {
            return this.qam;
        }
    }

    static {
        qam = new ConcurrentHashMap();
    }

    public static void lej(com.bytedance.sdk.component.nih.qgq r4) {
        if (r4 == null) goto L14;
        r4.removeAllViews();     // Catch: Throwable -> L8
        r4.qgq();     // Catch: Throwable -> L8
        r4.setWebChromeClient(null);     // Catch: Throwable -> L8
        r4.setWebViewClient(null);     // Catch: Throwable -> L8
        r4.setDownloadListener(null);     // Catch: Throwable -> L8
        r4.setJavaScriptEnabled(true);     // Catch: Throwable -> L8
        r4.setCacheMode(-1);     // Catch: Throwable -> L8
        r4.setSupportZoom(false);     // Catch: Throwable -> L8
        r4.setUseWideViewPort(true);     // Catch: Throwable -> L8
        r4.setJavaScriptCanOpenWindowsAutomatically(true);     // Catch: Throwable -> L8
        r4.setDomStorageEnabled(true);     // Catch: Throwable -> L8
        r4.setBuiltInZoomControls(false);     // Catch: Throwable -> L8
        r4.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);     // Catch: Throwable -> L8
        r4.setLoadWithOverviewMode(false);     // Catch: Throwable -> L8
        r4.setDefaultTextEncodingName("UTF-8");     // Catch: Throwable -> L8
        r4.setDefaultFontSize(16);     // Catch: Throwable -> L8
        r4.cd();     // Catch: Throwable -> L8
        WebView r5 = r4.getWebView();     // Catch: Throwable -> L8
        if ((r5 instanceof com.bytedance.sdk.component.nih.wc) == false) goto L13;
        ((com.bytedance.sdk.component.nih.wc) r5).nf();     // Catch: Throwable -> L8
        return;
    L13:
        return;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "bOsvowq5fuiCQNJemDCsJFTtLIEMrno=", "Ses+kBeLbMW2Q9JK", 288);
        return;
    }

    public static WebView nf(Context r3, AttributeSet r4, int r5, com.bytedance.sdk.component.nih.qgq.lej r6) {
        return qam(r3, r4, r5, r6, true);
    }

    public static com.bytedance.sdk.component.nih.qgq qam(Context r3, AttributeSet r4, int r5, com.bytedance.sdk.component.nih.qgq.lej r6) {
        WebView r7 = qam(r3, r4, r5, r6, false);
        if (r7 != null) goto L6;
        return null;
    L6:
        com.bytedance.sdk.component.nih.qgq r8 = new com.bytedance.sdk.component.nih.qgq(r3, true, r6);
        r8.setWebView(r7);
        r8.wc();
        return r8;
    }

    public static void sh(com.bytedance.sdk.component.nih.qgq r4) {
        if (r4 == null) goto L14;
        r4.removeAllViews();     // Catch: Throwable -> L8
        r4.qgq();     // Catch: Throwable -> L8
        r4.setWebChromeClient(null);     // Catch: Throwable -> L8
        r4.setWebViewClient(null);     // Catch: Throwable -> L8
        r4.setDownloadListener(null);     // Catch: Throwable -> L8
        r4.setJavaScriptEnabled(true);     // Catch: Throwable -> L8
        r4.setCacheMode(-1);     // Catch: Throwable -> L8
        r4.setSupportZoom(false);     // Catch: Throwable -> L8
        r4.setUseWideViewPort(true);     // Catch: Throwable -> L8
        r4.setJavaScriptCanOpenWindowsAutomatically(true);     // Catch: Throwable -> L8
        r4.setDomStorageEnabled(true);     // Catch: Throwable -> L8
        r4.setBuiltInZoomControls(false);     // Catch: Throwable -> L8
        r4.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);     // Catch: Throwable -> L8
        r4.setLoadWithOverviewMode(false);     // Catch: Throwable -> L8
        r4.setDefaultTextEncodingName("UTF-8");     // Catch: Throwable -> L8
        r4.setDefaultFontSize(16);     // Catch: Throwable -> L8
        WebView r5 = r4.getWebView();     // Catch: Throwable -> L8
        if ((r5 instanceof com.bytedance.sdk.component.nih.wc) == false) goto L13;
        ((com.bytedance.sdk.component.nih.wc) r5).lej();     // Catch: Throwable -> L8
        return;
    L13:
        return;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "bOsvowq5fuiCQNJemDCsJFTtLIEMrno=", "Ses+kBeLbMW2Q9JKuxi0IHXhH5AOs3/Cqnn1", Sdk.SDKError.Reason.EMBEDDED_BROWSER_PRESENTATION_FAILED_VALUE);
        return;
    }

    public static void nf(com.bytedance.sdk.component.nih.qgq r3) {
        if (r3 == null) goto L15;
        WebView r4 = r3.getWebView();
        if (r4 != null) goto L7;
        return;
    L7:
        com.bytedance.sdk.component.nih.qgq.lej r5 = r3.getScene();
        qam r6 = qam.get(r5.qi);
        if (r6 != null) goto L10;
    L13:
        qam(r4);
        return;
    L10:
        if (r6.qam(r4) == false) goto L13;
        sh(r3);
        return;
    }

    private static WebView qam(Context r4, AttributeSet r5, int r6, com.bytedance.sdk.component.nih.qgq.lej r7, boolean r8) {
        if (r7 == null) goto L17;
        if (r5 != null) goto L17;
        if (r6 != 0) goto L17;
        qam r3 = qam.get(r7.qi);
        if (r3 == null) goto L17;
        WebView r9 = r3.nf();
        if (r9 != null) goto L10;
    L18:
        if (r9 != null) goto L29;
        if (r8 == false) goto L29;
        if ((r4 instanceof MutableContextWrapper) == true) goto L23;
        r4 = new MutableContextWrapper(r4);
    L23:
        qam(r7, true);
        if (r6 == 0) goto L28;
        return new com.bytedance.sdk.component.nih.wc(r4, r5, r6);
    L28:
        return new com.bytedance.sdk.component.nih.wc(r4, r5);
    L29:
        return r9;
    L10:
        if ((r9 instanceof com.bytedance.sdk.component.nih.wc) == false) goto L16;
        ((com.bytedance.sdk.component.nih.wc) r9).setRecycled(false);
        if (qam() == false) goto L16;
        Context r10 = r9.getContext();
        if ((r10 instanceof MutableContextWrapper) == false) goto L16;
        ((MutableContextWrapper) r10).setBaseContext(r4);
    L16:
        vpf.qam("WebViewObjectAllocators", "obtain: reuse old webview, scene=" + r7.qi + ", " + r9);
        qam(r7, false);
    L17:
        r9 = null;
        goto L18
    }

    public static boolean nf(com.bytedance.sdk.component.nih.qgq.lej r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (qam.get(r3.qi) == null) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean nf() {
        return nf;
    }

    private static void qam(final com.bytedance.sdk.component.nih.qgq.lej r3, final boolean r4) {
        as.qam("webview_allocate", new AnonymousClass1(r4, r3));
    }

    public static void qam(com.bytedance.sdk.component.nih.qgq r3) {
        if (r3 == null) goto L15;
        WebView r4 = r3.getWebView();
        if (r4 != null) goto L7;
        return;
    L7:
        com.bytedance.sdk.component.nih.qgq.lej r5 = r3.getScene();
        qam r6 = qam.get(r5.qi);
        if (r6 != null) goto L10;
    L13:
        qam(r4);
        return;
    L10:
        if (r6.qam(r4) == false) goto L13;
        lej(r3);
        return;
    }

    private static void qam(WebView r4) {
        if (r4 != null) goto L15;
        return;
    L15:
        Context r3 = r4.getContext();     // Catch: Exception -> L12
        if ((r3 instanceof MutableContextWrapper) == false) goto L7;
        ((MutableContextWrapper) r3).setBaseContext(r3.getApplicationContext());     // Catch: Exception -> L12
    L7:
        r4.setWebChromeClient(null);     // Catch: Exception -> L12
        r4.setWebViewClient(null);     // Catch: Exception -> L12
        ViewParent r5 = r4.getParent();     // Catch: Exception -> L12
        if ((r5 instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) r5).removeView(r4);     // Catch: Exception -> L12
    L10:
        r4.removeAllViews();     // Catch: Exception -> L12
        r4.destroy();     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "bOsvowq5fuiCQNJemDCsJFTtLIEMrno=", "SeshkAKvbPCFSOFUiQY=", 211);
    }

    public static void qam(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L29;
        JSONObject r3 = new JSONObject(r5);     // Catch: Exception -> L18
        nf = r3.optBoolean("settings_unify", nf);     // Catch: Exception -> L18
        lej = r3.optBoolean("reuse_opti", lej);     // Catch: Exception -> L18
        JSONObject r6 = r3.optJSONObject("pool_config");     // Catch: Exception -> L18
        if (r6 == null) goto L17;
        Iterator<String> r4 = r6.keys();     // Catch: Exception -> L18
    L9:
        if (r4.hasNext() == false) goto L30;
        String r7 = r4.next();     // Catch: Exception -> L18
        if (TextUtils.isEmpty(r7) == true) goto L9;
        qam r8 = new qam(r7, r6.getJSONObject(r7));     // Catch: Exception -> L18
        Iterator<String> r9 = r8.qam().iterator();     // Catch: Exception -> L18
    L14:
        if (r9.hasNext() == false) goto L9;
        String r10 = r9.next();     // Catch: Exception -> L18
        qam.put(r10, r8);     // Catch: Exception -> L18
        goto L14
    L30:
        return;
    L17:
        return;
    L18:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "bOsvowq5fuiCQNJemDCsJFTtLIEMrno=", "Tv4plBe5SsiOTN5a", IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE);
        return;
    }

    public static int qam(com.bytedance.sdk.component.nih.qgq.lej r3) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        qam r4 = qam.get(r3.qi);
        if (r4 != null) goto L9;
        return 0;
    L9:
        return r4.lej();
    }

    public static boolean qam() {
        return lej;
    }
}
