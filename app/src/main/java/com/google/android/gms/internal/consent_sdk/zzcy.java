package com.google.android.gms.internal.consent_sdk;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
final class zzcy implements Executor {
    private final AtomicInteger zza;
    private final ThreadPoolExecutor zzb;
    private WeakReference zzc;

    zzcy(String r11) {
        this.zza = new AtomicInteger(1);
        this.zzc = new WeakReference(null);
        final String r12 = "Google consent worker";
        ThreadFactory r9 = new zzcx(this, r12);
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(1, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), r9);
        this.zzb = r3;
        r3.allowCoreThreadTimeOut(true);
    }

    public static /* synthetic */ Thread zza(zzcy r3, String r4, Runnable r5) {
        Thread r6 = new Thread(r5, "Google consent worker #" + r3.zza.getAndIncrement());
        r3.zzc = new WeakReference(r6);
        return r6;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        if (Thread.currentThread() != this.zzc.get()) goto L6;
        r3.run();
        return;
    L6:
        this.zzb.execute(r3);
    }
}
