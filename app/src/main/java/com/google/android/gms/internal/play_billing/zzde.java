package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
final class zzde implements Runnable {
    final zzdk zza;
    final zzdd zzb;

    zzde(zzdk r3, zzdd r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        zzdk r3 = this.zza;
        if ((r3 instanceof zzdq) == false) goto L36;
        Throwable r4 = zzdr.zza((zzdq) r3);
        if (r4 == null) goto L36;
        this.zzb.zza(r4);
        return;
    L36:
    L18:
        e = move-exception;
        this.zzb.zza(e.getCause());
        return;
    L16:
        th = move-exception;
        this.zzb.zza(th);
        return;
    L10:
        if (r3.isDone() == false) goto L29;
        boolean r5 = false;
        Future r6 = r3;
    L34:
        Object r7 = r6.get();     // Catch: Throwable -> L22 InterruptedException -> L27
    L13:
        if (r5 == false) goto L20;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L16 ExecutionException -> L18
    L20:
        this.zzb.zzb(r7);
        return;
    L27:
        r5 = true;
        r6 = r6;
    L22:
        th = move-exception;
        if (r5 == false) goto L26;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L16 ExecutionException -> L18
    L26:
        throw th;     // Catch: Throwable -> L16 ExecutionException -> L18
    L29:
        throw new IllegalStateException(zzbo.zzb("Future was expected to be done: %s", new Object[]{r3}));     // Catch: Throwable -> L16 ExecutionException -> L18
    }

    public final String toString() {
        zzbh r3 = zzbj.zza(this);
        r3.zza(this.zzb);
        return r3.toString();
    }
}
