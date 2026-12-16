package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class RequestExecutor {

    private static class DefaultThreadFactory implements ThreadFactory {
        private int mPriority;
        private String mThreadName;

        private static class ProcessPriorityThread extends Thread {
            private final int mPriority;

            ProcessPriorityThread(Runnable r3, String r4, int r5) {
                super(r3, r4);
                this.mPriority = r5;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.mPriority);
                super.run();
            }
        }

        DefaultThreadFactory(@NonNull String r3, int r4) {
            this.mThreadName = r3;
            this.mPriority = r4;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            return new ProcessPriorityThread(r4, this.mThreadName, this.mPriority);
        }
    }

    private static class HandlerExecutor implements Executor {
        private final Handler mHandler;

        HandlerExecutor(@NonNull Handler r3) {
            this.mHandler = (Handler) Preconditions.checkNotNull(r3);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable r3) {
            if (this.mHandler.post((Runnable) Preconditions.checkNotNull(r3)) == false) goto L6;
            return;
        L6:
            throw new RejectedExecutionException(this.mHandler + " is shutting down");
        }
    }

    private static class ReplyRunnable<T> implements Runnable {

        @NonNull
        private Callable<T> mCallable;

        @NonNull
        private Consumer<T> mConsumer;

        @NonNull
        private Handler mHandler;

        ReplyRunnable(@NonNull Handler r3, @NonNull Callable<T> r4, @NonNull Consumer<T> r5) {
            this.mCallable = r4;
            this.mConsumer = r5;
            this.mHandler = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            final T r3 = this.mCallable.call();     // Catch: Exception -> L4
        L5:
            final Consumer<T> r4 = this.mConsumer;
            this.mHandler.post(new AnonymousClass1(this, r4, r3));
            return;
        L4:
            r3 = null;
            goto L5
        }
    }

    private RequestExecutor() {
    }

    static ThreadPoolExecutor createDefaultExecutor(@NonNull String r8, int r9, @IntRange(from = 0) int r10) {
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(0, 1, r10, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new DefaultThreadFactory(r8, r9));
        r3.allowCoreThreadTimeOut(true);
        return r3;
    }

    static Executor createHandlerExecutor(@NonNull Handler r3) {
        return new HandlerExecutor(r3);
    }

    static <T> void execute(@NonNull Executor r3, @NonNull Callable<T> r4, @NonNull Consumer<T> r5) {
        r3.execute(new ReplyRunnable(CalleeHandler.create(), r4, r5));
    }

    static <T> T submit(@NonNull ExecutorService r3, @NonNull Callable<T> r4, @IntRange(from = 0) int r5) throws InterruptedException {
        return r3.submit(r4).get(r5, TimeUnit.MILLISECONDS);
    L7:
        e = move-exception;
        throw e;
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    L6:
        throw new InterruptedException("timeout");
    }
}
