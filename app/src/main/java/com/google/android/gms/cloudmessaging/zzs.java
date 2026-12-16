package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzs {
    final int zza;
    final TaskCompletionSource zzb;
    final int zzc;
    final Bundle zzd;

    zzs(int r3, int r4, Bundle r5) {
        this.zzb = new TaskCompletionSource();
        this.zza = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    public final String toString() {
        return "Request { what=" + this.zzc + " id=" + this.zza + " oneWay=" + zzb() + "}";
    }

    abstract void zza(Bundle r3);

    abstract boolean zzb();

    final void zzc(zzt r6) {
        if (Log.isLoggable("MessengerIpcClient", 3) == false) goto L5;
        Log.d("MessengerIpcClient", "Failing " + toString() + " with " + r6.toString());
    L5:
        this.zzb.setException(r6);
    }

    final void zzd(Object r6) {
        if (Log.isLoggable("MessengerIpcClient", 3) == false) goto L5;
        Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(r6));
    L5:
        this.zzb.setResult(r6);
    }
}
