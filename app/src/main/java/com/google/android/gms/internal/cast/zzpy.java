package com.google.android.gms.internal.cast;

import com.google.common.util.concurrent.ListenableFuture;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzpy<V> extends zzqx implements ListenableFuture<V> {
    static final boolean zza = false;
    private static final Logger zzb = null;
    private static final zza zzc = null;
    private static final Object zzd = null;

    @CheckForNull
    private volatile zzd listeners;

    @CheckForNull
    private volatile Object value;

    @CheckForNull
    private volatile zzk waiters;

    abstract class zza {
        /* synthetic */ zza(zzpx r3) {
        }

        abstract zzd zza(zzpy r3, zzd r4);

        abstract zzk zzb(zzpy r3, zzk r4);

        abstract void zzc(zzk r3, @CheckForNull zzk r4);

        abstract void zzd(zzk r3, Thread r4);

        abstract boolean zze(zzpy r3, @CheckForNull zzd r4, zzd r5);

        abstract boolean zzf(zzpy r3, @CheckForNull Object r4, Object r5);

        abstract boolean zzg(zzpy r3, @CheckForNull zzk r4, @CheckForNull zzk r5);
    }

    final class zzb {

        @CheckForNull
        static final zzb zza = null;

        @CheckForNull
        static final zzb zzb = null;
        final boolean zzc;

        @CheckForNull
        final Throwable zzd;

        static {
            if (zzpy.zza == false) goto L6;
            zzb = null;
            zza = null;
            return;
        L6:
            zzb = new zzb(false, null);
            zza = new zzb(true, null);
        }

        zzb(boolean r3, @CheckForNull Throwable r4) {
            this.zzc = r3;
            this.zzd = r4;
        }
    }

    final class zzc {
        static final zzc zza = null;
        final Throwable zzb;

        static {
            final String r3 = "Failure occurred while trying to finish a future.";
            zza = new zzc(new AnonymousClass1(r3));
        }

        zzc(Throwable r3) {
            r3.getClass();
            this.zzb = r3;
        }
    }

    final class zzd {
        static final zzd zza = null;

        @CheckForNull
        zzd next;

        @CheckForNull
        final Runnable zzb;

        @CheckForNull
        final Executor zzc;

        static {
            zza = new zzd();
        }

        zzd() {
            this.zzb = null;
            this.zzc = null;
        }

        zzd(Runnable r3, Executor r4) {
            this.zzb = r3;
            this.zzc = r4;
        }
    }

    final class zze extends zza {
        final AtomicReferenceFieldUpdater<zzk, Thread> zza;
        final AtomicReferenceFieldUpdater<zzk, zzk> zzb;
        final AtomicReferenceFieldUpdater<zzpy, zzk> zzc;
        final AtomicReferenceFieldUpdater<zzpy, zzd> zzd;
        final AtomicReferenceFieldUpdater<zzpy, Object> zze;

        zze(AtomicReferenceFieldUpdater r3, AtomicReferenceFieldUpdater r4, AtomicReferenceFieldUpdater r5, AtomicReferenceFieldUpdater r6, AtomicReferenceFieldUpdater r7) {
            super(null);
            this.zza = r3;
            this.zzb = r4;
            this.zzc = r5;
            this.zzd = r6;
            this.zze = r7;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final zzd zza(zzpy r3, zzd r4) {
            return this.zzd.getAndSet(r3, r4);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final zzk zzb(zzpy r3, zzk r4) {
            return this.zzc.getAndSet(r3, r4);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final void zzc(zzk r3, @CheckForNull zzk r4) {
            this.zzb.lazySet(r3, r4);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final void zzd(zzk r3, Thread r4) {
            this.zza.lazySet(r3, r4);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zze(zzpy r3, @CheckForNull zzd r4, zzd r5) {
            return zzpz.zza(this.zzd, r3, r4, r5);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zzf(zzpy r3, @CheckForNull Object r4, Object r5) {
            return zzpz.zza(this.zze, r3, r4, r5);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zzg(zzpy r3, @CheckForNull zzk r4, @CheckForNull zzk r5) {
            return zzpz.zza(this.zzc, r3, r4, r5);
        }
    }

    final class zzf<V> implements Runnable {
        final zzpy<V> zza;
        final ListenableFuture<? extends V> zzb;

        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    final class zzg extends zza {
        /* synthetic */ zzg(zzqa r3) {
            super(null);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final zzd zza(zzpy r3, zzd r4) {
            monitor-enter(r3);
            zzd r5 = zzpy.zzb(r3);     // Catch: Throwable -> L6
            if (r5 == r4) goto L8;
            zzpy.zzg(r3, r4);     // Catch: Throwable -> L6
        L8:
            monitor-exit(r3);     // Catch: Throwable -> L6
            return r5;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final zzk zzb(zzpy r3, zzk r4) {
            monitor-enter(r3);
            zzk r5 = zzpy.zzc(r3);     // Catch: Throwable -> L6
            if (r5 == r4) goto L8;
            zzpy.zzi(r3, r4);     // Catch: Throwable -> L6
        L8:
            monitor-exit(r3);     // Catch: Throwable -> L6
            return r5;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final void zzc(zzk r3, @CheckForNull zzk r4) {
            r3.next = r4;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final void zzd(zzk r3, Thread r4) {
            r3.thread = r4;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zze(zzpy r3, @CheckForNull zzd r4, zzd r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (zzpy.zzb(r3) != r4) goto L11;
            zzpy.zzg(r3, r5);     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zzf(zzpy r3, @CheckForNull Object r4, Object r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (zzpy.zzd(r3) != r4) goto L11;
            zzpy.zzh(r3, r5);     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zzg(zzpy r3, @CheckForNull zzk r4, @CheckForNull zzk r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (zzpy.zzc(r3) != r4) goto L11;
            zzpy.zzi(r3, r5);     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        private zzg() {
            super(null);
        }
    }

    interface zzh<V> extends ListenableFuture<V> {
        @Override // com.google.common.util.concurrent.ListenableFuture
        /* synthetic */ void addListener(Runnable r3, Executor r4);
    }

    abstract class zzi<V> extends zzpy<V> implements zzh<V> {
        zzi() {
        }
    }

    final class zzj extends zza {
        static final Unsafe zza = null;
        static final long zzb = 0;
        static final long zzc = 0;
        static final long zzd = 0;
        static final long zze = 0;
        static final long zzf = 0;

        static {
            Unsafe r3 = Unsafe.getUnsafe();     // Catch: SecurityException -> L5
        L18:
            zzc = r3.objectFieldOffset(zzpy.class.getDeclaredField("waiters"));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            zzb = r3.objectFieldOffset(zzpy.class.getDeclaredField("listeners"));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            zzd = r3.objectFieldOffset(zzpy.class.getDeclaredField("value"));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            zze = r3.objectFieldOffset(zzk.class.getDeclaredField("thread"));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            zzf = r3.objectFieldOffset(zzk.class.getDeclaredField("next"));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            zza = r3;     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            return;
        L10:
            e = move-exception;
            throw new RuntimeException(e);
        L8:
            e = move-exception;
            throw e;
        L5:
            r3 = (Unsafe) AccessController.doPrivileged(new AnonymousClass1());     // Catch: PrivilegedActionException -> L13
        L13:
            e = move-exception;
            throw new RuntimeException("Could not initialize intrinsics", e.getCause());
        }

        /* synthetic */ zzj(zzqc r3) {
            super(null);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final zzd zza(zzpy r3, zzd r4) {
        L2:
            zzd r5 = zzpy.zzb(r3);
            if (r4 == r5) goto L7;
            if (zze(r3, r5, r4) == false) goto L2;
        L7:
            return r5;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final zzk zzb(zzpy r3, zzk r4) {
        L2:
            zzk r5 = zzpy.zzc(r3);
            if (r4 == r5) goto L7;
            if (zzg(r3, r5, r4) == false) goto L2;
        L7:
            return r5;
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final void zzc(zzk r4, @CheckForNull zzk r5) {
            zza.putObject(r4, zzf, r5);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final void zzd(zzk r4, Thread r5) {
            zza.putObject(r4, zze, r5);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zze(zzpy r7, @CheckForNull zzd r8, zzd r9) {
            return zzqb.zza(zza, r7, zzb, r8, r9);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zzf(zzpy r7, @CheckForNull Object r8, Object r9) {
            return zzqb.zza(zza, r7, zzd, r8, r9);
        }

        @Override // com.google.android.gms.internal.cast.zzpy.zza
        final boolean zzg(zzpy r7, @CheckForNull zzk r8, @CheckForNull zzk r9) {
            return zzqb.zza(zza, r7, zzc, r8, r9);
        }

        private zzj() {
            super(null);
        }
    }

    final class zzk {
        static final zzk zza = null;

        @CheckForNull
        volatile zzk next;

        @CheckForNull
        volatile Thread thread;

        static {
            zza = new zzk(false);
        }

        zzk(boolean r3) {
        }

        zzk() {
            zzpy.zza().zzd(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean r3 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));     // Catch: SecurityException -> L5
    L6:
        zza = r3;
        zzb = Logger.getLogger(zzpy.class.getName());
        Object[] r4 = 0;
        zza r5 = new zzj(null);     // Catch: Throwable -> L9 RuntimeException -> L11
        Throwable r6 = null;
        Throwable r12 = null;
    L19:
        zzc = r5;
        if (r6 == null) goto L22;
        Logger r7 = zzb;
        Level r8 = Level.SEVERE;
        r7.logp(r8, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", r12);
        r7.logp(r8, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", r6);
    L22:
        zzd = new Object();
        return;
    L9:
        e = move-exception;
        r6 = null;
        r12 = e;
        r5 = new zze(AtomicReferenceFieldUpdater.newUpdater(zzk.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(zzk.class, zzk.class, "next"), AtomicReferenceFieldUpdater.newUpdater(zzpy.class, zzk.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(zzpy.class, zzd.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(zzpy.class, Object.class, "value"));     // Catch: Throwable -> L15 RuntimeException -> L17
    L15:
        e = move-exception;
        r6 = e;
        r5 = new zzg(r4 == true ? 1 : 0);
        r12 = e;
    L5:
        r3 = false;
        goto L6
    }

    protected zzpy() {
    }

    static /* bridge */ /* synthetic */ zza zza() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ zzd zzb(zzpy r3) {
        return r3.listeners;
    }

    static /* bridge */ /* synthetic */ zzk zzc(zzpy r3) {
        return r3.waiters;
    }

    static /* bridge */ /* synthetic */ Object zzd(zzpy r3) {
        return r3.value;
    }

    static /* bridge */ /* synthetic */ void zzg(zzpy r3, zzd r4) {
        r3.listeners = r4;
    }

    static /* bridge */ /* synthetic */ void zzh(zzpy r3, Object r4) {
        r3.value = r4;
    }

    static /* bridge */ /* synthetic */ void zzi(zzpy r3, zzk r4) {
        r3.waiters = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Object zzn(ListenableFuture r7) {
        if ((r7 instanceof zzh) == false) goto L15;
        Object r8 = ((zzpy) r7).value;
        if ((r8 instanceof zzb) == false) goto L12;
        zzb r3 = (zzb) r8;
        if (r3.zzc == false) goto L12;
        Throwable r9 = r3.zzd;
        if (r9 == null) goto L11;
        r8 = new zzb(false, r9);
        goto L12
    L11:
        r8 = zzb.zzb;
    L12:
        r8.getClass();
        return r8;
    L15:
        if ((r7 instanceof zzqx) == false) goto L21;
        Throwable r4 = ((zzqx) r7).zzf();
        if (r4 == null) goto L21;
        return new zzc(r4);
    L21:
        boolean r5 = r7.isCancelled();
        if (((!zza) & r5) == false) goto L50;
        zzb r10 = zzb.zzb;
        r10.getClass();
        return r10;
    L50:
        Object r6 = zzo(r7);     // Catch: CancellationException -> L29 ExecutionException -> L31 Throwable -> L37
        if (r5 == true) goto L28;
        if (r6 == null) goto L35;
        return r6;
    L35:
        return zzd;
    L28:
        return new zzb(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(r7)));
    L37:
        e = move-exception;
        return new zzc(e);
    L29:
        e = move-exception;
        if (r5 == true) goto L44;
        return new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(r7)), e));
    L44:
        return new zzb(false, e);
    L31:
        e = move-exception;
        if (r5 == false) goto L49;
        return new zzb(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(r7)), e));
    L49:
        return new zzc(e.getCause());
    }

    private static Object zzo(Future r3) throws ExecutionException {
        boolean r4 = false;
    L13:
        Object r5 = r3.get();     // Catch: Throwable -> L7 InterruptedException -> L12
    L4:
        if (r4 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r5;
    L12:
        r4 = true;
    L7:
        th = move-exception;
        if (r4 == false) goto L11;
        Thread.currentThread().interrupt();
    L11:
        throw th;
    }

    private final void zzp(StringBuilder r4) {
        Object r3 = zzo(this);     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L17
        r4.append("SUCCESS, result=[");     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L17
        if (r3 != null) goto L10;
        r4.append("null");     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L17
    L13:
        r4.append("]");     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L17
        return;
    L10:
        if (r3 != this) goto L12;
        r4.append("this future");     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L17
        goto L13
    L12:
        r4.append(r3.getClass().getName());     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L17
        r4.append("@");     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L17
        r4.append(Integer.toHexString(System.identityHashCode(r3)));     // Catch: RuntimeException -> L6 ExecutionException -> L8 CancellationException -> L17
    L17:
        r4.append("CANCELLED");
        return;
    L6:
        e = move-exception;
        r4.append("UNKNOWN, cause=[");
        r4.append(e.getClass());
        r4.append(" thrown from get()]");
        return;
    L8:
        e = move-exception;
        r4.append("FAILURE, cause=[");
        r4.append(e.getCause());
        r4.append("]");
    }

    private final void zzq(StringBuilder r5) {
        int r3 = r5.length();
        r5.append("PENDING");
        Object r4 = this.value;
        if ((r4 instanceof zzf) == false) goto L17;
        r5.append(", setFuture=[");
        zzr(r5, ((zzf) r4).zzb);
        r5.append("]");
    L14:
        if (isDone() == false) goto L19;
        r5.delete(r3, r5.length());
        zzp(r5);
        return;
    L19:
        return;
    L17:
        String r6 = zzew.zza(zze());     // Catch: Throwable -> L7 RuntimeException -> L9
    L11:
        if (r6 == null) goto L14;
        r5.append(", info=[");
        r5.append(r6);
        r5.append("]");
    L7:
        e = move-exception;
        r6 = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
        goto L11
    }

    private final void zzr(StringBuilder r3, @CheckForNull Object r4) {
        if (r4 != this) goto L9;
        r3.append("this future");     // Catch: StackOverflowError -> L5 RuntimeException -> L7
        return;
    L9:
        r3.append(r4);     // Catch: StackOverflowError -> L5 RuntimeException -> L7
        return;
    L7:
        e = e;
    L11:
        r3.append("Exception thrown from implementation: ");
        r3.append(e.getClass());
        return;
    L5:
        e = e;
        goto L11
    }

    private static void zzs(zzpy r5, boolean r6) {
        zzd r3 = null;
    L3:
        zzk r4 = zzc.zzb(r5, zzk.zza);
    L4:
        if (r4 == null) goto L9;
        Thread r7 = r4.thread;
        if (r7 == null) goto L8;
        r4.thread = null;
        LockSupport.unpark(r7);
    L8:
        r4 = r4.next;
        goto L4
    L9:
        r5.zzj();
        zzd r8 = r3;
        zzd r9 = zzc.zza(r5, zzd.zza);
        zzd r10 = r8;
    L10:
        if (r9 == null) goto L12;
        zzd r11 = r9.next;
        r9.next = r10;
        r10 = r9;
        r9 = r11;
    L12:
        if (r10 == null) goto L22;
        r3 = r10.next;
        Runnable r12 = r10.zzb;
        r12.getClass();
        if ((r12 instanceof zzf) == false) goto L20;
        zzf r13 = (zzf) r12;
        r5 = r13.zza;
        if (r5.value != r13) goto L21;
        if (zzc.zzf(r5, r13, zzn(r13.zzb)) == true) goto L3;
    L21:
        r10 = r3;
        goto L12
    L20:
        Executor r14 = r10.zzc;
        r14.getClass();
        zzt(r12, r14);
        goto L21
    }

    private static void zzt(Runnable r6, Executor r7) {
        r7.execute(r6);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        zzb.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(r6) + " with executor " + String.valueOf(r7), e);
    }

    private final void zzu(zzk r5) {
        r5.thread = null;
    L3:
        zzk r6 = this.waiters;
        if (r6 == zzk.zza) goto L18;
        zzk r3 = null;
    L6:
        if (r6 == null) goto L27;
        zzk r4 = r6.next;
        if (r6.thread == null) goto L10;
        r3 = r6;
    L17:
        r6 = r4;
        goto L6
    L10:
        if (r3 == null) goto L15;
        r3.next = r4;
        if (r3.thread != null) goto L17;
    L15:
        if (zzc.zzg(this, r6, r4) == true) goto L17;
    L27:
        return;
    }

    private static final Object zzv(Object r3) throws ExecutionException {
        if ((r3 instanceof zzb) == false) goto L5;
        Throwable r4 = ((zzb) r3).zzd;
        CancellationException r5 = new CancellationException("Task was cancelled.");
        r5.initCause(r4);
        throw r5;
    L5:
        if ((r3 instanceof zzc) == true) goto L11;
        if (r3 != zzd) goto L14;
        return null;
    L14:
        return r3;
    L11:
        throw new ExecutionException(((zzc) r3).zzb);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable r4, Executor r5) {
        zzeu.zzc(r4, "Runnable was null.");
        zzeu.zzc(r5, "Executor was null.");
        if (isDone() == true) goto L12;
        zzd r3 = this.listeners;
        if (r3 == zzd.zza) goto L12;
        zzd r6 = new zzd(r4, r5);
    L7:
        r6.next = r3;
        if (zzc.zze(this, r3, r6) == true) goto L9;
        r3 = this.listeners;
        if (r3 != zzd.zza) goto L7;
    L9:
        return;
    L12:
        zzt(r4, r5);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r8) {
        Object r3 = this.value;
        boolean r4 = r3 instanceof zzf;
        if (r3 != null) goto L5;
        boolean r5 = true;
    L7:
        if ((r4 | r5) == true) goto L9;
        return false;
    L9:
        if (zza == false) goto L11;
        zzb r6 = new zzb(r8, new CancellationException("Future.cancel() was called."));
    L15:
        zzpy<V> r7 = this;
        boolean r9 = false;
    L17:
        if (zzc.zzf(r7, r3, r6) == true) goto L18;
        r3 = r7.value;
        if ((r3 instanceof zzf) == true) goto L17;
        return r9;
    L18:
        zzs(r7, r8);
        if ((r3 instanceof zzf) == false) goto L31;
        ListenableFuture<? extends V> r10 = ((zzf) r3).zzb;
        if ((r10 instanceof zzh) == false) goto L30;
        r7 = (zzpy) r10;
        r3 = r7.value;
        if (r3 != null) goto L25;
        boolean r11 = true;
    L27:
        if ((r11 | (r3 instanceof zzf)) == false) goto L29;
        r9 = true;
        goto L17
    L29:
        return true;
    L25:
        r11 = false;
        goto L27
    L30:
        r10.cancel(r8);
    L31:
        return true;
    L11:
        if (r8 == false) goto L13;
        r6 = zzb.zza;
    L14:
        r6.getClass();
        goto L15
    L13:
        r6 = zzb.zzb;
        goto L14
    L5:
        r5 = false;
        goto L7
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        if (Thread.interrupted() == true) goto L34;
        Object r3 = this.value;
        if (r3 == null) goto L7;
        boolean r4 = true;
    L9:
        if ((r4 & (!(r3 instanceof zzf))) == true) goto L11;
        zzk r5 = this.waiters;
        if (r5 == zzk.zza) goto L31;
        zzk r6 = new zzk();
    L15:
        zza r7 = zzc;
        r7.zzc(r6, r5);
        if (r7.zzg(this, r5, r6) == true) goto L17;
        r5 = this.waiters;
        if (r5 != zzk.zza) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r8 = this.value;
        if (r8 == null) goto L22;
        boolean r9 = true;
    L24:
        if ((r9 & (!(r8 instanceof zzf))) == false) goto L17;
        return zzv(r8);
    L22:
        r9 = false;
        goto L24
    L27:
        zzu(r6);
        throw new InterruptedException();
    L31:
        Object r10 = this.value;
        r10.getClass();
        return zzv(r10);
    L11:
        return zzv(r3);
    L7:
        r4 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof zzb;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object r3 = this.value;
        boolean r4 = true;
        boolean r5 = !(r3 instanceof zzf);
        if (r3 != null) goto L7;
        r4 = false;
    L7:
        return r4 & r5;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.") == false) goto L5;
        r3.append(getClass().getSimpleName());
    L6:
        r3.append('@');
        r3.append(Integer.toHexString(System.identityHashCode(this)));
        r3.append("[status=");
        if ((this.value instanceof zzb) == false) goto L10;
        r3.append("CANCELLED");
    L13:
        r3.append("]");
        return r3.toString();
    L10:
        if (isDone() == false) goto L12;
        zzp(r3);
        goto L13
    L12:
        zzq(r3);
        goto L13
    L5:
        r3.append(getClass().getName());
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckForNull
    protected String zze() {
        if ((this instanceof ScheduledFuture) == true) goto L5;
        return null;
    L5:
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // com.google.android.gms.internal.cast.zzqx
    @CheckForNull
    protected final Throwable zzf() {
        if ((this instanceof zzh) == false) goto L8;
        Object r3 = this.value;
        if ((r3 instanceof zzc) == true) goto L7;
        return null;
    L7:
        return ((zzc) r3).zzb;
    L8:
        return null;
    }

    protected void zzj() {
    }

    protected final boolean zzk(Object r3) {
        if (r3 != null) goto L5;
        r3 = zzd;
    L5:
        if (zzc.zzf(this, null, r3) == false) goto L8;
        zzs(this, false);
        return true;
    L8:
        return false;
    }

    protected final boolean zzl(Throwable r3) {
        zzc r4 = new zzc(r3);
        if (zzc.zzf(this, null, r4) == false) goto L6;
        zzs(this, false);
        return true;
    L6:
        return false;
    }

    protected final boolean zzm() {
        Object r3 = this.value;
        if ((r3 instanceof zzb) == true) goto L5;
        return false;
    L5:
        if (((zzb) r3).zzc == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r19, TimeUnit r21) throws InterruptedException, TimeoutException, ExecutionException {
        long r4 = r21.toNanos(r19);
        if (Thread.interrupted() == true) goto L80;
        Object r6 = this.value;
        boolean r8 = true;
        if (r6 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & (!(r6 instanceof zzf))) == false) goto L13;
        return zzv(r6);
    L13:
        if (r4 <= 0) goto L15;
        long r11 = System.nanoTime() + r4;
    L17:
        if (r4 < 1000) goto L43;
        zzk r7 = this.waiters;
        if (r7 == zzk.zza) goto L40;
        zzk r15 = new zzk();
    L21:
        zza r10 = zzc;
        r10.zzc(r15, r7);
        if (r10.zzg(this, r7, r15) == true) goto L23;
        r7 = this.waiters;
        if (r7 != zzk.zza) goto L21;
    L23:
        LockSupport.parkNanos(this, Math.min(r4, 2147483647999999999L));
        if (Thread.interrupted() == true) goto L36;
        Object r5 = this.value;
        if (r5 == null) goto L28;
        boolean r12 = true;
    L30:
        if ((r12 & (!(r5 instanceof zzf))) == true) goto L32;
        r4 = r11 - System.nanoTime();
        if (r4 >= 1000) goto L23;
        zzu(r15);
        goto L43
    L32:
        return zzv(r5);
    L28:
        r12 = false;
        goto L30
    L36:
        zzu(r15);
        throw new InterruptedException();
    L40:
        Object r3 = this.value;
        r3.getClass();
        return zzv(r3);
    L43:
        if (r4 <= 0) goto L57;
        Object r13 = this.value;
        if (r13 == null) goto L47;
        boolean r14 = true;
    L49:
        if ((r14 & (!(r13 instanceof zzf))) == true) goto L51;
        if (Thread.interrupted() == true) goto L56;
        r4 = r11 - System.nanoTime();
        goto L43
    L56:
        throw new InterruptedException();
    L51:
        return zzv(r13);
    L47:
        r14 = false;
        goto L49
    L57:
        String r16 = toString();
        String r17 = r21.toString();
        Locale r18 = Locale.ROOT;
        String r20 = r17.toLowerCase(r18);
        String r22 = "Waited " + r19 + " " + r21.toString().toLowerCase(r18);
        if ((r4 + 1000) >= 0) goto L74;
        String r23 = r22.concat(" (plus ");
        long r24 = -r4;
        long r110 = r21.convert(r24, TimeUnit.NANOSECONDS);
        long r25 = r24 - r21.toNanos(r110);
        if (r110 != 0) goto L62;
    L65:
        if (r110 <= 0) goto L70;
        String r26 = r23 + r110 + " " + r20;
        if (r8 == false) goto L69;
        r26 = r26.concat(",");
    L69:
        r23 = r26.concat(" ");
    L70:
        if (r8 == false) goto L72;
        r23 = r23 + r25 + " nanoseconds ";
    L72:
        r22 = r23.concat("delay)");
        goto L74
    L62:
        if (r25 > 1000) goto L65;
        r8 = false;
    L74:
        if (isDone() == false) goto L78;
        throw new TimeoutException(r22.concat(" but future completed as timeout expired"));
    L78:
        throw new TimeoutException(r22 + " for " + r16);
    L15:
        r11 = 0;
        goto L17
    L7:
        r9 = false;
        goto L9
    L80:
        throw new InterruptedException();
    }
}
