package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@WorkerThread
final class zzgx implements Runnable {
    private final zzgw zza;
    private final int zzb;
    private final Throwable zzc;
    private final byte[] zzd;
    private final String zze;
    private final Map zzf;

    /* synthetic */ zzgx(String r3, zzgw r4, int r5, Throwable r6, byte[] r7, Map r8, byte[] r9) {
        Preconditions.checkNotNull(r4);
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r3;
        this.zzf = r8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza(this.zze, this.zzb, this.zzc, this.zzd, this.zzf);
    }
}
