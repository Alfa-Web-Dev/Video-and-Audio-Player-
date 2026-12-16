package com.mbridge.msdk.config.component.common.network.connect.socket;

import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile c f51969d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentLinkedQueue<Runnable> f51970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadPoolExecutor f51971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f51972c;

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f51973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f51974b;

        a(c r3) {
            this.f51974b = r3;
            this.f51973a = new AtomicInteger(1);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            Thread r3 = new Thread(r4, "Socket-Thread-" + this.f51973a.getAndIncrement());
            r3.setDaemon(true);
            return r3;
        }
    }

    private c() {
        this.f51970a = new ConcurrentLinkedQueue();
        int r3 = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        ThreadPoolExecutor r4 = new ThreadPoolExecutor(r3, r3, 10, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(this), new ThreadPoolExecutor.DiscardPolicy());
        this.f51971b = r4;
        r4.allowCoreThreadTimeOut(true);
        this.f51972c = new AtomicBoolean(false);
    }

    public static /* synthetic */ void a(c r3) {
        r3.c();
    }

    private boolean b() {
        int r3 = m0.h();     // Catch: Exception -> L11
        if (r3 <= 0) goto L13;
        int r4 = m0.x();     // Catch: Exception -> L11
        if (r4 <= 0) goto L13;
        if (((((double) r3) / ((double) r4)) * 100.0d) > 5.0d) goto L16;
        return true;
    L16:
        return false;
    L13:
        return false;
    L11:
        e = move-exception;
        q0.b("SocketThreadPoolManager", "Memory check failed: " + e.getMessage());
        goto L13
    }

    private /* synthetic */ void c() {
    L24:
        if (this.f51970a.isEmpty() == true) goto L16;
        Runnable r3 = this.f51970a.poll();     // Catch: Throwable -> L12
        if (r3 == null) goto L24;
        if ((r3 instanceof b) == true) goto L10;
    L14:
        r3.run();     // Catch: Throwable -> L12
        goto L24
    L10:
        if (((b) r3).e() == null) goto L14;
        ((b) r3).e().callStart();     // Catch: Throwable -> L12
        goto L14
    L16:
        this.f51972c.set(false);
        if (this.f51970a.isEmpty() == true) goto L31;
        d();
        return;
    L31:
        return;
    L12:
        th = move-exception;
        this.f51972c.set(false);
        if (this.f51970a.isEmpty() == true) goto L23;
        d();
    L23:
        throw th;
    }

    private void d() {
        if (this.f51972c.compareAndSet(false, true) == false) goto L6;
        this.f51971b.execute(new d(this));
        return;
    }

    public static c a() {
        if (f51969d != null) goto L16;
        monitor-enter(c.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f51969d != null) goto L11;
        f51969d = new c();     // Catch: Throwable -> L9
    L11:
        monitor-exit(c.class);     // Catch: Throwable -> L9
    L16:
        return f51969d;
    }

    public void a(Runnable r3, com.mbridge.msdk.config.component.nori.monitor.a r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (b() == false) goto L10;
        if (r4 == null) goto L15;
        r4.a("Memory low");
        return;
    L15:
        return;
    L10:
        if (this.f51970a.offer(r3) == false) goto L16;
        if (r4 == null) goto L13;
        r4.m();
        a(r4);
    L13:
        d();
        return;
    }

    private void a(com.mbridge.msdk.config.component.nori.monitor.a r4) {
        if (r4 == null) goto L7;
        ThreadPoolExecutor r3 = this.f51971b;
        if (r3 == null) goto L8;
        r4.a(r3.getPoolSize(), this.f51971b.getActiveCount(), this.f51971b.getQueue().size());
        return;
    L8:
        return;
    }
}
