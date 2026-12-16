package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f58674a;

    public static int a(Context r3, String r4, int r5) {
        SharedPreferences r6 = a(r3);
        if (r6 != null) goto L5;
        return r5;
    L5:
        return r6.getInt(r4, r5);
    }

    public static void b(Context r3, String r4, int r5) {
        SharedPreferences r6 = a(r3);
        if (r6 == null) goto L6;
        r6.edit().putInt(r4, r5).apply();
        return;
    }

    public static long a(Context r3, String r4, long r5) {
        SharedPreferences r6 = a(r3);
        if (r6 != null) goto L5;
        return r5;
    L5:
        return r6.getLong(r4, r5);
    }

    public static void b(Context r3, String r4, long r5) {
        SharedPreferences r6 = a(r3);
        if (r6 == null) goto L6;
        r6.edit().putLong(r4, r5).apply();
        return;
    }

    public static SharedPreferences a(Context r3) {
        if (f58674a != null) goto L6;
        f58674a = r3.getSharedPreferences("ss_config", 0);
    L6:
        return f58674a;
    }

    public static void b(Context r3, String r4, String r5) {
        SharedPreferences r6 = a(r3);
        if (r6 == null) goto L6;
        r6.edit().putString(r4, r5).apply();
        return;
    }

    public static String a(Context r3, String r4) {
        return a(r3, r4, "");
    }

    public static String a(Context r3, String r4, String r5) {
        SharedPreferences r6 = a(r3);
        if (r6 != null) goto L5;
        return r5;
    L5:
        return r6.getString(r4, r5);
    }
}
