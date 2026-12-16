package com.google.android.gms.internal.appset;

import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: classes3.dex */
final class zzj implements Runnable {
    final /* synthetic */ zzl zza;

    /* synthetic */ zzj(zzl r3, zzi r4) {
        this.zza = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long r3 = this.zza.zza();
        if (r3 != (-1)) goto L5;
        return;
    L5:
        if (DefaultClock.getInstance().currentTimeMillis() <= r3) goto L9;
        zzl.zze(zzl.zzb(this.zza));
        return;
    }
}
