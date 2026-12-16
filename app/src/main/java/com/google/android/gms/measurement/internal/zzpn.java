package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
final class zzpn {
    final String zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final Object zze;

    zzpn(String r3, String r4, String r5, long r6, Object r7) {
        Preconditions.checkNotEmpty(r3);
        Preconditions.checkNotEmpty(r5);
        Preconditions.checkNotNull(r7);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }
}
