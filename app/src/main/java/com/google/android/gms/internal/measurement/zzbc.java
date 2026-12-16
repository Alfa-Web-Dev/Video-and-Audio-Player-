package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzbc implements zzbe {
    private final zzg zza;
    private final String zzb;

    public zzbc(zzg r3, String r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // com.google.android.gms.internal.measurement.zzbe
    public final zzg zza(zzao r3) {
        zzg r4 = this.zza.zzc();
        r4.zzg(this.zzb, r3);
        return r4;
    }
}
