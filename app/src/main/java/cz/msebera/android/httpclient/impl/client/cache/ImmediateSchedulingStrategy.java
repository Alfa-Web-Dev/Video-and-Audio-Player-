package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class ImmediateSchedulingStrategy implements SchedulingStrategy {
    private final ExecutorService executor;

    public ImmediateSchedulingStrategy(CacheConfig r8) {
        this(new ThreadPoolExecutor(r8.getAsynchronousWorkersCore(), r8.getAsynchronousWorkersMax(), r8.getAsynchronousWorkerIdleLifetimeSecs(), TimeUnit.SECONDS, new ArrayBlockingQueue(r8.getRevalidationQueueSize())));
    }

    void awaitTermination(long r3, TimeUnit r4) throws InterruptedException {
        this.executor.awaitTermination(r3, r4);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.executor.shutdown();
    }

    @Override // cz.msebera.android.httpclient.impl.client.cache.SchedulingStrategy
    public void schedule(AsynchronousValidationRequest r3) {
        Args.notNull(r3, "AsynchronousValidationRequest");
        this.executor.execute(r3);
    }

    ImmediateSchedulingStrategy(ExecutorService r3) {
        this.executor = r3;
    }
}
