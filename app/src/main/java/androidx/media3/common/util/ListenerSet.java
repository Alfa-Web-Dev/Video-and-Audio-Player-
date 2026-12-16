package androidx.media3.common.util;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.media3.common.FlagSet;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ListenerSet<T> {
    private static final int MSG_ITERATION_FINISHED = 1;

    @Nullable
    private final Clock clock;
    private final ArrayDeque<Runnable> flushingEvents;

    @Nullable
    private final IterationFinishedEvent<T> iterationFinishedEvent;

    @Nullable
    private final HandlerWrapper iterationFinishedHandler;
    private final CopyOnWriteArraySet<ListenerHolder<T>> listeners;
    private final ArrayDeque<Runnable> queuedEvents;

    @GuardedBy("releasedLock")
    private boolean released;
    private final Object releasedLock;
    private final Thread thread;
    private boolean throwsWhenUsingWrongThread;

    public interface Event<T> {
        void invoke(T r3);
    }

    public interface IterationFinishedEvent<T> {
        void invoke(T r3, FlagSet r4);
    }

    private static final class ListenerHolder<T> {
        private FlagSet.Builder flagsBuilder;
        public final T listener;
        private boolean needsIterationFinishedEvent;
        private boolean released;

        public ListenerHolder(T r3) {
            this.listener = r3;
            this.flagsBuilder = new FlagSet.Builder();
        }

        static /* synthetic */ void access$000(ListenerHolder r3, IterationFinishedEvent r4) {
            r3.release(r4);
        }

        private void release(@Nullable IterationFinishedEvent<T> r3) {
            this.released = true;
            if (r3 != null) goto L5;
            return;
        L5:
            if (this.needsIterationFinishedEvent == false) goto L9;
            this.needsIterationFinishedEvent = false;
            r3.invoke(this.listener, this.flagsBuilder.build());
            return;
        }

        public boolean equals(@Nullable Object r3) {
            if (this != r3) goto L5;
            return true;
        L5:
            if (r3 != null) goto L7;
            return false;
        L7:
            if (ListenerHolder.class == r3.getClass()) goto L10;
            return false;
        L10:
            return this.listener.equals(((ListenerHolder) r3).listener);
        }

        public int hashCode() {
            return this.listener.hashCode();
        }

        public void invoke(int r3, Event<T> r4) {
            if (this.released == false) goto L5;
            return;
        L5:
            if (r3 == (-1)) goto L7;
            this.flagsBuilder.add(r3);
        L7:
            this.needsIterationFinishedEvent = true;
            r4.invoke(this.listener);
        }

        public void iterationFinished(IterationFinishedEvent<T> r3) {
            if (this.released == false) goto L5;
            return;
        L5:
            if (this.needsIterationFinishedEvent == false) goto L9;
            FlagSet r4 = this.flagsBuilder.build();
            this.flagsBuilder = new FlagSet.Builder();
            this.needsIterationFinishedEvent = false;
            r3.invoke(this.listener, r4);
            return;
        }
    }

    public ListenerSet(Looper r3) {
        this(r3.getThread());
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet r3, int r4, Event r5) {
        Iterator r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        ((ListenerHolder) r6.next()).invoke(r4, r5);
        goto L4
    }

    public static /* synthetic */ boolean b(ListenerSet r3, Message r4) {
        return r3.handleMessage(r4);
    }

    private boolean handleMessage(Message r4) {
        IterationFinishedEvent<T> r5 = (IterationFinishedEvent) Preconditions.t(this.iterationFinishedEvent);
        Iterator<ListenerHolder<T>> r3 = this.listeners.iterator();
    L4:
        if (r3.hasNext() == false) goto L7;
        r3.next().iterationFinished(r5);
        if (((HandlerWrapper) Preconditions.t(this.iterationFinishedHandler)).hasMessages(1) == false) goto L4;
    L7:
        return true;
    }

    private void verifyCurrentThread() {
        if (this.throwsWhenUsingWrongThread == true) goto L6;
        return;
    L6:
        if (Thread.currentThread() != this.thread) goto L8;
        boolean r3 = true;
    L9:
        Preconditions.z(r3);
        return;
    L8:
        r3 = false;
        goto L9
    }

    public void add(T r4) {
        Preconditions.t(r4);
        Object r3 = this.releasedLock;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.released == false) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        this.listeners.add(new ListenerHolder(r4));     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
    }

    public void clear() {
        verifyCurrentThread();
        Iterator<ListenerHolder<T>> r3 = this.listeners.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ListenerHolder.access$000(r3.next(), this.iterationFinishedEvent);
        goto L4
    L6:
        this.listeners.clear();
    }

    @CheckResult
    public ListenerSet<T> copy(Looper r3, @Nullable IterationFinishedEvent<T> r4) {
        return copy(r3, this.clock, r4);
    }

    public void flushEvents() {
        verifyCurrentThread();
        if (this.queuedEvents.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.iterationFinishedEvent != null) goto L8;
    L10:
        boolean r3 = this.flushingEvents.isEmpty();
        this.flushingEvents.addAll(this.queuedEvents);
        this.queuedEvents.clear();
        if (r3 == true) goto L14;
        return;
    L14:
        if (this.flushingEvents.isEmpty() == true) goto L19;
        this.flushingEvents.peekFirst().run();
        this.flushingEvents.removeFirst();
        goto L14
    L19:
        return;
    L8:
        if (((HandlerWrapper) Preconditions.t(this.iterationFinishedHandler)).hasMessages(1) == true) goto L10;
        HandlerWrapper r4 = this.iterationFinishedHandler;
        r4.sendMessageAtFrontOfQueue(r4.obtainMessage(1));
        goto L10
    }

    public void queueEvent(Event<T> r3) {
        queueEvent(-1, r3);
    }

    public void release() {
        verifyCurrentThread();
        Object r3 = this.releasedLock;
        monitor-enter(r3);
        this.released = true;     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        Iterator<ListenerHolder<T>> r4 = this.listeners.iterator();
    L9:
        if (r4.hasNext() == false) goto L11;
        ListenerHolder.access$000(r4.next(), this.iterationFinishedEvent);
        goto L9
    L11:
        this.listeners.clear();
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public void remove(T r4) {
        verifyCurrentThread();
        Iterator<ListenerHolder<T>> r3 = this.listeners.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        ListenerHolder<T> r5 = r3.next();
        if (r5.listener.equals(r4) == false) goto L4;
        ListenerHolder.access$000(r5, this.iterationFinishedEvent);
        this.listeners.remove(r5);
        goto L4
    }

    public void sendEvent(Event<T> r3) {
        sendEvent(-1, r3);
    }

    @Deprecated
    public void setThrowsWhenUsingWrongThread(boolean r3) {
        this.throwsWhenUsingWrongThread = r3;
    }

    public int size() {
        verifyCurrentThread();
        return this.listeners.size();
    }

    public ListenerSet(Thread r8) {
        this(new CopyOnWriteArraySet(), null, r8, null, null, true);
    }

    @CheckResult
    public ListenerSet<T> copy(Looper r3) {
        return copy(r3, this.clock, this.iterationFinishedEvent);
    }

    public void queueEvent(final int r4, final Event<T> r5) {
        verifyCurrentThread();
        final CopyOnWriteArraySet r3 = new CopyOnWriteArraySet(this.listeners);
        this.queuedEvents.add(new e(r3, r4, r5));
    }

    public void sendEvent(int r3, Event<T> r4) {
        queueEvent(r3, r4);
        flushEvents();
    }

    public ListenerSet(Looper r8, Clock r9, @Nullable IterationFinishedEvent<T> r10) {
        this(new CopyOnWriteArraySet(), r8, r8.getThread(), r9, r10, true);
    }

    @CheckResult
    public ListenerSet<T> copy(Clock r8) {
        HandlerWrapper r3 = this.iterationFinishedHandler;
        if (r3 == null) goto L7;
        return copy(r3.getLooper(), r8, this.iterationFinishedEvent);
    L7:
        return new ListenerSet(this.listeners, null, this.thread, r8, null, this.throwsWhenUsingWrongThread);
    }

    private ListenerSet(CopyOnWriteArraySet<ListenerHolder<T>> r3, @Nullable Looper r4, Thread r5, @Nullable Clock r6, @Nullable IterationFinishedEvent<T> r7, boolean r8) {
        this.clock = r6;
        this.thread = r5;
        this.listeners = r3;
        this.iterationFinishedEvent = r7;
        this.releasedLock = new Object();
        this.flushingEvents = new ArrayDeque();
        this.queuedEvents = new ArrayDeque();
        if (r4 == null) goto L7;
        if (r6 == null) goto L7;
        if (r7 == null) goto L7;
        this.iterationFinishedHandler = r6.createHandler(r4, new d(this));
    L8:
        this.throwsWhenUsingWrongThread = r8;
        return;
    L7:
        this.iterationFinishedHandler = null;
        goto L8
    }

    @CheckResult
    public ListenerSet<T> copy(Looper r9, @Nullable Clock r10, @Nullable IterationFinishedEvent<T> r11) {
        if (r10 != null) goto L6;
        if (r11 == null) goto L6;
        boolean r3 = false;
    L7:
        Preconditions.z(r3);
        return new ListenerSet(this.listeners, r9, r9.getThread(), r10, r11, this.throwsWhenUsingWrongThread);
    L6:
        r3 = true;
        goto L7
    }
}
