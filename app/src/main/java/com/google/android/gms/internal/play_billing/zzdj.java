package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
final class zzdj {
    private final zzbr zza;
    private final String zzb;
    private volatile Logger zzc;

    zzdj(Class r3) {
        this.zza = new zzbr();
        this.zzb = r3.getName();
    }

    final Logger zza() {
        Logger r3 = this.zzc;
        if (r3 == null) goto L5;
        return r3;
    L5:
        zzbr r4 = this.zza;
        monitor-enter(r4);
        Logger r5 = this.zzc;     // Catch: Throwable -> L11
        if (r5 == null) goto L13;
        monitor-exit(r4);     // Catch: Throwable -> L11
        return r5;
    L13:
        Logger r6 = Logger.getLogger(this.zzb);     // Catch: Throwable -> L11
        this.zzc = r6;     // Catch: Throwable -> L11
        monitor-exit(r4);     // Catch: Throwable -> L11
        return r6;
    L11:
        th = move-exception;
        throw th;
    }
}
