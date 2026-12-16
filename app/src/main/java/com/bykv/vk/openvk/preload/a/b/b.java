package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.d;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f25613a;

    public b(a... r3) {
        CopyOnWriteArrayList r4 = new CopyOnWriteArrayList();
        this.f25613a = r4;
        r4.addAll(Arrays.asList(r3));
    }

    public final void a(a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.f25613a.add(r3);
    }

    @Override // com.bykv.vk.openvk.preload.a.b.a
    public final <T> void b(com.bykv.vk.openvk.preload.a.b<T> r3, d r4) {
        Iterator<a> r5 = this.f25613a.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        a r6 = r5.next();
        if (r6 == null) goto L4;
        r6.b(r3, r4);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.a.b.a
    public final <T> void c(com.bykv.vk.openvk.preload.a.b<T> r3, d r4) {
        Iterator<a> r5 = this.f25613a.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        a r6 = r5.next();
        if (r6 == null) goto L4;
        r6.c(r3, r4);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.a.b.a
    public final <T> void a(com.bykv.vk.openvk.preload.a.b<T> r3, d r4) {
        Iterator<a> r5 = this.f25613a.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        a r6 = r5.next();
        if (r6 == null) goto L4;
        r6.a(r3, r4);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.a.b.a
    public final <T> void b(com.bykv.vk.openvk.preload.a.b<T> r3, d r4, Throwable r5) {
        Iterator<a> r6 = this.f25613a.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        a r7 = r6.next();
        if (r7 == null) goto L4;
        r7.b(r3, r4, r5);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.a.b.a
    public final <T> void c(com.bykv.vk.openvk.preload.a.b<T> r3, d r4, Throwable r5) {
        Iterator<a> r6 = this.f25613a.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        a r7 = r6.next();
        if (r7 == null) goto L4;
        r7.c(r3, r4, r5);
        goto L4
    }

    @Override // com.bykv.vk.openvk.preload.a.b.a
    public final <T> void a(com.bykv.vk.openvk.preload.a.b<T> r3, d r4, Throwable r5) {
        Iterator<a> r6 = this.f25613a.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        a r7 = r6.next();
        if (r7 == null) goto L4;
        r7.a(r3, r4, r5);
        goto L4
    }
}
