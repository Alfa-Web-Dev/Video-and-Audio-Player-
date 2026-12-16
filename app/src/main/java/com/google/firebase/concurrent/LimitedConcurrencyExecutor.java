package com.google.firebase.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes4.dex */
class LimitedConcurrencyExecutor implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f41893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Semaphore f41894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedBlockingQueue f41895c;

    public static /* synthetic */ void a(LimitedConcurrencyExecutor r3, Runnable r4) {
        r3.getClass();
        r4.run();     // Catch: Throwable -> L6
        r3.f41894b.release();
        r3.d();
        return;
    L6:
        th = move-exception;
        r3.f41894b.release();
        r3.d();
        throw th;
    }

    private Runnable b(final Runnable r3) {
        return new w(this, r3);
    }

    private void d() {
    L3:
        if (this.f41894b.tryAcquire() == false) goto L11;
        Runnable r3 = (Runnable) this.f41895c.poll();
        if (r3 == null) goto L7;
        this.f41893a.execute(b(r3));
        goto L3
    L7:
        this.f41894b.release();
        return;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        this.f41895c.offer(r3);
        d();
    }
}
