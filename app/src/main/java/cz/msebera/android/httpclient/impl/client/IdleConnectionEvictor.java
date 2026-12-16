package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.conn.HttpClientConnectionManager;
import cz.msebera.android.httpclient.util.Args;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class IdleConnectionEvictor {
    private final HttpClientConnectionManager connectionManager;
    private volatile Exception exception;
    private final long maxIdleTimeMs;
    private final long sleepTimeMs;
    private final Thread thread;
    private final ThreadFactory threadFactory;

    static class DefaultThreadFactory implements ThreadFactory {
        DefaultThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            Thread r4 = new Thread(r3, "Connection evictor");
            r4.setDaemon(true);
            return r4;
        }
    }

    public IdleConnectionEvictor(final HttpClientConnectionManager r3, ThreadFactory r4, long r5, TimeUnit r6, long r7, TimeUnit r9) {
        this.connectionManager = (HttpClientConnectionManager) Args.notNull(r3, "Connection manager");
        if (r4 != null) goto L6;
        r4 = new DefaultThreadFactory();
    L6:
        this.threadFactory = r4;
        if (r6 == null) goto L9;
        r5 = r6.toMillis(r5);
    L9:
        this.sleepTimeMs = r5;
        if (r9 == null) goto L12;
        r7 = r9.toMillis(r7);
    L12:
        this.maxIdleTimeMs = r7;
        this.thread = r4.newThread(new AnonymousClass1(this, r3));
    }

    static /* synthetic */ long access$000(IdleConnectionEvictor r3) {
        return r3.sleepTimeMs;
    }

    static /* synthetic */ long access$100(IdleConnectionEvictor r3) {
        return r3.maxIdleTimeMs;
    }

    static /* synthetic */ Exception access$202(IdleConnectionEvictor r3, Exception r4) {
        r3.exception = r4;
        return r4;
    }

    public void awaitTermination(long r3, TimeUnit r4) throws InterruptedException {
        Thread r5 = this.thread;
        if (r4 != null) goto L6;
        r4 = TimeUnit.MILLISECONDS;
    L6:
        r5.join(r4.toMillis(r3));
    }

    public boolean isRunning() {
        return this.thread.isAlive();
    }

    public void shutdown() {
        this.thread.interrupt();
    }

    public void start() {
        this.thread.start();
    }

    public IdleConnectionEvictor(HttpClientConnectionManager r10, long r11, TimeUnit r13, long r14, TimeUnit r16) {
        this(r10, null, r11, r13, r14, r16);
    }

    public IdleConnectionEvictor(HttpClientConnectionManager r12, long r13, TimeUnit r15) {
        if (r13 <= 0) goto L5;
        long r5 = r13;
    L6:
        if (r15 == null) goto L8;
        TimeUnit r7 = r15;
    L9:
        this(r12, null, r5, r7, r13, r15);
        return;
    L8:
        r7 = TimeUnit.SECONDS;
        goto L9
    L5:
        r5 = 5;
        goto L6
    }
}
