package com.iab.omid.library.mmadbridge.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class c implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f45872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f45873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f45874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f45875d;

    public c() {
        this.f45874c = new ArrayDeque();
        this.f45875d = null;
        LinkedBlockingQueue r7 = new LinkedBlockingQueue();
        this.f45872a = r7;
        this.f45873b = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, r7);
    }

    private void a() {
        b r3 = this.f45874c.poll();
        this.f45875d = r3;
        if (r3 == null) goto L6;
        r3.a(this.f45873b);
        return;
    }

    public void b(b r3) {
        r3.a(this);
        this.f45874c.add(r3);
        if (this.f45875d != null) goto L6;
        a();
        return;
    }

    @Override // com.iab.omid.library.mmadbridge.walking.async.b.a
    public void a(b r3) {
        this.f45875d = null;
        a();
    }
}
