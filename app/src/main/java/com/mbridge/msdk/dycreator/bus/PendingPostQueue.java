package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes5.dex */
final class PendingPostQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PendingPost f53234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PendingPost f53235b;

    PendingPostQueue() {
    }

    synchronized void a(PendingPost r3) {
        monitor-enter(this);
        if (r3 == null) goto L18;
        PendingPost r4 = this.f53235b;     // Catch: Throwable -> L7
        if (r4 == null) goto L10;
        r4.f53233c = r3;     // Catch: Throwable -> L7
        this.f53235b = r3;     // Catch: Throwable -> L7
    L12:
        notifyAll();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L10:
        if (this.f53234a != null) goto L16;
        this.f53235b = r3;     // Catch: Throwable -> L7
        this.f53234a = r3;     // Catch: Throwable -> L7
        goto L12
    L16:
        throw new IllegalStateException("Head present, but no tail");     // Catch: Throwable -> L7
    L18:
        throw new NullPointerException("null cannot be enqueued");     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    synchronized PendingPost a() {
        monitor-enter(this);
        PendingPost r3 = this.f53234a;     // Catch: Throwable -> L9
        if (r3 == null) goto L11;
        PendingPost r4 = r3.f53233c;     // Catch: Throwable -> L9
        this.f53234a = r4;     // Catch: Throwable -> L9
        if (r4 != null) goto L11;
        this.f53235b = null;     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);
        return r3;
    L9:
        th = move-exception;
        throw th;
    }

    synchronized PendingPost a(int r3) throws InterruptedException {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f53234a != null) goto L8;
        wait(r3);     // Catch: Throwable -> L6
    L8:
        PendingPost r4 = a();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    }
}
