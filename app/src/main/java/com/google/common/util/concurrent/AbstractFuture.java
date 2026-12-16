package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
import com.google.j2objc.annotations.ReflectionSupport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Locale;
import java.util.Objects;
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
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@ReflectionSupport
public abstract class AbstractFuture<V> extends InternalFutureFailureAccess implements ListenableFuture<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f37992d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f37993e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicHelper f37994f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f37995g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f37996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Listener f37997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Waiter f37998c;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractFuture$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static abstract class AtomicHelper {
        private AtomicHelper() {
        }

        abstract boolean a(AbstractFuture r3, Listener r4, Listener r5);

        abstract boolean b(AbstractFuture r3, Object r4, Object r5);

        abstract boolean c(AbstractFuture r3, Waiter r4, Waiter r5);

        abstract Listener d(AbstractFuture r3, Listener r4);

        abstract Waiter e(AbstractFuture r3, Waiter r4);

        abstract void f(Waiter r3, Waiter r4);

        abstract void g(Waiter r3, Thread r4);

        /* synthetic */ AtomicHelper(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class Cancellation {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final Cancellation f37999c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final Cancellation f38000d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f38001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f38002b;

        static {
            if (AbstractFuture.f37992d == false) goto L6;
            f38000d = null;
            f37999c = null;
            return;
        L6:
            f38000d = new Cancellation(false, null);
            f37999c = new Cancellation(true, null);
        }

        Cancellation(boolean r3, Throwable r4) {
            this.f38001a = r3;
            this.f38002b = r4;
        }
    }

    private static final class Failure {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Failure f38003b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f38004a;

        static {
            final String r3 = "Failure occurred while trying to finish a future.";
            f38003b = new Failure(new AnonymousClass1(r3));
        }

        Failure(Throwable r3) {
            this.f38004a = (Throwable) Preconditions.t(r3);
        }
    }

    private static final class Listener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final Listener f38005d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f38006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f38007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Listener f38008c;

        static {
            f38005d = new Listener();
        }

        Listener(Runnable r3, Executor r4) {
            this.f38006a = r3;
            this.f38007b = r4;
        }

        Listener() {
            this.f38006a = null;
            this.f38007b = null;
        }
    }

    private static final class SafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f38009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f38010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f38011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f38012d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f38013e;

