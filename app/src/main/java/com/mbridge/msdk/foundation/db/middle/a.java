package com.mbridge.msdk.foundation.db.middle;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.g;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.y0;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f53536a = "FrequencyDaoMiddle";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f53537b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f53538c = "FrequencyDaoMiddle";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static JSONArray f53539d;

    static {
        f53539d = new JSONArray();
    }

    private a() {
        c();
    }

    public static a b() {
        if (f53537b != null) goto L16;
        monitor-enter(a.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53537b != null) goto L11;
        f53537b = new a();     // Catch: Throwable -> L9
    L11:
        monitor-exit(a.class);     // Catch: Throwable -> L9
    L16:
        return f53537b;
    }

    private void c() {
        String r3 = (String) y0.a(c.n().d(), f53538c, f53539d.toString());     // Catch: Exception -> L6
        if (TextUtils.isEmpty(r3) == true) goto L8;
        f53539d = new JSONArray(r3);     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        q0.b(f53536a, e.getMessage());
    }

    private void d() {
    L6:
        e = move-exception;
        q0.b(f53536a, e.getMessage());
        return;
    L3:
        if (f53539d == null) goto L8;
        y0.b(c.n().d(), f53538c, f53539d.toString());     // Catch: Exception -> L6
        return;
    }

    public void a(g r9) {
        if (r9 == null) goto L10;
        JSONObject r10 = a(r9.a(), r9.c(), r9.d(), r9.f(), r9.e(), r9.b());
        if (r10 != null) goto L6;
        return;
    L6:
        if (f53539d != null) goto L8;
        f53539d = new JSONArray();
    L8:
        f53539d.put(r10);
        d();
        return;
    }

    public void a(String r8) {
        if (f53539d == null) goto L30;
        JSONArray r3 = new JSONArray();
        int r4 = 0;
    L6:
        if (r4 >= f53539d.length()) goto L19;
        JSONObject r5 = f53539d.getJSONObject(r4);     // Catch: JSONException -> L12
        if (r5 == null) goto L17;
        if (r5.optString("id", "").equals(r8) == false) goto L14;
        r5.put("impression_count", r5.optInt("impression_count", 0) + 1);     // Catch: JSONException -> L12
        r3.put(r5);     // Catch: JSONException -> L12
        goto L17
    L14:
        r3.put(r5);     // Catch: JSONException -> L12
    L17:
        r4 = r4 + 1;
    L12:
        e = move-exception;
        q0.b(f53536a, e.getMessage());
        goto L17
    L19:
        if (r3.length() <= 0) goto L21;
        f53539d = r3;
    L21:
        d();
        return;
    }

    public String[] a() {
        ArrayList r3 = new ArrayList();
        int r4 = 0;
        if (f53539d == null) goto L16;
        int r5 = 0;
    L6:
        if (r5 >= f53539d.length()) goto L16;
        JSONObject r6 = f53539d.getJSONObject(r5);     // Catch: JSONException -> L13
        if (r6 == null) goto L15;
        if (r6.optInt("fc_a") >= r6.optInt("impression_count")) goto L15;
        r3.add(r6.optString("id"));     // Catch: JSONException -> L13
    L15:
        r5 = r5 + 1;
    L13:
        e = move-exception;
        q0.b(f53536a, e.getMessage());
    L16:
        String[] r7 = new String[r3.size()];
    L18:
        if (r4 >= r3.size()) goto L20;
        r7[r4] = (String) r3.get(r4);
        r4 = r4 + 1;
        goto L18
    L20:
        return r7;
    }

    public void a(long r6) {
        if (f53539d == null) goto L19;
        JSONArray r3 = new JSONArray();
        int r4 = 0;
    L6:
        if (r4 >= f53539d.length()) goto L17;
        JSONObject r5 = f53539d.getJSONObject(r4);     // Catch: JSONException -> L13
        if (r5 == null) goto L15;
        if (r5.optInt("ts") < r6) goto L15;
        r3.put(r5);     // Catch: JSONException -> L13
    L15:
        r4 = r4 + 1;
    L13:
        e = move-exception;
        q0.b(f53536a, e.getMessage());
        goto L15
    L17:
        if (r3.length() <= 0) goto L19;
        f53539d = r3;
    L19:
        d();
    }

    private JSONObject a(String r3, int r4, int r5, long r6, int r8, int r9) {
        JSONObject r7 = new JSONObject();     // Catch: Exception -> L7
        r7.put("id", r3);     // Catch: Exception -> L5
        r7.put("fc_a", r4);     // Catch: Exception -> L5
        r7.put("fc_b", r5);     // Catch: Exception -> L5
        r7.put("ts", r6);     // Catch: Exception -> L5
        r7.put("impression_count", r8);     // Catch: Exception -> L5
        r7.put("click_count", r9);     // Catch: Exception -> L5
        return r7;
    L5:
        e = e;
    L9:
        q0.b(f53536a, e.getMessage());
        return r7;
    L7:
        e = e;
        r7 = null;
        goto L9
    }
}
