package com.bykv.vk.openvk.preload.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k<IN, OUT> extends d<IN, OUT> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IN f25638d;

    public k() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final Object a(b<OUT> r3, IN r4) throws Throwable {
        this.f25638d = r4;
        return r3.a(a());
    L7:
        e = move-exception;
        return a(r3, e.getCause());
    L5:
        th = move-exception;
        return a(r3, th);
    }

    protected abstract boolean a(Throwable r3);

    protected final IN g() {
        return this.f25638d;
    }

    private Object a(b<OUT> r3, Throwable th) throws Throwable {
    L3:
        if (a(th) == false) goto L10;
    L5:
        return r3.a(a());
    L8:
        e = move-exception;
        th = e.getCause();
    L6:
        th = th;
        goto L3
    L10:
        throw th;
    }

    protected OUT a() {
        return this.f25638d;
    }
}
