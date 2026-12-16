package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgs {
    final /* synthetic */ zzgu zza;
    private final int zzb;
    private final boolean zzc;
    private final boolean zzd;

    zzgs(zzgu r3, int r4, boolean r5, boolean r6) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    public final void zza(String r9) {
        this.zza.zzm(this.zzb, this.zzc, this.zzd, r9, null, null, null);
    }

    public final void zzb(String r9, Object r10) {
        this.zza.zzm(this.zzb, this.zzc, this.zzd, r9, r10, null, null);
    }

    public final void zzc(String r9, Object r10, Object r11) {
        this.zza.zzm(this.zzb, this.zzc, this.zzd, r9, r10, r11, null);
    }

    public final void zzd(String r9, Object r10, Object r11, Object r12) {
        this.zza.zzm(this.zzb, this.zzc, this.zzd, r9, r10, r11, r12);
    }
}
