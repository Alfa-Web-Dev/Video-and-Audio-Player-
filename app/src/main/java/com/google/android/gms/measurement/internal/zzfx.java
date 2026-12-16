package com.google.android.gms.measurement.internal;

import androidx.annotation.GuardedBy;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfx {
    private static final Object zze = null;
    private final String zza;
    private final zzbn zzb;
    private final Object zzc;
    private final Object zzd;

    @GuardedBy("overrideLock")
    private volatile Object zzf;

    @GuardedBy("cachingLock")
    private volatile Object zzg;

    static {
        zze = new Object();
    }

    /* synthetic */ zzfx(String r3, Object r4, Object r5, zzbn r6, byte[] r7) {
        this.zzd = new Object();
        this.zzf = null;
        this.zzg = null;
        this.zza = r3;
        this.zzc = r4;
        this.zzb = r6;
    }

    public final String zza() {
        return this.zza;
    }

    public final Object zzb(Object r4) {
        Object r3 = this.zzd;
        monitor-enter(r3);
        monitor-exit(r3);     // Catch: Throwable -> L50
        if (r4 == null) goto L8;
        return r4;
    L8:
        if (zzfr.zza == null) goto L10;
        Object r5 = zze;
        monitor-enter(r5);
    L18:
        th = move-exception;
        throw th;
    L14:
        if (zzae.zza() == true) goto L16;
        monitor-exit(r5);     // Catch: Throwable -> L18
        Iterator r6 = zzfy.zzb().iterator();     // Catch: SecurityException -> L54
    L26:
        if (r6.hasNext() == false) goto L43;
        zzfx r7 = (zzfx) r6.next();     // Catch: SecurityException -> L54
        if (zzae.zza() == true) goto L42;
        Object r8 = null;
        zzbn r9 = r7.zzb;     // Catch: IllegalStateException -> L53 SecurityException -> L54
        if (r9 == null) goto L33;
        r8 = r9.zza();     // Catch: IllegalStateException -> L53 SecurityException -> L54
    L33:
        Object r10 = zze;     // Catch: SecurityException -> L54
        monitor-enter(r10);     // Catch: SecurityException -> L54
        r7.zzg = r8;     // Catch: Throwable -> L38
        monitor-exit(r10);     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;     // Catch: SecurityException -> L54
    L42:
        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");     // Catch: SecurityException -> L54
    L43:
        zzbn r11 = this.zzb;
        if (r11 == null) goto L68;
        return r11.zza();
    L68:
        return this.zzc;
    L16:
        if (this.zzg != null) goto L20;
        Object r12 = this.zzc;     // Catch: Throwable -> L18
    L21:
        monitor-exit(r5);     // Catch: Throwable -> L18
        return r12;
    L20:
        r12 = this.zzg;     // Catch: Throwable -> L18
        goto L21
    L10:
        return this.zzc;
    L50:
        th = move-exception;
        throw th;
    }
}
