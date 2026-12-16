package com.bytedance.sdk.component.xi.qam;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.vpf;

/* JADX INFO: loaded from: classes2.dex */
final class jdl {
    private static volatile jdl qam;
    private volatile Handler lej;
    private volatile HandlerThread nf;

    private jdl() {
        nf();
    }

    private boolean lej() {
        if (this.nf != null) goto L5;
        return false;
    L5:
        if (this.lej != null) goto L7;
        return false;
    L7:
        if (this.nf.isAlive() == false) goto L13;
        return true;
    L13:
        return false;
    }

    private void nf() {
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5gZsi1a6mOdArJty4VY", "b9oJnBCsaNODQuNVnhShLA==", "T/w0thG5aNOFYtZTiB2lOg==", 60);
        vpf.qam("TTDispatchThread", "new handlerThread error", th);
        return;
    L3:
        if (lej() == true) goto L8;
        final String r3 = "csj_dispatch_msg";
        this.nf = new AnonymousClass1(this, r3);     // Catch: Throwable -> L6
        this.nf.start();     // Catch: Throwable -> L6
        this.lej = new Handler(this.nf.getLooper());     // Catch: Throwable -> L6
        return;
    }

    public static jdl qam() {
        if (qam != null) goto L16;
        monitor-enter(jdl.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new jdl();     // Catch: Throwable -> L9
    L11:
        monitor-exit(jdl.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public void qam(Runnable r3) {
        if (lej() == false) goto L8;
        Handler r4 = this.lej;
        if (r4 == null) goto L8;
        r4.post(r3);
        return;
    L8:
        r3.run();
    }
}
