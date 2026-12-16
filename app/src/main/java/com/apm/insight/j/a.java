package com.apm.insight.j;

import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f24053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f24054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24055c;

    a(Handler r3, long r4) {
        this.f24053a = r3;
        this.f24054b = 0;
        this.f24055c = r4;
    }

    final void a() {
        this.f24053a.post(this);
    }

    final long b() {
        return this.f24055c;
    }

    final void a(long r3) {
        if (r3 <= 0) goto L6;
        this.f24053a.postDelayed(this, r3);
        return;
    L6:
        this.f24053a.post(this);
    }
}
