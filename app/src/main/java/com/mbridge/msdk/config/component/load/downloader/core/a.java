package com.mbridge.msdk.config.component.load.downloader.core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadPoolExecutor f52104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f52105b;

    a(int r13) {
        if (r13 > 0) goto L6;
        r13 = 10;
    L6:
        b r3 = new b(r13, new o(10), new ThreadPoolExecutor.DiscardPolicy());
        this.f52105b = r3;
        r3.allowCoreThreadTimeOut(true);
        ThreadPoolExecutor r4 = new ThreadPoolExecutor(1, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new o(10), new ThreadPoolExecutor.DiscardPolicy());
        this.f52104a = r4;
        r4.allowCoreThreadTimeOut(true);
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.j
    public ExecutorService getDownloadResultTasks() {
        return this.f52104a;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.j
    public b getDownloadTasks() {
        return this.f52105b;
    }
}
