package com.bykv.vk.openvk.qam.qam.nf;

import android.text.TextUtils;
import com.bykv.vk.openvk.qam.qam.qam.qam.nf;
import com.bytedance.sdk.openadsdk.gow.lej;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f25879a = 50;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f25880b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f25881c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f25882d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static nf f25883e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f25884f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f25885g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f25886h = 8192;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f25887i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f25888j = true;

    static {
    }

    public static int a() {
        return f25882d;
    }

    public static int b() {
        return f25880b;
    }

    public static int c() {
        return f25879a;
    }

    public static boolean d(String r3) {
        if (f25884f == false) goto L9;
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.endsWith(".mp4") == false) goto L12;
        return true;
    L12:
        return false;
    L9:
        return false;
    }

    public static int e() {
        return f25886h;
    }

    public static void f() {
        nf r3 = f25883e;
        if (r3 == null) goto L6;
        r3.sh();
        return;
    }

    public static void g(nf r3) {
        f25883e = r3;
    }

    public static void h(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L13;
        return;
    L13:
        JSONObject r3 = new JSONObject(r4);     // Catch: JSONException -> L10
        boolean r5 = false;
        if (r3.optInt("check_moov", 0) != 1) goto L8;
        r5 = true;
    L8:
        f25884f = r5;     // Catch: JSONException -> L10
        f25885g = r3.optInt("new_media_source", 1);     // Catch: JSONException -> L10
        f25886h = r3.optInt("read_buffer_size_k", 8) * 1024;     // Catch: JSONException -> L10
        f25887i = r3.optBoolean("ena_glo_ca", f25887i);     // Catch: JSONException -> L10
        f25888j = r3.optBoolean("set_dep", f25888j);     // Catch: JSONException -> L10
        return;
    L10:
        e = move-exception;
        lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxg==", "duspnAKfZsmGQ9A=", "SOs5pQ+9cMKSadhTihin", 85);
    }

    public static void i(JSONObject r4) {
        if (r4 != null) goto L19;
        return;
    L19:
        f25879a = r4.optInt("splash", 50);     // Catch: Throwable -> L16
        f25880b = r4.optInt("reward", 10);     // Catch: Throwable -> L16
        f25881c = r4.optInt("brand", 10);     // Catch: Throwable -> L16
        int r5 = r4.optInt("other", 10);     // Catch: Throwable -> L16
        f25882d = r5;     // Catch: Throwable -> L16
        if (f25879a >= 0) goto L8;
        f25879a = 50;     // Catch: Throwable -> L16
    L8:
        if (f25880b >= 0) goto L11;
        f25880b = 10;     // Catch: Throwable -> L16
    L11:
        if (f25881c >= 0) goto L13;
        f25881c = 10;     // Catch: Throwable -> L16
    L13:
        if (r5 >= 0) goto L21;
        f25882d = 10;     // Catch: Throwable -> L16
        return;
    L21:
        return;
    L16:
        th = move-exception;
        lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxg==", "duspnAKfZsmGQ9A=", "SOs5tgK/YcKjRdlbhRaKO1Tg", 69);
        th.getMessage();
    }

    public static boolean j() {
        return f25888j;
    }

    public static int k() {
        return f25881c;
    }

    public static int l() {
        return f25885g;
    }

    public static boolean m() {
        return f25887i;
    }
}
