package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzk implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzl zzb;

    zzk(zzl r3, Task r4) {
        this.zza = r4;
        Objects.requireNonNull(r3);
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzl r3 = this.zzb;
        Object r4 = r3.zzc();
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.zzd() == null) goto L9;
        r3.zzd().onFailure((Exception) Preconditions.checkNotNull(this.zza.getException()));     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }
}
