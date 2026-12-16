package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class OnDemandCounter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f42158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f42159b;

    public OnDemandCounter() {
        this.f42158a = new AtomicInteger();
        this.f42159b = new AtomicInteger();
    }

    public void a() {
        this.f42159b.getAndIncrement();
    }

    public void b() {
        this.f42158a.getAndIncrement();
    }

    public void c() {
        this.f42159b.set(0);
    }
}
