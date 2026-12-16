package com.bytedance.sdk.component.wc.nf.qam;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private static final TimeUnit qam = null;

    static {
        qam = TimeUnit.SECONDS;
    }

    public static ExecutorService qam() {
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(1, 2, 30, qam, new LinkedBlockingQueue(), new qam("default"));
        r3.allowCoreThreadTimeOut(true);
        return r3;
    }
}
