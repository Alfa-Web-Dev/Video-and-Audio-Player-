package org.chromium.net.impl;

import android.os.Trace;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zzaj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f98008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f98009b;

    @Override // java.lang.Runnable
    public final void run() {
        org.chromium.net.internal.zzd.b("CronetBidirectionalStream#postTaskToExecutor " + this.f98008a + " running callback");
        this.f98009b.run();     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }
}
