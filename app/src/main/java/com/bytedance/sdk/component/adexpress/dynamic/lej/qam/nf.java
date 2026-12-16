package com.bytedance.sdk.component.adexpress.dynamic.lej.qam;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.lej.xi;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements View.OnTouchListener {
    private xi jdl;
    private long lej;
    private float nf;
    private float qam;
    private boolean sh;
    private com.bytedance.sdk.component.adexpress.dynamic.lej.qgq wc;

    public nf(xi r3, com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r4) {
        this.jdl = r3;
        this.wc = r4;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r4, MotionEvent r5) {
        int r6 = r5.getAction();
        if (r6 == 0) goto L23;
        if (r6 == 1) goto L14;
        if (r6 != 2) goto L24;
        float r7 = r5.getX();
        float r8 = r5.getY();
        if (Math.abs(r7 - this.qam) < com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), 10.0f)) goto L11;
    L12:
        this.sh = true;
    L22:
        this.jdl.wc();
        goto L24
    L11:
        if (Math.abs(r8 - this.nf) >= com.bytedance.sdk.component.adexpress.sh.no.qam(com.bytedance.sdk.component.adexpress.sh.qam(), 10.0f)) goto L12;
    L24:
        return true;
    L14:
        if (this.sh == false) goto L18;
        return false;
    L18:
        if ((System.currentTimeMillis() - this.lej) < 1500) goto L22;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r9 = this.wc;
        if (r9 == null) goto L24;
        r9.qam();
        goto L24
    L23:
        this.lej = System.currentTimeMillis();
        this.qam = r5.getX();
        this.nf = r5.getY();
        this.jdl.jdl();
        goto L24
    }
}
