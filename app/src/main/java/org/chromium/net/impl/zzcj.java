package org.chromium.net.impl;

import android.os.Process;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzcj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Runnable f98102a;

    zzcj(zzck r3, Runnable r4) {
        this.f98102a = r4;
        Objects.requireNonNull(r3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread.currentThread().setName("JavaCronetEngine");
        Process.setThreadPriority(0);
        this.f98102a.run();
    }
}
