package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes4.dex */
final class zzog {
    private final Clock zza;
    private long zzb;

    public zzog(Clock r3) {
        Preconditions.checkNotNull(r3);
        this.zza = r3;
    }

    public final void zza() {
        this.zzb = this.zza.elapsedRealtime();
    }

    public final void zzb() {
        this.zzb = 0;
    }

    public final boolean zzc(long r5) {
        if (this.zzb != 0) goto L6;
        return true;
    L6:
        if ((this.zza.elapsedRealtime() - this.zzb) < 3600000) goto L8;
        return true;
    L8:
        return false;
    }
}
