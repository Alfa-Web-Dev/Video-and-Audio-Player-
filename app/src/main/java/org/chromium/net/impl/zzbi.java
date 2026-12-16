package org.chromium.net.impl;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzbi implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CronetUploadDataStream f98053a;

    zzbi(CronetUploadDataStream r3) {
        Objects.requireNonNull(r3);
        this.f98053a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CronetUploadDataStream r3 = this.f98053a;
        Object r4 = CronetUploadDataStream.c(r3);
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (CronetUploadDataStream.b(r3) != 0) goto L10;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        CronetUploadDataStream.j(r3, 3);     // Catch: Throwable -> L8
        if (CronetUploadDataStream.e(r3) == null) goto L20;
        CronetUploadDataStream.h(r3, 0);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        CronetUploadDataStream.i(r3);     // Catch: Exception -> L16
        CronetUploadDataStream.g(r3).read(r3, CronetUploadDataStream.e(r3));     // Catch: Exception -> L16
        CronetUploadDataStream.f(r3).incrementAndGet();     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        CronetUploadDataStream.k(this.f98053a, e);
        return;
    L20:
        throw new IllegalStateException("Unexpected readData call. Buffer is null");     // Catch: Throwable -> L8
    }
}
