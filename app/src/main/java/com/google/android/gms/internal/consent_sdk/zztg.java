package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zztg implements zztk {
    private static final Object zza = null;
    private volatile zztk zzb;
    private volatile Object zzc;

    static {
        zza = new Object();
    }

    private zztg(zztk r3) {
        this.zzc = zza;
        this.zzb = r3;
    }

    public static zztk zza(zztk r3) {
        if ((r3 instanceof zztg) == false) goto L6;
        return r3;
    L6:
        return new zztg(r3);
    }

    private final synchronized Object zzc() {
        monitor-enter(this);
        Object r3 = this.zzc;     // Catch: Throwable -> L11
        Object r4 = zza;     // Catch: Throwable -> L11
        if (r3 != r4) goto L16;
        Object r5 = this.zzb.zzb();     // Catch: Throwable -> L11
        Object r6 = this.zzc;     // Catch: Throwable -> L11
        if (r6 == r4) goto L13;
        if (r6 == r5) goto L13;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r6 + " & " + r5 + ". This is likely due to a circular dependency.");     // Catch: Throwable -> L11
    L13:
        this.zzc = r5;     // Catch: Throwable -> L11
        this.zzb = null;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r5;
    L16:
        monitor-exit(this);
        return r3;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final Object zzb() {
        Object r3 = this.zzc;
        if (r3 == zza) goto L5;
        return r3;
    L5:
        return zzc();
    }
}
