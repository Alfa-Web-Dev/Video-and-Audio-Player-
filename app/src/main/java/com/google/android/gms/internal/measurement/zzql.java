package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzql implements zzqk {
    public static final zzkm zza = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        r3.zzd("measurement.sdk.collection.enable_extend_user_property_size", true);
        zza = r3.zzd("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        r3.zzc("measurement.id.sdk.collection.last_deep_link_referrer2", 0);
    }

    public zzql() {
    }

    @Override // com.google.android.gms.internal.measurement.zzqk
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }
}
