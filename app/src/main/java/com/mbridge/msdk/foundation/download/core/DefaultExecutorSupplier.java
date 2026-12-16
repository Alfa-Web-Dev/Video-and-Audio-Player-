package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultExecutorSupplier implements ExecutorSupplier {
    private int DEFAULT_MAX_NUM_THREADS;
    private final ThreadPoolExecutor backgroundExecutor;
    private final ThreadPoolExecutor downloadResultExecutor;
    private final DownloadExecutor networkExecutor;

    DefaultExecutorSupplier() {
        this.DEFAULT_MAX_NUM_THREADS = 10;
        g r3 = h.b().b(c.n().b());
        if (r3 == null) goto L7;
        int r4 = r3.N();
        this.DEFAULT_MAX_NUM_THREADS = r4;
        if (r4 > 0) goto L7;
        this.DEFAULT_MAX_NUM_THREADS = 10;
    L7:
        ThreadPoolExecutor.DiscardPolicy r5 = new ThreadPoolExecutor.DiscardPolicy();
        DownloadExecutor r6 = new DownloadExecutor(this.DEFAULT_MAX_NUM_THREADS, new PriorityThreadFactory(10), r5);
        this.networkExecutor = r6;
        if (this.DEFAULT_MAX_NUM_THREADS <= 0) goto L10;
        r6.allowCoreThreadTimeOut(true);
    L10:
        TimeUnit r9 = TimeUnit.SECONDS;
        ThreadPoolExecutor r7 = new ThreadPoolExecutor(1, 1, 10, r9, new LinkedBlockingQueue(), new PriorityThreadFactory(10), new ThreadPoolExecutor.DiscardPolicy());
        this.backgroundExecutor = r7;
        r7.allowCoreThreadTimeOut(true);
        ThreadPoolExecutor r8 = new ThreadPoolExecutor(1, 1, 10, r9, new LinkedBlockingQueue(), new PriorityThreadFactory(10), new ThreadPoolExecutor.DiscardPolicy());
        this.downloadResultExecutor = r8;
        r8.allowCoreThreadTimeOut(true);
    }

    @Override // com.mbridge.msdk.foundation.download.core.ExecutorSupplier
    public ExecutorService getBackgroundTasks() {
        return this.backgroundExecutor;
    }

    @Override // com.mbridge.msdk.foundation.download.core.ExecutorSupplier
    public ExecutorService getDownloadResultTasks() {
        return this.downloadResultExecutor;
    }

    @Override // com.mbridge.msdk.foundation.download.core.ExecutorSupplier
    public DownloadExecutor getDownloadTasks() {
        return this.networkExecutor;
    }

    @Override // com.mbridge.msdk.foundation.download.core.ExecutorSupplier
    public ExecutorService getLruCacheThreadTasks() {
        return this.backgroundExecutor;
    }
}
