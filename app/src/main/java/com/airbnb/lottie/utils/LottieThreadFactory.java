package com.airbnb.lottie.utils;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class LottieThreadFactory implements ThreadFactory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f23243d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadGroup f23244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f23245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23246c;

    static {
        f23243d = new AtomicInteger(1);
    }

    public LottieThreadFactory() {
        this.f23245b = new AtomicInteger(1);
        SecurityManager r3 = System.getSecurityManager();
        if (r3 != null) goto L5;
        ThreadGroup r4 = Thread.currentThread().getThreadGroup();
    L6:
        this.f23244a = r4;
        this.f23246c = "lottie-" + f23243d.getAndIncrement() + "-thread-";
        return;
    L5:
        r4 = r3.getThreadGroup();
        goto L6
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r7) {
        Thread r3 = new Thread(this.f23244a, r7, this.f23246c + this.f23245b.getAndIncrement(), 0);
        r3.setDaemon(false);
        r3.setPriority(10);
        return r3;
    }
}
