package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.zznp;
import com.google.android.gms.measurement.internal.zznt;

/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementService extends Service implements zznp {
    private zznt zza;

    public AppMeasurementService() {
    }

    private final zznt zzd() {
        if (this.zza != null) goto L6;
        this.zza = new zznt(this);
    L6:
        return this.zza;
    }

    @Override // android.app.Service
    @Nullable
    @MainThread
    public IBinder onBind(@NonNull Intent r3) {
        return zzd().zzd(r3);
    }

    @Override // android.app.Service
    @MainThread
    public void onCreate() {
        super.onCreate();
        zzd().zza();
    }

    @Override // android.app.Service
    @MainThread
    public void onDestroy() {
        zzd().zzb();
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public void onRebind(@NonNull Intent r3) {
        zzd();
        zznt.zzi(r3);
    }

    @Override // android.app.Service
    @MainThread
    public int onStartCommand(@NonNull Intent r3, int r4, int r5) {
        zzd().zzc(r3, r4, r5);
        return 2;
    }

    @Override // android.app.Service
    @MainThread
    public boolean onUnbind(@NonNull Intent r3) {
        zzd();
        zznt.zzj(r3);
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.zznp
    public final boolean zza(int r3) {
        return stopSelfResult(r3);
    }

    @Override // com.google.android.gms.measurement.internal.zznp
    public final void zzb(@NonNull JobParameters r3, boolean r4) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.zznp
    public final void zzc(@NonNull Intent r3) {
        WakefulBroadcastReceiver.completeWakefulIntent(r3);
    }
}
