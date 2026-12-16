package com.google.android.datatransport.runtime.logging;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class Logging {
    private static String a(String r3, String r4) {
        String r5 = r3 + r4;
        if (r5.length() > 23) goto L5;
        return r5;
    L5:
        return r5.substring(0, 23);
    }

    public static void b(String r3, String r4, Object r5) {
        String r6 = e(r3);
        if (Log.isLoggable(r6, 3) == false) goto L6;
        Log.d(r6, String.format(r4, new Object[]{r5}));
        return;
    }

    public static void c(String r3, String r4, Object... r5) {
        String r6 = e(r3);
        if (Log.isLoggable(r6, 3) == false) goto L6;
        Log.d(r6, String.format(r4, r5));
        return;
    }

    public static void d(String r3, String r4, Throwable r5) {
        String r6 = e(r3);
        if (Log.isLoggable(r6, 6) == false) goto L6;
        Log.e(r6, r4, r5);
        return;
    }

    private static String e(String r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        return a("TRuntime.", r3);
    L7:
        return "TRuntime." + r3;
    }

    public static void f(String r3, String r4, Object r5) {
        String r6 = e(r3);
        if (Log.isLoggable(r6, 4) == false) goto L6;
        Log.i(r6, String.format(r4, new Object[]{r5}));
        return;
    }

    public static void g(String r3, String r4, Object r5) {
        String r6 = e(r3);
        if (Log.isLoggable(r6, 5) == false) goto L6;
        Log.w(r6, String.format(r4, new Object[]{r5}));
        return;
    }
}
