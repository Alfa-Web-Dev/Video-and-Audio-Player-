package com.mbridge.msdk.dycreator.bus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
final class HandlerPoster extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f53226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f53227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventBus f53228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53229d;

    HandlerPoster(EventBus r3, Looper r4, int r5) {
        super(r4);
        this.f53228c = r3;
        this.f53227b = r5;
        this.f53226a = new PendingPostQueue();
    }

    void a(Subscription r3, Object r4) {
        PendingPost r5 = PendingPost.a(r3, r4);
        monitor-enter(this);
        this.f53226a.a(r5);     // Catch: Throwable -> L11
        if (this.f53229d == true) goto L13;
        this.f53229d = true;     // Catch: Throwable -> L11
        if (sendMessage(obtainMessage()) == true) goto L13;
        throw new EventBusException("Could not send handler message");     // Catch: Throwable -> L11
    L13:
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // android.os.Handler
    public void handleMessage(Message r7) {
        long r3 = SystemClock.uptimeMillis();     // Catch: Throwable -> L18
    L4:
        PendingPost r4 = this.f53226a.a();     // Catch: Throwable -> L18
        if (r4 != null) goto L20;
        monitor-enter(this);     // Catch: Throwable -> L18
        r4 = this.f53226a.a();     // Catch: Throwable -> L12
        if (r4 == null) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L12
        goto L20
    L9:
        monitor-exit(this);     // Catch: Throwable -> L12
        this.f53229d = false;
        return;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L20:
        this.f53228c.a(r4);     // Catch: Throwable -> L18
        if ((SystemClock.uptimeMillis() - r3) < this.f53227b) goto L4;
        if (sendMessage(obtainMessage()) == false) goto L27;
        this.f53229d = true;
        return;
    L27:
        throw new EventBusException("Could not send handler message");     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        this.f53229d = false;
        throw th;
    }
}
