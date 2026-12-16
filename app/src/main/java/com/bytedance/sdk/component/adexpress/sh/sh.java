package com.bytedance.sdk.component.adexpress.sh;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public static void nf(com.bytedance.sdk.component.xi.nf.lej r3, int r4) {
        if (r3 == null) goto L12;
        com.bytedance.sdk.component.adexpress.qam.qam.lej r5 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej();
        if (r5 == null) goto L7;
        ExecutorService r6 = r5.mug();
    L8:
        if (r6 == null) goto L11;
        r3.setPriority(r4);
        r6.execute(r3);
        return;
    L11:
        return;
    L7:
        r6 = null;
        goto L8
    }

    public static void qam(com.bytedance.sdk.component.xi.nf.lej r3, int r4) {
        if (r3 == null) goto L12;
        com.bytedance.sdk.component.adexpress.qam.qam.lej r5 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej();
        if (r5 == null) goto L7;
        ExecutorService r6 = r5.cd();
    L8:
        if (r6 == null) goto L11;
        r3.setPriority(r4);
        r6.execute(r3);
        return;
    L11:
        return;
    L7:
        r6 = null;
        goto L8
    }

    public static ScheduledFuture qam(Runnable r3, long r4, TimeUnit r5) {
        if (r3 != null) goto L5;
        return null;
    L5:
        com.bytedance.sdk.component.adexpress.qam.qam.lej r6 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej();
        if (r6 == null) goto L8;
        ScheduledExecutorService r7 = r6.qi();
    L9:
        if (r7 != null) goto L11;
        return null;
    L11:
        return r7.schedule(r3, r4, r5);
    L8:
        r7 = null;
        goto L9
    }
}
