package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.zzhl;

/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements zzhl.zza {
    private zzhl zza;

    public AppMeasurementReceiver() {
    }

    @NonNull
    public BroadcastReceiver.PendingResult doGoAsync() {
        return goAsync();
    }

    @Override // com.google.android.gms.measurement.internal.zzhl.zza
    @MainThread
    public void doStartService(@NonNull Context r3, @NonNull Intent r4) {
        WakefulBroadcastReceiver.startWakefulService(r3, r4);
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public void onReceive(@NonNull Context r3, @NonNull Intent r4) {
        if (this.zza != null) goto L5;
        this.zza = new zzhl(this);
    L5:
        this.zza.zza(r3, r4);
    }
}
