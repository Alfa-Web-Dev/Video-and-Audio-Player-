package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public class zzsv {
    private static final zzrw zzb = null;
    protected volatile zztp zza;
    private volatile zzrm zzc;

    static {
        zzb = zzrw.zza;
    }

    public zzsv() {
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzsv) == true) goto L9;
        return false;
    L9:
        zzsv r4 = (zzsv) r3;
        zztp r5 = this.zza;
        zztp r6 = r4.zza;
        if (r5 != null) goto L15;
        if (r6 != null) goto L15;
        return zzb().equals(r4.zzb());
    L15:
        if (r5 == null) goto L20;
        if (r6 == null) goto L20;
        return r5.equals(r6);
    L20:
        if (r5 == null) goto L23;
        r4.zzc(r5.zzs());
        return r5.equals(r4.zza);
    L23:
        zzc(r6.zzs());
        return this.zza.equals(r6);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc == null) goto L7;
        return ((zzrj) this.zzc).zza.length;
    L7:
        if (this.zza != null) goto L9;
        return 0;
    L9:
        return this.zza.zzt();
    }

    public final zzrm zzb() {
        if (this.zzc != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.zzc == null) goto L15;
        zzrm r3 = this.zzc;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L15:
        if (this.zza != null) goto L17;
        this.zzc = zzrm.zzb;     // Catch: Throwable -> L12
    L18:
        zzrm r4 = this.zzc;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r4;
    L17:
        this.zzc = this.zza.zzq();     // Catch: Throwable -> L12
        goto L18
    L5:
        return this.zzc;
    }

    protected final void zzc(zztp r3) {
        if (this.zza != null) goto L22;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (this.zza == null) goto L20;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L20:
        this.zza = r3;     // Catch: Throwable -> L10 zzss -> L12
        this.zzc = zzrm.zzb;     // Catch: Throwable -> L10 zzss -> L12
    L13:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L12:
        this.zza = r3;     // Catch: Throwable -> L10
        this.zzc = zzrm.zzb;     // Catch: Throwable -> L10
        goto L13
    }
}
