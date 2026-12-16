package com.iab.omid.library.unity3d.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class c implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f46000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f46001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f46002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f46003d;

    public c() {
        this.f46002c = new ArrayDeque();
        this.f46003d = null;
        LinkedBlockingQueue r7 = new LinkedBlockingQueue();
        this.f46000a = r7;
        this.f46001b = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, r7);
    }

    private void a() {
        b r3 = this.f46002c.poll();
        this.f46003d = r3;
        if (r3 == null) goto L6;
        r3.a(this.f46001b);
        return;
    }

    public void b(b r3) {
        r3.a(this);
        this.f46002c.add(r3);
        if (this.f46003d != null) goto L6;
        a();
        return;
    }

    @Override // com.iab.omid.library.unity3d.walking.async.b.a
    public void a(b r3) {
        this.f46003d = null;
        a();
    }
}
