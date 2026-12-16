package com.bykv.vk.openvk.preload.a;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j<IN, OUT> extends l<IN, OUT> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25637d;

    public j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.a.d
    public final Object a(b<OUT> r3, IN r4) throws Throwable {
        new m(r3);
        this.f25637d = a(r4);
        l.a r5 = a().get(this.f25637d);
    L3:
        if (r5 == null) goto L17;
        List<h> r6 = r5.f25640a;
        Object r7 = c.a(r6, r3.f25633a, this).a(r4);     // Catch: Throwable -> L10 i.a -> L12
        if (l.a(r6) == false) goto L7;
    L9:
        return r3.a(r7);
    L7:
        return r7;
    L12:
        e = move-exception;
        Throwable r8 = e.getCause();
        new m(r3);
        this.f25637d = a(r4, r8, this.f25637d);
        r5 = a().get(this.f25637d);
    L10:
        th = move-exception;
        new m(r3);
        this.f25637d = a(r4, th, this.f25637d);
        r5 = a().get(this.f25637d);
        goto L3
    L17:
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.f25637d);
    }

    protected abstract String a(IN r3);

    protected abstract String a(IN r3, Throwable r4, String r5);
}
