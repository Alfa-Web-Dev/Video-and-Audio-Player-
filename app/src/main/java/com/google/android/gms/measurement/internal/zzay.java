package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzay {
    private static volatile Handler zzb;
    private final zzjg zza;
    private final Runnable zzc;
    private volatile long zzd;

    zzay(zzjg r3) {
        Preconditions.checkNotNull(r3);
        this.zza = r3;
        this.zzc = new zzax(this, r3);
    }

    private final Handler zzf() {
        if (zzb == null) goto L7;
        return zzb;
    L7:
        monitor-enter(zzay.class);
    L11:
        th = move-exception;
        throw th;
    L9:
        if (zzb != null) goto L13;
        zzb = new com.google.android.gms.internal.measurement.zzcn(this.zza.zzaY().getMainLooper());     // Catch: Throwable -> L11
    L13:
        Handler r3 = zzb;     // Catch: Throwable -> L11
        monitor-exit(zzay.class);     // Catch: Throwable -> L11
        return r3;
    }

    public abstract void zza();

    public final void zzb(long r4) {
        zzd();
        if (r4 < 0) goto L8;
        zzjg r3 = this.zza;
        this.zzd = r3.zzaZ().currentTimeMillis();
        if (zzf().postDelayed(this.zzc, r4) == true) goto L9;
        r3.zzaV().zzb().zzb("Failed to schedule delayed post. time", Long.valueOf(r4));
        return;
    L9:
        return;
    }

    public final boolean zzc() {
        if (this.zzd == 0) goto L6;
        return true;
    L6:
        return false;
    }

    final void zzd() {
        this.zzd = 0;
        zzf().removeCallbacks(this.zzc);
    }

    final /* synthetic */ void zze(long r3) {
        this.zzd = 0;
    }
}
