package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpk implements zzpj {
    public static final zzkm zza = null;
    public static final zzkm zzb = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        r3.zzd("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        r3.zzd("measurement.set_default_event_parameters_with_backfill.service", true);
        r3.zzc("measurement.id.set_default_event_parameters.fix_service_request_ordering", 0);
        zza = r3.zzd("measurement.set_default_event_parameters.fix_app_update_logging", true);
        zzb = r3.zzd("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        r3.zzd("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }

    public zzpk() {
    }

    @Override // com.google.android.gms.internal.measurement.zzpj
    public final boolean zza() {
        return ((Boolean) zza.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpj
    public final boolean zzb() {
        return ((Boolean) zzb.zzd()).booleanValue();
    }
}
