package com.vungle.ads.internal.executor;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadFactory f80559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f80560c;

    public c(String r3) {
        Intrinsics.h(r3, "name");
        this.f80558a = r3;
        this.f80559b = Executors.defaultThreadFactory();
        this.f80560c = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r3) {
        Intrinsics.h(r3, "r");
        Thread r4 = this.f80559b.newThread(r3);
        r4.setName(this.f80558a + "-th-" + this.f80560c.incrementAndGet());
        Intrinsics.g(r4, "t");
        return r4;
    }
}
