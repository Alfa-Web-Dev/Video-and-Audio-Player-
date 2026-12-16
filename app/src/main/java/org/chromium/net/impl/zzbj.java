package org.chromium.net.impl;

/* JADX INFO: loaded from: classes7.dex */
final class zzbj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CronetUploadDataStream f98054a;

    @Override // java.lang.Runnable
    public final void run() {
        CronetUploadDataStream r3 = this.f98054a;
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
        CronetUploadDataStream.h(r3, 1);     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        CronetUploadDataStream.i(r3);     // Catch: Exception -> L14
        CronetUploadDataStream.g(r3).rewind(r3);     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        CronetUploadDataStream.k(this.f98054a, e);
    }
}
