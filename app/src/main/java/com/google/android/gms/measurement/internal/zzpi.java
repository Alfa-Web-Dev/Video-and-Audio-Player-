package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzpi {
    private long zza;
    private com.google.android.gms.internal.measurement.zzib zzb;
    private String zzc;
    private Map zzd;
    private zzls zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private int zzi;

    zzpi() {
    }

    public final zzpj zza() {
        return new zzpj(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, null);
    }

    public final zzpi zzb(long r3) {
        this.zza = r3;
        return this;
    }

    public final zzpi zzc(com.google.android.gms.internal.measurement.zzib r3) {
        this.zzb = r3;
        return this;
    }

    public final zzpi zzd(String r3) {
        this.zzc = r3;
        return this;
    }

    public final zzpi zze(Map r3) {
        this.zzd = r3;
        return this;
    }

    public final zzpi zzf(zzls r3) {
        this.zze = r3;
        return this;
    }

    public final zzpi zzg(long r3) {
        this.zzf = r3;
        return this;
    }

    public final zzpi zzh(long r3) {
        this.zzg = r3;
        return this;
    }

    public final zzpi zzi(long r3) {
        this.zzh = r3;
        return this;
    }

    public final zzpi zzj(int r3) {
        this.zzi = r3;
        return this;
    }
}
