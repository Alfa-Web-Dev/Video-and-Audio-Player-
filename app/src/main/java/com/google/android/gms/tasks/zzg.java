package com.google.android.gms.tasks;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzg implements Runnable {
    final /* synthetic */ zzh zza;

    zzg(zzh r3) {
        Objects.requireNonNull(r3);
        this.zza = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzh r3 = this.zza;
        Object r4 = r3.zzc();
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.zzd() == null) goto L9;
        r3.zzd().onCanceled();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }
}
