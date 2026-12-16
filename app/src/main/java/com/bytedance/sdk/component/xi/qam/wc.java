package com.bytedance.sdk.component.xi.qam;

import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wc {
    public final Handler qam;

    public wc(Handler r3) {
        this.qam = r3;
    }

    protected void lej(Runnable r3) {
        jdl.qam().qam(r3);
    }

    public void nf(final Runnable r3) {
        if (qam() == false) goto L6;
        lej(new AnonymousClass2(this, r3));
        return;
    L6:
        Handler r4 = this.qam;
        if (r4 == null) goto L10;
        r4.removeCallbacks(r3);
        return;
    }

    public void qam(final Runnable r3) {
        if (qam() == false) goto L6;
        lej(new AnonymousClass1(this, r3));
        return;
    L6:
        Handler r4 = this.qam;
        if (r4 == null) goto L10;
        r4.post(r3);
        return;
    }

    public abstract boolean qam();

    public void qam(final Runnable r3, final long r4) {
        if (qam() == false) goto L6;
        lej(new AnonymousClass3(this, r3, r4));
        return;
    L6:
        Handler r5 = this.qam;
        if (r5 == null) goto L10;
        r5.postDelayed(r3, r4);
        return;
    }
}
