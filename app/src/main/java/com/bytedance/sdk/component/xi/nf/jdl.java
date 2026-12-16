package com.bytedance.sdk.component.xi.nf;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class jdl implements ThreadFactory {
    public static volatile boolean lej;
    protected final String nf;
    protected final ThreadGroup qam;
    private final AtomicInteger sh;

    public jdl(String r4) {
        this.sh = new AtomicInteger(1);
        this.qam = new ThreadGroup("pag_g_".concat(String.valueOf(r4)));
        this.nf = qam(r4);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r4) {
        if (lej == false) goto L6;
        return null;
    L6:
        Thread r5 = qam(this.qam, r4, this.nf + "_" + this.sh.getAndIncrement());
        if (r5.isDaemon() == false) goto L9;
        r5.setDaemon(false);
    L9:
        return r5;
    }

    protected Thread qam(ThreadGroup r3, Runnable r4, String r5) {
        return new Thread(r3, r4, r5);
    }

    public static String qam(String r3) {
        return "pag_".concat(String.valueOf(r3));
    }
}
