package com.facebook.ads.redexgen.X;

import java.lang.Exception;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractRunnableFutureC1087Mn<R, E extends Exception> implements RunnableFuture<R> {
    public Exception A00;
    public R A01;
    public Thread A02;
    public boolean A03;
    public final C1071Lx A04;
    public final C1071Lx A05;
    public final Object A06;

    public abstract R A01() throws Exception;

    public abstract void A03();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    public AbstractRunnableFutureC1087Mn() {
        this.A05 = new C1071Lx();
        this.A04 = new C1071Lx();
        this.A06 = new Object();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    private R A00() throws ExecutionException {
        if (this.A03 == true) goto L11;
        if (this.A00 != null) goto L9;
        return this.A01;
    L9:
        throw new ExecutionException(this.A00);
    L11:
        throw new CancellationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    public final void A02() {
        this.A04.A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r4) {
        Object r3 = this.A06;
        monitor-enter(r3);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.A03 == false) goto L7;
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L18
        return false;
    L7:
        if (this.A04.A03() == true) goto L8;
        this.A03 = true;     // Catch: Throwable -> L18
        A03();     // Catch: Throwable -> L18
        Thread r5 = this.A02;     // Catch: Throwable -> L18
        if (r5 == null) goto L15;
        if (r4 == false) goto L16;
        r5.interrupt();     // Catch: Throwable -> L18
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L18
        return true;
    L15:
        this.A05.A04();     // Catch: Throwable -> L18
        this.A04.A04();     // Catch: Throwable -> L18
        goto L16
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    @Override // java.util.concurrent.Future
    public final R get() throws ExecutionException, InterruptedException {
        this.A04.A00();
        return A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    @Override // java.util.concurrent.Future
    public final R get(long r4, TimeUnit r6) throws ExecutionException, InterruptedException, TimeoutException {
        long r3 = TimeUnit.MILLISECONDS.convert(r4, r6);
        if (this.A04.A05(r3) == false) goto L7;
        return A00();
    L7:
        throw new TimeoutException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.A03;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.A04.A03();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<R, E extends java.lang.Exception> */
    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L70;
        return;
    L70:
        Object r3 = this.A06;     // Catch: Throwable -> L54
        monitor-enter(r3);     // Catch: Throwable -> L54
    L51:
        th = th;
    L52:
        monitor-exit(r3);     // Catch: Throwable -> L51
        throw th;     // Catch: Throwable -> L54
    L9:
        if (this.A03 == true) goto L59;
        this.A02 = Thread.currentThread();     // Catch: Throwable -> L51
        monitor-exit(r3);     // Catch: Throwable -> L51
        this.A05.A04();     // Catch: Throwable -> L54
        this.A01 = A01();     // Catch: Exception -> L29 Throwable -> L42
        Object r4 = this.A06;     // Catch: Throwable -> L54
        monitor-enter(r4);     // Catch: Throwable -> L54
        this.A04.A04();     // Catch: Throwable -> L24
        this.A02 = null;     // Catch: Throwable -> L24
        Thread.interrupted();     // Catch: Throwable -> L24
        monitor-exit(r4);     // Catch: Throwable -> L24
        return;
    L24:
        th = th;
    L68:
        throw th;     // Catch: Throwable -> L54
    L27:
        th = th;
        goto L68
    L42:
        th = move-exception;
        monitor-enter(this.A06);     // Catch: Throwable -> L54
        this.A04.A04();     // Catch: Throwable -> L48
        this.A02 = null;     // Catch: Throwable -> L48
        Thread.interrupted();     // Catch: Throwable -> L48
        throw th;     // Catch: Throwable -> L54
    L48:
        th = move-exception;
        throw th;     // Catch: Throwable -> L54
    L29:
        e = move-exception;
        this.A00 = e;     // Catch: Throwable -> L42
        monitor-enter(this.A06);     // Catch: Throwable -> L54
        this.A04.A04();     // Catch: Throwable -> L36
        this.A02 = null;     // Catch: Throwable -> L36
        Thread.interrupted();     // Catch: Throwable -> L36
        return;
    L36:
        th = th;
    L57:
        throw th;     // Catch: Throwable -> L54
    L39:
        th = th;
        goto L57
    L59:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L12:
        th = th;
    L54:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
