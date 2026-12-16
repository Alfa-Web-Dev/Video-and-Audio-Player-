package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrg implements zzrf {
    public static final zzkm zza = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        zza = r3.zzd("measurement.client.sessions.enable_fix_background_engagement", false);
        r3.zzd("measurement.client.sessions.enable_pause_engagement_in_background", true);
        r3.zzc("measurement.id.client.sessions.enable_fix_background_engagement", 0);
    }

    public zzrg() {
    }

    @Override // com.google.android.gms.internal.measurement.zzrf
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }
}
