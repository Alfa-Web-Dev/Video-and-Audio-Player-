package com.mbridge.msdk.mbsignalcommon.mraid;

import android.webkit.WebView;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.mraid.a$a, reason: collision with other inner class name */
    private static class C0284a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f54939a = null;

        static {
            f54939a = new a();
        }

        static /* synthetic */ a a() {
            return f54939a;
        }
    }

    public a() {
    }

    public static a a() {
        return C0284a.a();
    }

    public void b(WebView r3, float r4, float r5) {
        a(r3, String.format(Locale.CHINA, "javascript:window.mraidbridge.setScreenSize(%.1f, %.1f);", new Object[]{Float.valueOf(r4), Float.valueOf(r5)}));
    }

    public void c(WebView r3, float r4, float r5) {
        a(r3, String.format(Locale.CHINA, "javascript:window.mraidbridge.notifySizeChangeEvent(%.1f, %.1f);", new Object[]{Float.valueOf(r4), Float.valueOf(r5)}));
    }

    public void a(WebView r3) {
        a(r3, "javascript:window.mraidbridge.fireReadyEvent();");
    }

    public void a(WebView r4, Map<String, Object> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.size() == 0) goto L30;
        JSONObject r3 = new JSONObject();
        Iterator<Map.Entry<String, Object>> r6 = r5.entrySet().iterator();
    L8:
        if (r6.hasNext() == false) goto L14;
        Map.Entry<String, Object> r7 = r6.next();
        r3.put(r7.getKey(), r7.getValue());     // Catch: Exception -> L12
    L12:
        e = move-exception;
        e.printStackTrace();
        goto L8
    L14:
        String r8 = r3.toString();
        r8 = URLEncoder.encode(r8, "UTF-8");     // Catch: Exception -> L17
    L19:
        a(r4, String.format("javascript:window.mraidbridge.fireChangeEvent(%s);", new Object[]{r8}));
        return;
    L17:
        e = move-exception;
        e.printStackTrace();
        goto L19
    }

    public void b(WebView r3, float r4, float r5, float r6, float r7) {
        a(r3, String.format(Locale.CHINA, "javascript:window.mraidbridge.setDefaultPosition(%.1f, %.1f, %.1f, %.1f);", new Object[]{Float.valueOf(r4), Float.valueOf(r5), Float.valueOf(r6), Float.valueOf(r7)}));
    }

    public void c(WebView r3, String r4) {
        r4 = URLEncoder.encode(r4, "UTF-8");     // Catch: Exception -> L4
    L6:
        a(r3, String.format("javascript:window.mraidbridge.setIsViewable(%s);", new Object[]{r4}));
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L6
    }

    public void b(WebView r3, String r4) {
        r4 = URLEncoder.encode(r4, "UTF-8");     // Catch: Exception -> L4
    L6:
        a(r3, String.format("javascript:window.mraidbridge.nativeCallComplete('%s');", new Object[]{r4}));
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L6
    }

    public void a(WebView r3, String r4, String r5) {
        r5 = URLEncoder.encode(r5, "UTF-8");     // Catch: Exception -> L5
        r4 = URLEncoder.encode(r4, "UTF-8");     // Catch: Exception -> L5
    L7:
        a(r3, String.format("javascript:window.mraidbridge.fireErrorEvent('%1s', '%2s');", new Object[]{r5, r4}));
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public void a(WebView r3, double r4) {
        a(r3, String.format(Locale.CHINA, "javascript:window.mraidbridge.audioVolumeChange(%s);", new Object[]{Double.valueOf(r4)}));
    }

    public void a(WebView r3, float r4, float r5) {
        a(r3, String.format(Locale.CHINA, "javascript:window.mraidbridge.setMaxSize(%.1f, %.1f);", new Object[]{Float.valueOf(r4), Float.valueOf(r5)}));
    }

    public void a(WebView r3, float r4, float r5, float r6, float r7) {
        a(r3, String.format(Locale.CHINA, "javascript:window.mraidbridge.setCurrentPosition(%.1f, %.1f, %.1f, %.1f);", new Object[]{Float.valueOf(r4), Float.valueOf(r5), Float.valueOf(r6), Float.valueOf(r7)}));
    }

    private void a(WebView r3, String r4) {
        if (r3 == null) goto L10;
        r3.loadUrl(r4);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        th.printStackTrace();
        return;
    }
}
