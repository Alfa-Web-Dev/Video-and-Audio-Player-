package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class ExecutionList {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f38195c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RunnableExecutorPair f38196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f38197b;

    private static final class RunnableExecutorPair {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f38198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f38199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RunnableExecutorPair f38200c;

        RunnableExecutorPair(Runnable r3, Executor r4, RunnableExecutorPair r5) {
            this.f38198a = r3;
            this.f38199b = r4;
            this.f38200c = r5;
        }
    }

    static {
        f38195c = Logger.getLogger(ExecutionList.class.getName());
    }

    public ExecutionList() {
    }

    private static void c(Runnable r5, Executor r6) {
        r6.execute(r5);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        f38195c.log(Level.SEVERE, "RuntimeException while executing runnable " + r5 + " with executor " + r6, e);
    }

    public void a(Runnable r3, Executor r4) {
        Preconditions.u(r3, "Runnable was null.");
        Preconditions.u(r4, "Executor was null.");
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f38197b == true) goto L11;
        this.f38196a = new RunnableExecutorPair(r3, r4, this.f38196a);     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L9
        c(r3, r4);
    }

    public void b() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f38197b == false) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L9:
        this.f38197b = true;     // Catch: Throwable -> L7
        RunnableExecutorPair r3 = this.f38196a;     // Catch: Throwable -> L7
        RunnableExecutorPair r4 = null;
        this.f38196a = null;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
    L11:
        if (r3 == null) goto L13;
        RunnableExecutorPair r5 = r3.f38200c;
        r3.f38200c = r4;
        r4 = r3;
        r3 = r5;
    L13:
        if (r4 == null) goto L15;
        c(r4.f38198a, r4.f38199b);
        r4 = r4.f38200c;
        goto L13
    }
}
