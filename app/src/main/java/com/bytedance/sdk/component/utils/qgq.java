package com.bytedance.sdk.component.utils;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    private static HandlerThread nf;
    public static volatile boolean qam;

    public static void qam(HandlerThread r3) {
        nf = r3;
    }

    public static HandlerThread qam(String r3) {
        return qam(r3, 0);
    }

    public static HandlerThread qam(final String r3, final int r4) {
        if (qam == true) goto L5;
        HandlerThread r5 = new AnonymousClass1(r3, r4);     // Catch: Throwable -> L8
        r5.start();     // Catch: Throwable -> L8
        return r5;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "c+8jkQ+5e/OIWNJciCS0IVf9", "SO8rkCCubMaUT/9cghWsLUnaJYcGvW0=", 41);
        vpf.qam("HandlerThreadUtils", "new handlerThread error", th);
        return nf;
    L5:
        return nf;
    }
}
