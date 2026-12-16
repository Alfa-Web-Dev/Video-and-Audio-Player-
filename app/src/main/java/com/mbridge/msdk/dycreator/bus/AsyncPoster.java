package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes5.dex */
class AsyncPoster implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f53201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventBus f53202b;

    AsyncPoster(EventBus r3) {
        this.f53202b = r3;
        this.f53201a = new PendingPostQueue();
    }

    public void enqueue(Subscription r3, Object r4) {
        PendingPost r5 = PendingPost.a(r3, r4);
        this.f53201a.a(r5);
        EventBus.f53206n.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost r3 = this.f53201a.a();
        if (r3 == null) goto L7;
        this.f53202b.a(r3);
        return;
    L7:
        throw new IllegalStateException("No pending post available");
    }
}
