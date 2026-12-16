package com.google.firebase.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class DelegatingScheduledExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f41883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f41884b;

    DelegatingScheduledExecutorService(ExecutorService r3, ScheduledExecutorService r4) {
        this.f41883a = r3;
        this.f41884b = r4;
    }

    public static /* synthetic */ ScheduledFuture a(final DelegatingScheduledExecutorService r3, final Callable r4, long r5, TimeUnit r6, final DelegatingScheduledFuture.Completer r7) {
        return r3.f41884b.schedule(new j(r3, r4, r7), r5, r6);
    }

    public static /* synthetic */ ScheduledFuture b(final DelegatingScheduledExecutorService r3, final Runnable r4, long r5, long r6, TimeUnit r8, final DelegatingScheduledFuture.Completer r9) {
        return r3.f41884b.scheduleWithFixedDelay(new k(r3, r4, r9), r5, r6, r8);
    }

    public static /* synthetic */ ScheduledFuture c(final DelegatingScheduledExecutorService r3, final Runnable r4, long r5, long r6, TimeUnit r8, final DelegatingScheduledFuture.Completer r9) {
        return r3.f41884b.scheduleAtFixedRate(new h(r3, r4, r9), r5, r6, r8);
    }

    public static /* synthetic */ void d(Callable r3, DelegatingScheduledFuture.Completer r4) {
        r4.set(r3.call());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r4.a(e);
    }

    public static /* synthetic */ void e(Runnable r3, DelegatingScheduledFuture.Completer r4) {
        r3.run();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r4.a(e);
        throw e;
    }

    public static /* synthetic */ void g(DelegatingScheduledExecutorService r3, final Runnable r4, final DelegatingScheduledFuture.Completer r5) {
        r3.f41883a.execute(new c(r4, r5));
    }

    public static /* synthetic */ Future h(DelegatingScheduledExecutorService r3, final Callable r4, final DelegatingScheduledFuture.Completer r5) {
        return r3.f41883a.submit(new m(r4, r5));
    }

    public static /* synthetic */ void j(Runnable r3, DelegatingScheduledFuture.Completer r4) {
        r3.run();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r4.a(e);
    }

    public static /* synthetic */ void k(DelegatingScheduledExecutorService r3, final Runnable r4, final DelegatingScheduledFuture.Completer r5) {
        r3.f41883a.execute(new l(r4, r5));
    }

    public static /* synthetic */ void l(Runnable r3, DelegatingScheduledFuture.Completer r4) {
        r3.run();     // Catch: Exception -> L4
        r4.set(null);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        r4.a(e);
    }

    public static /* synthetic */ void m(DelegatingScheduledExecutorService r3, final Runnable r4, final DelegatingScheduledFuture.Completer r5) {
        r3.f41883a.execute(new d(r4, r5));
    }

    public static /* synthetic */ ScheduledFuture n(final DelegatingScheduledExecutorService r3, final Runnable r4, long r5, TimeUnit r6, final DelegatingScheduledFuture.Completer r7) {
        return r3.f41884b.schedule(new i(r3, r4, r7), r5, r6);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r3, TimeUnit r4) {
        return this.f41883a.awaitTermination(r3, r4);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.documentfile.provider.b.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        this.f41883a.execute(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection r3) {
        return this.f41883a.invokeAll(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection r3) {
        return this.f41883a.invokeAny(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f41883a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f41883a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable r8, final long r9, final TimeUnit r11) {
        return new DelegatingScheduledFuture(new b(this, r8, r9, r11));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable r10, final long r11, final long r13, final TimeUnit r15) {
        return new DelegatingScheduledFuture(new e(this, r10, r11, r13, r15));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable r10, final long r11, final long r13, final TimeUnit r15) {
        return new DelegatingScheduledFuture(new f(this, r10, r11, r13, r15));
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
        return this.f41883a.submit(r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection r3, long r4, TimeUnit r5) {
        return this.f41883a.invokeAll(r3, r4, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection r3, long r4, TimeUnit r5) {
        return this.f41883a.invokeAny(r3, r4, r5);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable r8, final long r9, final TimeUnit r11) {
        return new DelegatingScheduledFuture(new g(this, r8, r9, r11));
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable r3, Object r4) {
        return this.f41883a.submit(r3, r4);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable r3) {
        return this.f41883a.submit(r3);
    }
}
