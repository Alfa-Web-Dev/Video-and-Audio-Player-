package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqr implements zzqq {
    public static final zzkm zza = null;
    public static final zzkm zzb = null;
    public static final zzkm zzc = null;
    public static final zzkm zzd = null;
    public static final zzkm zze = null;
    public static final zzkm zzf = null;
    public static final zzkm zzg = null;
    public static final zzkm zzh = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        r3.zzd("measurement.rb.attribution.ad_campaign_info", true);
        r3.zzd("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        zza = r3.zzd("measurement.rb.attribution.client2", true);
        zzb = r3.zzd("measurement.rb.attribution.followup1.service", false);
        r3.zzd("measurement.rb.attribution.client.get_trigger_uris_async", true);
        zzc = r3.zzd("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        r3.zzd("measurement.rb.attribution.index_out_of_bounds_fix", true);
        zzd = r3.zzd("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        zze = r3.zzd("measurement.rb.attribution.retry_disposition", false);
        zzf = r3.zzd("measurement.rb.attribution.service", true);
        zzg = r3.zzd("measurement.rb.attribution.enable_trigger_redaction", true);
        zzh = r3.zzd("measurement.rb.attribution.uuid_generation", true);
        r3.zzc("measurement.id.rb.attribution.retry_disposition", 0);
        r3.zzd("measurement.rb.attribution.improved_retry", true);
    }

    public zzqr() {
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zzb() {
        return ((Boolean) zza.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zzc() {
        return ((Boolean) zzb.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zzd() {
        return ((Boolean) zzc.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zze() {
        return ((Boolean) zzd.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zzf() {
        return ((Boolean) zze.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zzg() {
        return ((Boolean) zzf.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zzh() {
        return ((Boolean) zzg.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzqq
    public final boolean zzi() {
        return ((Boolean) zzh.zzd()).booleanValue();
    }
}
