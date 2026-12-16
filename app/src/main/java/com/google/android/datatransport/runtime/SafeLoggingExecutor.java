package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.logging.Logging;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
class SafeLoggingExecutor implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33108a;

    static class SafeLoggingRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f33109a;

        SafeLoggingRunnable(Runnable r3) {
            this.f33109a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f33109a.run();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            Logging.d("Executor", "Background execution failure.", e);
        }
    }

    SafeLoggingExecutor(Executor r3) {
        this.f33108a = r3;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        this.f33108a.execute(new SafeLoggingRunnable(r3));
    }
}