        SafeAtomicHelper(AtomicReferenceFieldUpdater r3, AtomicReferenceFieldUpdater r4, AtomicReferenceFieldUpdater r5, AtomicReferenceFieldUpdater r6, AtomicReferenceFieldUpdater r7) {
            super(null);
            this.f38009a = r3;
            this.f38010b = r4;
            this.f38011c = r5;
            this.f38012d = r6;
            this.f38013e = r7;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean a(AbstractFuture r3, Listener r4, Listener r5) {
            return androidx.concurrent.futures.a.a(this.f38012d, r3, r4, r5);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean b(AbstractFuture r3, Object r4, Object r5) {
            return androidx.concurrent.futures.a.a(this.f38013e, r3, r4, r5);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean c(AbstractFuture r3, Waiter r4, Waiter r5) {
            return androidx.concurrent.futures.a.a(this.f38011c, r3, r4, r5);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        Listener d(AbstractFuture r3, Listener r4) {
            return (Listener) this.f38012d.getAndSet(r3, r4);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        Waiter e(AbstractFuture r3, Waiter r4) {
            return (Waiter) this.f38011c.getAndSet(r3, r4);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void f(Waiter r3, Waiter r4) {
            this.f38010b.lazySet(r3, r4);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void g(Waiter r3, Thread r4) {
            this.f38009a.lazySet(r3, r4);
        }
    }

    private static final class SetFuture<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractFuture f38014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ListenableFuture f38015b;

        SetFuture(AbstractFuture r3, ListenableFuture r4) {
            this.f38014a = r3;
            this.f38015b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractFuture.c(this.f38014a) != this) goto L10;
            Object r3 = AbstractFuture.e(this.f38015b);
            if (AbstractFuture.b().b(this.f38014a, this, r3) == false) goto L9;
            AbstractFuture.f(this.f38014a, false);
            return;
        L9:
            return;
        }
    }

    private static final class SynchronizedHelper extends AtomicHelper {
        private SynchronizedHelper() {
            super(null);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean a(AbstractFuture r3, Listener r4, Listener r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (AbstractFuture.g(r3) != r4) goto L11;
            AbstractFuture.h(r3, r5);     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean b(AbstractFuture r3, Object r4, Object r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (AbstractFuture.c(r3) != r4) goto L11;
            AbstractFuture.d(r3, r5);     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean c(AbstractFuture r3, Waiter r4, Waiter r5) {
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (AbstractFuture.i(r3) != r4) goto L11;
            AbstractFuture.j(r3, r5);     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L9
            return false;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        Listener d(AbstractFuture r3, Listener r4) {
            monitor-enter(r3);
            Listener r5 = AbstractFuture.g(r3);     // Catch: Throwable -> L6
            if (r5 == r4) goto L8;
            AbstractFuture.h(r3, r4);     // Catch: Throwable -> L6
        L8:
            monitor-exit(r3);     // Catch: Throwable -> L6
            return r5;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        Waiter e(AbstractFuture r3, Waiter r4) {
            monitor-enter(r3);
            Waiter r5 = AbstractFuture.i(r3);     // Catch: Throwable -> L6
            if (r5 == r4) goto L8;
            AbstractFuture.j(r3, r4);     // Catch: Throwable -> L6
        L8:
            monitor-exit(r3);     // Catch: Throwable -> L6
            return r5;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void f(Waiter r3, Waiter r4) {
            r3.f38024b = r4;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void g(Waiter r3, Thread r4) {
            r3.f38023a = r4;
        }

        /* synthetic */ SynchronizedHelper(AnonymousClass1 r3) {
            this();
        }
    }

    interface Trusted<V> extends ListenableFuture<V> {
    }

    static abstract class TrustedFuture<V> extends AbstractFuture<V> implements Trusted<V> {
        TrustedFuture() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.ListenableFuture
        public void addListener(Runnable r3, Executor r4) {
            super.addListener(r3, r4);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean cancel(boolean r3) {
            return super.cancel(r3);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public Object get(long r3, TimeUnit r4) {
            return super.get(r3, r4);
        }
    }

    private static final class UnsafeAtomicHelper extends AtomicHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f38016a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f38017b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f38018c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f38019d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f38020e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f38021f = 0;

        static {
            Unsafe r3 = Unsafe.getUnsafe();     // Catch: SecurityException -> L5
        L18:
            f38018c = r3.objectFieldOffset(AbstractFuture.class.getDeclaredField("c"));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            f38017b = r3.objectFieldOffset(AbstractFuture.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            f38019d = r3.objectFieldOffset(AbstractFuture.class.getDeclaredField("a"));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            f38020e = r3.objectFieldOffset(Waiter.class.getDeclaredField("a"));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            f38021f = r3.objectFieldOffset(Waiter.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
            f38016a = r3;     // Catch: RuntimeException -> L8 NoSuchFieldException -> L10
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

        private UnsafeAtomicHelper() {
            super(null);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean a(AbstractFuture r7, Listener r8, Listener r9) {
            return com.google.android.gms.internal.cast.a.a(f38016a, r7, f38017b, r8, r9);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean b(AbstractFuture r7, Object r8, Object r9) {
            return com.google.android.gms.internal.cast.a.a(f38016a, r7, f38019d, r8, r9);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean c(AbstractFuture r7, Waiter r8, Waiter r9) {
            return com.google.android.gms.internal.cast.a.a(f38016a, r7, f38018c, r8, r9);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        Listener d(AbstractFuture r3, Listener r4) {
        L2:
            Listener r5 = AbstractFuture.g(r3);
            if (r4 == r5) goto L7;
            if (a(r3, r5, r4) == false) goto L2;
        L7:
            return r5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        Waiter e(AbstractFuture r3, Waiter r4) {
        L2:
            Waiter r5 = AbstractFuture.i(r3);
            if (r4 == r5) goto L7;
            if (c(r3, r5, r4) == false) goto L2;
        L7:
            return r5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void f(Waiter r4, Waiter r5) {
            f38016a.putObject(r4, f38021f, r5);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void g(Waiter r4, Thread r5) {
            f38016a.putObject(r4, f38020e, r5);
        }

        /* synthetic */ UnsafeAtomicHelper(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class Waiter {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final Waiter f38022c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f38023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile Waiter f38024b;

        static {
            f38022c = new Waiter(false);
        }

        Waiter(boolean r3) {
        }

        void a(Waiter r3) {
            AbstractFuture.b().f(this, r3);
        }

        void b() {
            Thread r3 = this.f38023a;
            if (r3 == null) goto L6;
            this.f38023a = null;
            LockSupport.unpark(r3);
            return;
        }

        Waiter() {
            AbstractFuture.b().g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.common.util.concurrent.AbstractFuture$1] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    static {
        boolean r3 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));     // Catch: SecurityException -> L5
    L6:
        f37992d = r3;
        f37993e = Logger.getLogger(AbstractFuture.class.getName());
        ?? r5 = 0;
        r5 = 0;
        AtomicHelper r4 = new UnsafeAtomicHelper(r5);     // Catch: Throwable -> L9 RuntimeException -> L11
        Throwable r6 = null;
    L19:
        f37994f = r4;
        if (r5 == 0) goto L22;
        ?? r7 = f37993e;
        Level r8 = Level.SEVERE;
        r7.log(r8, "UnsafeAtomicHelper is broken!", r6);
        r7.log(r8, "SafeAtomicHelper is broken!", r5);
    L22:
        f37995g = new Object();
        return;
    L9:
        e = move-exception;
        r6 = e;
        r4 = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Waiter.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Listener.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a"));     // Catch: Error -> L15 Throwable -> L17
    L17:
        e = move-exception;
        SynchronizedHelper r9 = new SynchronizedHelper(r5);
        r5 = e;
        r4 = r9;
    L5:
        r3 = false;
        goto L6
    }

    protected AbstractFuture() {
    }

    private void A(Waiter r5) {
        r5.f38023a = null;
    L3:
        Waiter r6 = this.f37998c;
        if (r6 == Waiter.f38022c) goto L19;
        Waiter r3 = null;
    L7:
        if (r6 == null) goto L28;
        Waiter r4 = r6.f38024b;
        if (r6.f38023a == null) goto L11;
        r3 = r6;
    L18:
        r6 = r4;
        goto L7
    L11:
        if (r3 == null) goto L16;
        r3.f38024b = r4;
        if (r3.f38023a != null) goto L18;
    L16:
        if (f37994f.c(this, r6, r4) == true) goto L18;
    L28:
        return;
    }

    static /* synthetic */ AtomicHelper b() {
        return f37994f;
    }

    static /* synthetic */ Object c(AbstractFuture r3) {
        return r3.f37996a;
    }

    static /* synthetic */ Object d(AbstractFuture r3, Object r4) {
        r3.f37996a = r4;
        return r4;
    }

    static /* synthetic */ Object e(ListenableFuture r3) {
        return u(r3);
    }

    static /* synthetic */ void f(AbstractFuture r3, boolean r4) {
        r(r3, r4);
    }

    static /* synthetic */ Listener g(AbstractFuture r3) {
        return r3.f37997b;
    }

    static /* synthetic */ Listener h(AbstractFuture r3, Listener r4) {
        r3.f37997b = r4;
        return r4;
    }

    static /* synthetic */ Waiter i(AbstractFuture r3) {
        return r3.f37998c;
    }

    static /* synthetic */ Waiter j(AbstractFuture r3, Waiter r4) {
        r3.f37998c = r4;
        return r4;
    }

    private void k(StringBuilder r4) {
        Object r3 = v(this);     // Catch: RuntimeException -> L5 ExecutionException -> L7 CancellationException -> L10
        r4.append("SUCCESS, result=[");     // Catch: RuntimeException -> L5 ExecutionException -> L7 CancellationException -> L10
        n(r4, r3);     // Catch: RuntimeException -> L5 ExecutionException -> L7 CancellationException -> L10
        r4.append("]");     // Catch: RuntimeException -> L5 ExecutionException -> L7 CancellationException -> L10
        return;
    L10:
        r4.append("CANCELLED");
        return;
    L5:
        e = move-exception;
        r4.append("UNKNOWN, cause=[");
        r4.append(e.getClass());
        r4.append(" thrown from get()]");
        return;
    L7:
        e = move-exception;
        r4.append("FAILURE, cause=[");
        r4.append(e.getCause());
        r4.append("]");
    }

    private void l(StringBuilder r6) {
        int r3 = r6.length();
        r6.append("PENDING");
        Object r4 = this.f37996a;
        if ((r4 instanceof SetFuture) == false) goto L17;
        r6.append(", setFuture=[");
        o(r6, ((SetFuture) r4).f38015b);
        r6.append("]");
    L14:
        if (isDone() == false) goto L19;
        r6.delete(r3, r6.length());
        k(r6);
        return;
    L19:
        return;
    L17:
        String r5 = Strings.a(y());     // Catch: Throwable -> L7 RuntimeException -> L9
    L11:
        if (r5 == null) goto L14;
        r6.append(", info=[");
        r6.append(r5);
        r6.append("]");
    L7:
        e = move-exception;
        r5 = "Exception thrown from implementation: " + e.getClass();
        goto L11
    }

    private void n(StringBuilder r3, Object r4) {
        if (r4 != null) goto L5;
        r3.append("null");
        return;
    L5:
        if (r4 != this) goto L8;
        r3.append("this future");
        return;
    L8:
        r3.append(r4.getClass().getName());
        r3.append("@");
        r3.append(Integer.toHexString(System.identityHashCode(r4)));
    }

    private void o(StringBuilder r3, Object r4) {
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

    private static CancellationException p(String r3, Throwable r4) {
        CancellationException r5 = new CancellationException(r3);
        r5.initCause(r4);
        return r5;
    }

    private Listener q(Listener r4) {
        Listener r3 = f37994f.d(this, Listener.f38005d);
        Listener r5 = r4;
        Listener r6 = r3;
    L3:
        if (r6 == null) goto L5;
        Listener r7 = r6.f38008c;
        r6.f38008c = r5;
        r5 = r6;
        r6 = r7;
        goto L3
    L5:
        return r5;
    }

    private static void r(AbstractFuture r4, boolean r5) {
        Listener r3 = null;
    L3:
        r4.z();
        if (r5 == false) goto L6;
        r4.w();
        r5 = false;
    L6:
        r4.m();
        Listener r6 = r4.q(r3);
    L7:
        if (r6 == null) goto L17;
        r3 = r6.f38008c;
        Runnable r7 = r6.f38006a;
        Objects.requireNonNull(r7);
        Runnable r8 = r7;
        if ((r8 instanceof SetFuture) == false) goto L15;
        SetFuture r9 = (SetFuture) r8;
        r4 = r9.f38014a;
        if (r4.f37996a != r9) goto L16;
        Object r10 = u(r9.f38015b);
        if (f37994f.b(r4, r9, r10) == true) goto L3;
    L16:
        r6 = r3;
        goto L7
    L15:
        Executor r11 = r6.f38007b;
        Objects.requireNonNull(r11);
        s(r8, r11);
        goto L16
    }

    private static void s(Runnable r5, Executor r6) {
        r6.execute(r5);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        f37993e.log(Level.SEVERE, "RuntimeException while executing runnable " + r5 + " with executor " + r6, e);
    }

    private Object t(Object r3) {
        if ((r3 instanceof Cancellation) == true) goto L13;
        if ((r3 instanceof Failure) == true) goto L11;
        if (r3 == f37995g) goto L9;
        return r3;
    L9:
        return NullnessCasts.b();
    L11:
        throw new ExecutionException(((Failure) r3).f38004a);
    L13:
        throw p("Task was cancelled.", ((Cancellation) r3).f38002b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Object u(ListenableFuture r6) {
        if ((r6 instanceof Trusted) == false) goto L15;
        Object r7 = ((AbstractFuture) r6).f37996a;
        if ((r7 instanceof Cancellation) == false) goto L12;
        Cancellation r3 = (Cancellation) r7;
        if (r3.f38001a == false) goto L12;
        if (r3.f38002b == null) goto L11;
        r7 = new Cancellation(false, r3.f38002b);
        goto L12
    L11:
        r7 = Cancellation.f38000d;
    L12:
        Objects.requireNonNull(r7);
        return r7;
    L15:
        if ((r6 instanceof InternalFutureFailureAccess) == false) goto L20;
        Throwable r4 = InternalFutures.a((InternalFutureFailureAccess) r6);
        if (r4 == null) goto L20;
        return new Failure(r4);
    L20:
        boolean r5 = r6.isCancelled();
        if (((!f37992d) & r5) == false) goto L49;
        Cancellation r8 = Cancellation.f38000d;
        Objects.requireNonNull(r8);
        return r8;
    L49:
        Object r9 = v(r6);     // Catch: CancellationException -> L28 ExecutionException -> L30 Throwable -> L36
        if (r5 == true) goto L27;
        if (r9 == null) goto L34;
        return r9;
    L34:
        return f37995g;
    L27:
        return new Cancellation(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + r6));
    L36:
        e = move-exception;
        return new Failure(e);
    L28:
        e = move-exception;
        if (r5 == true) goto L43;
        return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + r6, e));
    L43:
        return new Cancellation(false, e);
    L30:
        e = move-exception;
        if (r5 == false) goto L48;
        return new Cancellation(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + r6, e));
    L48:
        return new Failure(e.getCause());
    }

    private static Object v(Future r3) {
        boolean r4 = false;
    L12:
        Object r5 = r3.get();     // Catch: Throwable -> L7 InterruptedException -> L11
    L4:
        if (r4 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r5;
    L11:
        r4 = true;
    L7:
        th = move-exception;
        if (r4 == false) goto L10;
        Thread.currentThread().interrupt();
    L10:
        throw th;
    }

    private void z() {
        Waiter r3 = f37994f.e(this, Waiter.f38022c);
    L3:
        if (r3 == null) goto L5;
        r3.b();
        r3 = r3.f38024b;
        goto L3
    }

    protected boolean B(Object r3) {
        if (r3 != null) goto L5;
        r3 = f37995g;
    L5:
        if (f37994f.b(this, null, r3) == false) goto L8;
        r(this, false);
        return true;
    L8:
        return false;
    }

    protected boolean C(Throwable r3) {
        Failure r4 = new Failure((Throwable) Preconditions.t(r3));
        if (f37994f.b(this, null, r4) == false) goto L6;
        r(this, false);
        return true;
    L6:
        return false;
    }

    protected boolean D(ListenableFuture r6) {
        Preconditions.t(r6);
        Object r3 = this.f37996a;
        if (r3 != null) goto L25;
        if (r6.isDone() == false) goto L11;
        Object r7 = u(r6);
        if (f37994f.b(this, null, r7) == false) goto L10;
        r(this, false);
        return true;
    L10:
        return false;
    L11:
        SetFuture r4 = new SetFuture(this, r6);
        if (f37994f.b(this, null, r4) == true) goto L30;
        r3 = this.f37996a;
        goto L25
    L30:
        r6.addListener(r4, DirectExecutor.f38193a);     // Catch: Error -> L15 Throwable -> L17
    L22:
        return true;
    L17:
        e = move-exception;
        Failure r5 = new Failure(e);     // Catch: Throwable -> L20
    L21:
        f37994f.b(this, r4, r5);
    L20:
        r5 = Failure.f38003b;
    L25:
        if ((r3 instanceof Cancellation) == false) goto L27;
        r6.cancel(((Cancellation) r3).f38001a);
    L27:
        return false;
    }

    protected final boolean E() {
        Object r3 = this.f37996a;
        if ((r3 instanceof Cancellation) == true) goto L5;
        return false;
    L5:
        if (((Cancellation) r3).f38001a == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.common.util.concurrent.internal.InternalFutureFailureAccess
    protected final Throwable a() {
        if ((this instanceof Trusted) == false) goto L8;
        Object r3 = this.f37996a;
        if ((r3 instanceof Failure) == true) goto L7;
        return null;
    L7:
        return ((Failure) r3).f38004a;
    L8:
        return null;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable r4, Executor r5) {
        Preconditions.u(r4, "Runnable was null.");
        Preconditions.u(r5, "Executor was null.");
        if (isDone() == true) goto L12;
        Listener r3 = this.f37997b;
        if (r3 == Listener.f38005d) goto L12;
        Listener r6 = new Listener(r4, r5);
    L7:
        r6.f38008c = r3;
        if (f37994f.a(this, r3, r6) == true) goto L9;
        r3 = this.f37997b;
        if (r3 != Listener.f38005d) goto L7;
    L9:
        return;
    L12:
        s(r4, r5);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r8) {
        Object r3 = this.f37996a;
        if (r3 != null) goto L5;
        boolean r4 = true;
    L7:
        if ((r4 | (r3 instanceof SetFuture)) == true) goto L9;
        return false;
    L9:
        if (f37992d == false) goto L11;
        Cancellation r5 = new Cancellation(r8, new CancellationException("Future.cancel() was called."));
    L15:
        AbstractFuture<V> r6 = this;
        boolean r7 = false;
    L17:
        if (f37994f.b(r6, r3, r5) == true) goto L18;
        r3 = r6.f37996a;
        if ((r3 instanceof SetFuture) == true) goto L17;
        return r7;
    L18:
        r(r6, r8);
        if ((r3 instanceof SetFuture) == false) goto L30;
        ListenableFuture r9 = ((SetFuture) r3).f38015b;
        if ((r9 instanceof Trusted) == false) goto L29;
        r6 = (AbstractFuture) r9;
        r3 = r6.f37996a;
        if (r3 != null) goto L25;
        boolean r10 = true;
    L27:
        if ((r10 | (r3 instanceof SetFuture)) == false) goto L30;
        r7 = true;
        goto L17
    L25:
        r10 = false;
        goto L27
    L29:
        r9.cancel(r8);
    L30:
        return true;
    L11:
        if (r8 == false) goto L13;
        r5 = Cancellation.f37999c;
    L14:
        Objects.requireNonNull(r5);
        goto L15
    L13:
        r5 = Cancellation.f38000d;
        goto L14
    L5:
        r4 = false;
        goto L7
    }

    @Override // java.util.concurrent.Future
    public Object get(long r20, TimeUnit r22) {
        long r4 = r22.toNanos(r20);
        if (Thread.interrupted() == true) goto L81;
        Object r6 = this.f37996a;
        if (r6 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & (!(r6 instanceof SetFuture))) == false) goto L13;
        return t(r6);
    L13:
        if (r4 <= 0) goto L15;
        long r11 = System.nanoTime() + r4;
    L17:
        if (r4 < 1000) goto L43;
        Waiter r7 = this.f37998c;
        if (r7 == Waiter.f38022c) goto L40;
        Waiter r15 = new Waiter();
    L21:
        r15.a(r7);
        if (f37994f.c(this, r7, r15) == true) goto L23;
        r7 = this.f37998c;
        if (r7 != Waiter.f38022c) goto L21;
    L23:
        OverflowAvoidingLockSupport.a(this, r4);
        if (Thread.interrupted() == true) goto L36;
        Object r5 = this.f37996a;
        if (r5 == null) goto L28;
        boolean r8 = true;
    L30:
        if ((r8 & (!(r5 instanceof SetFuture))) == true) goto L32;
        r4 = r11 - System.nanoTime();
        if (r4 >= 1000) goto L23;
        A(r15);
        goto L43
    L32:
        return t(r5);
    L28:
        r8 = false;
        goto L30
    L36:
        A(r15);
        throw new InterruptedException();
    L40:
        Object r3 = this.f37996a;
        Objects.requireNonNull(r3);
        return t(r3);
    L43:
        if (r4 <= 0) goto L57;
        Object r10 = this.f37996a;
        if (r10 == null) goto L47;
        boolean r12 = true;
    L49:
        if ((r12 & (!(r10 instanceof SetFuture))) == true) goto L51;
        if (Thread.interrupted() == true) goto L56;
        r4 = r11 - System.nanoTime();
        goto L43
    L56:
        throw new InterruptedException();
    L51:
        return t(r10);
    L47:
        r12 = false;
        goto L49
    L57:
        String r13 = toString();
        String r14 = r22.toString();
        Locale r16 = Locale.ROOT;
        String r17 = r14.toLowerCase(r16);
        String r18 = "Waited " + r20 + " " + r22.toString().toLowerCase(r16);
        if ((r4 + 1000) >= 0) goto L75;
        String r19 = r18 + " (plus ";
        long r21 = -r4;
        long r110 = r22.convert(r21, TimeUnit.NANOSECONDS);
        long r23 = r21 - r22.toNanos(r110);
        if (r110 != 0) goto L62;
    L65:
        boolean r111 = true;
    L66:
        if (r110 <= 0) goto L71;
        String r24 = r19 + r110 + " " + r17;
        if (r111 == false) goto L70;
        r24 = r24 + ",";
    L70:
        r19 = r24 + " ";
    L71:
        if (r111 == false) goto L73;
        r19 = r19 + r23 + " nanoseconds ";
    L73:
        r18 = r19 + "delay)";
        goto L75
    L62:
        if (r23 > 1000) goto L65;
        r111 = false;
    L75:
        if (isDone() == false) goto L79;
        throw new TimeoutException(r18 + " but future completed as timeout expired");
    L79:
        throw new TimeoutException(r18 + " for " + r13);
    L15:
        r11 = 0;
        goto L17
    L7:
        r9 = false;
        goto L9
    L81:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f37996a instanceof Cancellation;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object r3 = this.f37996a;
        if (r3 == null) goto L5;
        boolean r4 = true;
    L7:
        return (!(r3 instanceof SetFuture)) & r4;
    L5:
        r4 = false;
        goto L7
    }

    protected void m() {
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.") == false) goto L5;
        r3.append(getClass().getSimpleName());
    L6:
        r3.append('@');
        r3.append(Integer.toHexString(System.identityHashCode(this)));
        r3.append("[status=");
        if (isCancelled() == false) goto L10;
        r3.append("CANCELLED");
    L13:
        r3.append("]");
        return r3.toString();
    L10:
        if (isDone() == false) goto L12;
        k(r3);
        goto L13
    L12:
        l(r3);
        goto L13
    L5:
        r3.append(getClass().getName());
        goto L6
    }

    protected void w() {
    }

    final void x(Future r3) {
        if (r3 == null) goto L4;
        boolean r4 = true;
    L6:
        if ((r4 & isCancelled()) == false) goto L9;
        r3.cancel(E());
        return;
    L9:
        return;
    L4:
        r4 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String y() {
        if ((this instanceof ScheduledFuture) == true) goto L5;
        return null;
    L5:
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        if (Thread.interrupted() == true) goto L34;
        Object r3 = this.f37996a;
        if (r3 == null) goto L7;
        boolean r4 = true;
    L9:
        if ((r4 & (!(r3 instanceof SetFuture))) == true) goto L11;
        Waiter r5 = this.f37998c;
        if (r5 == Waiter.f38022c) goto L31;
        Waiter r6 = new Waiter();
    L15:
        r6.a(r5);
        if (f37994f.c(this, r5, r6) == true) goto L17;
        r5 = this.f37998c;
        if (r5 != Waiter.f38022c) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r7 = this.f37996a;
        if (r7 == null) goto L22;
        boolean r8 = true;
    L24:
        if ((r8 & (!(r7 instanceof SetFuture))) == false) goto L17;
        return t(r7);
    L22:
        r8 = false;
        goto L24
    L27:
        A(r6);
        throw new InterruptedException();
    L31:
        Object r9 = this.f37996a;
        Objects.requireNonNull(r9);
        return t(r9);
    L11:
        return t(r3);
    L7:
        r4 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }
}
