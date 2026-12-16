package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.ListenableFuture;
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

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class AbstractResolvableFuture<V> implements ListenableFuture<V> {
    static final AtomicHelper ATOMIC_HELPER = null;
    static final boolean GENERATE_CANCELLATION_CAUSES = false;
    private static final Object NULL = null;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    private static final Logger log = null;

    @Nullable
    volatile Listener listeners;

    @Nullable
    volatile Object value;

    @Nullable
    volatile Waiter waiters;

    /* JADX INFO: renamed from: androidx.concurrent.futures.AbstractResolvableFuture$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static abstract class AtomicHelper {
        private AtomicHelper() {
        }

        abstract boolean casListeners(AbstractResolvableFuture<?> r3, Listener r4, Listener r5);

        abstract boolean casValue(AbstractResolvableFuture<?> r3, Object r4, Object r5);

        abstract boolean casWaiters(AbstractResolvableFuture<?> r3, Waiter r4, Waiter r5);

        abstract void putNext(Waiter r3, Waiter r4);

        abstract void putThread(Waiter r3, Thread r4);

        /* synthetic */ AtomicHelper(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class Cancellation {
        static final Cancellation CAUSELESS_CANCELLED = null;
        static final Cancellation CAUSELESS_INTERRUPTED = null;

        @Nullable
        final Throwable cause;
        final boolean wasInterrupted;

        static {
            if (AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES == false) goto L6;
            CAUSELESS_CANCELLED = null;
            CAUSELESS_INTERRUPTED = null;
            return;
        L6:
            CAUSELESS_CANCELLED = new Cancellation(false, null);
            CAUSELESS_INTERRUPTED = new Cancellation(true, null);
        }

        Cancellation(boolean r3, @Nullable Throwable r4) {
            this.wasInterrupted = r3;
            this.cause = r4;
        }
    }

    private static final class Failure {
        static final Failure FALLBACK_INSTANCE = null;
        final Throwable exception;

        static {
            final String r3 = "Failure occurred while trying to finish a future.";
            FALLBACK_INSTANCE = new Failure(new AnonymousClass1(r3));
        }

        Failure(Throwable r3) {
            this.exception = (Throwable) AbstractResolvableFuture.checkNotNull(r3);
        }
    }

    private static final class Listener {
        static final Listener TOMBSTONE = null;
        final Executor executor;

        @Nullable
        Listener next;
        final Runnable task;

        static {
            TOMBSTONE = new Listener(null, null);
        }

        Listener(Runnable r3, Executor r4) {
            this.task = r3;
            this.executor = r4;
        }
    }

    private static final class SafeAtomicHelper extends AtomicHelper {
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, Listener> listenersUpdater;
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, Object> valueUpdater;
        final AtomicReferenceFieldUpdater<Waiter, Waiter> waiterNextUpdater;
        final AtomicReferenceFieldUpdater<Waiter, Thread> waiterThreadUpdater;
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, Waiter> waitersUpdater;

        SafeAtomicHelper(AtomicReferenceFieldUpdater<Waiter, Thread> r3, AtomicReferenceFieldUpdater<Waiter, Waiter> r4, AtomicReferenceFieldUpdater<AbstractResolvableFuture, Waiter> r5, AtomicReferenceFieldUpdater<AbstractResolvableFuture, Listener> r6, AtomicReferenceFieldUpdater<AbstractResolvableFuture, Object> r7) {
            super(null);
            this.waiterThreadUpdater = r3;
            this.waiterNextUpdater = r4;
            this.waitersUpdater = r5;
            this.listenersUpdater = r6;
            this.valueUpdater = r7;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        boolean casListeners(AbstractResolvableFuture<?> r3, Listener r4, Listener r5) {
            return a.a(this.listenersUpdater, r3, r4, r5);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        boolean casValue(AbstractResolvableFuture<?> r3, Object r4, Object r5) {
            return a.a(this.valueUpdater, r3, r4, r5);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        boolean casWaiters(AbstractResolvableFuture<?> r3, Waiter r4, Waiter r5) {
            return a.a(this.waitersUpdater, r3, r4, r5);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        void putNext(Waiter r3, Waiter r4) {
            this.waiterNextUpdater.lazySet(r3, r4);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        void putThread(Waiter r3, Thread r4) {
            this.waiterThreadUpdater.lazySet(r3, r4);
        }
    }

    private static final class SetFuture<V> implements Runnable {
        final ListenableFuture<? extends V> future;
        final AbstractResolvableFuture<V> owner;

        SetFuture(AbstractResolvableFuture<V> r3, ListenableFuture<? extends V> r4) {
            this.owner = r3;
            this.future = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.owner.value != this) goto L10;
            Object r3 = AbstractResolvableFuture.getFutureValue(this.future);
            if (AbstractResolvableFuture.ATOMIC_HELPER.casValue(this.owner, this, r3) == false) goto L9;
            AbstractResolvableFuture.complete(this.owner);
            return;
        L9:
            return;
        }
    }

    private static final class SynchronizedHelper extends AtomicHelper {
        SynchronizedHelper() {
            super(null);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        boolean casListeners(AbstractResolvableFuture<?> r3, Listener r4, Listener r5) {
            monitor-enter(r3);
        L8:
            th = move-exception;
            throw th;
        L4:
            if (r3.listeners != r4) goto L11;
            r3.listeners = r5;     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L8
            return false;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        boolean casValue(AbstractResolvableFuture<?> r3, Object r4, Object r5) {
            monitor-enter(r3);
        L8:
            th = move-exception;
            throw th;
        L4:
            if (r3.value != r4) goto L11;
            r3.value = r5;     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L8
            return false;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        boolean casWaiters(AbstractResolvableFuture<?> r3, Waiter r4, Waiter r5) {
            monitor-enter(r3);
        L8:
            th = move-exception;
            throw th;
        L4:
            if (r3.waiters != r4) goto L11;
            r3.waiters = r5;     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            return true;
        L11:
            monitor-exit(r3);     // Catch: Throwable -> L8
            return false;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        void putNext(Waiter r3, Waiter r4) {
            r3.next = r4;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AtomicHelper
        void putThread(Waiter r3, Thread r4) {
            r3.thread = r4;
        }
    }

    private static final class Waiter {
        static final Waiter TOMBSTONE = null;

        @Nullable
        volatile Waiter next;

        @Nullable
        volatile Thread thread;

        static {
            TOMBSTONE = new Waiter(false);
        }

        Waiter(boolean r3) {
        }

        void setNext(Waiter r3) {
            AbstractResolvableFuture.ATOMIC_HELPER.putNext(this, r3);
        }

        void unpark() {
            Thread r3 = this.thread;
            if (r3 == null) goto L6;
            this.thread = null;
            LockSupport.unpark(r3);
            return;
        }

        Waiter() {
            AbstractResolvableFuture.ATOMIC_HELPER.putThread(this, Thread.currentThread());
        }
    }

    static {
        GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        log = Logger.getLogger(AbstractResolvableFuture.class.getName());
        AtomicHelper r3 = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, "next"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Waiter.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Listener.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Object.class, "value"));     // Catch: Throwable -> L5
        th = null;
    L7:
        ATOMIC_HELPER = r3;
        if (th == null) goto L10;
        log.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
    L10:
        NULL = new Object();
        return;
    L5:
        th = th;
        r3 = new SynchronizedHelper();
        goto L7
    }

    protected AbstractResolvableFuture() {
    }

    private void addDoneString(StringBuilder r4) {
        Object r3 = getUninterruptibly(this);     // Catch: RuntimeException -> L5 ExecutionException -> L7 CancellationException -> L10
        r4.append("SUCCESS, result=[");     // Catch: RuntimeException -> L5 ExecutionException -> L7 CancellationException -> L10
        r4.append(userObjectToString(r3));     // Catch: RuntimeException -> L5 ExecutionException -> L7 CancellationException -> L10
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

    private static CancellationException cancellationExceptionWithCause(@Nullable String r3, @Nullable Throwable r4) {
        CancellationException r5 = new CancellationException(r3);
        r5.initCause(r4);
        return r5;
    }

    @NonNull
    static <T> T checkNotNull(@Nullable T r3) {
        r3.getClass();
        return r3;
    }

    private Listener clearListeners(Listener r5) {
    L2:
        Listener r3 = this.listeners;
        if (ATOMIC_HELPER.casListeners(this, r3, Listener.TOMBSTONE) == false) goto L2;
        Listener r4 = r5;
        Listener r6 = r3;
    L5:
        if (r6 == null) goto L7;
        Listener r7 = r6.next;
        r6.next = r4;
        r4 = r6;
        r6 = r7;
        goto L5
    L7:
        return r4;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static void complete(AbstractResolvableFuture<V> r4) {
        Listener r3 = null;
    L3:
        r4.releaseWaiters();
        r4.afterDone();
        Listener r5 = r4.clearListeners(r3);
    L4:
        if (r5 == null) goto L14;
        r3 = r5.next;
        Runnable r6 = r5.task;
        if ((r6 instanceof SetFuture) == false) goto L12;
        SetFuture r7 = (SetFuture) r6;
        r4 = r7.owner;
        if (r4.value != r7) goto L13;
        Object r8 = getFutureValue(r7.future);
        if (ATOMIC_HELPER.casValue(r4, r7, r8) == true) goto L3;
    L13:
        r5 = r3;
        goto L4
    L12:
        executeListener(r6, r5.executor);
        goto L13
    }

    private static void executeListener(Runnable r5, Executor r6) {
        r6.execute(r5);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        log.log(Level.SEVERE, "RuntimeException while executing runnable " + r5 + " with executor " + r6, e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V getDoneValue(Object r3) throws ExecutionException {
        if ((r3 instanceof Cancellation) == true) goto L13;
        if ((r3 instanceof Failure) == true) goto L11;
        if (r3 != NULL) goto L14;
        return null;
    L14:
        return r3;
    L11:
        throw new ExecutionException(((Failure) r3).exception);
    L13:
        throw cancellationExceptionWithCause("Task was cancelled.", ((Cancellation) r3).cause);
    }

    static Object getFutureValue(ListenableFuture<?> r5) {
        if ((r5 instanceof AbstractResolvableFuture) == false) goto L14;
        Object r6 = ((AbstractResolvableFuture) r5).value;
        if ((r6 instanceof Cancellation) == false) goto L38;
        Cancellation r3 = (Cancellation) r6;
        if (r3.wasInterrupted == true) goto L9;
        return r6;
    L9:
        if (r3.cause == null) goto L13;
        return new Cancellation(false, r3.cause);
    L13:
        return Cancellation.CAUSELESS_CANCELLED;
    L38:
        return r6;
    L14:
        boolean r4 = r5.isCancelled();
        if (((!GENERATE_CANCELLATION_CAUSES) & r4) == true) goto L17;
        Object r7 = getUninterruptibly(r5);     // Catch: CancellationException -> L22 Throwable -> L25 ExecutionException -> L33
        if (r7 != null) goto L24;
        return NULL;
    L24:
        return r7;
    L22:
        e = move-exception;
        if (r4 == true) goto L32;
        return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + r5, e));
    L32:
        return new Cancellation(false, e);
    L33:
        e = move-exception;
        return new Failure(e.getCause());
    L25:
        th = move-exception;
        return new Failure(th);
    L17:
        return Cancellation.CAUSELESS_CANCELLED;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    static <V> V getUninterruptibly(Future<V> r3) throws ExecutionException {
        boolean r4 = false;
    L12:
        V r5 = r3.get();     // Catch: Throwable -> L7 InterruptedException -> L11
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

    private void releaseWaiters() {
    L2:
        Waiter r3 = this.waiters;
        if (ATOMIC_HELPER.casWaiters(this, r3, Waiter.TOMBSTONE) == false) goto L2;
    L4:
        if (r3 == null) goto L6;
        r3.unpark();
        r3 = r3.next;
        goto L4
    }

    private void removeWaiter(Waiter r5) {
        r5.thread = null;
    L3:
        Waiter r6 = this.waiters;
        if (r6 == Waiter.TOMBSTONE) goto L19;
        Waiter r3 = null;
    L7:
        if (r6 == null) goto L28;
        Waiter r4 = r6.next;
        if (r6.thread == null) goto L11;
        r3 = r6;
    L18:
        r6 = r4;
        goto L7
    L11:
        if (r3 == null) goto L16;
        r3.next = r4;
        if (r3.thread != null) goto L18;
    L16:
        if (ATOMIC_HELPER.casWaiters(this, r6, r4) == true) goto L18;
    L28:
        return;
    }

    private String userObjectToString(Object r3) {
        if (r3 != this) goto L6;
        return "this future";
    L6:
        return String.valueOf(r3);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable r4, Executor r5) {
        checkNotNull(r4);
        checkNotNull(r5);
        Listener r3 = this.listeners;
        if (r3 == Listener.TOMBSTONE) goto L10;
        Listener r6 = new Listener(r4, r5);
    L5:
        r6.next = r3;
        if (ATOMIC_HELPER.casListeners(this, r3, r6) == true) goto L7;
        r3 = this.listeners;
        if (r3 != Listener.TOMBSTONE) goto L5;
    L7:
        return;
    L10:
        executeListener(r4, r5);
    }

    protected void afterDone() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r8) {
        Object r3 = this.value;
        if (r3 != null) goto L5;
        boolean r4 = true;
    L7:
        if ((r4 | (r3 instanceof SetFuture)) == true) goto L9;
        return false;
    L9:
        if (GENERATE_CANCELLATION_CAUSES == false) goto L11;
        Cancellation r5 = new Cancellation(r8, new CancellationException("Future.cancel() was called."));
    L14:
        AbstractResolvableFuture<V> r6 = this;
        boolean r7 = false;
    L16:
        if (ATOMIC_HELPER.casValue(r6, r3, r5) == true) goto L17;
        r3 = r6.value;
        if ((r3 instanceof SetFuture) == true) goto L16;
        return r7;
    L17:
        if (r8 == false) goto L19;
        r6.interruptTask();
    L19:
        complete(r6);
        if ((r3 instanceof SetFuture) == false) goto L31;
        ListenableFuture<? extends V> r9 = ((SetFuture) r3).future;
        if ((r9 instanceof AbstractResolvableFuture) == false) goto L30;
        r6 = (AbstractResolvableFuture) r9;
        r3 = r6.value;
        if (r3 != null) goto L26;
        boolean r10 = true;
    L28:
        if ((r10 | (r3 instanceof SetFuture)) == false) goto L31;
        r7 = true;
        goto L16
    L26:
        r10 = false;
        goto L28
    L30:
        r9.cancel(r8);
    L31:
        return true;
    L11:
        if (r8 == false) goto L13;
        r5 = Cancellation.CAUSELESS_INTERRUPTED;
        goto L14
    L13:
        r5 = Cancellation.CAUSELESS_CANCELLED;
        goto L14
    L5:
        r4 = false;
        goto L7
    }

    @Override // java.util.concurrent.Future
    public final V get(long r20, TimeUnit r22) throws InterruptedException, TimeoutException, ExecutionException {
        long r4 = r22.toNanos(r20);
        if (Thread.interrupted() == true) goto L81;
        Object r6 = this.value;
        if (r6 == null) goto L7;
        boolean r9 = true;
    L9:
        if ((r9 & (!(r6 instanceof SetFuture))) == false) goto L13;
        return getDoneValue(r6);
    L13:
        if (r4 <= 0) goto L15;
        long r11 = System.nanoTime() + r4;
    L17:
        if (r4 < 1000) goto L43;
        Waiter r7 = this.waiters;
        if (r7 == Waiter.TOMBSTONE) goto L41;
        Waiter r15 = new Waiter();
    L21:
        r15.setNext(r7);
        if (ATOMIC_HELPER.casWaiters(this, r7, r15) == true) goto L23;
        r7 = this.waiters;
        if (r7 != Waiter.TOMBSTONE) goto L21;
    L23:
        LockSupport.parkNanos(this, r4);
        if (Thread.interrupted() == true) goto L36;
        Object r5 = this.value;
        if (r5 == null) goto L28;
        boolean r8 = true;
    L30:
        if ((r8 & (!(r5 instanceof SetFuture))) == true) goto L32;
        r4 = r11 - System.nanoTime();
        if (r4 >= 1000) goto L23;
        removeWaiter(r15);
        goto L43
    L32:
        return getDoneValue(r5);
    L28:
        r8 = false;
        goto L30
    L36:
        removeWaiter(r15);
        throw new InterruptedException();
    L41:
        return getDoneValue(this.value);
    L43:
        if (r4 <= 0) goto L57;
        Object r10 = this.value;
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
        return getDoneValue(r10);
    L47:
        r12 = false;
        goto L49
    L57:
        String r13 = toString();
        String r14 = r22.toString();
        Locale r16 = Locale.ROOT;
        String r17 = r14.toLowerCase(r16);
        String r3 = "Waited " + r20 + " " + r22.toString().toLowerCase(r16);
        if ((r4 + 1000) >= 0) goto L75;
        String r18 = r3 + " (plus ";
        long r19 = -r4;
        long r110 = r22.convert(r19, TimeUnit.NANOSECONDS);
        long r21 = r19 - r22.toNanos(r110);
        if (r110 != 0) goto L62;
    L65:
        boolean r111 = true;
    L66:
        if (r110 <= 0) goto L71;
        String r23 = r18 + r110 + " " + r17;
        if (r111 == false) goto L70;
        r23 = r23 + ",";
    L70:
        r18 = r23 + " ";
    L71:
        if (r111 == false) goto L73;
        r18 = r18 + r21 + " nanoseconds ";
    L73:
        r3 = r18 + "delay)";
        goto L75
    L62:
        if (r21 > 1000) goto L65;
        r111 = false;
    L75:
        if (isDone() == false) goto L79;
        throw new TimeoutException(r3 + " but future completed as timeout expired");
    L79:
        throw new TimeoutException(r3 + " for " + r13);
    L15:
        r11 = 0;
        goto L17
    L7:
        r9 = false;
        goto L9
    L81:
        throw new InterruptedException();
    }

    protected void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof Cancellation;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object r3 = this.value;
        if (r3 == null) goto L5;
        boolean r4 = true;
    L7:
        return (!(r3 instanceof SetFuture)) & r4;
    L5:
        r4 = false;
        goto L7
    }

    final void maybePropagateCancellationTo(@Nullable Future<?> r3) {
        if (r3 == null) goto L4;
        boolean r4 = true;
    L6:
        if ((r4 & isCancelled()) == false) goto L9;
        r3.cancel(wasInterrupted());
        return;
    L9:
        return;
    L4:
        r4 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected String pendingToString() {
        Object r3 = this.value;
        if ((r3 instanceof SetFuture) == false) goto L7;
        return "setFuture=[" + userObjectToString(((SetFuture) r3).future) + "]";
    L7:
        if ((this instanceof ScheduledFuture) == true) goto L9;
        return null;
    L9:
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected boolean set(@Nullable V r3) {
        if (r3 != null) goto L5;
        r3 = (V) NULL;
    L5:
        if (ATOMIC_HELPER.casValue(this, null, r3) == false) goto L8;
        complete(this);
        return true;
    L8:
        return false;
    }

    protected boolean setException(Throwable r3) {
        Failure r4 = new Failure((Throwable) checkNotNull(r3));
        if (ATOMIC_HELPER.casValue(this, null, r4) == false) goto L6;
        complete(this);
        return true;
    L6:
        return false;
    }

    protected boolean setFuture(ListenableFuture<? extends V> r6) {
        checkNotNull(r6);
        Object r3 = this.value;
        if (r3 != null) goto L23;
        if (r6.isDone() == false) goto L11;
        Object r7 = getFutureValue(r6);
        if (ATOMIC_HELPER.casValue(this, null, r7) == false) goto L10;
        complete(this);
        return true;
    L10:
        return false;
    L11:
        SetFuture r4 = new SetFuture(this, r6);
        if (ATOMIC_HELPER.casValue(this, null, r4) == true) goto L26;
        r3 = this.value;
        goto L23
    L26:
        r6.addListener(r4, DirectExecutor.INSTANCE);     // Catch: Throwable -> L15
    L20:
        return true;
    L15:
        th = move-exception;
        Failure r5 = new Failure(th);     // Catch: Throwable -> L18
    L19:
        ATOMIC_HELPER.casValue(this, r4, r5);
    L18:
        r5 = Failure.FALLBACK_INSTANCE;
    L23:
        if ((r3 instanceof Cancellation) == false) goto L25;
        r6.cancel(((Cancellation) r3).wasInterrupted);
    L25:
        return false;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(super.toString());
        r3.append("[status=");
        if (isCancelled() == false) goto L6;
        r3.append("CANCELLED");
    L20:
        r3.append("]");
        return r3.toString();
    L6:
        if (isDone() == false) goto L22;
        addDoneString(r3);
        goto L20
    L22:
        String r4 = pendingToString();     // Catch: RuntimeException -> L10
    L12:
        if (r4 == null) goto L17;
        if (r4.isEmpty() == true) goto L17;
        r3.append("PENDING, info=[");
        r3.append(r4);
        r3.append("]");
    L17:
        if (isDone() == false) goto L19;
        addDoneString(r3);
        goto L20
    L19:
        r3.append("PENDING");
    L10:
        e = move-exception;
        r4 = "Exception thrown from implementation: " + e.getClass();
        goto L12
    }

    protected final boolean wasInterrupted() {
        Object r3 = this.value;
        if ((r3 instanceof Cancellation) == true) goto L5;
        return false;
    L5:
        if (((Cancellation) r3).wasInterrupted == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException, ExecutionException {
        if (Thread.interrupted() == true) goto L34;
        Object r3 = this.value;
        if (r3 == null) goto L7;
        boolean r4 = true;
    L9:
        if ((r4 & (!(r3 instanceof SetFuture))) == true) goto L11;
        Waiter r5 = this.waiters;
        if (r5 == Waiter.TOMBSTONE) goto L32;
        Waiter r6 = new Waiter();
    L15:
        r6.setNext(r5);
        if (ATOMIC_HELPER.casWaiters(this, r5, r6) == true) goto L17;
        r5 = this.waiters;
        if (r5 != Waiter.TOMBSTONE) goto L15;
    L17:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L27;
        Object r7 = this.value;
        if (r7 == null) goto L22;
        boolean r8 = true;
    L24:
        if ((r8 & (!(r7 instanceof SetFuture))) == false) goto L17;
        return getDoneValue(r7);
    L22:
        r8 = false;
        goto L24
    L27:
        removeWaiter(r6);
        throw new InterruptedException();
    L32:
        return getDoneValue(this.value);
    L11:
        return getDoneValue(r3);
    L7:
        r4 = false;
        goto L9
    L34:
        throw new InterruptedException();
    }
}
