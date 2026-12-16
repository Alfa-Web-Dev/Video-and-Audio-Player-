package com.bytedance.adsdk.ugeno.jdl.qam;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements lej {
    private List<sh> qam;

    public nf() {
        this.qam = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.jdl.qam.lej
    public void qam(sh r3) {
        this.qam.add(r3);
    }

    @Override // com.bytedance.adsdk.ugeno.jdl.qam.lej
    public void qam(String r3) {
        if (this.qam.isEmpty() == true) goto L9;
        Iterator<sh> r4 = this.qam.iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        r4.next().qam(r3);
        goto L7
    L11:
        return;
    }
}
