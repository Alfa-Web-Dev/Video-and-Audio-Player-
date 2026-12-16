package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzdm implements Runnable {
    zzdp zza;

    zzdm(zzdp r3) {
        this.zza = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdp r3 = this.zza;
        if (r3 == null) goto L33;
        zzdk r4 = zzdp.zzr(r3);
        if (r4 == null) goto L29;
        this.zza = null;
        if (r4.isDone() == false) goto L30;
        r3.zzj(r4);
        return;
    L30:
        ScheduledFuture r5 = zzdp.zzt(r3);     // Catch: Throwable -> L23
        zzdp.zzu(r3, null);     // Catch: Throwable -> L23
        String r6 = "Timed out";
        if (r5 != null) goto L31;
    L19:
        r3.zzi(new zzdn(r6 + ": " + r4.toString(), null));     // Catch: Throwable -> L23
        r4.cancel(true);
        return;
    L17:
        th = move-exception;
        r3.zzi(new zzdn(r6, null));     // Catch: Throwable -> L23
        throw th;     // Catch: Throwable -> L23
    L31:
        long r7 = Math.abs(r5.getDelay(TimeUnit.MILLISECONDS));     // Catch: Throwable -> L17
        if (r7 <= 10) goto L19;
        r6 = "Timed out (timeout delayed by " + r7 + " ms after scheduled time)";     // Catch: Throwable -> L17
    L23:
        th = move-exception;
        r4.cancel(true);
        throw th;
    L29:
        return;
    }
}
