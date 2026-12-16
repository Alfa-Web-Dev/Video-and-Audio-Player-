package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpt implements zzps {
    public static final zzkm zza = null;
    public static final zzkm zzb = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        r3.zzd("measurement.collection.event_safelist", true);
        zza = r3.zzd("measurement.service.store_null_safelist", true);
        zzb = r3.zzd("measurement.service.store_safelist", true);
    }

    public zzpt() {
    }

    @Override // com.google.android.gms.internal.measurement.zzps
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzps
    public final boolean zzb() {
        return ((Boolean) zza.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzps
    public final boolean zzc() {
        return ((Boolean) zzb.zzd()).booleanValue();
    }
}
