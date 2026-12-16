package com.google.android.gms.internal.cast;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzqo extends AtomicReference implements Runnable {
    private static final Runnable zza = null;
    private static final Runnable zzb = null;

    static {
        zza = new zzqn(null);
        zzb = new zzqn(null);
    }

    zzqo() {
    }

    private final void zzg(Thread r8) {
        Runnable r3 = (Runnable) get();
        zzql r4 = null;
        boolean r5 = false;
        int r6 = 0;
    L4:
        if ((r3 instanceof zzql) == false) goto L6;
        r4 = (zzql) r3;
    L12:
        r6 = r6 + 1;
        if (r6 <= 1000) goto L24;
        Runnable r7 = zzb;
        if (r3 == r7) goto L19;
        if (compareAndSet(r3, r7) == true) goto L19;
    L25:
        r3 = (Runnable) get();
    L19:
        if (Thread.interrupted() == true) goto L21;
        if (r5 == true) goto L21;
        r5 = false;
    L23:
        LockSupport.park(r4);
    L21:
        r5 = true;
        goto L23
    L24:
        Thread.yield();
        goto L25
    L6:
        if (r3 == zzb) goto L12;
        if (r5 == false) goto L30;
        r8.interrupt();
        return;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread r3 = Thread.currentThread();
        Object r4 = null;
        if (compareAndSet(null, r3) == false) goto L38;
        boolean r5 = zzf();
        if (r5 == true) goto L28;
        r4 = zza();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
    L14:
        th = move-exception;
        if (compareAndSet(r3, zza) == true) goto L25;
        zzg(r3);
    L25:
        zzd(null);
        throw th;
    L11:
        if ((th instanceof InterruptedException) == false) goto L17;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L14
    L17:
        if (compareAndSet(r3, zza) == true) goto L19;
        zzg(r3);
    L19:
        zzc(th);
        return;
    L28:
        if (compareAndSet(r3, zza) == true) goto L30;
        zzg(r3);
    L30:
        if (r5 == true) goto L37;
        zzd(r4);
        return;
    L37:
        return;
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        Runnable r3 = (Runnable) get();
        if (r3 != zza) goto L6;
        String r4 = "running=[DONE]";
    L13:
        return r4 + ", " + zzb();
    L6:
        if ((r3 instanceof zzql) == false) goto L9;
        r4 = "running=[INTERRUPTED]";
        goto L13
    L9:
        if ((r3 instanceof Thread) == false) goto L11;
        r4 = "running=[RUNNING ON " + ((Thread) r3).getName() + "]";
        goto L13
    L11:
        r4 = "running=[NOT STARTED YET]";
        goto L13
    }

    abstract Object zza() throws Exception;

    abstract String zzb();

    abstract void zzc(Throwable r3);

    abstract void zzd(Object r3);

    final void zze() {
        Runnable r3 = (Runnable) get();
        if ((r3 instanceof Thread) == false) goto L17;
        zzql r4 = new zzql(this, null);
        zzql.zza(r4, Thread.currentThread());
        if (compareAndSet(r3, r4) == false) goto L20;
        Thread r5 = (Thread) r3;     // Catch: Throwable -> L11
        r5.interrupt();     // Catch: Throwable -> L11
        if (((Runnable) getAndSet(zza)) != zzb) goto L21;
        LockSupport.unpark(r5);
        return;
    L21:
        return;
    L11:
        th = move-exception;
        if (((Runnable) getAndSet(zza)) != zzb) goto L16;
        LockSupport.unpark((Thread) r3);
    L16:
        throw th;
    L20:
        return;
    }

    abstract boolean zzf();
}
