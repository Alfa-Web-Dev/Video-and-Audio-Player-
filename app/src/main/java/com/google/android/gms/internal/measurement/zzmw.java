package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public class zzmw {
    protected volatile zznm zza;
    private volatile zzlh zzb;
    private volatile boolean zzc;

    public zzmw() {
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzmw) == true) goto L9;
        return false;
    L9:
        zzmw r4 = (zzmw) r3;
        zznm r5 = this.zza;
        zznm r6 = r4.zza;
        if (r5 != null) goto L15;
        if (r6 != null) goto L15;
        return zzc().equals(r4.zzc());
    L15:
        if (r5 == null) goto L20;
        if (r6 == null) goto L20;
        return r5.equals(r6);
    L20:
        if (r5 == null) goto L23;
        r4.zzd(r5.zzcE());
        return r5.equals(r4.zza);
    L23:
        zzd(r6.zzcE());
        return this.zza.equals(r6);
    }

    public int hashCode() {
        return 1;
    }

    public final zznm zza(zznm r3) {
        zznm r4 = this.zza;
        this.zzb = null;
        this.zza = r3;
        return r4;
    }

    public final int zzb() {
        if (this.zzb == null) goto L7;
        return ((zzlg) this.zzb).zza.length;
    L7:
        if (this.zza != null) goto L9;
        return 0;
    L9:
        return this.zza.zzcn();
    }

    public final zzlh zzc() {
        if (this.zzb != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.zzb == null) goto L15;
        zzlh r3 = this.zzb;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L15:
        if (this.zza != null) goto L17;
        this.zzb = zzlh.zzb;     // Catch: Throwable -> L12
    L18:
        zzlh r4 = this.zzb;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r4;
    L17:
        this.zzb = this.zza.zzcb();     // Catch: Throwable -> L12
        goto L18
    L5:
        return this.zzb;
    }

    protected final void zzd(zznm r3) {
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
        this.zza = r3;     // Catch: Throwable -> L10 zzmr -> L14
        this.zzb = zzlh.zzb;     // Catch: Throwable -> L10 zzmr -> L14
    L16:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L15:
        this.zzc = true;     // Catch: Throwable -> L10
        this.zza = r3;     // Catch: Throwable -> L10
        this.zzb = zzlh.zzb;     // Catch: Throwable -> L10
        goto L16
    }
}
