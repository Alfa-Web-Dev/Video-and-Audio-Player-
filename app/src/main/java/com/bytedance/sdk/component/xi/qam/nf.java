package com.bytedance.sdk.component.xi.qam;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.xb;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends xb implements lej {
    private final HandlerThread nf;

    nf(HandlerThread r3, xb.qam r4) {
        super(r3.getLooper(), r4);
        this.nf = r3;
    }

    public void nf() {
        HandlerThread r3 = this.nf;
        if (r3 == null) goto L6;
        r3.quit();
        return;
    }

    @Override // com.bytedance.sdk.component.xi.qam.lej
    public void qam() {
        removeCallbacksAndMessages(null);
        WeakReference<xb.qam> r3 = this.qam;
        if (r3 == null) goto L6;
        r3.clear();
        this.qam = null;
        return;
    }

    public void qam(xb.qam r3) {
        this.qam = new WeakReference(r3);
    }
}
