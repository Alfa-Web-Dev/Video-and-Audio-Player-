package com.bytedance.sdk.component.adexpress.dynamic.lej.qam;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class qgq implements View.OnTouchListener {
    private float jdl;
    private final int lej;
    private final boolean nf;
    private float no;
    private final com.bytedance.sdk.component.adexpress.dynamic.lej.qgq qam;
    private float sh;
    private float wc;

    public qgq(com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r3, boolean r4) {
        this.lej = 10;
        this.qam = r3;
        this.nf = r4;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        int r5 = r4.getAction();
        if (r5 == 0) goto L16;
        if (r5 != 1) goto L17;
        this.wc = r4.getX();
        this.no = r4.getY();
        new StringBuilder(", mEndY: ").append(this.no);
        if (this.nf == true) goto L11;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r6 = this.qam;
        if (r6 == null) goto L11;
        r6.qam();
    L11:
        float r7 = this.wc - this.sh;
        float r8 = this.no - this.jdl;
        if (com.bytedance.sdk.component.adexpress.sh.no.nf(com.bytedance.sdk.component.adexpress.sh.qam(), Math.abs((float) Math.sqrt((r7 * r7) + (r8 * r8)))) <= 10.0f) goto L17;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r9 = this.qam;
        if (r9 == null) goto L17;
        r9.qam();
    L17:
        return true;
    L16:
        this.sh = r4.getX();
        this.jdl = r4.getY();
        new StringBuilder(", mStartY: ").append(this.jdl);
        goto L17
    }
}
