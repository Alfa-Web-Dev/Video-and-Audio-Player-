package com.mbridge.msdk.tracker.network;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f57022a = "TrackManager_Volley";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f57023b = "com.mbridge.msdk.tracker.network.c0";

    static {
    }

    public static void a(Throwable r3, String r4, Object... r5) {
        Log.e(f57022a, a(r4, r5), r3);
    }

    public static void b(String r3, Object... r4) {
        Log.d(f57022a, a(r3, r4));
    }

    public static void c(String r3, Object... r4) {
        Log.e(f57022a, a(r3, r4));
    }

    public static void d(String r3, Object... r4) {
    }

    private static String a(String r3, Object... r4) {
        if (r4 == null) goto L5;
        r3 = String.format(Locale.US, r3, r4);
    L5:
        StackTraceElement[] r5 = new Throwable().fillInStackTrace().getStackTrace();
        int r6 = 2;
    L7:
        if (r6 >= r5.length) goto L12;
        if (r5[r6].getClassName().equals(f57023b) == false) goto L10;
        r6 = r6 + 1;
        goto L7
    L10:
        String r7 = r5[r6].getClassName();
        String r8 = r7.substring(r7.lastIndexOf(46) + 1);
        String r9 = r8.substring(r8.lastIndexOf(36) + 1) + "." + r5[r6].getMethodName();
    L14:
        return String.format(Locale.US, "[%d] %s: %s", new Object[]{Long.valueOf(Thread.currentThread().getId()), r9, r3});
    L12:
        r9 = "<unknown>";
        goto L14
    }
}
