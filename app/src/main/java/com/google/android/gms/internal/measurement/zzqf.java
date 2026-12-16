package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqf implements zzqe {
    public static final zzkm zza = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        r3.zzd("measurement.gbraid_campaign.gbraid.client", true);
        zza = r3.zzd("measurement.gbraid_campaign.stop_lgclid", false);
    }

    public zzqf() {
    }

    @Override // com.google.android.gms.internal.measurement.zzqe
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }
}
