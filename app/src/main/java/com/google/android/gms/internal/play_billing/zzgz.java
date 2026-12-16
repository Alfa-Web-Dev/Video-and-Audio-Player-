package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzgz {
    protected volatile zzhr zza;
    private final zzhr zzb;
    private final zzgc zzc;
    private volatile zzfp zzd;
    private volatile boolean zze;

    zzgz(zzhr r3) {
        if (r3 == null) goto L7;
        this.zza = r3;
        this.zzb = r3.zzl();
        int r4 = zzgc.zzb;
        int r5 = zzfc.zza;
        this.zzc = zzgc.zza;
        this.zzd = null;
        this.zze = false;
        return;
    L7:
        throw new IllegalArgumentException("message cannot be null");
    }

    public final boolean equals(Object r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this != r4) goto L9;
        return true;
    L9:
        if ((r4 instanceof zzgz) == false) goto L22;
        zzgz r5 = (zzgz) r4;
        if (this.zzd == null) goto L20;
        if (r5.zzd == null) goto L20;
        if (this.zzc != r5.zzc) goto L20;
        if (this.zzd.equals(r5.zzd) == false) goto L20;
        return true;
    L20:
        return zzc().equals(r5.zzc());
    L22:
        return zzc().equals(r4);
    }

    public final int hashCode() {
        return zzc().hashCode();
    }

    public final String toString() {
        return zzc().toString();
    }

    final int zza() {
        if (this.zzd == null) goto L7;
        return this.zzd.zzd();
    L7:
        return this.zza.zzn();
    }

    final zzfp zzb() {
        if (this.zzd != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.zzd == null) goto L14;
        zzfp r3 = this.zzd;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L14:
        this.zzd = this.zza.zzj();     // Catch: Throwable -> L12
        zzfp r4 = this.zzd;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r4;
    L5:
        return this.zzd;
    }

    final zzhr zzc() {
        return this.zza;
    L4:
        zzgc.zzb();
        return this.zzb;
    }
}
