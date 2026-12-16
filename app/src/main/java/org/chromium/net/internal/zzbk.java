package org.chromium.net.internal;

import android.os.Trace;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
final class zzbk implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue f98628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f98629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f98630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterruptedIOException f98631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RuntimeException f98632e;

    zzbk() {
        this.f98628a = new LinkedBlockingQueue();
    }

    private final Runnable c(boolean r3, long r4) {
        if (r3 == true) goto L6;
        Runnable r5 = (Runnable) this.f98628a.take();     // Catch: InterruptedException -> L4
    L7:
        if (r5 == null) goto L10;
        return r5;
    L10:
        throw new SocketTimeoutException();
    L6:
        r5 = (Runnable) this.f98628a.poll(r4, TimeUnit.NANOSECONDS);     // Catch: InterruptedException -> L4
    L4:
        e = move-exception;
        InterruptedIOException r6 = new InterruptedIOException();
        r6.initCause(e);
        throw r6;
    }

    public final void a(int r9) {
        zzd.b("Cronet MessageLoop#loop");
        long r3 = System.nanoTime();     // Catch: Throwable -> L8
        long r4 = TimeUnit.NANOSECONDS.convert(r9, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L8
        if (this.f98630c == false) goto L13;
        InterruptedIOException r10 = this.f98631d;     // Catch: Throwable -> L8
        if (r10 == null) goto L11;
        throw r10;     // Catch: Throwable -> L8
    L11:
        throw this.f98632e;     // Catch: Throwable -> L8
    L13:
        if (this.f98629b == true) goto L43;
        this.f98629b = true;     // Catch: Throwable -> L8
    L16:
        if (this.f98629b == false) goto L40;
        if (r9 == 0) goto L56;
        Runnable r6 = c(true, (r4 - System.nanoTime()) + r3);     // Catch: Throwable -> L8 RuntimeException -> L21 InterruptedIOException -> L23
    L26:
        zzd.b("Cronet MessageLoop#loop running task");     // Catch: Throwable -> L8 RuntimeException -> L21 InterruptedIOException -> L23
        r6.run();     // Catch: Throwable -> L30
        Trace.endSection();     // Catch: Throwable -> L8 RuntimeException -> L21 InterruptedIOException -> L23
    L30:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L33
    L35:
        throw th;     // Catch: Throwable -> L8 RuntimeException -> L21 InterruptedIOException -> L23
    L23:
        e = move-exception;
        this.f98629b = false;     // Catch: Throwable -> L8
        this.f98630c = true;     // Catch: Throwable -> L8
        this.f98631d = e;     // Catch: Throwable -> L8
        throw e;     // Catch: Throwable -> L8
    L21:
        e = move-exception;
        this.f98629b = false;     // Catch: Throwable -> L8
        this.f98630c = true;     // Catch: Throwable -> L8
        this.f98632e = e;     // Catch: Throwable -> L8
        throw e;     // Catch: Throwable -> L8
    L33:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L8 RuntimeException -> L21 InterruptedIOException -> L23
        goto L35
    L56:
        r6 = c(false, 0);     // Catch: Throwable -> L8 RuntimeException -> L21 InterruptedIOException -> L23
        goto L26
    L40:
        Trace.endSection();
        return;
    L43:
        throw new IllegalStateException("Cannot run loop when it is already running.");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L46
    L48:
        throw th;
    L46:
        th = move-exception;
        th.addSuppressed(th);
        goto L48
    }

    public final void b() {
        this.f98629b = false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        if (r3 == null) goto L9;
        this.f98628a.put(r3);     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        throw new RejectedExecutionException(e);
    L9:
        throw new IllegalArgumentException();
    }
}
