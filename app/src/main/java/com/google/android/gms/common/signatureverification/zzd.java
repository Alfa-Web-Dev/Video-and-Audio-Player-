package com.google.android.gms.common.signatureverification;

import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd {

    @GuardedBy("Loader.class")
    private static SignatureVerificationConfiguration zza;

    static {
    }

    public static synchronized void zza(SignatureVerificationConfiguration r3) {
        monitor-enter(zzd.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L12;
        zza = r3;     // Catch: Throwable -> L9
        monitor-exit(zzd.class);
        return;
    L12:
        throw new IllegalStateException("Redundantly setting SignatureVerificationConfiguration");     // Catch: Throwable -> L9
    }

    static /* synthetic */ SignatureVerificationConfiguration zzb() {
        return zzc();
    }

    private static synchronized SignatureVerificationConfiguration zzc() {
        monitor-enter(zzd.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza(new zzb());     // Catch: Throwable -> L7
    L9:
        SignatureVerificationConfiguration r3 = zza;     // Catch: Throwable -> L7
        monitor-exit(zzd.class);
        return r3;
    }
}
