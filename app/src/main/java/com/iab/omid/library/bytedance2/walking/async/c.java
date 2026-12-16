package com.iab.omid.library.bytedance2.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class c implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f45595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f45596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f45597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f45598d;

    public c() {
        this.f45597c = new ArrayDeque();
        this.f45598d = null;
        LinkedBlockingQueue r7 = new LinkedBlockingQueue();
        this.f45595a = r7;
        this.f45596b = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, r7);
    }

    private void a() {
        b r3 = this.f45597c.poll();
        this.f45598d = r3;
        if (r3 == null) goto L6;
        r3.a(this.f45596b);
        return;
    }

    public void b(b r3) {
        r3.a(this);
        this.f45597c.add(r3);
        if (this.f45598d != null) goto L6;
        a();
        return;
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.a
    public void a(b r3) {
        this.f45598d = null;
        a();
    }
}
