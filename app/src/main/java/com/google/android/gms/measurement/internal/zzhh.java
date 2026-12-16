package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.common.annotations.VisibleForTesting;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes4.dex */
final class zzhh extends zzjf {
    static final Pair zza = null;
    public zzhf zzb;
    public final zzhe zzc;
    public final zzhe zzd;
    public final zzhg zze;
    public final zzhe zzf;
    public final zzhc zzg;
    public final zzhg zzh;
    public final zzhd zzi;
    public final zzhc zzj;
    public final zzhe zzk;
    public final zzhe zzl;
    public boolean zzm;
    public final zzhc zzn;
    public final zzhc zzo;
    public final zzhe zzp;
    public final zzhg zzq;
    public final zzhg zzr;
    public final zzhe zzs;
    public final zzhd zzt;
    private SharedPreferences zzv;
    private SharedPreferences zzw;
    private String zzx;
    private boolean zzy;
    private long zzz;

    static {
        zza = new Pair("", 0L);
    }

    zzhh(zzic r6) {
        super(r6);
        this.zzf = new zzhe(this, "session_timeout", 1800000);
        this.zzg = new zzhc(this, "start_new_session", true);
        this.zzk = new zzhe(this, "last_pause_time", 0);
        this.zzl = new zzhe(this, "session_id", 0);
        this.zzh = new zzhg(this, "non_personalized_ads", null);
        this.zzi = new zzhd(this, "last_received_uri_timestamps_by_source", null);
        this.zzj = new zzhc(this, "allow_remote_dynamite", false);
        this.zzc = new zzhe(this, "first_open_time", 0);
        this.zzd = new zzhe(this, "app_install_time", 0);
        this.zze = new zzhg(this, "app_instance_id", null);
        this.zzn = new zzhc(this, "app_backgrounded", false);
        this.zzo = new zzhc(this, "deep_link_retrieval_complete", false);
        this.zzp = new zzhe(this, "deep_link_retrieval_attempts", 0);
        this.zzq = new zzhg(this, "firebase_feature_rollouts", null);
        this.zzr = new zzhg(this, "deferred_attribution_cache", null);
        this.zzs = new zzhe(this, "deferred_attribution_cache_timestamp", 0);
        this.zzt = new zzhd(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    protected final boolean zza() {
        return true;
    }

    @WorkerThread
    final Pair zzb(String r8) {
        zzg();
        if (zzl().zzo(zzjk.zza) == false) goto L23;
        zzic r3 = this.zzu;
        long r4 = r3.zzaZ().elapsedRealtime();
        String r5 = this.zzx;
        if (r5 != null) goto L7;
    L11:
        this.zzz = r4 + r3.zzc().zzl(r8, zzfy.zza);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        AdvertisingIdClient.Info r9 = AdvertisingIdClient.getAdvertisingIdInfo(r3.zzaY());     // Catch: Exception -> L15
        this.zzx = "";     // Catch: Exception -> L15
        String r6 = r9.getId();     // Catch: Exception -> L15
        if (r6 == null) goto L17;
        this.zzx = r6;     // Catch: Exception -> L15
    L17:
        this.zzy = r9.isLimitAdTrackingEnabled();     // Catch: Exception -> L15
    L20:
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.zzx, Boolean.valueOf(this.zzy));
    L15:
        e = move-exception;
        this.zzu.zzaV().zzj().zzb("Unable to get advertising id", e);
        this.zzx = "";
        goto L20
    L7:
        if (r4 >= this.zzz) goto L11;
        return new Pair(r5, Boolean.valueOf(this.zzy));
    L23:
        return new Pair("", Boolean.FALSE);
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    @EnsuresNonNull.List
    @WorkerThread
    protected final void zzba() {
        zzic r3 = this.zzu;
        SharedPreferences r4 = r3.zzaY().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.zzv = r4;
        boolean r5 = r4.getBoolean("has_been_opened", false);
        this.zzm = r5;
        if (r5 == true) goto L5;
        SharedPreferences.Editor r6 = this.zzv.edit();
        r6.putBoolean("has_been_opened", true);
        r6.apply();
    L5:
        r3.zzc();
        String r7 = "health_monitor";
        this.zzb = new zzhf(this, r7, Math.max(0, ((Long) zzfy.zzc.zzb(null)).longValue()), null);
    }

    @VisibleForTesting
    @WorkerThread
    protected final SharedPreferences zzd() {
        zzg();
        zzw();
        Preconditions.checkNotNull(this.zzv);
        return this.zzv;
    }

    @WorkerThread
    protected final SharedPreferences zze() {
        zzg();
        zzw();
        if (this.zzw != null) goto L6;
        zzic r3 = this.zzu;
        String r4 = String.valueOf(r3.zzaY().getPackageName());
        zzgs r5 = r3.zzaV().zzk();
        String r6 = r4.concat("_preferences");
        r5.zzb("Default prefs file", r6);
        this.zzw = r3.zzaY().getSharedPreferences(r6, 0);
    L6:
        return this.zzw;
    }

    final SparseArray zzf() {
        Bundle r3 = this.zzi.zza();
        int[] r4 = r3.getIntArray("uriSources");
        long[] r5 = r3.getLongArray("uriTimestamps");
        if (r4 == null) goto L16;
        if (r5 == null) goto L16;
        int r6 = r5.length;
        if (r4.length == r6) goto L10;
        this.zzu.zzaV().zzb().zza("Trigger URI source and timestamp array lengths do not match");
        return new SparseArray();
    L10:
        SparseArray r7 = new SparseArray();
        int r8 = 0;
    L12:
        if (r8 >= r4.length) goto L14;
        r7.put(r4[r8], Long.valueOf(r5[r8]));
        r8 = r8 + 1;
        goto L12
    L14:
        return r7;
    L16:
        return new SparseArray();
    }

    @WorkerThread
    final void zzh(Boolean r3) {
        zzg();
        SharedPreferences.Editor r4 = zzd().edit();
        if (r3 == null) goto L5;
        r4.putBoolean("measurement_enabled", r3.booleanValue());
    L6:
        r4.apply();
        return;
    L5:
        r4.remove("measurement_enabled");
        goto L6
    }

    @WorkerThread
    final Boolean zzi() {
        zzg();
        if (zzd().contains("measurement_enabled") == true) goto L5;
        return null;
    L5:
        return Boolean.valueOf(zzd().getBoolean("measurement_enabled", true));
    }

    @WorkerThread
    final zzaz zzj() {
        zzg();
        return zzaz.zzg(zzd().getString("dma_consent_settings", null));
    }

    @WorkerThread
    final boolean zzk(int r4) {
        return zzjl.zzu(r4, zzd().getInt("consent_source", 100));
    }

    @WorkerThread
    final zzjl zzl() {
        zzg();
        return zzjl.zzf(zzd().getString("consent_settings", "G1"), zzd().getInt("consent_source", 100));
    }

    @WorkerThread
    protected final boolean zzm(zzod r4) {
        zzg();
        String r3 = zzd().getString("stored_tcf_param", "");
        String r5 = r4.zza();
        if (r5.equals(r3) == true) goto L6;
        SharedPreferences.Editor r6 = zzd().edit();
        r6.putString("stored_tcf_param", r5);
        r6.apply();
        return true;
    L6:
        return false;
    }

    @WorkerThread
    final void zzn(boolean r4) {
        zzg();
        this.zzu.zzaV().zzk().zzb("App measurement setting deferred collection", Boolean.valueOf(r4));
        SharedPreferences.Editor r3 = zzd().edit();
        r3.putBoolean("deferred_analytics_collection", r4);
        r3.apply();
    }

    @WorkerThread
    final boolean zzo() {
        SharedPreferences r3 = this.zzv;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.contains("deferred_analytics_collection");
    }

    final boolean zzp(long r3) {
        if ((r3 - this.zzf.zza()) <= this.zzk.zza()) goto L6;
        return true;
    L6:
        return false;
    }
}
