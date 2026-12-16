package com.google.android.gms.measurement.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhz extends zzjf {
    private static final AtomicLong zzj = null;

    @Nullable
    private zzhy zza;

    @Nullable
    private zzhy zzb;
    private final PriorityBlockingQueue zzc;
    private final BlockingQueue zzd;
    private final Thread.UncaughtExceptionHandler zze;
    private final Thread.UncaughtExceptionHandler zzf;
    private final Object zzg;
    private final Semaphore zzh;
    private volatile boolean zzi;

    static {
        zzj = new AtomicLong(Long.MIN_VALUE);
    }

    zzhz(zzic r3) {
        super(r3);
        this.zzg = new Object();
        this.zzh = new Semaphore(2);
        this.zzc = new PriorityBlockingQueue();
        this.zzd = new LinkedBlockingQueue();
        this.zze = new zzhw(this, "Thread death: Uncaught exception on worker thread");
        this.zzf = new zzhw(this, "Thread death: Uncaught exception on network thread");
    }

    static /* synthetic */ AtomicLong zzu() {
        return zzj;
    }

    private final void zzz(zzhx r4) {
        Object r3 = this.zzg;
        monitor-enter(r3);
        PriorityBlockingQueue r5 = this.zzc;     // Catch: Throwable -> L7
        r5.add(r4);     // Catch: Throwable -> L7
        zzhy r6 = this.zza;     // Catch: Throwable -> L7
        if (r6 != null) goto L9;
        zzhy r7 = new zzhy(this, "Measurement Worker", r5);     // Catch: Throwable -> L7
        this.zza = r7;     // Catch: Throwable -> L7
        r7.setUncaughtExceptionHandler(this.zze);     // Catch: Throwable -> L7
        this.zza.start();     // Catch: Throwable -> L7
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L9:
        r6.zza();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    protected final boolean zza() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzje
    public final void zzaX() {
        if (Thread.currentThread() != this.zzb) goto L6;
        return;
    L6:
        throw new IllegalStateException("Call expected from network thread");
    }

    public final void zzd() {
        if (Thread.currentThread() == this.zza) goto L6;
        return;
    L6:
        throw new IllegalStateException("Call not expected from worker thread");
    }

    public final boolean zze() {
        if (Thread.currentThread() != this.zza) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzf() {
        if (Thread.currentThread() != this.zzb) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzje
    public final void zzg() {
        if (Thread.currentThread() != this.zza) goto L6;
        return;
    L6:
        throw new IllegalStateException("Call expected from worker thread");
    }

    public final Future zzh(Callable r4) throws IllegalStateException {
        zzw();
        Preconditions.checkNotNull(r4);
        zzhx r3 = new zzhx(this, r4, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.zza) goto L5;
        zzz(r3);
        return r3;
    L5:
        if (this.zzc.isEmpty() == true) goto L7;
        this.zzu.zzaV().zze().zza("Callable skipped the worker queue.");
    L7:
        r3.run();
        return r3;
    }

    public final Future zzi(Callable r4) throws IllegalStateException {
        zzw();
        Preconditions.checkNotNull(r4);
        zzhx r3 = new zzhx(this, r4, true, "Task exception on worker thread");
        if (Thread.currentThread() != this.zza) goto L6;
        r3.run();
        return r3;
    L6:
        zzz(r3);
        return r3;
    }

    public final void zzj(Runnable r4) throws IllegalStateException {
        zzw();
        Preconditions.checkNotNull(r4);
        zzz(new zzhx(this, r4, false, "Task exception on worker thread"));
    }

    @Nullable
    final Object zzk(AtomicReference r3, long r4, String r6, Runnable r7) {
        monitor-enter(r3);
        this.zzu.zzaW().zzj(r7);     // Catch: Throwable -> L11
        r3.wait(r4);     // Catch: Throwable -> L11 InterruptedException -> L13
        monitor-exit(r3);     // Catch: Throwable -> L11
        Object r5 = r3.get();
        if (r5 != null) goto L10;
        this.zzu.zzaV().zze().zza("Timed out waiting for ".concat(r6));
    L10:
        return r5;
    L13:
        zzgs r8 = this.zzu.zzaV().zze();     // Catch: Throwable -> L11
        StringBuilder r9 = new StringBuilder(r6.length() + 24);     // Catch: Throwable -> L11
        r9.append("Interrupted waiting for ");     // Catch: Throwable -> L11
        r9.append(r6);     // Catch: Throwable -> L11
        r8.zza(r9.toString());     // Catch: Throwable -> L11
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    public final void zzl(Runnable r4) throws IllegalStateException {
        zzw();
        Preconditions.checkNotNull(r4);
        zzz(new zzhx(this, r4, true, "Task exception on worker thread"));
    }

    public final void zzm(Runnable r4) throws IllegalStateException {
        zzw();
        Preconditions.checkNotNull(r4);
        zzhx r3 = new zzhx(this, r4, false, "Task exception on network thread");
        Object r5 = this.zzg;
        monitor-enter(r5);
        BlockingQueue r6 = this.zzd;     // Catch: Throwable -> L7
        r6.add(r3);     // Catch: Throwable -> L7
        zzhy r7 = this.zzb;     // Catch: Throwable -> L7
        if (r7 != null) goto L9;
        zzhy r8 = new zzhy(this, "Measurement Network", r6);     // Catch: Throwable -> L7
        this.zzb = r8;     // Catch: Throwable -> L7
        r8.setUncaughtExceptionHandler(this.zzf);     // Catch: Throwable -> L7
        this.zzb.start();     // Catch: Throwable -> L7
    L10:
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L9:
        r7.zza();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ zzhy zzn() {
        return this.zza;
    }

    final /* synthetic */ void zzo(zzhy r3) {
        this.zza = null;
    }

    final /* synthetic */ zzhy zzp() {
        return this.zzb;
    }

    final /* synthetic */ void zzq(zzhy r3) {
        this.zzb = null;
    }

    final /* synthetic */ Object zzr() {
        return this.zzg;
    }

    final /* synthetic */ Semaphore zzs() {
        return this.zzh;
    }

    final /* synthetic */ boolean zzt() {
        return false;
    }
}
