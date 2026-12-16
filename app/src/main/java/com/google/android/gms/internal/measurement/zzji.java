package com.google.android.gms.internal.measurement;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzji {

    @Nullable
    @GuardedBy("GservicesDelegateSupplier.class")
    private static zzjh zza;

    static {
    }

    public static synchronized void zza(zzjh r3) {
        monitor-enter(zzji.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L12;
        zza = r3;     // Catch: Throwable -> L9
        monitor-exit(zzji.class);
        return;
    L12:
        throw new IllegalStateException("init() already called");     // Catch: Throwable -> L9
    }

    public static synchronized zzjh zzb() {
        monitor-enter(zzji.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza(new zzjl());     // Catch: Throwable -> L7
    L9:
        zzjh r3 = zza;     // Catch: Throwable -> L7
        monitor-exit(zzji.class);
        return r3;
    }
}
