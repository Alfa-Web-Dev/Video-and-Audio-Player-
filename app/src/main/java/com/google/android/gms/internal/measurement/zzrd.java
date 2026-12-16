package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrd implements zzrc {
    public static final zzkm zza = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        zza = r3.zzd("measurement.session_stitching_token_enabled", false);
        r3.zzd("measurement.link_sst_to_sid", true);
    }

    public zzrd() {
    }

    @Override // com.google.android.gms.internal.measurement.zzrc
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzrc
    public final boolean zzb() {
        return ((Boolean) zza.zzd()).booleanValue();
    }
}
