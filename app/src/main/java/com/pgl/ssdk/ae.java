package com.pgl.ssdk;

import android.content.Context;
import android.content.res.Configuration;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes5.dex */
public class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f58612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f58613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f58614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f58615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f58616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f58617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f58618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f58619h;

    static {
    }

    public static int a(Context r3) {
        Configuration r4 = r3.getResources().getConfiguration();     // Catch: Throwable -> L8
        if (r4 == null) goto L6;
        return r4.touchscreen;
    L6:
        return 666666;
    L11:
        return 666666;
    }

    private static void b(Context r3) {
        if (r3 == null) goto L9;
        new DisplayMetrics();     // Catch: Throwable -> L6
        DisplayMetrics r4 = r3.getResources().getDisplayMetrics();     // Catch: Throwable -> L6
        f58617f = (int) r4.density;     // Catch: Throwable -> L6
        f58616e = r4.densityDpi;     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    private static void c(Context r3) {
        new DisplayMetrics();     // Catch: Throwable -> L4
        DisplayMetrics r4 = r3.getResources().getDisplayMetrics();     // Catch: Throwable -> L4
        f58618g = (int) r4.xdpi;     // Catch: Throwable -> L4
        f58619h = (int) r4.ydpi;     // Catch: Throwable -> L4
        return;
    }

    private static void d(Context r3) {
        Display r4 = ((WindowManager) r3.getSystemService("window")).getDefaultDisplay();     // Catch: Throwable -> L4
        DisplayMetrics r5 = new DisplayMetrics();     // Catch: Throwable -> L4
        r4.getRealMetrics(r5);     // Catch: Throwable -> L4
        f58612a = r5.widthPixels;     // Catch: Throwable -> L4
        f58613b = r5.heightPixels;     // Catch: Throwable -> L4
        Display.Mode r6 = r4.getMode();     // Catch: Throwable -> L4
        f58614c = r6.getPhysicalWidth();     // Catch: Throwable -> L4
        f58615d = r6.getPhysicalHeight();     // Catch: Throwable -> L4
        return;
    }

    public static String e(Context r3) {
        int r4 = -1;
        if (r3 == null) goto L6;
        r4 = Settings.System.getInt(r3.getContentResolver(), "screen_brightness", -1);     // Catch: Throwable -> L7
    L6:
        return String.valueOf(r4);
    }

    public static String f(Context r3) {
        d(r3);     // Catch: Throwable -> L5
        b(r3);     // Catch: Throwable -> L5
        c(r3);     // Catch: Throwable -> L5
    L4:
        return f58616e + "[<!>]" + f58612a + "," + f58613b + "[<!>]" + f58614c + "x" + f58615d + "[<!>]";
    }
}
