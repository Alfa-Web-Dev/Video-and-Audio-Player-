package com.google.android.gms.internal.playcore_hsdp;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
final class zzh implements Serializable, zzg {
    final zzg zza;
    volatile transient boolean zzb;
    transient Object zzc;
    private final transient zzk zzd;

    zzh(zzg r3) {
        this.zzd = new zzk();
        this.zza = r3;
    }

    public final String toString() {
        if (this.zzb == false) goto L5;
        Object r3 = "<supplier that returned " + String.valueOf(this.zzc) + '>';
    L7:
        return "Suppliers.memoize(" + r3.toString() + ')';
    L5:
        r3 = this.zza;
        goto L7
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public final Object zza() {
        if (this.zzb == true) goto L18;
        zzk r3 = this.zzd;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.zzb == true) goto L13;
        Object r4 = this.zza.zza();     // Catch: Throwable -> L11
        this.zzc = r4;     // Catch: Throwable -> L11
        this.zzb = true;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r4;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L11
    L18:
        return this.zzc;
    }
}
