package com.google.android.gms.internal.playcore_hsdp;

/* JADX INFO: loaded from: classes3.dex */
final class zzi implements zzg {
    private final zzk zza;
    private volatile zzg zzb;
    private Object zzc;

    zzi(zzg r3) {
        this.zza = new zzk();
        this.zzb = r3;
    }

    public final String toString() {
        Object r3 = this.zzb;
        if (r3 != null) goto L6;
        r3 = "<supplier that returned " + String.valueOf(this.zzc) + '>';
    L6:
        return "Suppliers.memoize(" + r3.toString() + ')';
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public final Object zza() {
        if (this.zzb == null) goto L18;
        zzk r3 = this.zza;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.zzb == null) goto L13;
        Object r4 = this.zzb.zza();     // Catch: Throwable -> L11
        this.zzc = r4;     // Catch: Throwable -> L11
        this.zzb = null;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r4;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L11
    L18:
        return this.zzc;
    }
}
