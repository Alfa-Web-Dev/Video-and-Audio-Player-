package com.google.android.gms.internal.location;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.DeviceOrientation;

/* JADX INFO: loaded from: classes3.dex */
final class zzdq extends com.google.android.gms.location.zzs {

    @GuardedBy("this")
    private ListenerHolder zza;

    zzdq(ListenerHolder r3) {
        this.zza = r3;
    }

    final synchronized void zzc(ListenerHolder r3) {
        monitor-enter(this);
        ListenerHolder r4 = this.zza;     // Catch: Throwable -> L8
        if (r4 == r3) goto L10;
        r4.clear();     // Catch: Throwable -> L8
        this.zza = r3;     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.location.zzt
    public final void zzd(DeviceOrientation r3) {
        monitor-enter(this);
        ListenerHolder r4 = this.zza;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        r4.notifyListener(new zzdp(this, r3));
        return;
    L7:
        th = move-exception;
        throw th;
    }

    final synchronized void zze() {
        monitor-enter(this);
        this.zza.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
