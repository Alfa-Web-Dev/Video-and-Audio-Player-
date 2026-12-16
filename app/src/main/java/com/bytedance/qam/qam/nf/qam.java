package com.bytedance.qam.qam.nf;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class qam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ExecutorService f25994a;

    public static ExecutorService a() {
        if (f25994a != null) goto L16;
        monitor-enter(qam.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f25994a != null) goto L11;
        f25994a = new ThreadPoolExecutor(1, 2, 60, TimeUnit.SECONDS, new PriorityBlockingQueue(), new AnonymousClass1());     // Catch: Throwable -> L9
    L11:
        monitor-exit(qam.class);     // Catch: Throwable -> L9
    L16:
        return f25994a;
    }
}
