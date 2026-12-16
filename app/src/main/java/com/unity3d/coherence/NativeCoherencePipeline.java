package com.unity3d.coherence;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes6.dex */
final class NativeCoherencePipeline implements CoherencePipeline {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f79955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReentrantReadWriteLock f79956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f79957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f79958d;

    private void a(long[] r8) {
        if (r8 == null) goto L11;
        int r3 = 0;
    L6:
        if (r3 >= r8.length) goto L15;
        long r4 = r8[r3];
        if (r4 == 0) goto L10;
        CoherenceBridge.vmDrop(this.f79955a, r4);
        r8[r3] = 0;
    L10:
        r3 = r3 + 1;
        goto L6
    L15:
        return;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f79956b.writeLock().lock();
    L10:
        th = move-exception;
        this.f79956b.writeLock().unlock();
        throw th;
    L4:
        if (this.f79958d == false) goto L8;
    L5:
        this.f79956b.writeLock().unlock();
        return;
    L8:
        this.f79958d = true;     // Catch: Throwable -> L10
        a(this.f79957c);     // Catch: Throwable -> L10
        this.f79957c = new long[0];     // Catch: Throwable -> L10
        goto L5
    }
}
