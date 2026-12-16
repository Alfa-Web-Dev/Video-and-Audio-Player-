package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.utils.il;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class lej extends com.bytedance.sdk.component.xi.nf.lej {
    private final List<? extends com.bytedance.sdk.component.xi.nf.lej> qam;

    public lej(String r3, List<? extends com.bytedance.sdk.component.xi.nf.lej> r4) {
        super(r3);
        this.qam = r4;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.bytedance.sdk.component.utils.qz.lej(com.bytedance.sdk.openadsdk.core.xp.qam()) == 0) goto L15;
        List<? extends com.bytedance.sdk.component.xi.nf.lej> r3 = this.qam;
        if (r3 == null) goto L15;
        Iterator<? extends com.bytedance.sdk.component.xi.nf.lej> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L15;
        il.qam(r4.next(), 1);
        r4.remove();
    L15:
        com.bytedance.sdk.component.utils.xi.qam().removeCallbacks(this);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "eOEjgQqyfMKkRcBTgB6hLG/vPp4=", "Sfsj", 38);
    }
}
