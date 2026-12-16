package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public class zzra {
    protected volatile zzrq zza;
    private volatile zzpm zzb;
    private volatile boolean zzc;

    public zzra() {
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzra) == true) goto L9;
        return false;
    L9:
        zzra r4 = (zzra) r3;
        zzrq r5 = this.zza;
        zzrq r6 = r4.zza;
        if (r5 != null) goto L15;
        if (r6 != null) goto L15;
        return zzb().equals(r4.zzb());
    L15:
        if (r5 == null) goto L20;
        if (r6 == null) goto L20;
        return r5.equals(r6);
    L20:
        if (r5 == null) goto L23;
        r4.zzd(r5.zzl());
        return r5.equals(r4.zza);
    L23:
        zzd(r6.zzl());
        return this.zza.equals(r6);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb == null) goto L7;
        return ((zzpk) this.zzb).zza.length;
    L7:
        if (this.zza != null) goto L9;
        return 0;
    L9:
        return this.zza.zzn();
    }

    public final zzpm zzb() {
        if (this.zzb != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.zzb == null) goto L15;
        zzpm r3 = this.zzb;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L15:
        if (this.zza != null) goto L17;
        this.zzb = zzpm.zzb;     // Catch: Throwable -> L12
    L18:
        zzpm r4 = this.zzb;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r4;
    L17:
        this.zzb = this.zza.zzk();     // Catch: Throwable -> L12
        goto L18
    L5:
        return this.zzb;
    }

    public final zzrq zzc(zzrq r3) {
        zzrq r4 = this.zza;
        this.zzb = null;
        this.zza = r3;
        return r4;
    }

    protected final void zzd(zzrq r3) {
        if (this.zza != null) goto L23;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (this.zza == null) goto L20;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L20:
        this.zza = r3;     // Catch: Throwable -> L10 zzqu -> L14
        this.zzb = zzpm.zzb;     // Catch: Throwable -> L10 zzqu -> L14
    L16:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L15:
        this.zzc = true;     // Catch: Throwable -> L10
        this.zza = r3;     // Catch: Throwable -> L10
        this.zzb = zzpm.zzb;     // Catch: Throwable -> L10
        goto L16
    }
}
