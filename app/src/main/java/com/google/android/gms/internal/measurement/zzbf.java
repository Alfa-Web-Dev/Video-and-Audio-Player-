package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzbf implements zzbe {
    private final zzg zza;
    private final String zzb;

    public zzbf(zzg r3, String r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // com.google.android.gms.internal.measurement.zzbe
    public final zzg zza(zzao r3) {
        zzg r4 = this.zza;
        r4.zzf(this.zzb, r3);
        return r4;
    }
}
