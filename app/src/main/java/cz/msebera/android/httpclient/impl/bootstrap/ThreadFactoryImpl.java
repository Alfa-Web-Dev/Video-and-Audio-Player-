package cz.msebera.android.httpclient.impl.bootstrap;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
class ThreadFactoryImpl implements ThreadFactory {
    private final AtomicLong count;
    private final ThreadGroup group;
    private final String namePrefix;

    ThreadFactoryImpl(String r3, ThreadGroup r4) {
        this.namePrefix = r3;
        this.group = r4;
        this.count = new AtomicLong();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r6) {
        return new Thread(this.group, r6, this.namePrefix + "-" + this.count.incrementAndGet());
    }

    ThreadFactoryImpl(String r3) {
        this(r3, null);
    }
}
