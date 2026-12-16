package org.chromium.net.impl;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class zzen {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f98236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f98237b;

    public zzen(Runnable r3) {
        this.f98236a = new AtomicInteger(1);
        this.f98237b = r3;
    }

    public final void a() {
        if (this.f98236a.decrementAndGet() != 0) goto L6;
        this.f98237b.run();
        return;
    }

    public final void b() {
        this.f98236a.incrementAndGet();
    }
}
