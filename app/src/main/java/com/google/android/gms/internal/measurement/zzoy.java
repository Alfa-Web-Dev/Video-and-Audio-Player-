package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoy implements zzox {
    public static final zzkm zza = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        zza = r3.zzd("measurement.service.ad_impression.convert_value_to_double", true);
        r3.zzd("measurement.service.separate_public_internal_event_blacklisting", true);
        r3.zzd("measurement.service.ad_impression", true);
    }

    public zzoy() {
    }

    @Override // com.google.android.gms.internal.measurement.zzox
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }
}
