package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqo implements zzqn {
    public static final zzkm zza = null;
    public static final zzkm zzb = null;
    public static final zzkm zzc = null;
    public static final zzkm zzd = null;
    public static final zzkm zze = null;
    public static final zzkm zzf = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        zza = r3.zzd("measurement.test.boolean_flag", false);
        zzb = r3.zzc("measurement.test.cached_long_flag", -1);
        zzc = r3.zze("measurement.test.double_flag", -3.0d);
        zzd = r3.zzc("measurement.test.int_flag", -2);
        zze = r3.zzc("measurement.test.long_flag", -1);
        zzf = r3.zzf("measurement.test.string_flag", "---");
    }

    public zzqo() {
    }

    @Override // com.google.android.gms.internal.measurement.zzqn
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqn
    public final long zzb() {
        return ((Long) zzb.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqn
    public final double zzc() {
        return ((Double) zzc.zzd()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqn
    public final long zzd() {
        return ((Long) zzd.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqn
    public final long zze() {
        return ((Long) zze.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqn
    public final String zzf() {
        return (String) zzf.zzd();
    }
}
