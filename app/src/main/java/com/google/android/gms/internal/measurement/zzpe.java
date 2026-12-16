package com.google.android.gms.internal.measurement;

import androidx.media3.common.C;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.webkit.ProxyConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpe implements zzpd {
    public static final zzkm zzA = null;
    public static final zzkm zzB = null;
    public static final zzkm zzC = null;
    public static final zzkm zzD = null;
    public static final zzkm zzE = null;
    public static final zzkm zzF = null;
    public static final zzkm zzG = null;
    public static final zzkm zzH = null;
    public static final zzkm zzI = null;
    public static final zzkm zzJ = null;
    public static final zzkm zzK = null;
    public static final zzkm zzL = null;
    public static final zzkm zzM = null;
    public static final zzkm zzN = null;
    public static final zzkm zzO = null;
    public static final zzkm zzP = null;
    public static final zzkm zzQ = null;
    public static final zzkm zzR = null;
    public static final zzkm zzS = null;
    public static final zzkm zzT = null;
    public static final zzkm zzU = null;
    public static final zzkm zzV = null;
    public static final zzkm zzW = null;
    public static final zzkm zzX = null;
    public static final zzkm zzY = null;
    public static final zzkm zzZ = null;
    public static final zzkm zza = null;
    public static final zzkm zzaa = null;
    public static final zzkm zzab = null;
    public static final zzkm zzac = null;
    public static final zzkm zzad = null;
    public static final zzkm zzae = null;
    public static final zzkm zzaf = null;
    public static final zzkm zzag = null;
    public static final zzkm zzah = null;
    public static final zzkm zzai = null;
    public static final zzkm zzaj = null;
    public static final zzkm zzak = null;
    public static final zzkm zzal = null;
    public static final zzkm zzam = null;
    public static final zzkm zzan = null;
    public static final zzkm zzao = null;
    public static final zzkm zzap = null;
    public static final zzkm zzaq = null;
    public static final zzkm zzar = null;
    public static final zzkm zzas = null;
    public static final zzkm zzat = null;
    public static final zzkm zzau = null;
    public static final zzkm zzav = null;
    public static final zzkm zzaw = null;
    public static final zzkm zzb = null;
    public static final zzkm zzc = null;
    public static final zzkm zzd = null;
    public static final zzkm zze = null;
    public static final zzkm zzf = null;
    public static final zzkm zzg = null;
    public static final zzkm zzh = null;
    public static final zzkm zzi = null;
    public static final zzkm zzj = null;
    public static final zzkm zzk = null;
    public static final zzkm zzl = null;
    public static final zzkm zzm = null;
    public static final zzkm zzn = null;
    public static final zzkm zzo = null;
    public static final zzkm zzp = null;
    public static final zzkm zzq = null;
    public static final zzkm zzr = null;
    public static final zzkm zzs = null;
    public static final zzkm zzt = null;
    public static final zzkm zzu = null;
    public static final zzkm zzv = null;
    public static final zzkm zzw = null;
    public static final zzkm zzx = null;
    public static final zzkm zzy = null;
    public static final zzkm zzz = null;

    static {
        zzkg r3 = new zzkg(zzkb.zza("com.google.android.gms.measurement")).zza().zzb();
        zza = r3.zzc("measurement.ad_id_cache_time", 10000);
        zzb = r3.zzc("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000);
        zzc = r3.zzd("measurement.config.bundle_for_all_apps_on_backgrounded", true);
        zzd = r3.zzc("measurement.max_bundles_per_iteration", 100);
        zze = r3.zzf("measurement.gbraid_campaign.campaign_params_triggering_info_update", "gclid,gbraid,gad_campaignid");
        zzf = r3.zzc("measurement.config.cache_time", 86400000);
        r3.zzf("measurement.log_tag", "FA");
        zzg = r3.zzf("measurement.config.url_authority", "app-measurement.com");
        zzh = r3.zzf("measurement.config.url_scheme", "https");
        zzi = r3.zzc("measurement.upload.debug_upload_interval", 1000);
        r3.zzd("measurement.config.default_flag_values", true);
        zzj = r3.zzc("measurement.session.engagement_interval", 3600000);
        zzk = r3.zzf("measurement.rb.attribution.event_params", "value|currency");
        zzl = r3.zzf("measurement.edpb.events_cached_in_no_data_mode", "_f,_v,_cmp");
        zzm = r3.zzc("measurement.upload.google_signal_max_queue_time", 605000);
        zzn = r3.zzf("measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d");
        r3.zzc("measurement.id.upload.max_conversions_per_day", 0);
        zzo = r3.zzc("measurement.lifetimevalue.max_currency_tracked", 4);
        zzp = r3.zzc("measurement.dma_consent.max_daily_dcu_realtime_events", 1);
        zzq = r3.zzc("measurement.upload.max_event_parameter_value_length", 500);
        zzr = r3.zzc("measurement.store.max_stored_events_per_app", SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US);
        zzs = r3.zzc("measurement.experiment.max_ids", 50);
        zzt = r3.zzc("measurement.audience.filter_result_max_count", 200);
        zzu = r3.zzc("measurement.upload.max_item_scoped_custom_parameters", 27);
        zzv = r3.zzc("measurement.rb.max_trigger_registrations_per_day", 1000);
        zzw = r3.zzc("measurement.rb.attribution.max_trigger_uris_queried_at_once", 0);
        zzx = r3.zzc("measurement.rb.attribution.client.min_ad_services_version", 7);
        zzy = r3.zzc("measurement.alarm_manager.minimum_interval", 60000);
        zzz = r3.zzc("measurement.upload.minimum_delay", 500);
        zzA = r3.zzc("measurement.monitoring.sample_period_millis", 86400000);
        zzB = r3.zzc("measurement.rb.attribution.notify_app_delay_millis", C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        zzC = r3.zzd("measurement.config.notify_trigger_uris_on_backgrounded", true);
        zzD = r3.zzf("measurement.rb.attribution.app_allowlist", "");
        zzE = r3.zzc("measurement.upload.realtime_upload_interval", 10000);
        zzF = r3.zzc("measurement.upload.refresh_blacklisted_config_interval", 604800000);
        r3.zzc("measurement.config.cache_time.service", 3600000);
        zzG = r3.zzc("measurement.service_client.idle_disconnect_millis", 5000);
        r3.zzf("measurement.log_tag.service", "FA-SVC");
        zzH = r3.zzc("measurement.service_client.reconnect_millis", 1000);
        r3.zzf("measurement.sgtm.app_allowlist", ProxyConfig.MATCH_ALL_SCHEMES);
        zzI = r3.zzc("measurement.sgtm.batch.long_queuing_threshold", 240000);
        zzJ = r3.zzc("measurement.sgtm.batch.retry_interval", 1800000);
        zzK = r3.zzc("measurement.sgtm.batch.retry_max_count", 10);
        zzL = r3.zzc("measurement.sgtm.batch.retry_max_wait", 21600000);
        zzM = r3.zzf("measurement.sgtm.service_upload_apps_list", "");
        zzN = r3.zzf("measurement.sgtm.upload.backoff_http_codes", "404,429,503,504");
        zzO = r3.zzc("measurement.sgtm.upload.batches_retrieval_limit", 5);
        zzP = r3.zzc("measurement.sgtm.upload.max_queued_batches", 5000);
        zzQ = r3.zzc("measurement.sgtm.upload.min_delay_after_background", 600000);
        zzR = r3.zzc("measurement.sgtm.upload.min_delay_after_broadcast", 1000);
        zzS = r3.zzc("measurement.sgtm.upload.min_delay_after_startup", 5000);
        zzT = r3.zzc("measurement.sgtm.upload.retry_interval", 600000);
        zzU = r3.zzc("measurement.sgtm.upload.retry_max_wait", 21600000);
        zzV = r3.zzc("measurement.upload.stale_data_deletion_interval", 86400000);
        zzW = r3.zzc("measurement.rb.attribution.max_retry_delay_seconds", 16);
        zzX = r3.zzc("measurement.rb.attribution.client.min_time_after_boot_seconds", 90);
        zzY = r3.zzf("measurement.rb.attribution.uri_authority", "google-analytics.com");
        zzZ = r3.zzc("measurement.rb.attribution.max_queue_time", 864000000);
        zzaa = r3.zzf("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion");
        zzab = r3.zzf("measurement.rb.attribution.query_parameters_to_remove", "");
        zzac = r3.zzf("measurement.rb.attribution.uri_scheme", "https");
        zzad = r3.zzc("measurement.sdk.attribution.cache.ttl", 604800000);
        zzae = r3.zzc("measurement.redaction.app_instance_id.ttl", 7200000);
        zzaf = r3.zzc("measurement.upload.backoff_period", 43200000);
        zzag = r3.zzc("measurement.upload.initial_upload_delay_time", 15000);
        zzah = r3.zzc("measurement.upload.interval", 3600000);
        zzai = r3.zzc("measurement.upload.max_bundle_size", 65536);
        zzaj = r3.zzc("measurement.upload.max_bundles", 100);
        zzak = r3.zzc("measurement.upload.max_conversions_per_day", 500);
        zzal = r3.zzc("measurement.upload.max_error_events_per_day", 1000);
        zzam = r3.zzc("measurement.upload.max_events_per_bundle", 1000);
        zzan = r3.zzc("measurement.upload.max_events_per_day", SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US);
        zzao = r3.zzc("measurement.upload.max_public_events_per_day", 50000);
        zzap = r3.zzc("measurement.upload.max_queue_time", 518400000);
        zzaq = r3.zzc("measurement.upload.max_realtime_events_per_day", 10);
        zzar = r3.zzc("measurement.upload.max_batch_size", 65536);
        zzas = r3.zzc("measurement.upload.retry_count", 6);
        zzat = r3.zzc("measurement.upload.retry_time", 1800000);
        zzau = r3.zzf("measurement.upload.url", "https://app-measurement.com/a");
        zzav = r3.zzc("measurement.upload.window_interval", 3600000);
        zzaw = r3.zzf("measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot");
    }

    public zzpe() {
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzA() {
        return ((Long) zzA.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzB() {
        return ((Long) zzB.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final boolean zzC() {
        return ((Boolean) zzC.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzD() {
        return (String) zzD.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzE() {
        return ((Long) zzE.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzF() {
        return ((Long) zzF.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzG() {
        return ((Long) zzG.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzH() {
        return ((Long) zzH.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzI() {
        return ((Long) zzI.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzJ() {
        return ((Long) zzJ.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzK() {
        return ((Long) zzK.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzL() {
        return ((Long) zzL.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzM() {
        return (String) zzM.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzN() {
        return (String) zzN.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzO() {
        return ((Long) zzO.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzP() {
        return ((Long) zzP.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzQ() {
        return ((Long) zzQ.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzR() {
        return ((Long) zzR.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzS() {
        return ((Long) zzS.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzT() {
        return ((Long) zzT.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzU() {
        return ((Long) zzU.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzV() {
        return ((Long) zzV.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzW() {
        return ((Long) zzW.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzX() {
        return ((Long) zzX.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzY() {
        return (String) zzY.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzZ() {
        return ((Long) zzZ.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zza() {
        return ((Long) zza.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzaa() {
        return (String) zzaa.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzab() {
        return (String) zzab.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzac() {
        return (String) zzac.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzad() {
        return ((Long) zzad.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzae() {
        return ((Long) zzae.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzaf() {
        return ((Long) zzaf.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzag() {
        return ((Long) zzag.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzah() {
        return ((Long) zzah.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzai() {
        return ((Long) zzai.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzaj() {
        return ((Long) zzaj.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzak() {
        return ((Long) zzak.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzal() {
        return ((Long) zzal.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzam() {
        return ((Long) zzam.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzan() {
        return ((Long) zzan.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzao() {
        return ((Long) zzao.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzap() {
        return ((Long) zzap.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzaq() {
        return ((Long) zzaq.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzar() {
        return ((Long) zzar.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzas() {
        return ((Long) zzas.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzat() {
        return ((Long) zzat.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzau() {
        return (String) zzau.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzav() {
        return ((Long) zzav.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzaw() {
        return (String) zzaw.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzb() {
        return ((Long) zzb.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final boolean zzc() {
        return ((Boolean) zzc.zzd()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzd() {
        return ((Long) zzd.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zze() {
        return (String) zze.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzf() {
        return ((Long) zzf.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzg() {
        return (String) zzg.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzh() {
        return (String) zzh.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzi() {
        return ((Long) zzi.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzj() {
        return ((Long) zzj.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzk() {
        return (String) zzk.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzl() {
        return (String) zzl.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzm() {
        return ((Long) zzm.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final String zzn() {
        return (String) zzn.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzo() {
        return ((Long) zzo.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzp() {
        return ((Long) zzp.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzq() {
        return ((Long) zzq.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzr() {
        return ((Long) zzr.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzs() {
        return ((Long) zzs.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzt() {
        return ((Long) zzt.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzu() {
        return ((Long) zzu.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzv() {
        return ((Long) zzv.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzw() {
        return ((Long) zzw.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzx() {
        return ((Long) zzx.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzy() {
        return ((Long) zzy.zzd()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpd
    public final long zzz() {
        return ((Long) zzz.zzd()).longValue();
    }
}
