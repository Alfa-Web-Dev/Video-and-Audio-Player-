package com.bytedance.sdk.component.adexpress.dynamic.lej.qam;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class wc implements View.OnTouchListener {
    private static int lej = 10;
    private com.bytedance.sdk.component.adexpress.dynamic.lej.qgq jdl;
    private float nf;
    private float qam;
    private boolean sh;

    static {
    }

    public wc(com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r3) {
        this.jdl = r3;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r4, MotionEvent r5) {
        int r6 = r5.getAction();
        if (r6 != 0) goto L5;
        this.qam = r5.getX();
        this.nf = r5.getY();
    L31:
        return true;
    L5:
        if (r6 == 1) goto L18;
        if (r6 != 2) goto L9;
        float r7 = r5.getX();
        float r8 = r5.getY();
        if (Math.abs(r7 - this.qam) < lej) goto L15;
    L16:
        this.sh = true;
        goto L31
    L15:
        if (Math.abs(r8 - this.nf) < lej) goto L31;
    L9:
        if (r6 != 3) goto L31;
        this.sh = false;
        goto L31
    L18:
        if (this.sh == false) goto L21;
        this.sh = false;
        return false;
    L21:
        float r9 = r5.getX();
        float r10 = r5.getY();
        if (Math.abs(r9 - this.qam) < lej) goto L24;
    L29:
        this.sh = false;
        goto L31
    L24:
        if (Math.abs(r10 - this.nf) >= lej) goto L29;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r11 = this.jdl;
        if (r11 == null) goto L31;
        r11.qam();
        goto L31
    }
}
