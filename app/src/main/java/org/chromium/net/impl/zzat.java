package org.chromium.net.impl;

import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzat implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ByteBuffer f98022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f98023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ CronetBidirectionalStream f98024c;

    /* synthetic */ zzat(CronetBidirectionalStream r3, zzav r4) {
        Objects.requireNonNull(r3);
        this.f98024c = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ByteBuffer r3 = this.f98022a;     // Catch: Exception -> L21
        this.f98022a = null;     // Catch: Exception -> L21
        CronetBidirectionalStream r4 = this.f98024c;     // Catch: Exception -> L21
        Object r5 = CronetBidirectionalStream.i(r4);     // Catch: Exception -> L21
        monitor-enter(r5);     // Catch: Exception -> L21
    L8:
        th = move-exception;
        throw th;     // Catch: Exception -> L21
    L5:
        if (CronetBidirectionalStream.y(r4) == false) goto L10;
        monitor-exit(r5);     // Catch: Throwable -> L8
        return;
    L10:
        boolean r6 = false;
        if (this.f98023b == false) goto L15;
        CronetBidirectionalStream.r(r4, 4);     // Catch: Throwable -> L8
        if (CronetBidirectionalStream.g(r4) != 10) goto L16;
        r6 = true;
    L16:
        monitor-exit(r5);     // Catch: Throwable -> L8
        CronetBidirectionalStream r7 = this.f98024c;     // Catch: Exception -> L21
        CronetBidirectionalStream.l(r7).onReadCompleted(r7, CronetBidirectionalStream.k(r7), r3, this.f98023b);     // Catch: Exception -> L21
        if (r6 == false) goto L23;
        CronetBidirectionalStream.v(r7);     // Catch: Exception -> L21
        return;
    L23:
        return;
    L15:
        CronetBidirectionalStream.r(r4, 2);     // Catch: Throwable -> L8
    L21:
        e = move-exception;
        CronetBidirectionalStream.w(this.f98024c, e);
    }
}
