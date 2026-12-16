package com.bytedance.sdk.component.no.qam.lej;

import com.bytedance.sdk.component.no.qam.jdl;
import com.bytedance.sdk.component.no.qam.no;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public static void qam(AtomicLong r3, int r4) {
        jdl r5 = no.wc().qi();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.no() == false) goto L10;
        if (r3 == null) goto L11;
        r3.getAndAdd(r4);
        return;
    L11:
        return;
    }
}
