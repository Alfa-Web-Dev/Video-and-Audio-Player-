package com.bytedance.sdk.component.wc.nf.qam;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements ThreadFactory {
    private final AtomicInteger nf;
    private final ThreadGroup qam;

    public qam(String r3) {
        this.nf = new AtomicInteger(1);
        this.qam = new ThreadGroup("tt_img_".concat(String.valueOf(r3)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r5) {
        Thread r3 = new Thread(this.qam, r5, "tt_img_" + this.nf.getAndIncrement());
        if (r3.isDaemon() == false) goto L5;
        r3.setDaemon(false);
    L5:
        return r3;
    }
}
