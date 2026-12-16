package com.bykv.vk.openvk.preload.a;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d<IN, OUT> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static AtomicLong f25614d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f25615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IN f25616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    OUT f25617c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.b.a f25618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f25619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f25620g;

    static {
        f25614d = new AtomicLong();
    }

    public d() {
    }

    public abstract Object a(b<OUT> r3, IN r4) throws Throwable;

    protected void a(Object... r3) {
    }

    public final long b() {
        return this.f25620g;
    }

    final void c() {
        com.bykv.vk.openvk.preload.a.b.a r3 = this.f25618e;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a(this.f25619f, this);
    }

    final void d() {
        com.bykv.vk.openvk.preload.a.b.a r3 = this.f25618e;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.c(this.f25619f, this);
    }

    final void e() {
        com.bykv.vk.openvk.preload.a.b.a r3 = this.f25618e;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.b(this.f25619f, this);
    }

    public final OUT f() {
        return this.f25617c;
    }

    final void a(b r3, d r4, IN r5, com.bykv.vk.openvk.preload.a.b.a r6, Object[] r7) {
        this.f25619f = new m(r3);
        this.f25615a = r4;
        this.f25616b = r5;
        this.f25618e = r6;
        if (r4 == null) goto L5;
        this.f25620g = r4.f25620g;
    L7:
        a(r7);
        return;
    L5:
        long r8 = f25614d.getAndIncrement();
        this.f25620g = r8;
        if (r8 >= 0) goto L7;
        throw new RuntimeException("Pipeline ID use up!");
    }

    final void b(Throwable r3) {
        com.bykv.vk.openvk.preload.a.b.a r4 = this.f25618e;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.a(this.f25619f, this, r3);
    }

    final void c(Throwable r3) {
        com.bykv.vk.openvk.preload.a.b.a r4 = this.f25618e;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.b(this.f25619f, this, r3);
    }

    protected final void d(Throwable r3) {
        com.bykv.vk.openvk.preload.a.b.a r4 = this.f25618e;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.c(this.f25619f, this, r3);
    }
}
