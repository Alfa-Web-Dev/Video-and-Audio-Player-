package com.google.android.gms.internal.cast;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
class zzqq extends zzqd {
    private final ExecutorService zza;

    zzqq(ExecutorService r3) {
        r3.getClass();
        this.zza = r3;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r3, TimeUnit r4) throws InterruptedException {
        return this.zza.awaitTermination(r3, r4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        this.zza.execute(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.zza.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.zza.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.zza.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.zza.shutdownNow();
    }

    public final String toString() {
        return super.toString() + "[" + String.valueOf(this.zza) + "]";
    }
}
