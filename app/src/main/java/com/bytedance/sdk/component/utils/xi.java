package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class xi {
    private static volatile Handler qam;

    public xi() {
    }

    public static Handler nf() {
        if (qam != null) goto L16;
        monitor-enter(xi.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L9
    L11:
        monitor-exit(xi.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public static Handler qam() {
        return com.bytedance.sdk.component.xi.qam.qam.qam().nf();
    }
}
