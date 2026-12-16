package com.bytedance.sdk.openadsdk.gow.nf;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.vpf;

/* JADX INFO: loaded from: classes3.dex */
public class no {
    private static HandlerThread nf;
    private static qam qam;

    private static class qam extends Handler {
        public qam(Looper r3) {
            super(r3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            nf r4 = (nf) r3.obj;
            if (r4 == null) goto L22;
            int r5 = r4.nf();
            if (r5 != 1) goto L9;
            r4.no();
        L12:
            if (r4.xi() == false) goto L16;
            jdl.nf(r4.dvi());
            return;
        L16:
            if (r4.oe() == false) goto L21;
            qam(r4);
            return;
        L21:
            return;
        L9:
            if (r5 != 2) goto L19;
            r4.qgq();
            goto L12
        L19:
            jdl.nf(r4.dvi());
            return;
        }

        public void qam(nf r5) {
            if (r5 == null) goto L9;
            int r3 = r5.dvi().intValue();
            if (hasMessages(r3) == true) goto L8;
            Message r4 = Message.obtain();
            r4.what = r3;
            r4.obj = r5;
            sendMessageDelayed(r4, r5.wc());
            return;
        L8:
            return;
        }
    }

    public no() {
    }

    public static void nf(nf r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (qam == null) goto L15;
        int r5 = r4.dvi().intValue();     // Catch: Exception -> L10
        if (qam.hasMessages(r5) == false) goto L16;
        qam.removeMessages(r5);     // Catch: Exception -> L10
        return;
    L16:
        return;
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5gDoStQoCCHAA==", "a88KoQqxbNWtS9lcixSy", "SesgmhW5XcaTQQ==", 44);
        return;
    }

    public static void qam() {
    }

    public static void qam(nf r3) {
        if (r3 == null) goto L9;
        nf();
        qam r4 = qam;
        if (r4 == null) goto L8;
        r4.qam(r3);
        return;
    L8:
        return;
    }

    public static void nf() {
        if (qam != null) goto L31;
        HandlerThread r3 = nf;     // Catch: Throwable -> L25
        if (r3 == null) goto L12;
        if (r3.isAlive() == false) goto L12;
        return;
    L12:
        monitor-enter(no.class);     // Catch: Throwable -> L25
        HandlerThread r4 = nf;     // Catch: Throwable -> L18
        if (r4 != null) goto L16;
    L20:
        nf = com.bytedance.sdk.component.utils.qgq.qam("pag_MRC");     // Catch: Throwable -> L18
        qam = new qam(nf.getLooper());     // Catch: Throwable -> L18
    L21:
        monitor-exit(no.class);     // Catch: Throwable -> L18
        return;
    L16:
        if (r4.isAlive() == true) goto L21;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5gDoStQoCCHAA==", "a88KoQqxbNWtS9lcixSy", "UuAkgTe1ZMKSZ9ZTjRalOg==", 79);
        vpf.lej("MRC", th.getMessage());
        return;
    }
}
