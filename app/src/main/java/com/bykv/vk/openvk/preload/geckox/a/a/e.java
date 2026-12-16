package com.bykv.vk.openvk.preload.geckox.a.a;

import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class e extends b {
    e() {
    }

    @Override // com.bykv.vk.openvk.preload.geckox.a.a.b
    public final void a(a r3, File r4, List<String> r5) {
        super.a(r3, r4, r5);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.a.a.b
    public final void a() {
        Iterator<String> r3 = this.f25676e.iterator();
    L4:
        if (r3.hasNext() == false) goto L15;
        String r4 = r3.next();
        List<File> r5 = com.bykv.vk.openvk.preload.geckox.utils.b.b(new File(this.f25675d, r4));
        if (r5 == null) goto L4;
        if (r5.size() <= this.f25674c.f25666a) goto L4;
        Iterator<File> r6 = r5.subList(0, r5.size() - this.f25674c.f25666a).iterator();
    L11:
        if (r6.hasNext() == false) goto L4;
        File r7 = r6.next();
        com.bykv.vk.openvk.preload.geckox.a.c.b(r7.getAbsolutePath());
        if (this.f25674c.f25667b == null) goto L11;
        r7.getName();
        goto L11
    }
}
