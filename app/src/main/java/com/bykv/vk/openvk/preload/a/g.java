package com.bykv.vk.openvk.preload.a;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class g<T> extends d<List<T>, T> {
    public g() {
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    public final /* synthetic */ Object a(final b r9, Object r10) throws Throwable {
        List r11 = (List) r10;
        final CountDownLatch r6 = new CountDownLatch(r11.size());
        final CopyOnWriteArrayList r4 = new CopyOnWriteArrayList();
        final CopyOnWriteArrayList r5 = new CopyOnWriteArrayList();
        Iterator r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        final Object r3 = r12.next();
        com.bykv.vk.openvk.preload.geckox.b.t().execute(new AnonymousClass1(this, r9, r3, r4, r5, r6));
        goto L4
    L6:
        r6.await();
        if (r5.isEmpty() == false) goto L10;
        return r4;
    L10:
        throw new com.bykv.vk.openvk.preload.a.a.a(r5);
    }

    @Override // com.bykv.vk.openvk.preload.a.d
    protected final void a(Object... r3) {
        super.a(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.length != 1) goto L12;
        if ((r3[0] instanceof Executor) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("ParallelInterceptor args must be instance of Executor");
    L12:
        throw new IllegalArgumentException("ParallelInterceptor only need one param");
    }
}
