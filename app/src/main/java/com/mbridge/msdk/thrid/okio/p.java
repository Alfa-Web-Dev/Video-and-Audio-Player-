package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    static o f56929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f56930b;

    private p() {
    }

    static o a() {
        monitor-enter(p.class);
        o r3 = f56929a;     // Catch: Throwable -> L9
        if (r3 == null) goto L11;
        f56929a = r3.f56927f;     // Catch: Throwable -> L9
        r3.f56927f = null;     // Catch: Throwable -> L9
        f56930b -= 8192;     // Catch: Throwable -> L9
        monitor-exit(p.class);     // Catch: Throwable -> L9
        return r3;
    L11:
        monitor-exit(p.class);     // Catch: Throwable -> L9
        return new o();
    L9:
        th = move-exception;
        throw th;
    }

    static void a(o r5) {
        if (r5.f56927f != null) goto L23;
        if (r5.f56928g != null) goto L23;
        if (r5.f56925d == false) goto L10;
        return;
    L10:
        monitor-enter(p.class);
        long r3 = f56930b + 8192;     // Catch: Throwable -> L15
        if (r3 <= 65536) goto L17;
        monitor-exit(p.class);     // Catch: Throwable -> L15
        return;
    L17:
        f56930b = r3;     // Catch: Throwable -> L15
        r5.f56927f = f56929a;     // Catch: Throwable -> L15
        r5.f56924c = 0;     // Catch: Throwable -> L15
        r5.f56923b = 0;     // Catch: Throwable -> L15
        f56929a = r5;     // Catch: Throwable -> L15
        monitor-exit(p.class);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L23:
        throw new IllegalArgumentException();
    }
}
