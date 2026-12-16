package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqi implements zzqh {
    public static final zzkm zza = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        r3.zzd("measurement.gmscore_feature_tracking", true);
        zza = r3.zzd("measurement.gmscore_client_telemetry", false);
    }

    public zzqi() {
    }

    @Override // com.google.android.gms.internal.measurement.zzqh
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }
}
