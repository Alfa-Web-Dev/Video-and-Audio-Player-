package com.google.android.gms.internal.auth;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzdk implements Serializable, zzdj {
    final zzdj zza;
    volatile transient boolean zzb;

    @CheckForNull
    transient Object zzc;

    zzdk(zzdj r3) {
        this.zza = r3;
    }

    public final String toString() {
        if (this.zzb == false) goto L5;
        Object r3 = "<supplier that returned " + String.valueOf(this.zzc) + ">";
    L7:
        return "Suppliers.memoize(" + r3.toString() + ")";
    L5:
        r3 = this.zza;
        goto L7
    }

    @Override // com.google.android.gms.internal.auth.zzdj
    public final Object zza() {
        if (this.zzb == true) goto L17;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.zzb == true) goto L12;
        Object r3 = this.zza.zza();     // Catch: Throwable -> L10
        this.zzc = r3;     // Catch: Throwable -> L10
        this.zzb = true;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return r3;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L10
    L17:
        return this.zzc;
    }
}
