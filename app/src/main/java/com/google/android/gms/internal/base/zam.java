package com.google.android.gms.internal.base;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zam implements zal {
    private zam() {
        throw null;
    }

    @Override // com.google.android.gms.internal.base.zal
    public final ExecutorService zaa(int r3, int r4) {
        return zab(4, Executors.defaultThreadFactory(), 2);
    }

    @Override // com.google.android.gms.internal.base.zal
    public final ExecutorService zab(int r9, ThreadFactory r10, int r11) {
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(r9, r9, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), r10);
        r3.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(r3);
    }

    @Override // com.google.android.gms.internal.base.zal
    public final ExecutorService zac(ThreadFactory r3, int r4) {
        return zab(1, r3, 1);
    }

    /* synthetic */ zam(byte[] r3) {
    }
}
