package com.example.game_lib;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class GameAppThemePrefrences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f30824a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static HashMap f30825b;

    static {
    }

    public static boolean a(Context r3, String r4) {
        if (r3 == null) goto L8;
        SharedPreferences r5 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r5.contains(r4) == false) goto L8;
        return r5.getBoolean(r4, false);
    L8:
        return false;
    }

    public static double b(Context r4, String r5) {
        if (r4 == null) goto L8;
        SharedPreferences r6 = r4.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r5) == false) goto L8;
        return Double.longBitsToDouble(r6.getLong(r5, Double.doubleToRawLongBits(0.0d)));
    L8:
        return 0.0d;
    }

    public static int c(Context r3, String r4, int r5) {
        if (r3 == null) goto L7;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == false) goto L7;
        return r6.getInt(r4, 0);
    L7:
        return r5;
    }

    public static String d(Context r3, String r4, String r5) {
        if (r3 == null) goto L7;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == false) goto L7;
        return r6.getString(r4, r5);
    L7:
        return r5;
    }

    public static void e(Context r3, String r4, boolean r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putBoolean(r4, r5);
        r6.apply();
        return;
    }

    public static void f(Context r3, String r4, double r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putLong(r4, Double.doubleToRawLongBits(r5));
        Log.d("revenue_track", "SetDoubleSharedPreference: ");
        r6.apply();
        return;
    }

    public static void g(Context r3, String r4, int r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putInt(r4, r5);
        r6.apply();
        return;
    }

    public static void h(Context r3, String r4, String r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putString(r4, r5);
        r6.apply();
        return;
    }

    public static HashMap i() {
        if (f30825b != null) goto L6;
        f30825b = new HashMap();
    L6:
        return f30825b;
    }
}
