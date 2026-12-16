package com.google.android.gms.cast.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.cast.zzdy;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzav {
    public static final Object zza = null;
    private static final Logger zze = null;

    @VisibleForTesting
    long zzb;

    @Nullable
    @VisibleForTesting
    zzat zzc;

    @Nullable
    @VisibleForTesting
    Runnable zzd;
    private final long zzf;
    private final Handler zzg;

    static {
        zze = new Logger("RequestTracker");
        zza = new Object();
    }

    public zzav(long r3) {
        this.zzf = r3;
        this.zzb = -1;
        this.zzg = new zzdy(Looper.getMainLooper());
    }

    public static /* synthetic */ void zza(zzav r5) {
        Object r3 = zza;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (r5.zzb != (-1)) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        r5.zzh(15, null);     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
    }

    private final void zzg(int r4, @Nullable Object r5, String r6) {
        zze.d(r6, new Object[0]);
        Object r7 = zza;
        monitor-enter(r7);
        zzat r3 = this.zzc;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        r3.zza(this.zzb, r4, r5);     // Catch: Throwable -> L7
    L9:
        this.zzb = -1;     // Catch: Throwable -> L7
        this.zzc = null;     // Catch: Throwable -> L7
        monitor-enter(r7);     // Catch: Throwable -> L7
        Runnable r8 = this.zzd;     // Catch: Throwable -> L15
        if (r8 != null) goto L17;
        monitor-exit(r7);     // Catch: Throwable -> L15
    L19:
        monitor-exit(r7);     // Catch: Throwable -> L7
        return;
    L17:
        this.zzg.removeCallbacks(r8);     // Catch: Throwable -> L15
        this.zzd = null;     // Catch: Throwable -> L15
        monitor-exit(r7);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    private final boolean zzh(int r5, @Nullable Object r6) {
        Object r7 = zza;
        monitor-enter(r7);
        long r3 = this.zzb;     // Catch: Throwable -> L10
        if (r3 == (-1)) goto L12;
        zzg(r5, null, String.format(Locale.ROOT, "clearing request %d", new Object[]{Long.valueOf(r3)}));     // Catch: Throwable -> L10
        monitor-exit(r7);     // Catch: Throwable -> L10
        return true;
    L12:
        monitor-exit(r7);     // Catch: Throwable -> L10
        return false;
    L10:
        th = move-exception;
        throw th;
    }

    public final void zzb(long r5, @Nullable zzat r7) {
        Object r3 = zza;
        monitor-enter(r3);
        zzat r4 = this.zzc;     // Catch: Throwable -> L19
        long r6 = this.zzb;     // Catch: Throwable -> L19
        this.zzb = r5;     // Catch: Throwable -> L19
        this.zzc = r7;     // Catch: Throwable -> L19
        monitor-exit(r3);     // Catch: Throwable -> L19
        if (r4 == null) goto L8;
        r4.zzb(r6);
    L8:
        monitor-enter(r3);
        Runnable r8 = this.zzd;     // Catch: Throwable -> L12
        if (r8 == null) goto L14;
        this.zzg.removeCallbacks(r8);     // Catch: Throwable -> L12
    L14:
        Runnable r9 = new zzau(this);     // Catch: Throwable -> L12
        this.zzd = r9;     // Catch: Throwable -> L12
        this.zzg.postDelayed(r9, this.zzf);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L19:
        th = move-exception;
        throw th;
    }

    public final boolean zzc(int r3) {
        return zzh(2002, null);
    }

    public final boolean zzd(long r6, int r8, @Nullable Object r9) {
        Object r3 = zza;
        monitor-enter(r3);
        long r4 = this.zzb;     // Catch: Throwable -> L12
        if (r4 != (-1)) goto L7;
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return false;
    L7:
        if (r4 != r6) goto L14;
        zzg(r8, r9, String.format(Locale.ROOT, "request %d completed", new Object[]{Long.valueOf(r6)}));     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        return true;
    L12:
        th = move-exception;
        throw th;
    }

    public final boolean zze() {
        Object r3 = zza;
        monitor-enter(r3);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb == (-1)) goto L7;
        boolean r4 = true;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L10
        return r4;
    L7:
        r4 = false;
        goto L8
    }

    public final boolean zzf(long r6) {
        Object r3 = zza;
        monitor-enter(r3);
        long r4 = this.zzb;     // Catch: Throwable -> L11
        boolean r5 = false;
        if (r4 != (-1)) goto L7;
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r5;
    L7:
        if (r4 != r6) goto L9;
        r5 = true;
    L11:
        th = move-exception;
        throw th;
    }
}
