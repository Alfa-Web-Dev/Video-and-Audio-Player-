package org.chromium.net.impl;

import android.content.Context;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public final class zzbd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f98046a = "zzbd";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static CronetLogger f98047b;

    static {
    }

    public static CronetLogger a(Context r3, CronetLogger.CronetSource r4) {
        monitor-enter(zzbd.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (f98047b != null) goto L17;
        if (Build.VERSION.SDK_INT < 30) goto L17;
        if (zzbe.b(r3, r4) == false) goto L17;
        f98047b = new org.chromium.net.internal.zzao(1);     // Catch: Throwable -> L12 Exception -> L14
    L14:
        e = move-exception;
        Log.e("cn_".concat(String.valueOf(f98046a)), "Exception creating an instance of CronetLoggerImpl", e);     // Catch: Throwable -> L12
    L17:
        if (f98047b != null) goto L19;
        f98047b = new zzek();     // Catch: Throwable -> L12
    L19:
        CronetLogger r5 = f98047b;     // Catch: Throwable -> L12
        monitor-exit(zzbd.class);     // Catch: Throwable -> L12
        return r5;
    }
}
