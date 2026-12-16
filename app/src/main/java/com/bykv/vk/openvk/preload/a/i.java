package com.bykv.vk.openvk.preload.a;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f25633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<h> f25635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f25636d;

    static final class a extends Exception {
        a(Throwable r3) {
            super(r3);
        }
    }

    i(List<h> r3, int r4, e r5, d r6) {
        this.f25635c = r3;
        this.f25634b = r4;
        this.f25633a = r5;
        this.f25636d = r6;
    }

    private d c(Class r3) {
        d r4 = this.f25636d;
    L3:
        if (r4 == null) goto L7;
        if (r4.getClass() == r3) goto L7;
        r4 = r4.f25615a;
    L7:
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.a.b
    public final Object a(Object r10) throws Exception {
        d r3 = this.f25636d;
        if (r3 == null) goto L6;
        r3.f25617c = r10;
        r3.e();
    L6:
        if (this.f25634b < this.f25635c.size()) goto L8;
        return r10;
    L8:
        h r4 = this.f25635c.get(this.f25634b);
        Class<? extends d> r5 = r4.f25627a;
        d r6 = (d) this.f25633a.a(r5);
        if (r6 == null) goto L21;
        com.bykv.vk.openvk.preload.a.b.a r7 = r4.a();
        i r8 = new i(this.f25635c, this.f25634b + 1, this.f25633a, r6);
        r6.a(r8, this.f25636d, r10, r7, r4.b());
        r6.c();
        Object r11 = r6.a(r8, r10);     // Catch: Throwable -> L14 a -> L17
        r6.d();
        return r11;
    L17:
        e = move-exception;
        r6.c(e.getCause());
        throw e;
    L14:
        th = move-exception;
        r6.b(th);
        throw new a(th);
    L21:
        throw new IllegalArgumentException("interceptor == null , index = " + r10 + " , class: " + r5);
    }

    @Override // com.bykv.vk.openvk.preload.a.b
    public final Object b(Class r3) {
        d r4 = c(r3);
        if (r4 == null) goto L7;
        return r4.f25617c;
    L7:
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(r3)));
    }

    @Override // com.bykv.vk.openvk.preload.a.b
    public final Object a(Class r3) {
        d r4 = c(r3);
        if (r4 == null) goto L7;
        return r4.f25616b;
    L7:
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(r3)));
    }
}
