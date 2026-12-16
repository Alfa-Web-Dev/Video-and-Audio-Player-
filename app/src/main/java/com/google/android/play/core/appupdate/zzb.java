package com.google.android.play.core.appupdate;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class zzb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static zza f34259a;

    static synchronized zza a(Context r3) {
        monitor-enter(zzb.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f34259a != null) goto L9;
        zzab r4 = new zzab(null);     // Catch: Throwable -> L7
        r4.b(new zzi(com.google.android.play.core.appupdate.internal.zzz.a(r3)));     // Catch: Throwable -> L7
        f34259a = r4.a();     // Catch: Throwable -> L7
    L9:
        zza r5 = f34259a;     // Catch: Throwable -> L7
        monitor-exit(zzb.class);
        return r5;
    }
}
