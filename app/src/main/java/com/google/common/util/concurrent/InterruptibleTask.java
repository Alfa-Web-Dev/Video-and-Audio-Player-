package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.j2objc.annotations.ReflectionSupport;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@ReflectionSupport
abstract class InterruptibleTask<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Runnable f38243a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Runnable f38244b = null;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.InterruptibleTask$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @VisibleForTesting
    static final class Blocker extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterruptibleTask f38245a;

        /* synthetic */ Blocker(InterruptibleTask r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ void a(Blocker r3, Thread r4) {
            r3.b(r4);
        }

        private void b(Thread r3) {
            super.setExclusiveOwnerThread(r3);
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return this.f38245a.toString();
        }

        private Blocker(InterruptibleTask r3) {
            this.f38245a = r3;
        }
    }

    private static final class DoNothingRunnable implements Runnable {
        private DoNothingRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        /* synthetic */ DoNothingRunnable(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        AnonymousClass1 r3 = null;
        f38243a = new DoNothingRunnable(r3);
        f38244b = new DoNothingRunnable(r3);
    }

    InterruptibleTask() {
    }

    private void j(Thread r8) {
        Runnable r3 = get();
        Blocker r4 = null;
        boolean r5 = false;
        int r6 = 0;
    L3:
        boolean r7 = r3 instanceof Blocker;
        if (r7 == false) goto L6;
    L11:
        if (r7 == false) goto L13;
        r4 = (Blocker) r3;
    L13:
        r6 = r6 + 1;
        if (r6 <= 1000) goto L26;
        Runnable r9 = f38244b;
        if (r3 == r9) goto L20;
        if (compareAndSet(r3, r9) == true) goto L20;
    L27:
        r3 = get();
    L20:
        if (Thread.interrupted() == true) goto L24;
        if (r5 == true) goto L24;
        r5 = false;
    L25:
        LockSupport.park(r4);
    L24:
        r5 = true;
        goto L25
    L26:
        Thread.yield();
        goto L27
    L6:
        if (r3 == f38244b) goto L11;
        if (r5 == false) goto L32;
        r8.interrupt();
        return;
    }

    abstract void a(Throwable r3);

    abstract void b(Object r3);

    final void d() {
        Runnable r3 = get();
        if ((r3 instanceof Thread) == false) goto L16;
        Blocker r4 = new Blocker(this, null);
        Blocker.a(r4, Thread.currentThread());
        if (compareAndSet(r3, r4) == false) goto L19;
        ((Thread) r3).interrupt();     // Catch: Throwable -> L11
        if (getAndSet(f38243a) != f38244b) goto L20;
        LockSupport.unpark((Thread) r3);
        return;
    L20:
        return;
    L11:
        th = move-exception;
        if (getAndSet(f38243a) != f38244b) goto L15;
        LockSupport.unpark((Thread) r3);
    L15:
        throw th;
    L19:
        return;
    }

    abstract boolean g();

    abstract Object h();

    abstract String i();

    @Override // java.lang.Runnable
    public final void run() {
        Thread r3 = Thread.currentThread();
        Object r4 = null;
        if (compareAndSet(null, r3) == false) goto L36;
        boolean r5 = g();
        if (r5 == true) goto L24;
        r4 = h();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        Platform.b(th);     // Catch: Throwable -> L16
        if (compareAndSet(r3, f38243a) == true) goto L14;
        j(r3);
    L14:
        if (r5 == true) goto L33;
        a(th);
        return;
    L33:
        return;
    L16:
        th = move-exception;
        if (compareAndSet(r3, f38243a) == true) goto L20;
        j(r3);
    L20:
        if (r5 == true) goto L22;
        b(NullnessCasts.a(null));
    L22:
        throw th;
    L24:
        if (compareAndSet(r3, f38243a) == true) goto L26;
        j(r3);
    L26:
        if (r5 == true) goto L35;
        b(NullnessCasts.a(r4));
        return;
    L35:
        return;
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        Runnable r3 = get();
        if (r3 != f38243a) goto L6;
        String r4 = "running=[DONE]";
    L13:
        return r4 + ", " + i();
    L6:
        if ((r3 instanceof Blocker) == false) goto L9;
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
}
