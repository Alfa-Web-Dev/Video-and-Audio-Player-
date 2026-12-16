package com.google.android.gms.internal.cast;

import androidx.documentfile.provider.b;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzqd extends AbstractExecutorService implements zzqp, AutoCloseable {
    public zzqd() {
    }

    @Override // com.google.android.gms.internal.cast.zzqp, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        b.a(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected final RunnableFuture newTaskFor(Runnable r3, Object r4) {
        return zzqw.zzn(r3, r4);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Runnable r3) {
        return (ListenableFuture) super.submit(r3);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected final RunnableFuture newTaskFor(Callable r3) {
        return new zzqw(r3);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Runnable r3, Object r4) {
        return (ListenableFuture) super.submit(r3, r4);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Callable r3) {
        return (ListenableFuture) super.submit(r3);
    }
}
