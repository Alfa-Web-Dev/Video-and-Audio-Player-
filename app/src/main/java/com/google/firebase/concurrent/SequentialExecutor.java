package com.google.firebase.concurrent;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class SequentialExecutor implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f41902f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f41903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque f41904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkerRunningState f41905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f41906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final QueueWorker f41907e;

    private final class QueueWorker implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f41910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SequentialExecutor f41911b;

        private QueueWorker(SequentialExecutor r3) {
            this.f41911b = r3;
        }

        private void a() {
            boolean r3 = false;
            boolean r4 = false;
        L42:
            Deque r5 = SequentialExecutor.a(this.f41911b);     // Catch: Throwable -> L27
            monitor-enter(r5);     // Catch: Throwable -> L27
            if (r3 == false) goto L41;
        L14:
            Runnable r6 = (Runnable) SequentialExecutor.a(this.f41911b).poll();     // Catch: Throwable -> L11
            this.f41910a = r6;     // Catch: Throwable -> L11
            if (r6 == null) goto L16;
            monitor-exit(r5);     // Catch: Throwable -> L11
            r4 = r4 | Thread.interrupted();
            this.f41910a.run();     // Catch: Throwable -> L29 RuntimeException -> L31
        L25:
            this.f41910a = null;     // Catch: Throwable -> L27
        L29:
            th = move-exception;
            this.f41910a = null;     // Catch: Throwable -> L27
            throw th;     // Catch: Throwable -> L27
        L31:
            e = move-exception;
            SequentialExecutor.e().log(Level.SEVERE, "Exception while executing runnable " + this.f41910a, e);     // Catch: Throwable -> L29
            goto L25
        L16:
            SequentialExecutor.c(this.f41911b, WorkerRunningState.f41912a);     // Catch: Throwable -> L11
            monitor-exit(r5);     // Catch: Throwable -> L11
            if (r4 == true) goto L10;
            return;
        L10:
            Thread.currentThread().interrupt();
            return;
        L41:
            WorkerRunningState r7 = SequentialExecutor.b(this.f41911b);     // Catch: Throwable -> L11
            WorkerRunningState r8 = WorkerRunningState.f41915d;     // Catch: Throwable -> L11
            if (r7 == r8) goto L8;
            SequentialExecutor.d(this.f41911b);     // Catch: Throwable -> L11
            SequentialExecutor.c(this.f41911b, r8);     // Catch: Throwable -> L11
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
            monitor-enter(SequentialExecutor.a(this.f41911b));
            SequentialExecutor.c(this.f41911b, WorkerRunningState.f41912a);     // Catch: Throwable -> L10
            throw e;
        L10:
            th = move-exception;
            throw th;
        }

        public String toString() {
            Runnable r3 = this.f41910a;
            if (r3 == null) goto L7;
            return "SequentialExecutorWorker{running=" + r3 + "}";
        L7:
            return "SequentialExecutorWorker{state=" + SequentialExecutor.b(this.f41911b) + "}";
        }

        /* synthetic */ QueueWorker(SequentialExecutor r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    static final enum WorkerRunningState extends Enum<WorkerRunningState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final WorkerRunningState f41912a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final WorkerRunningState f41913b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final WorkerRunningState f41914c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final WorkerRunningState f41915d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ WorkerRunningState[] f41916e = null;

        static {
            f41912a = new WorkerRunningState("IDLE", 0);
            f41913b = new WorkerRunningState("QUEUING", 1);
            f41914c = new WorkerRunningState("QUEUED", 2);
            f41915d = new WorkerRunningState("RUNNING", 3);
            f41916e = d();
        }

        private WorkerRunningState(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ WorkerRunningState[] d() {
            return new WorkerRunningState[]{f41912a, f41913b, f41914c, f41915d};
        }

        public static WorkerRunningState valueOf(String r3) {
            return (WorkerRunningState) Enum.valueOf(WorkerRunningState.class, r3);
        }

        public static WorkerRunningState[] values() {
            return (WorkerRunningState[]) f41916e.clone();
        }
    }

    static {
        f41902f = Logger.getLogger(SequentialExecutor.class.getName());
    }

    SequentialExecutor(Executor r3) {
        this.f41904b = new ArrayDeque();
        this.f41905c = WorkerRunningState.f41912a;
        this.f41906d = 0;
        this.f41907e = new QueueWorker(this, null);
        this.f41903a = (Executor) Preconditions.checkNotNull(r3);
    }

    static /* synthetic */ Deque a(SequentialExecutor r3) {
        return r3.f41904b;
    }

    static /* synthetic */ WorkerRunningState b(SequentialExecutor r3) {
        return r3.f41905c;
    }

    static /* synthetic */ WorkerRunningState c(SequentialExecutor r3, WorkerRunningState r4) {
        r3.f41905c = r4;
        return r4;
    }

    static /* synthetic */ long d(SequentialExecutor r4) {
        long r3 = r4.f41906d;
        r4.f41906d = 1 + r3;
        return r3;
    }

    static /* synthetic */ Logger e() {
        return f41902f;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable r8) {
        Preconditions.checkNotNull(r8);
        Deque r3 = this.f41904b;
        monitor-enter(r3);
        WorkerRunningState r4 = this.f41905c;     // Catch: Throwable -> L52
        if (r4 == WorkerRunningState.f41915d) goto L54;
        WorkerRunningState r5 = WorkerRunningState.f41914c;     // Catch: Throwable -> L52
        if (r4 == r5) goto L54;
        long r6 = this.f41906d;     // Catch: Throwable -> L52
        Runnable r7 = new AnonymousClass1(this, r8);     // Catch: Throwable -> L52
        this.f41904b.add(r7);     // Catch: Throwable -> L52
        WorkerRunningState r9 = WorkerRunningState.f41913b;     // Catch: Throwable -> L52
        this.f41905c = r9;     // Catch: Throwable -> L52
        monitor-exit(r3);     // Catch: Throwable -> L52
        this.f41903a.execute(this.f41907e);     // Catch: Error -> L28 Throwable -> L30
        if (this.f41905c == r9) goto L15;
        return;
    L15:
        Deque r10 = this.f41904b;
        monitor-enter(r10);
    L22:
        th = move-exception;
        throw th;
    L18:
        if (this.f41906d == r6) goto L20;
    L24:
        monitor-exit(r10);     // Catch: Throwable -> L22
        return;
    L20:
        if (this.f41905c != r9) goto L24;
        this.f41905c = r5;     // Catch: Throwable -> L22
    L30:
        e = move-exception;
        Deque r11 = this.f41904b;
        monitor-enter(r11);
        WorkerRunningState r12 = this.f41905c;     // Catch: Throwable -> L38
        if (r12 == WorkerRunningState.f41912a) goto L41;
        if (r12 == WorkerRunningState.f41913b) goto L41;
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
        if (this.f41904b.removeLastOccurrence(r7) == false) goto L43;
        r13 = true;
    L38:
        th = move-exception;
        throw th;
    L54:
        this.f41904b.add(r8);     // Catch: Throwable -> L52
        monitor-exit(r3);     // Catch: Throwable -> L52
        return;
    L52:
        th = move-exception;
        throw th;
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f41903a + "}";
    }
}
