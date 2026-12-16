package com.bytedance.sdk.component.no.qam.no;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.no.qam.jdl;
import com.bytedance.sdk.component.no.qam.no;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private static int lej = 3000;
    private static volatile Handler nf;
    private static volatile HandlerThread qam;

    static {
        lej();
    }

    public qam() {
    }

    private static void lej() {
        jdl r3 = no.wc().qi();
        if (r3 == null) goto L8;
        HandlerThread r4 = r3.qam("csj_ad_log", 10);
        if (r4 == null) goto L8;
        qam = r4;
        return;
    L8:
        HandlerThread r5 = new HandlerThread("csj_ad_log", 10);
        qam = r5;
        r5.start();
    }

    public static int nf() {
        if (lej > 0) goto L6;
        lej = 3000;
    L6:
        return lej;
    }

    public static Handler qam() {
        if (qam == null) goto L21;
        if (qam.isAlive() == false) goto L21;
        if (nf != null) goto L32;
        monitor-enter(qam.class);
    L14:
        th = move-exception;
        throw th;
    L12:
        if (nf != null) goto L16;
        nf = new Handler(qam.getLooper());     // Catch: Throwable -> L14
    L16:
        monitor-exit(qam.class);     // Catch: Throwable -> L14
    L32:
        return nf;
    L21:
        monitor-enter(qam.class);
    L27:
        th = move-exception;
        throw th;
    L23:
        if (qam != null) goto L25;
    L29:
        lej();     // Catch: Throwable -> L27
        nf = new Handler(qam.getLooper());     // Catch: Throwable -> L27
    L30:
        monitor-exit(qam.class);     // Catch: Throwable -> L27
        goto L32
    L25:
        if (qam.isAlive() == true) goto L30;
        goto L30
    }
}
