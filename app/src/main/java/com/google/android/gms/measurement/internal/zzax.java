package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzax implements Runnable {
    final /* synthetic */ zzjg zza;
    final /* synthetic */ zzay zzb;

    zzax(zzay r3, zzjg r4) {
        this.zza = r4;
        Objects.requireNonNull(r3);
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjg r3 = this.zza;
        r3.zzaU();
        if (zzae.zza() == false) goto L6;
        r3.zzaW().zzj(this);
        return;
    L6:
        zzay r4 = this.zzb;
        boolean r5 = r4.zzc();
        r4.zze(0);
        if (r5 == false) goto L10;
        r4.zza();
        return;
    }
}
