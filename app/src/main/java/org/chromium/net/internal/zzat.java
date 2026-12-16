package org.chromium.net.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes7.dex */
public final class zzat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f98577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f98578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f98579c;

    public zzat(int r3) {
        this.f98577a = new Object();
        this.f98579c = Long.MIN_VALUE;
    }

    public final boolean a() {
        Object r3 = this.f98577a;
        monitor-enter(r3);
        long r4 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L9
        if ((this.f98579c + 1000) > r4) goto L12;
        this.f98578b = 1;     // Catch: Throwable -> L9
        this.f98579c = r4;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return true;
    L12:
        if (this.f98578b > 0) goto L16;
        this.f98578b = 1;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return true;
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    L9:
        th = move-exception;
        throw th;
    }
}
