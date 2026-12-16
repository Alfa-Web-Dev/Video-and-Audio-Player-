package com.bytedance.sdk.component.xi.qam;

import android.os.Handler;
import com.bytedance.sdk.component.utils.qgq;
import com.bytedance.sdk.component.utils.xb;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private Handler nf;
    private final sh<nf> qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.xi.qam.qam$qam, reason: collision with other inner class name */
    private static class C0072qam {
        private static final qam qam = null;

        static {
            qam = new qam(null);
        }

        static /* synthetic */ qam qam() {
            return qam;
        }
    }

    /* synthetic */ qam(AnonymousClass1 r3) {
        this();
    }

    static /* synthetic */ void qam(qam r3, Handler r4, Handler r5) {
        r3.qam(r4, r5);
    }

    public Handler nf() {
        if (this.nf != null) goto L16;
        monitor-enter(qam.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.nf != null) goto L11;
        this.nf = qam("csj_io_handler");     // Catch: Throwable -> L9
    L11:
        monitor-exit(qam.class);     // Catch: Throwable -> L9
    L16:
        return this.nf;
    }

    private qam() {
        this.qam = sh.qam(2);
    }

    public static qam qam() {
        return C0072qam.qam();
    }

    private void qam(final Handler r4, final Handler r5) {
        if (r4.getLooper().getQueue().isIdle() == false) goto L6;
        r4.removeCallbacksAndMessages(null);
        r4.getLooper().quit();
        return;
    L6:
        r5.postDelayed(new AnonymousClass1(this, r4, r5), 1000);
    }

    private nf nf(xb.qam r3, String r4) {
        return new nf(qgq.qam(r4), r3);
    }

    public xb qam(xb.qam r3, final String r4) {
        nf r5 = (nf) this.qam.qam();
        if (r5 == null) goto L7;
        r5.qam(r3);
        r5.post(new AnonymousClass2(this, r4));
        return r5;
    L7:
        return nf(r3, r4);
    }

    public xb qam(String r3) {
        return qam(null, r3);
    }

    public boolean qam(xb r3) {
        if ((r3 instanceof nf) == false) goto L9;
        nf r4 = (nf) r3;
        if (this.qam.qam(r4) == true) goto L11;
        r4.nf();
        return true;
    L11:
        return true;
    L9:
        return false;
    }
}
