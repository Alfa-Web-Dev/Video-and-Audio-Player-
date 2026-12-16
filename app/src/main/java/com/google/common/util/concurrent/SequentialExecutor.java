package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class SequentialExecutor implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f38284f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f38285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque f38286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkerRunningState f38287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f38288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final QueueWorker f38289e;

    private final class QueueWorker implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f38291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SequentialExecutor f38292b;

        private QueueWorker(SequentialExecutor r3) {
            this.f38292b = r3;
        }

        private void a() {
            boolean r3 = false;
            boolean r4 = false;
        L42:
            Deque r5 = SequentialExecutor.a(this.f38292b);     // Catch: Throwable -> L27
            monitor-enter(r5);     // Catch: Throwable -> L27
            if (r3 == false) goto L41;
        L14:
            Runnable r6 = (Runnable) SequentialExecutor.a(this.f38292b).poll();     // Catch: Throwable -> L11
            this.f38291a = r6;     // Catch: Throwable -> L11
            if (r6 == null) goto L16;
            monitor-exit(r5);     // Catch: Throwable -> L11
            r4 = r4 | Thread.interrupted();
            this.f38291a.run();     // Catch: Throwable -> L29 RuntimeException -> L31
        L25:
            this.f38291a = null;     // Catch: Throwable -> L27
        L29:
            th = move-exception;
            this.f38291a = null;     // Catch: Throwable -> L27
            throw th;     // Catch: Throwable -> L27
        L31:
            e = move-exception;
            SequentialExecutor.e().log(Level.SEVERE, "Exception while executing runnable " + this.f38291a, e);     // Catch: Throwable -> L29
            goto L25
        L16:
            SequentialExecutor.c(this.f38292b, WorkerRunningState.f38293a);     // Catch: Throwable -> L11
            monitor-exit(r5);     // Catch: Throwable -> L11
            if (r4 == true) goto L10;
            return;
        L10:
            Thread.currentThread().interrupt();
            return;
        L41:
            WorkerRunningState r7 = SequentialExecutor.b(this.f38292b);     // Catch: Throwable -> L11
            WorkerRunningState r8 = WorkerRunningState.f38296d;     // Catch: Throwable -> L11
            if (r7 == r8) goto L8;
            SequentialExecutor.d(this.f38292b);     // Catch: Throwable -> L11
            SequentialExecutor.c(this.f38292b, r8);     // Catch: Throwable -> L11
            r3 = true;
            goto L14
        L8:
            monitor-exit(r5);     // Catch: Throwable -> L11
            if (r4 == true) goto L10;
            return;
        L11:
            th = move-exception;
            throw th;     // Catch: Throwable -> L27
        L27:
            th = move-exception;
            if (r4 == false) goto L40;
            Thread.currentThread().interrupt();
        L40:
            throw th;
        }

        @Override // java.lang.Runnable
        public void run() {
            a();     // Catch: Error -> L4
            return;
        L4:
            e = move-exception;
            monitor-enter(SequentialExecutor.a(this.f38292b));
            SequentialExecutor.c(this.f38292b, WorkerRunningState.f38293a);     // Catch: Throwable -> L10
            throw e;
        L10:
            th = move-exception;
            throw th;
        }

        public String toString() {
            Runnable r3 = this.f38291a;
            if (r3 == null) goto L7;
            return "SequentialExecutorWorker{running=" + r3 + "}";
        L7:
            return "SequentialExecutorWorker{state=" + SequentialExecutor.b(this.f38292b) + "}";
        }

        /* synthetic */ QueueWorker(SequentialExecutor r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    static final enum WorkerRunningState extends Enum<WorkerRunningState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final WorkerRunningState f38293a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final WorkerRunningState f38294b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final WorkerRunningState f38295c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final WorkerRunningState f38296d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ WorkerRunningState[] f38297e = null;

        static {
            f38293a = new WorkerRunningState("IDLE", 0);
            f38294b = new WorkerRunningState("QUEUING", 1);
            f38295c = new WorkerRunningState("QUEUED", 2);
            f38296d = new WorkerRunningState("RUNNING", 3);
            f38297e = d();
        }

        private WorkerRunningState(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ WorkerRunningState[] d() {
            return new WorkerRunningState[]{f38293a, f38294b, f38295c, f38296d};
        }

        public static WorkerRunningState valueOf(String r3) {
            return (WorkerRunningState) Enum.valueOf(WorkerRunningState.class, r3);
        }

        public static WorkerRunningState[] values() {
            return (WorkerRunningState[]) f38297e.clone();
        }
    }

    static {
        f38284f = Logger.getLogger(SequentialExecutor.class.getName());
    }

    SequentialExecutor(Executor r3) {
        this.f38286b = new ArrayDeque();
        this.f38287c = WorkerRunningState.f38293a;
        this.f38288d = 0;
        this.f38289e = new QueueWorker(this, null);
        this.f38285a = (Executor) Preconditions.t(r3);
    }

    static /* synthetic */ Deque a(SequentialExecutor r3) {
        return r3.f38286b;
    }

    static /* synthetic */ WorkerRunningState b(SequentialExecutor r3) {
        return r3.f38287c;
    }

    static /* synthetic */ WorkerRunningState c(SequentialExecutor r3, WorkerRunningState r4) {
        r3.f38287c = r4;
        return r4;
    }

    static /* synthetic */ long d(SequentialExecutor r4) {
        long r3 = r4.f38288d;
        r4.f38288d = 1 + r3;
        return r3;
    }

    static /* synthetic */ Logger e() {
        return f38284f;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable r8) {
        Preconditions.t(r8);
        Deque r3 = this.f38286b;
        monitor-enter(r3);
        WorkerRunningState r4 = this.f38287c;     // Catch: Throwable -> L52
        if (r4 == WorkerRunningState.f38296d) goto L54;
        WorkerRunningState r5 = WorkerRunningState.f38295c;     // Catch: Throwable -> L52
        if (r4 == r5) goto L54;
        long r6 = this.f38288d;     // Catch: Throwable -> L52
        Runnable r7 = new AnonymousClass1(this, r8);     // Catch: Throwable -> L52
        this.f38286b.add(r7);     // Catch: Throwable -> L52
        WorkerRunningState r9 = WorkerRunningState.f38294b;     // Catch: Throwable -> L52
        this.f38287c = r9;     // Catch: Throwable -> L52
        monitor-exit(r3);     // Catch: Throwable -> L52
        this.f38285a.execute(this.f38289e);     // Catch: Error -> L28 Throwable -> L30
        if (this.f38287c == r9) goto L15;
        return;
    L15:
        Deque r10 = this.f38286b;
        monitor-enter(r10);
    L22:
        th = move-exception;
        throw th;
    L18:
        if (this.f38288d == r6) goto L20;
    L24:
        monitor-exit(r10);     // Catch: Throwable -> L22
        return;
    L20:
        if (this.f38287c != r9) goto L24;
        this.f38287c = r5;     // Catch: Throwable -> L22
    L30:
        e = move-exception;
        Deque r11 = this.f38286b;
        monitor-enter(r11);
        WorkerRunningState r12 = this.f38287c;     // Catch: Throwable -> L38
        if (r12 == WorkerRunningState.f38293a) goto L41;
        if (r12 == WorkerRunningState.f38294b) goto L41;
    L43:
        boolean r13 = false;
    L45:
        if ((e instanceof RejectedExecutionException) == false) goto L49;
        if (r13 == true) goto L49;
        monitor-exit(r11);     // Catch: Throwable -> L38
        return;
    L49:
        throw e;     // Catch: Throwable -> L38
    L41:
        if (this.f38286b.removeLastOccurrence(r7) == false) goto L43;
        r13 = true;
    L38:
        th = move-exception;
        throw th;
    L54:
        this.f38286b.add(r8);     // Catch: Throwable -> L52
        monitor-exit(r3);     // Catch: Throwable -> L52
        return;
    L52:
        th = move-exception;
        throw th;
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f38285a + "}";
    }
}
