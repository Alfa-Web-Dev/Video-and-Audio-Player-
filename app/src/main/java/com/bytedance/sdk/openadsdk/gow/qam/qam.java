package com.bytedance.sdk.openadsdk.gow.qam;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.qgq;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private static HandlerThread nf;
    private static Handler qam;

    public qam() {
    }

    public static Handler qam() {
        HandlerThread r3 = nf;     // Catch: Throwable -> L34
        if (r3 == null) goto L21;
        if (r3.isAlive() == false) goto L21;
        if (qam != null) goto L37;
        monitor-enter(qam.class);     // Catch: Throwable -> L34
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L34
    L12:
        if (qam != null) goto L16;
        qam = new Handler(nf.getLooper());     // Catch: Throwable -> L14
    L16:
        monitor-exit(qam.class);     // Catch: Throwable -> L14
    L37:
        return qam;
    L21:
        monitor-enter(qam.class);     // Catch: Throwable -> L34
        HandlerThread r4 = nf;     // Catch: Throwable -> L27
        if (r4 != null) goto L25;
    L29:
        nf = qgq.qam("pag_ev");     // Catch: Throwable -> L27
        qam = new Handler(nf.getLooper());     // Catch: Throwable -> L27
    L30:
        monitor-exit(qam.class);     // Catch: Throwable -> L27
    L25:
        if (r4.isAlive() == true) goto L30;
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5gDoStQoCiD", "a88KsDWJfc6MWQ==", "XOs5vQKybcuFWA==", 31);
        goto L37
    }
}
