package com.mbridge.msdk.dycreator.bus;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
final class BackgroundPoster implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f53203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f53204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventBus f53205c;

    BackgroundPoster(EventBus r3) {
        this.f53205c = r3;
        this.f53203a = new PendingPostQueue();
    }

    public void enqueue(Subscription r3, Object r4) {
        PendingPost r5 = PendingPost.a(r3, r4);
        monitor-enter(this);
        this.f53203a.a(r5);     // Catch: Throwable -> L7
        if (this.f53204b == true) goto L9;
        this.f53204b = true;     // Catch: Throwable -> L7
        EventBus.f53206n.execute(this);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Runnable
    public void run() {
    L29:
        PendingPost r3 = this.f53203a.a(1000);     // Catch: Throwable -> L18 InterruptedException -> L20
        if (r3 != null) goto L22;
        monitor-enter(this);     // Catch: Throwable -> L18 InterruptedException -> L20
        r3 = this.f53203a.a();     // Catch: Throwable -> L12
        if (r3 == null) goto L8;
        monitor-exit(this);     // Catch: Throwable -> L12
        goto L22
    L8:
        this.f53204b = false;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        this.f53204b = false;
        return;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18 InterruptedException -> L20
    L22:
        this.f53205c.a(r3);     // Catch: Throwable -> L18 InterruptedException -> L20
    L18:
        th = move-exception;
        this.f53204b = false;
        throw th;
    L20:
        e = move-exception;
        Log.w("Event", Thread.currentThread().getName() + " was interruppted", e);     // Catch: Throwable -> L18
        this.f53204b = false;
    }
}
