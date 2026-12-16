package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.zzbr;

/* JADX INFO: loaded from: classes4.dex */
public final class zzu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static zzp f34927a;

    public static synchronized zzp a(Context r3) {
        monitor-enter(zzu.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f34927a != null) goto L9;
        zzc r4 = new zzc(null);     // Catch: Throwable -> L7
        r4.a(new zzac(zzbr.a(r3)));     // Catch: Throwable -> L7
        f34927a = r4.b();     // Catch: Throwable -> L7
    L9:
        zzp r5 = f34927a;     // Catch: Throwable -> L7
        monitor-exit(zzu.class);
        return r5;
    }
}
