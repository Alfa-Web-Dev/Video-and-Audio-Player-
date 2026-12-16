package com.mbridge.msdk.tracker.network;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ThreadPoolExecutor f57137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f57138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<t<?>> f57139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<t<?>> f57140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f57141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.mbridge.msdk.tracker.network.b f57142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f57143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f57144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<c> f57145i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57146j;

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f57147a;

        a(u r3) {
            this.f57147a = r3;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            return new Thread(r3, "NetworkDispatcher");
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f57148a;

        b(u r3) {
            this.f57148a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            new n(u.a(this.f57148a), u.b(this.f57148a), u.c(this.f57148a), u.d(this.f57148a)).run();     // Catch: Throwable -> L4
            return;
        }
    }

    public interface c {
        void a(t<?> r3, int r4);
    }

    public u(m r3, w r4, int r5, com.mbridge.msdk.tracker.network.b r6) {
        this.f57138b = new AtomicInteger();
        this.f57139c = new HashSet();
        this.f57140d = new PriorityBlockingQueue();
        this.f57145i = new ArrayList();
        this.f57146j = false;
        this.f57141e = r5;
        this.f57142f = r6;
        this.f57143g = r3;
        this.f57144h = r4;
    }

    static /* synthetic */ PriorityBlockingQueue a(u r3) {
        return r3.f57140d;
    }

    static /* synthetic */ m b(u r3) {
        return r3.f57143g;
    }

    static /* synthetic */ com.mbridge.msdk.tracker.network.b c(u r3) {
        return r3.f57142f;
    }

    static /* synthetic */ w d(u r3) {
        return r3.f57144h;
    }

    private void a(int r3) {
        if (this.f57137a != null) goto L16;
        b(r3);     // Catch: Throwable -> L7
        return;
    L12:
        b(5);     // Catch: Exception -> L10
        return;
    L10:
        this.f57137a = null;
        return;
    }

    public void b() {
        if (this.f57146j == true) goto L5;
    L7:
        a(this.f57141e);
        this.f57146j = true;
        return;
    L5:
        if (this.f57137a == null) goto L7;
    }

    <T> void c(t<T> r3) {
        Set<t<?>> r4 = this.f57139c;
        monitor-enter(r4);
        this.f57139c.remove(r3);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        a(r3, 5);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    <T> void d(t<T> r3) {
        this.f57140d.add(r3);
    }

    private void b(int r10) {
        this.f57137a = new ThreadPoolExecutor(r10, r10, 100, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(this), new ThreadPoolExecutor.DiscardPolicy());
    }

    public int a() {
        return this.f57138b.incrementAndGet();
    }

    <T> void b(t<T> r3) {
        d(r3);
    }

    public <T> t<T> a(t<T> r3) {
        r3.a(this);
        Set<t<?>> r4 = this.f57139c;
        monitor-enter(r4);
        this.f57139c.add(r3);     // Catch: Throwable -> L13
        monitor-exit(r4);     // Catch: Throwable -> L13
        r3.b(a());
        r3.a("add-to-queue");
        a(r3, 0);
        b(r3);
        if (this.f57137a != null) goto L10;
        a(this.f57141e);
    L10:
        if (this.f57137a.isShutdown() == true) goto L12;
        this.f57137a.execute(new b(this));
    L12:
        return r3;
    L13:
        th = move-exception;
        throw th;
    }

    void a(t<?> r4, int r5) {
        List<c> r3 = this.f57145i;
        monitor-enter(r3);
        Iterator<c> r6 = this.f57145i.iterator();     // Catch: Throwable -> L8
    L6:
        if (r6.hasNext() == false) goto L10;
        r6.next().a(r4, r5);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
