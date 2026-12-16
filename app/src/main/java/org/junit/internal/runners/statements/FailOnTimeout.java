package org.junit.internal.runners.statements;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.junit.internal.management.ManagementFactory;
import org.junit.internal.management.ThreadMXBean;
import org.junit.runners.model.MultipleFailureException;
import org.junit.runners.model.Statement;
import org.junit.runners.model.TestTimedOutException;

/* JADX INFO: loaded from: classes7.dex */
public class FailOnTimeout extends Statement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Statement f99383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeUnit f99384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f99385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f99386d;

    /* JADX INFO: renamed from: org.junit.internal.runners.statements.FailOnTimeout$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f99387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f99388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TimeUnit f99389c;

        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        static /* synthetic */ long a(Builder r3) {
            return r3.f99388b;
        }

        static /* synthetic */ TimeUnit b(Builder r3) {
            return r3.f99389c;
        }

        static /* synthetic */ boolean c(Builder r3) {
            return r3.f99387a;
        }

        public FailOnTimeout d(Statement r3) {
            if (r3 == null) goto L6;
            return new FailOnTimeout(this, r3, null);
        L6:
            throw new NullPointerException("statement cannot be null");
        }

        public Builder e(boolean r3) {
            this.f99387a = r3;
            return this;
        }

        public Builder f(long r3, TimeUnit r5) {
            if (r3 < 0) goto L10;
            if (r5 == null) goto L8;
            this.f99388b = r3;
            this.f99389c = r5;
            return this;
        L8:
            throw new NullPointerException("TimeUnit cannot be null");
        L10:
            throw new IllegalArgumentException("timeout must be non-negative");
        }

        private Builder() {
            this.f99387a = false;
            this.f99388b = 0;
            this.f99389c = TimeUnit.SECONDS;
        }
    }

    private class CallableStatement implements Callable<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f99390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FailOnTimeout f99391b;

        private CallableStatement(FailOnTimeout r3) {
            this.f99391b = r3;
            this.f99390a = new CountDownLatch(1);
        }

        public void a() {
            this.f99390a.await();
        }

        public Throwable b() {
            this.f99390a.countDown();     // Catch: Throwable -> L5 Exception -> L7
            FailOnTimeout.a(this.f99391b).evaluate();     // Catch: Throwable -> L5 Exception -> L7
            return null;
        L7:
            e = move-exception;
            throw e;
        L5:
            th = move-exception;
            return th;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Throwable call() {
            return b();
        }

        /* synthetic */ CallableStatement(FailOnTimeout r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    /* synthetic */ FailOnTimeout(Builder r3, Statement r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    static /* synthetic */ Statement a(FailOnTimeout r3) {
        return r3.f99383a;
    }

    public static Builder b() {
        return new Builder(null);
    }

    private long c(Thread r4) {
        ThreadMXBean r3 = ManagementFactory.a();
        if (r3.a() == true) goto L9;
        return 0;
    L9:
        return r3.b(r4.getId());
    L11:
        return 0;
    }

    private Exception d(Thread r7) {
        StackTraceElement[] r3 = r7.getStackTrace();
        if (this.f99386d == false) goto L5;
        Thread r4 = g(r7);
    L6:
        TestTimedOutException r5 = new TestTimedOutException(this.f99385c, this.f99384b);
        if (r3 == null) goto L9;
        r5.setStackTrace(r3);
        r7.interrupt();
    L9:
        if (r4 == null) goto L12;
        Exception r8 = new Exception("Appears to be stuck in thread " + r4.getName());
        r8.setStackTrace(f(r4));
        return new MultipleFailureException(Arrays.asList(new Throwable[]{r5, r8}));
    L12:
        return r5;
    L5:
        r4 = null;
        goto L6
    }

    private Throwable e(FutureTask r5, Thread r6) {
        long r3 = this.f99385c;     // Catch: ExecutionException -> L6 InterruptedException -> L8 TimeoutException -> L12
        if (r3 <= 0) goto L11;
        return (Throwable) r5.get(r3, this.f99384b);
    L11:
        return (Throwable) r5.get();
    L8:
        e = move-exception;
        return e;
    L6:
        e = move-exception;
        return e.getCause();
    L13:
        return d(r6);
    }

    private StackTraceElement[] f(Thread r3) {
        return r3.getStackTrace();
    L5:
        return new StackTraceElement[0];
    }

    private Thread g(Thread r10) {
        List r3 = h(r10.getThreadGroup());
        if (r3.isEmpty() == false) goto L5;
        return null;
    L5:
        Iterator r4 = r3.iterator();
        long r5 = 0;
        Thread r6 = null;
    L7:
        if (r4.hasNext() == false) goto L15;
        Thread r7 = (Thread) r4.next();
        if (r7.getState() != Thread.State.RUNNABLE) goto L7;
        long r8 = c(r7);
        if (r6 == null) goto L14;
        if (r8 <= r5) goto L7;
    L14:
        r6 = r7;
        r5 = r8;
        goto L7
    L15:
        if (r6 != r10) goto L17;
        return null;
    L17:
        return r6;
    }

    private List h(ThreadGroup r6) {
        int r3 = Math.max(r6.activeCount() * 2, 100);
        int r4 = 0;
    L4:
        if (r4 >= 5) goto L11;
        Thread[] r5 = new Thread[r3];
        int r7 = r6.enumerate(r5);
        if (r7 < r3) goto L8;
        r3 = r3 + 100;
        r4 = r4 + 1;
        goto L4
    L8:
        return Arrays.asList(r5).subList(0, r7);
    L11:
        return Collections.EMPTY_LIST;
    }

    private ThreadGroup i() {
        if (this.f99386d == true) goto L6;
        return null;
    L6:
        ThreadGroup r3 = new ThreadGroup("FailOnTimeoutGroup");
        if (r3.isDaemon() == false) goto L12;
    L10:
        return r3;
    L12:
        r3.setDaemon(true);     // Catch: SecurityException -> L11
        goto L10
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() {
        CallableStatement r3 = new CallableStatement(this, null);
        FutureTask r4 = new FutureTask(r3);
        Thread r5 = new Thread(i(), r4, "Time-limited test");
        r5.setDaemon(true);
        r5.start();
        r3.a();
        Throwable r6 = e(r4, r5);
        if (r6 != null) goto L5;
        return;
    L5:
        throw r6;
    }

    private FailOnTimeout(Builder r3, Statement r4) {
        this.f99383a = r4;
        this.f99385c = Builder.a(r3);
        this.f99384b = Builder.b(r3);
        this.f99386d = Builder.c(r3);
    }
}
