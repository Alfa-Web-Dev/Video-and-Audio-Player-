package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqu implements zzqt {
    public static final zzkm zza = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        zza = r3.zzd("measurement.add_first_launch_logging_timestamp.service", false);
        r3.zzc("measurement.id.add_first_launch_logging_timestamp.service", 0);
    }

    public zzqu() {
    }

    @Override // com.google.android.gms.internal.measurement.zzqt
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }
}
