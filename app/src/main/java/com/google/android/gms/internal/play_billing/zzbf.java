package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbf {
    private static final zzbq zza = null;

    static {
        SystemClock.elapsedRealtimeNanos();     // Catch: Throwable -> L4
        zzbq r3 = new zzbd();     // Catch: Throwable -> L4
    L5:
        zza = r3;
        return;
    L4:
        SystemClock.elapsedRealtime();
        r3 = new zzbe();
        goto L5
    }

    public static zzbq zza() {
        return zza;
    }
}
