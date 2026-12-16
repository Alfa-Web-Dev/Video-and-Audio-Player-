package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.collect.ForwardingObject;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class ForwardingExecutorService extends ForwardingObject implements ExecutorService, AutoCloseable {
    protected abstract ExecutorService Y0();

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r3, TimeUnit r4) {
        return Y0().awaitTermination(r3, r4);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.documentfile.provider.b.a(this);
    }

    @Override // com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        Y0().execute(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection r3) {
        return Y0().invokeAll(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection r3) {
        return Y0().invokeAny(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return Y0().isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return Y0().isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        Y0().shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return Y0().shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable r3) {
        return Y0().submit(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection r3, long r4, TimeUnit r5) {
        return Y0().invokeAll(r3, r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection r3, long r4, TimeUnit r5) {
        return Y0().invokeAny(r3, r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable r3) {
        return Y0().submit(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable r3, Object r4) {
        return Y0().submit(r3, r4);
    }
}
