package com.mbridge.msdk.config.component.common.util;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f52007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<T> f52008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f52009c;

    public a() {
        this.f52007a = new CountDownLatch(1);
        this.f52008b = new AtomicReference();
        this.f52009c = new AtomicBoolean(false);
    }

    public T a(long r3) throws InterruptedException {
        if (this.f52007a.await(r3, TimeUnit.MILLISECONDS) == true) goto L5;
        return null;
    L5:
        return this.f52008b.get();
    }

    public boolean a(T r4) {
        if (this.f52009c.compareAndSet(false, true) == false) goto L6;
        this.f52008b.set(r4);
        this.f52007a.countDown();
        return true;
    L6:
        return false;
    }
}
