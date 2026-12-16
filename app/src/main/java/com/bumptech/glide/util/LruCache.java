package com.bumptech.glide.util;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LruCache<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f25591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f25593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f25594d;

    static final class Entry<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f25595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f25596b;

        Entry(Object r3, int r4) {
            this.f25595a = r3;
            this.f25596b = r4;
        }
    }

    public LruCache(long r5) {
        this.f25591a = new LinkedHashMap(100, 0.75f, true);
        this.f25592b = r5;
        this.f25593c = r5;
    }

    private void g() {
        m(this.f25593c);
    }

    public void b() {
        m(0);
    }

    public synchronized long d() {
        monitor-enter(this);
        long r3 = this.f25593c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized long getCurrentSize() {
        monitor-enter(this);
        long r3 = this.f25594d;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized Object h(Object r3) {
        monitor-enter(this);
        Entry r4 = (Entry) this.f25591a.get(r3);     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        Object r5 = r4.f25595a;     // Catch: Throwable -> L7
    L10:
        monitor-exit(this);
        return r5;
    L9:
        r5 = null;
    L7:
        th = move-exception;
        throw th;
    }

    protected int i(Object r3) {
        return 1;
    }

    protected void j(Object r3, Object r4) {
    }

    public synchronized Object k(Object r8, Object r9) {
        monitor-enter(this);
        int r3 = i(r9);     // Catch: Throwable -> L8
        long r4 = r3;
        Object r5 = null;
        if (r4 < this.f25593c) goto L10;
        j(r8, r9);     // Catch: Throwable -> L8
        monitor-exit(this);
        return null;
    L10:
        if (r9 == null) goto L12;
        this.f25594d += r4;     // Catch: Throwable -> L8
    L12:
        Map r6 = this.f25591a;     // Catch: Throwable -> L8
        if (r9 != null) goto L15;
        Entry r7 = null;
    L16:
        Entry r10 = (Entry) r6.put(r8, r7);     // Catch: Throwable -> L8
        if (r10 == null) goto L21;
        this.f25594d -= (long) r10.f25596b;     // Catch: Throwable -> L8
        if (r10.f25595a.equals(r9) == true) goto L21;
        j(r8, r10.f25595a);     // Catch: Throwable -> L8
    L21:
        g();     // Catch: Throwable -> L8
        if (r10 == null) goto L24;
        r5 = r10.f25595a;     // Catch: Throwable -> L8
    L24:
        monitor-exit(this);
        return r5;
    L15:
        r7 = new Entry(r9, r3);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized Object l(Object r5) {
        monitor-enter(this);
        Entry r6 = (Entry) this.f25591a.remove(r5);     // Catch: Throwable -> L11
        if (r6 != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        this.f25594d -= (long) r6.f25596b;     // Catch: Throwable -> L11
        Object r7 = r6.f25595a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r7;
    L11:
        th = move-exception;
        throw th;
    }

    protected synchronized void m(long r8) {
        monitor-enter(this);
    L13:
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f25594d <= r8) goto L9;
        Iterator r3 = this.f25591a.entrySet().iterator();     // Catch: Throwable -> L7
        Map.Entry r4 = (Map.Entry) r3.next();     // Catch: Throwable -> L7
        Entry r5 = (Entry) r4.getValue();     // Catch: Throwable -> L7
        this.f25594d -= (long) r5.f25596b;     // Catch: Throwable -> L7
        Object r6 = r4.getKey();     // Catch: Throwable -> L7
        r3.remove();     // Catch: Throwable -> L7
        j(r6, r5.f25595a);     // Catch: Throwable -> L7
        goto L13
    L9:
        monitor-exit(this);
    }
}
