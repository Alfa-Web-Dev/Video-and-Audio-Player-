package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class ExponentialBackOffSchedulingStrategy implements SchedulingStrategy {
    public static final long DEFAULT_BACK_OFF_RATE = 10;
    public static final long DEFAULT_INITIAL_EXPIRY_IN_MILLIS = 0;
    public static final long DEFAULT_MAX_EXPIRY_IN_MILLIS = 0;
    private final long backOffRate;
    private final ScheduledExecutorService executor;
    private final long initialExpiryInMillis;
    private final long maxExpiryInMillis;

    static {
        TimeUnit r3 = TimeUnit.SECONDS;
        DEFAULT_INITIAL_EXPIRY_IN_MILLIS = r3.toMillis(6);
        DEFAULT_MAX_EXPIRY_IN_MILLIS = r3.toMillis(86400);
    }

    public ExponentialBackOffSchedulingStrategy(CacheConfig r9) {
        this(r9, 10, DEFAULT_INITIAL_EXPIRY_IN_MILLIS, DEFAULT_MAX_EXPIRY_IN_MILLIS);
    }

    @Deprecated
    protected static long checkNotNegative(String r3, long r4) {
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalArgumentException(r3 + " may not be negative");
    }

    @Deprecated
    protected static <T> T checkNotNull(String r3, T r4) {
        if (r4 == null) goto L5;
        return r4;
    L5:
        throw new IllegalArgumentException(r3 + " may not be null");
    }

    private static ScheduledThreadPoolExecutor createThreadPoolFromCacheConfig(CacheConfig r3) {
        ScheduledThreadPoolExecutor r4 = new ScheduledThreadPoolExecutor(r3.getAsynchronousWorkersMax());
        r4.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
        return r4;
    }

    protected long calculateDelayInMillis(int r7) {
        if (r7 > 0) goto L4;
        return 0;
    L4:
        return Math.min((long) (this.initialExpiryInMillis * Math.pow(this.backOffRate, r7 - 1)), this.maxExpiryInMillis);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.executor.shutdown();
    }

    public long getBackOffRate() {
        return this.backOffRate;
    }

    public long getInitialExpiryInMillis() {
        return this.initialExpiryInMillis;
    }

    public long getMaxExpiryInMillis() {
        return this.maxExpiryInMillis;
    }

    @Override // cz.msebera.android.httpclient.impl.client.cache.SchedulingStrategy
    public void schedule(AsynchronousValidationRequest r5) {
        Args.notNull(r5, "RevalidationRequest");
        long r3 = calculateDelayInMillis(r5.getConsecutiveFailedAttempts());
        this.executor.schedule(r5, r3, TimeUnit.MILLISECONDS);
    }

    public ExponentialBackOffSchedulingStrategy(CacheConfig r9, long r10, long r12, long r14) {
        this(createThreadPoolFromCacheConfig(r9), r10, r12, r14);
    }

    ExponentialBackOffSchedulingStrategy(ScheduledExecutorService r3, long r4, long r5, long r7) {
        this.executor = (ScheduledExecutorService) Args.notNull(r3, "Executor");
        this.backOffRate = Args.notNegative(r4, "BackOffRate");
        this.initialExpiryInMillis = Args.notNegative(r5, "InitialExpiryInMillis");
        this.maxExpiryInMillis = Args.notNegative(r7, "MaxExpiryInMillis");
    }
}
