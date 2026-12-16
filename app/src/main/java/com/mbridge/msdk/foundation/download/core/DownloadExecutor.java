package com.mbridge.msdk.foundation.download.core;

import androidx.documentfile.provider.b;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadExecutor extends ThreadPoolExecutor implements AutoCloseable {
    DownloadExecutor(int r10, ThreadFactory r11, RejectedExecutionHandler r12) {
        super(r10, r10 * 2, 15, TimeUnit.MICROSECONDS, new PriorityBlockingQueue(), r11, r12);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        b.a(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r3) {
        DownloadFutureTask r4 = new DownloadFutureTask((Downloader) r3);
        execute(r4);
        return r4;
    }
}
