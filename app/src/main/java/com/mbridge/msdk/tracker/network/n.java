package com.mbridge.msdk.tracker.network;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<t<?>> f57042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f57043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f57044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f57045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f57046e;

    public n(BlockingQueue<t<?>> r3, m r4, b r5, w r6) {
        this.f57046e = false;
        this.f57042a = r3;
        this.f57043b = r4;
        this.f57044c = r5;
        this.f57045d = r6;
    }

    private void a(t<?> r3) {
        TrafficStats.setThreadStatsTag(r3.s());
    }

    void b(t<?> r8) {
        long r3 = SystemClock.elapsedRealtime();
        r8.a(3);
        r8.a("network-queue-take");     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        if (r8.v() == false) goto L15;
        r8.c("network-discard-cancelled");     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        r8.x();     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        r8.a(4);
        return;
    L15:
        if (r8.y() == false) goto L17;
        a(r8);     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
    L17:
        q r4 = this.f57043b.a(r8);     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        r8.a("network-http-complete");     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        if (r4.f57077e == true) goto L20;
    L24:
        v<?> r5 = r8.a(r4);     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        r8.a("network-parse-complete");     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        if (r8.z() == true) goto L27;
    L29:
        r8.w();     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        this.f57045d.a(r8, r5);     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        r8.a(r5);     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
    L33:
        r8.a(4);
        return;
    L27:
        if (r5.f57150b == null) goto L29;
        this.f57044c.a(r8.e(), r5.f57150b);     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        r8.a("network-cache-written");     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        goto L29
    L20:
        if (r8.u() == false) goto L24;
        r8.c("not-modified");     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        r8.x();     // Catch: Throwable -> L8 Exception -> L10 b0 -> L12
        r8.a(4);
        return;
    L8:
        th = move-exception;
        r8.a(4);
        throw th;
    L10:
        e = move-exception;
        c0.a(e, "Unhandled exception %s", new Object[]{e.toString()});     // Catch: Throwable -> L8
        a0 r6 = new a0(e);     // Catch: Throwable -> L8
        r6.a(SystemClock.elapsedRealtime() - r3);     // Catch: Throwable -> L8
        this.f57045d.a(r8, r6);     // Catch: Throwable -> L8
        r8.x();     // Catch: Throwable -> L8
    L12:
        e = move-exception;
        e.a(SystemClock.elapsedRealtime() - r3);     // Catch: Throwable -> L8
        a(r8, e);     // Catch: Throwable -> L8
        r8.x();     // Catch: Throwable -> L8
        goto L33
    }

    @Override // java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
    L10:
        a();     // Catch: InterruptedException -> L5
    L6:
        if (this.f57046e == true) goto L7;
        c0.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
        goto L10
    L7:
        Thread.currentThread().interrupt();
    }

    private void a() throws InterruptedException {
        b(this.f57042a.take());
    }

    private void a(t<?> r3, b0 r4) {
        b0 r5 = r3.c(r4);
        this.f57045d.a(r3, r5);
    }
}
