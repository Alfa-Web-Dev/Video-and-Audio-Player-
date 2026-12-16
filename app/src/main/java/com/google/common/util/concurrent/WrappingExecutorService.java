package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class WrappingExecutorService implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f38355a;

    public static /* synthetic */ void a(Callable r3) {
        r3.call();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Platform.b(e);
        Throwables.o(e);
        throw new RuntimeException(e);
    }

    private ImmutableList d(Collection r3) {
        ImmutableList.Builder r4 = ImmutableList.u();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        r4.i(c((Callable) r5.next()));
        goto L4
    L7:
        return r4.m();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r3, TimeUnit r4) {
        return this.f38355a.awaitTermination(r3, r4);
    }

    protected Runnable b(Runnable r3) {
        final Callable r4 = c(Executors.callable(r3, null));
        return new l(r4);
    }

    protected abstract Callable c(Callable r3);

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.documentfile.provider.b.a(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        this.f38355a.execute(b(r3));
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection r3) {
        return this.f38355a.invokeAll(d(r3));
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection r3) {
        return this.f38355a.invokeAny(d(r3));
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f38355a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f38355a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f38355a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.f38355a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable r3) {
        return this.f38355a.submit(c((Callable) Preconditions.t(r3)));
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection r3, long r4, TimeUnit r5) {
        return this.f38355a.invokeAll(d(r3), r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection r3, long r4, TimeUnit r5) {
        return this.f38355a.invokeAny(d(r3), r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable r3) {
        return this.f38355a.submit(b(r3));
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable r3, Object r4) {
        return this.f38355a.submit(b(r3), r4);
    }
}
