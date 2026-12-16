package com.google.android.gms.tasks;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzm implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzn zzb;

    zzm(zzn r3, Task r4) {
        this.zza = r4;
        Objects.requireNonNull(r3);
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzn r3 = this.zzb;
        Object r4 = r3.zzc();
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.zzd() == null) goto L9;
        r3.zzd().onSuccess(this.zza.getResult());     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }
}
