package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpn implements zzpm {
    public static final zzkm zza = null;
    public static final zzkm zzb = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        zza = r3.zzd("measurement.set_default_event_parameters_propagate_clear.client.dev", true);
        zzb = r3.zzd("measurement.set_default_event_parameters_propagate_clear.service", true);
    }

    public zzpn() {
    }

    @Override // com.google.android.gms.internal.measurement.zzpm
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpm
    public final boolean zzb() {
        return ((Boolean) zzb.zzd()).booleanValue();
    }
}
