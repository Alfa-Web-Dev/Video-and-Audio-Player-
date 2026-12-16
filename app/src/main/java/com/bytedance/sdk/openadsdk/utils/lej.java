package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    public static int qam = -1;

    static {
    }

    public static int qam(Context r3, int r4, int r5) {
        int r6 = qam(r3, r5);
        if (r6 == (-1)) goto L5;
        int r7 = Math.min(90, Math.round(r6 * 0.15f));
        if (r4 <= 655) goto L10;
        int r8 = Math.round((r4 / 728.0f) * 90.0f);
    L20:
        return Math.max(Math.min(r8, r7), 50);
    L10:
        if (r4 <= 632) goto L13;
        r8 = 81;
        goto L20
    L13:
        if (r4 <= 526) goto L16;
        r8 = Math.round((r4 / 468.0f) * 60.0f);
        goto L20
    L16:
        if (r4 <= 432) goto L18;
        r8 = 68;
        goto L20
    L18:
        r8 = Math.round((r4 / 320.0f) * 50.0f);
        goto L20
    L5:
        return qam;
    }

    public static int qam(Context r3, int r4) {
        if (r3 == null) goto L24;
    L20:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoshRe1f8KiS9lTiQOTIUHrGIEKsHo=", "XOs5pgCubMKOYtJUixm0HFTKPQ==", 58);
        return qam;
    L4:
        if (r3.getApplicationContext() == null) goto L6;
        r3 = r3.getApplicationContext();     // Catch: Throwable -> L20
    L6:
        Resources r5 = r3.getResources();     // Catch: Throwable -> L20
        if (r5 == null) goto L24;
        DisplayMetrics r6 = r5.getDisplayMetrics();     // Catch: Throwable -> L20
        if (r6 == null) goto L24;
        Configuration r7 = r5.getConfiguration();     // Catch: Throwable -> L20
        if (r7 == null) goto L24;
        int r8 = r7.orientation;     // Catch: Throwable -> L20
        if (r4 != 0) goto L15;
        r4 = r8;
    L15:
        if (r4 != r8) goto L19;
        return Math.round(r6.heightPixels / r6.density);
    L19:
        return Math.round(r6.widthPixels / r6.density);
    L24:
        return qam;
    }
}
