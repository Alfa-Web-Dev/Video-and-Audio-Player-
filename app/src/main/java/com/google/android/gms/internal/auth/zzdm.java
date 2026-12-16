package com.google.android.gms.internal.auth;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzdm implements zzdj {
    private static final zzdj zza = null;
    private volatile zzdj zzb;

    @CheckForNull
    private Object zzc;

    static {
        zza = zzdl.zza;
    }

    zzdm(zzdj r3) {
        this.zzb = r3;
    }

    public final String toString() {
        Object r3 = this.zzb;
        if (r3 != zza) goto L6;
        r3 = "<supplier that returned " + String.valueOf(this.zzc) + ">";
    L6:
        return "Suppliers.memoize(" + String.valueOf(r3) + ")";
    }

    @Override // com.google.android.gms.internal.auth.zzdj
    public final Object zza() {
        zzdj r3 = this.zzb;
        zzdj r4 = zza;
        if (r3 == r4) goto L17;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.zzb == r4) goto L12;
        Object r5 = this.zzb.zza();     // Catch: Throwable -> L10
        this.zzc = r5;     // Catch: Throwable -> L10
        this.zzb = r4;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return r5;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L10
    L17:
        return this.zzc;
    }
}
