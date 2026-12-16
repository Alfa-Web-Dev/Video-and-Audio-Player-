package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zznt {
    private final Context zza;

    public zznt(Context r3) {
        Preconditions.checkNotNull(r3);
        this.zza = r3;
    }

    @MainThread
    public static final void zzi(Intent r3) {
        if (r3 != null) goto L6;
        Log.e("FA", "onRebind called with null intent");
        return;
    L6:
        Log.v("FA", "onRebind called. action: ".concat(String.valueOf(r3.getAction())));
    }

    @MainThread
    public static final boolean zzj(Intent r3) {
        if (r3 != null) goto L6;
        Log.e("FA", "onUnbind called with null intent");
        return true;
    L6:
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(r3.getAction())));
        return true;
    }

    private final void zzk(zzpg r3, Runnable r4) {
        r3.zzaW().zzj(new zzno(this, r3, r4));
    }

    @MainThread
    public final void zza() {
        Log.v("FA", this.zza.getClass().getSimpleName().concat(" is starting up."));
    }

    @MainThread
    public final void zzb() {
        Log.v("FA", this.zza.getClass().getSimpleName().concat(" is shutting down."));
    }

    @MainThread
    public final int zzc(final Intent r7, int r8, final int r9) {
        if (r7 != null) goto L6;
        Log.w("FA", "AppMeasurementService started with null intent");
        return 2;
    L6:
        Context r3 = this.zza;
        zzic r4 = zzic.zzy(r3, null, null);
        final zzgu r5 = r4.zzaV();
        String r6 = r7.getAction();
        r4.zzaU();
        r5.zzk().zzc("Local AppMeasurementService called. startId, action", Integer.valueOf(r9), r6);
        if ("com.google.android.gms.measurement.UPLOAD".equals(r6) == false) goto L9;
        Runnable r10 = new zzns(this, r9, r5, r7);
        zzk(zzpg.zza(r3), r10);
    L9:
        return 2;
    }

    @MainThread
    public final IBinder zzd(Intent r4) {
        if (r4 != null) goto L6;
        Log.e("FA", "onBind called with null intent");
        return null;
    L6:
        String r5 = r4.getAction();
        if ("com.google.android.gms.measurement.START".equals(r5) == true) goto L9;
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(r5)));
        return null;
    L9:
        return new zzjd(zzpg.zza(this.zza), null);
    }

    @TargetApi(24)
    @MainThread
    public final boolean zze(final JobParameters r7) {
        String r3 = r7.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(r3)));
        if (Objects.equals(r3, "com.google.android.gms.measurement.UPLOAD") == false) goto L6;
        String r4 = (String) Preconditions.checkNotNull(r3);
        zzpg r5 = zzpg.zza(this.zza);
        final zzgu r6 = r5.zzaV();
        r5.zzaU();
        r6.zzk().zzb("Local AppMeasurementJobService called. action", r4);
        zzk(r5, new zznq(this, r6, r7));
    L6:
        if (Objects.equals(r3, "com.google.android.gms.measurement.SCION_UPLOAD") == false) goto L10;
        String r8 = (String) Preconditions.checkNotNull(r3);
        com.google.android.gms.internal.measurement.zzfb.zza(this.zza, null).zzw(new zznr(this, r7));
        return true;
    L10:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void zzf(int r4, zzgu r5, Intent r6) {
        Context r3 = this.zza;
        zznp r7 = (zznp) r3;
        if (r7.zza(r4) == false) goto L6;
        r5.zzk().zzb("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(r4));
        zzic.zzy(r3, null, null).zzaV().zzk().zza("Completed wakeful intent.");
        r7.zzc(r6);
        return;
    }

    final /* synthetic */ void zzg(zzgu r3, JobParameters r4) {
        r3.zzk().zza("AppMeasurementJobService processed last upload request.");
        ((zznp) this.zza).zzb(r4, false);
    }

    final /* synthetic */ void zzh(JobParameters r3) {
        Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((zznp) this.zza).zzb(r3, false);
    }
}
