package org.chromium.net.impl;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes7.dex */
final class zzcf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CronetLogger f98095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f98096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CronetLogger.CronetInitializedInfo f98097c;

    public zzcf(CronetLogger r3, long r4, long r5) {
        CronetLogger.CronetInitializedInfo r6 = new CronetLogger.CronetInitializedInfo();
        this.f98097c = r6;
        this.f98095a = r3;
        r6.f97808a = r4;
        r6.f97813f = zzei.H();
        r6.f97812e = ImplVersion.getCronetVersion();
        this.f98096b = r5;
    }

    private final int c() {
        return (int) (SystemClock.uptimeMillis() - this.f98096b);
    }

    private final void d() {
        CronetLogger.CronetInitializedInfo r3 = this.f98097c;
        if (r3.f97809b >= 0) goto L5;
        return;
    L5:
        if (r3.f97810c < 0) goto L10;
        this.f98095a.f(r3);
        return;
    }

    public final void a() {
        CronetLogger.CronetInitializedInfo r3 = this.f98097c;
        int r4 = c();
        monitor-enter(r3);
        r3.f97810c = r4;     // Catch: Throwable -> L7
        d();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void b() {
        CronetLogger.CronetInitializedInfo r3 = this.f98097c;
        int r4 = c();
        monitor-enter(r3);
        r3.f97809b = r4;     // Catch: Throwable -> L7
        d();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
