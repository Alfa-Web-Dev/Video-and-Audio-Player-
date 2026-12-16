package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrm implements zzrl {
    public static final zzkm zza = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        zza = r3.zzd("measurement.tcf.consent_fix", true);
        r3.zzd("measurement.tcf.client", true);
        r3.zzd("measurement.tcf.empty_pref_fix", true);
    }

    public zzrm() {
    }

    @Override // com.google.android.gms.internal.measurement.zzrl
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }
}
