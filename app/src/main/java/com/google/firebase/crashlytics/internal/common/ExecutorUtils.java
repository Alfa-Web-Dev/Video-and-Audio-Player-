package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorUtils {
    private static void a(String r3, ExecutorService r4) {
        b(r3, r4, 2, TimeUnit.SECONDS);
    }

    private static void b(final String r8, final ExecutorService r9, final long r10, final TimeUnit r12) {
        Runtime.getRuntime().addShutdownHook(new Thread(new AnonymousClass2(r8, r9, r10, r12), "Crashlytics Shutdown Hook for " + r8));
    }

    public static ExecutorService c(String r3) {
        ExecutorService r4 = e(d(r3), new ThreadPoolExecutor.DiscardPolicy());
        a(r3, r4);
        return r4;
    }

    public static ThreadFactory d(final String r3) {
        final AtomicLong r4 = new AtomicLong(1);
        return new AnonymousClass1(r3, r4);
    }

    private static ExecutorService e(ThreadFactory r9, RejectedExecutionHandler r10) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), r9, r10));
    }
}
