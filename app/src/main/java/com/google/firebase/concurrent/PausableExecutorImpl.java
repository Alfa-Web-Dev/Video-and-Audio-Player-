package com.google.firebase.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
final class PausableExecutorImpl implements PausableExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f41897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f41898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LinkedBlockingQueue f41899c;

    private void a() {
        if (this.f41897a == true) goto L11;
        Runnable r3 = (Runnable) this.f41899c.poll();
    L6:
        if (r3 == null) goto L18;
        this.f41898b.execute(r3);
        if (this.f41897a == false) goto L9;
        r3 = null;
        goto L6
    L9:
        r3 = (Runnable) this.f41899c.poll();
        goto L6
    L18:
        return;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        this.f41899c.offer(r3);
        a();
    }
}
