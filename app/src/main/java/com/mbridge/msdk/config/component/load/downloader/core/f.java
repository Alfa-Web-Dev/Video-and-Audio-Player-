package com.mbridge.msdk.config.component.load.downloader.core;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, d<T>> f52150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<d<T>>> f52151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f52152c;

    static /* synthetic */ class a {
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f52153a = null;

        static {
            f52153a = new f(null);
        }

        static /* synthetic */ f a() {
            return f52153a;
        }
    }

    /* synthetic */ f(a r3) {
        this();
    }

    public static f a() {
        return b.a();
    }

    private int b() {
        return this.f52152c.incrementAndGet();
    }

    public void c() {
    }

    private f() {
        this.f52150a = new ConcurrentHashMap();
        this.f52152c = new AtomicInteger();
        this.f52151b = new ConcurrentHashMap();
    }

    public synchronized void a(d<T> r4) {
        monitor-enter(this);
        String r3 = r4.f();     // Catch: Throwable -> L8
        r4.a(b());     // Catch: Throwable -> L8
        if (this.f52150a.containsKey(r3) == false) goto L16;
        com.mbridge.msdk.config.component.load.downloader.e r5 = r4.j();     // Catch: Throwable -> L8
        com.mbridge.msdk.config.component.load.downloader.e r6 = com.mbridge.msdk.config.component.load.downloader.e.f52233h;     // Catch: Throwable -> L8
        if (r5 == r6) goto L10;
        r6 = com.mbridge.msdk.config.component.load.downloader.e.f52232g;     // Catch: Throwable -> L8
    L10:
        r4.a(r6);     // Catch: Throwable -> L8
        if (this.f52151b.containsKey(r3) == false) goto L15;
        CopyOnWriteArrayList<d<T>> r7 = this.f52151b.get(r3);     // Catch: Throwable -> L8
        if (r7 == null) goto L20;
        r7.add(r4);     // Catch: Throwable -> L8
        this.f52151b.remove(r3);     // Catch: Throwable -> L8
        this.f52151b.put(r3, r7);     // Catch: Throwable -> L8
    L20:
        monitor-exit(this);
        return;
    L15:
        CopyOnWriteArrayList<d<T>> r8 = new CopyOnWriteArrayList();     // Catch: Throwable -> L8
        r8.add(r4);     // Catch: Throwable -> L8
        this.f52151b.put(r3, r8);     // Catch: Throwable -> L8
        goto L20
    L16:
        com.mbridge.msdk.config.component.load.downloader.e r9 = r4.j();     // Catch: Throwable -> L8
        com.mbridge.msdk.config.component.load.downloader.e r10 = com.mbridge.msdk.config.component.load.downloader.e.f52233h;     // Catch: Throwable -> L8
        if (r9 == r10) goto L19;
        r10 = com.mbridge.msdk.config.component.load.downloader.e.f52226a;     // Catch: Throwable -> L8
    L19:
        r4.a(r10);     // Catch: Throwable -> L8
        this.f52150a.put(r3, r4);     // Catch: Throwable -> L8
        r4.a(i.b().a().getDownloadTasks().submit(new h(r4)));     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void b(d r5) {
        monitor-enter(this);
        String r6 = r5.f();     // Catch: Throwable -> L13
        this.f52150a.remove(r6);     // Catch: Throwable -> L13
        if (this.f52151b.containsKey(r6) == false) goto L15;
        CopyOnWriteArrayList<d<T>> r3 = this.f52151b.remove(r6);     // Catch: Throwable -> L13
        if (r3 == null) goto L15;
        if (r3.size() <= 0) goto L15;
        d<T> r4 = r3.remove(0);     // Catch: Throwable -> L13
        r4.a(com.mbridge.msdk.config.component.load.downloader.e.f52226a);     // Catch: Throwable -> L13
        this.f52150a.put(r6, r4);     // Catch: Throwable -> L13
        r4.a(i.b().a().getDownloadTasks().submit(new h(r4)));     // Catch: Throwable -> L13
        if (r3.size() <= 0) goto L15;
        this.f52151b.put(r6, r3);     // Catch: Throwable -> L13
    L15:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized void a(String r5) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r5) == true) goto L22;
        if (this.f52151b.containsKey(r5) == false) goto L22;
        CopyOnWriteArrayList<d<T>> r3 = this.f52151b.get(r5);     // Catch: Throwable -> L15
        if (r3 == null) goto L22;
        if (r3.size() <= 0) goto L22;
        Iterator<d<T>> r4 = r3.iterator();     // Catch: Throwable -> L15
    L13:
        if (r4.hasNext() == false) goto L18;
        d<T> r6 = r4.next();     // Catch: Throwable -> L15
        r3.remove(r6);     // Catch: Throwable -> L15
        r6.b(r6.d());     // Catch: Throwable -> L15
        goto L13
    L18:
        if (r3.size() <= 0) goto L20;
        this.f52151b.remove(r5);     // Catch: Throwable -> L15
        this.f52151b.put(r5, r3);     // Catch: Throwable -> L15
        goto L22
    L20:
        this.f52151b.remove(r5);     // Catch: Throwable -> L15
    L22:
        if (TextUtils.isEmpty(r5) == true) goto L24;
        a(this.f52150a.get(r5), r5);     // Catch: Throwable -> L15
    L24:
        monitor-exit(this);
    }

    private void a(d r3, String r4) {
        if (r3 == null) goto L5;
        r3.a(r3.d());
        this.f52150a.remove(r4);
        return;
    }
}
