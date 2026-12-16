package com.iab.omid.library.mmadbridge.utils;

import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static String a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    public static String b() {
        return "Android";
    }

    public static String c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    public static JSONObject d() {
        JSONObject r3 = new JSONObject();
        c.a(r3, "deviceType", a());
        c.a(r3, "osVersion", c());
        c.a(r3, "os", b());
        return r3;
    }
}
