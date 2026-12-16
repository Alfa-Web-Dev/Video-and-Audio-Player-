package com.bykv.vk.openvk.preload.falconx.a;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import com.bykv.vk.openvk.preload.a.b.b;
import com.bykv.vk.openvk.preload.a.d;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends d<?, ?>>, b> f25644a;

    public a() {
        this.f25644a = new HashMap();
    }

    public static WebResourceResponse a(InputStream r12, Map<String, String> r13) {
        if (r12 == null) goto L39;
        String r3 = r13.get("content-type");     // Catch: Throwable -> L29
        boolean r4 = false;
        String[] r5 = new String[0];     // Catch: Throwable -> L29
        if (TextUtils.isEmpty(r3) == false) goto L8;
        r3 = r13.get("Content-Type");     // Catch: Throwable -> L29
    L8:
        if (TextUtils.isEmpty(r3) == true) goto L11;
        if (r3 == null) goto L11;
        r3 = r3.replace(" ", "");     // Catch: Throwable -> L29
        r5 = r3.split(";");     // Catch: Throwable -> L29
    L11:
        int r6 = r5.length;     // Catch: Throwable -> L29
        String r7 = "";
        String r8 = r7;
        int r9 = 0;
    L12:
        if (r9 >= r6) goto L22;
        String r10 = r5[r9];     // Catch: Throwable -> L29
        if (TextUtils.isEmpty(r10) == true) goto L21;
        int r11 = r10.indexOf("=");     // Catch: Throwable -> L29
        if (r11 != (-1)) goto L19;
        r7 = r10;
        goto L21
    L19:
        if (r10.contains("charset") == false) goto L21;
        r8 = r10.substring(r11 + 1);     // Catch: Throwable -> L29
    L21:
        r9 = r9 + 1;     // Catch: Throwable -> L29
        goto L12
    L22:
        if (r3 == null) goto L24;
        r4 = r3.contains("font/ttf");     // Catch: Throwable -> L29
    L24:
        if (r4 == true) goto L26;
        WebResourceResponse r14 = new WebResourceResponse(r7, r8, r12);     // Catch: Throwable -> L29
        r14.setResponseHeaders(r13);     // Catch: Throwable -> L29
        return r14;
    L26:
        return new WebResourceResponse(r7, r8, 200, "OK", r13, r12);
    L29:
        th = move-exception;
        Log.e("WebResourceUtils", "getResponseWithHeaders error", th);
        return null;
    L39:
        return null;
    }

    public static <T> T a(JSONObject r3, String r4, Class<T> r5) {
        if (r3.has(r4) == true) goto L5;
        return null;
    L5:
        Object r6 = r3.opt(r4);
        if (r6 != null) goto L8;
    L56:
        return null;
    L8:
        if (r6 == JSONObject.NULL) goto L56;
        if (r5 != Double.class) goto L22;
        if ((r6 instanceof Double) == false) goto L17;
        return (T) ((Double) r6);
    L17:
        if ((r6 instanceof Number) == true) goto L19;
        return null;
    L19:
        return (T) Double.valueOf(((Number) r6).doubleValue());
    L22:
        if (r5 != Integer.class) goto L33;
        if ((r6 instanceof Integer) == false) goto L28;
        return (T) ((Integer) r6);
    L28:
        if ((r6 instanceof Number) == true) goto L30;
        return null;
    L30:
        return (T) Integer.valueOf(((Number) r6).intValue());
    L33:
        if (r5 != Long.class) goto L44;
        if ((r6 instanceof Long) == false) goto L39;
        return (T) ((Long) r6);
    L39:
        if ((r6 instanceof Number) == true) goto L41;
        return null;
    L41:
        return (T) Long.valueOf(((Number) r6).longValue());
    L44:
        if (r5 != String.class) goto L51;
        if ((r6 instanceof String) == true) goto L48;
        return null;
    L48:
        return (T) ((String) r6);
    L51:
        if (r5 != Boolean.class) goto L56;
        if ((r6 instanceof Boolean) == false) goto L56;
        return (T) ((Boolean) r6);
    }

    public final void a(Class<? extends d<?, ?>> r4, com.bykv.vk.openvk.preload.a.b.a r5) {
        Map<Class<? extends d<?, ?>>, b> r3 = this.f25644a;
        monitor-enter(r3);
        b r6 = this.f25644a.get(r4);     // Catch: Throwable -> L7
        if (r6 != null) goto L9;
        r6 = new b(new com.bykv.vk.openvk.preload.a.b.a[0]);     // Catch: Throwable -> L7
        this.f25644a.put(r4, r6);     // Catch: Throwable -> L7
    L9:
        r6.a(r5);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final com.bykv.vk.openvk.preload.a.b.a a(Class<? extends d<?, ?>> r3) {
        Map<Class<? extends d<?, ?>>, b> r4 = this.f25644a;
        monitor-enter(r4);
        b r5 = this.f25644a.get(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }
}
