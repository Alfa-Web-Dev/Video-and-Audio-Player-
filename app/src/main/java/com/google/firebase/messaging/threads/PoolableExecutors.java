package com.google.firebase.messaging.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class PoolableExecutors {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorFactory f44424a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ExecutorFactory f44425b;

    /* JADX INFO: renamed from: com.google.firebase.messaging.threads.PoolableExecutors$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DefaultExecutorFactory implements ExecutorFactory {
        private DefaultExecutorFactory() {
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        public ExecutorService a(ThreadFactory r3, ThreadPriority r4) {
            return b(1, r3, r4);
        }

        public ExecutorService b(int r9, ThreadFactory r10, ThreadPriority r11) {
            ThreadPoolExecutor r3 = new ThreadPoolExecutor(r9, r9, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), r10);
            r3.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(r3);
        }

        /* synthetic */ DefaultExecutorFactory(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        DefaultExecutorFactory r3 = new DefaultExecutorFactory(null);
        f44424a = r3;
        f44425b = r3;
    }

    public static ExecutorFactory a() {
        return f44425b;
    }
}
