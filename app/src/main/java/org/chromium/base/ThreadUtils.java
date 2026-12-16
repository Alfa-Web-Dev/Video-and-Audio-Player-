package org.chromium.base;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes7.dex */
public final class ThreadUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f97632a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Handler f97633b;

    static {
        f97632a = new Object();
    }

    public static Handler a() {
        if (f97633b != null) goto L16;
        Looper r3 = Looper.getMainLooper();
        Object r4 = f97632a;
        monitor-enter(r4);
    L10:
        th = move-exception;
        throw th;
    L8:
        if (f97633b != null) goto L13;
        f97633b = new Handler(r3);     // Catch: Throwable -> L10
        TraceEvent.h();     // Catch: Throwable -> L10
    L14:
        monitor-exit(r4);     // Catch: Throwable -> L10
        goto L16
    L13:
        if (f97633b.getLooper() == r3) goto L14;
        throw new RuntimeException("UI thread looper is already set to " + String.valueOf(f97633b.getLooper()) + " (Main thread looper is " + String.valueOf(Looper.getMainLooper()) + "), cannot set to new looper " + String.valueOf(r3));     // Catch: Throwable -> L10
    L16:
        return f97633b;
    }
}
