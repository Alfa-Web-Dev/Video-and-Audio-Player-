package com.google.firebase.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class LimitedConcurrencyExecutorService extends LimitedConcurrencyExecutor implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f41896d;

    public static /* synthetic */ Object e(Runnable r3, Object r4) {
        r3.run();
        return r4;
    }

    public static /* synthetic */ Object g(Runnable r3) {
        r3.run();
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r3, TimeUnit r4) {
        return this.f41896d.awaitTermination(r3, r4);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.documentfile.provider.b.a(this);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection r3) {
        return this.f41896d.invokeAll(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection r3) {
        return this.f41896d.invokeAny(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f41896d.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f41896d.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable r3) {
        FutureTask r4 = new FutureTask(r3);
        execute(r4);
        return r4;
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection r3, long r4, TimeUnit r5) {
        return this.f41896d.invokeAll(r3, r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection r3, long r4, TimeUnit r5) {
        return this.f41896d.invokeAny(r3, r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(final Runnable r3, final Object r4) {
        return submit(new y(r3, r4));
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(final Runnable r3) {
        return submit(new x(r3));
    }
}
