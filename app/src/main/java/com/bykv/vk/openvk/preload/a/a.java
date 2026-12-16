package com.bykv.vk.openvk.preload.a;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<IN, OUT> extends l<IN, OUT> {
    public a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.a.d
    public final Object a(b<OUT> r3, IN r4) throws Throwable {
        new m(r3);
        String r5 = a(r4);
        l.a r6 = a().get(r5);
        if (r6 == null) goto L10;
        List<h> r7 = r6.f25640a;
        Object r8 = c.a(r7, ((i) r3).f25633a, this).a(r4);
        if (l.a(r7) == true) goto L8;
        return r8;
    L8:
        return r3.a(r8);
    L10:
        throw new IllegalArgumentException("can not found branch, branch name is：".concat(String.valueOf(r5)));
    }

    protected abstract String a(IN r3);
}
