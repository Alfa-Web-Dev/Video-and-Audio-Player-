package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class zzx implements Runnable {
    final /* synthetic */ zzw zza;
    final /* synthetic */ Callable zzb;

    zzx(zzw r3, Callable r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza(this.zzb.call());     // Catch: Throwable -> L4 Exception -> L6
        return;
    L6:
        e = move-exception;
        this.zza.zzc(e);
        return;
    L4:
        th = move-exception;
        this.zza.zzc(new RuntimeException(th));
    }
}
