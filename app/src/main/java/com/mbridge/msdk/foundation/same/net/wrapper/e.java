package com.mbridge.msdk.foundation.same.net.wrapper;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f53924c = "e";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f53925d = "h";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f53926e = "i";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f53927f = "coppa";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f53928g = "d";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f53929h = "e";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f53930i = "a";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f53931j = "f";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f53932k = "g";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, com.mbridge.msdk.foundation.same.net.model.a> f53933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f53934b;

    static {
    }

    public e() {
        this.f53933a = new LinkedHashMap();
        this.f53934b = new LinkedHashMap();
    }

    public void a(String r3, String r4) {
        if (r4 != null) goto L5;
        q0.b(f53924c, "add() value is null!");
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        if (r4 == null) goto L10;
        this.f53934b.put(r3, r4);
        return;
    L10:
        return;
    }

    public String b() {
        StringBuilder r3 = new StringBuilder();
        Iterator<Map.Entry<String, String>> r4 = this.f53934b.entrySet().iterator();     // Catch: Exception -> L9
    L4:
        if (r4.hasNext() == false) goto L15;
        Map.Entry<String, String> r5 = r4.next();     // Catch: Exception -> L9
        if (r3.length() <= 0) goto L11;
        r3.append('&');     // Catch: Exception -> L9
    L11:
        r3.append(URLEncoder.encode(r5.getKey(), "UTF-8"));     // Catch: Exception -> L9
        r3.append("=");     // Catch: Exception -> L9
        r3.append(URLEncoder.encode(r5.getValue(), "UTF-8"));     // Catch: Exception -> L9
    L15:
        return r3.toString();
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L15
    }

    public JSONObject c() {
        JSONObject r3 = new JSONObject();
        Iterator<Map.Entry<String, String>> r4 = this.f53934b.entrySet().iterator();     // Catch: JSONException -> L8 UnsupportedEncodingException -> L17
    L6:
        if (r4.hasNext() == false) goto L10;
        Map.Entry<String, String> r5 = r4.next();     // Catch: JSONException -> L8 UnsupportedEncodingException -> L17
        r3.put(URLEncoder.encode(r5.getKey(), "UTF-8"), URLEncoder.encode(r5.getValue(), "UTF-8"));     // Catch: JSONException -> L8 UnsupportedEncodingException -> L17
        goto L6
    L10:
        Iterator<Map.Entry<String, com.mbridge.msdk.foundation.same.net.model.a>> r6 = this.f53933a.entrySet().iterator();     // Catch: JSONException -> L8 UnsupportedEncodingException -> L17
    L11:
        if (r6.hasNext() == false) goto L16;
        Map.Entry<String, com.mbridge.msdk.foundation.same.net.model.a> r7 = r6.next();     // Catch: JSONException -> L8 UnsupportedEncodingException -> L17
        r3.put(URLEncoder.encode(r7.getKey(), "UTF-8"), URLEncoder.encode("FILE_NAME_" + r7.getValue().d().getName(), "UTF-8"));     // Catch: JSONException -> L8 UnsupportedEncodingException -> L17
        goto L11
    L8:
        e = move-exception;
        q0.b(f53924c, e.getMessage());
    L16:
        return r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(28);
        Iterator<Map.Entry<String, String>> r4 = this.f53934b.entrySet().iterator();     // Catch: UnsupportedEncodingException -> L10
    L6:
        if (r4.hasNext() == false) goto L13;
        Map.Entry<String, String> r5 = r4.next();     // Catch: UnsupportedEncodingException -> L10
        if (r3.length() <= 0) goto L12;
        r3.append('&');     // Catch: UnsupportedEncodingException -> L10
    L12:
        r3.append(URLEncoder.encode(r5.getKey(), "UTF-8"));     // Catch: UnsupportedEncodingException -> L10
        r3.append('=');     // Catch: UnsupportedEncodingException -> L10
        r3.append(URLEncoder.encode(r5.getValue(), "UTF-8"));     // Catch: UnsupportedEncodingException -> L10
        goto L6
    L13:
        Iterator<Map.Entry<String, com.mbridge.msdk.foundation.same.net.model.a>> r6 = this.f53933a.entrySet().iterator();     // Catch: UnsupportedEncodingException -> L10
    L14:
        if (r6.hasNext() == false) goto L23;
        Map.Entry<String, com.mbridge.msdk.foundation.same.net.model.a> r7 = r6.next();     // Catch: UnsupportedEncodingException -> L10
        if (r3.length() <= 0) goto L19;
        r3.append('&');     // Catch: UnsupportedEncodingException -> L10
    L19:
        r3.append(URLEncoder.encode(r7.getKey(), "UTF-8"));     // Catch: UnsupportedEncodingException -> L10
        r3.append('=');     // Catch: UnsupportedEncodingException -> L10
        r3.append(URLEncoder.encode("FILE_NAME_" + r7.getValue().d().getName(), "UTF-8"));     // Catch: UnsupportedEncodingException -> L10
    L23:
        return r3.toString();
    L10:
        e = move-exception;
        q0.b(f53924c, e.getMessage());
        goto L23
    }

    public Map<String, String> a() {
        return this.f53934b;
    }

    public void a(String r3) {
        this.f53934b.remove(r3);
        this.f53933a.remove(r3);
    }
}
