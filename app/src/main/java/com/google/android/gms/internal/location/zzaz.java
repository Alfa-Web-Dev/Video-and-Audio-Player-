package com.google.android.gms.internal.location;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.api.internal.ListenerHolder;

/* JADX INFO: loaded from: classes3.dex */
final class zzaz implements zzdr {

    @GuardedBy("this")
    private ListenerHolder zza;

    zzaz(ListenerHolder r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final synchronized ListenerHolder zza() {
        monitor-enter(this);
        ListenerHolder r3 = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.location.zzdr
    public final synchronized void zzb(ListenerHolder r3) {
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

    @Override // com.google.android.gms.internal.location.zzdr
    public final void zzc() {
    }
}
