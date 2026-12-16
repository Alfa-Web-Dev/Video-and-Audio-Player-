package com.iab.omid.library.vungle.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class c implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f46170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f46171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f46172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f46173d;

    public c() {
        this.f46172c = new ArrayDeque();
        this.f46173d = null;
        LinkedBlockingQueue r7 = new LinkedBlockingQueue();
        this.f46170a = r7;
        this.f46171b = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, r7);
    }

    private void a() {
        b r3 = this.f46172c.poll();
        this.f46173d = r3;
        if (r3 == null) goto L6;
        r3.a(this.f46171b);
        return;
    }

    public void b(b r3) {
        r3.a(this);
        this.f46172c.add(r3);
        if (this.f46173d != null) goto L6;
        a();
        return;
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.a
    public void a(b r3) {
        this.f46173d = null;
        a();
    }
}
