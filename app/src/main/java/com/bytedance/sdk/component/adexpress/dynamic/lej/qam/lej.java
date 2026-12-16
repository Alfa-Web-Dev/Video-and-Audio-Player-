package com.bytedance.sdk.component.adexpress.dynamic.lej.qam;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements View.OnTouchListener {
    private boolean jdl;
    private float lej;
    private float nf;
    private int no;
    private float qam;
    private boolean qgq;
    private float sh;
    private com.bytedance.sdk.component.adexpress.dynamic.lej.qgq wc;
    private boolean xi;

    public lej(com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r3) {
        this(r3, 5);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r6, MotionEvent r7) {
        if (this.xi == false) goto L5;
        return true;
    L5:
        int r8 = r7.getAction();
        if (r8 != 0) goto L8;
        this.qam = r7.getX();
        this.nf = r7.getY();
    L47:
        return true;
    L8:
        if (r8 == 1) goto L28;
        if (r8 != 2) goto L47;
        this.sh = r7.getX();
        this.lej = r7.getY();
        if (Math.abs(this.sh - this.qam) <= 10.0f) goto L16;
        this.jdl = true;
    L16:
        if (Math.abs(this.sh - this.qam) <= 8.0f) goto L18;
    L19:
        this.qgq = false;
    L20:
        int r9 = com.bytedance.sdk.component.adexpress.sh.no.nf(com.bytedance.sdk.component.adexpress.sh.qam(), Math.abs(this.sh - this.qam));
        if (this.sh <= this.qam) goto L47;
        if (r9 <= this.no) goto L47;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r10 = this.wc;
        if (r10 == null) goto L47;
        r10.qam();
        this.xi = true;
        goto L47
    L18:
        if (Math.abs(this.lej - this.nf) <= 8.0f) goto L20;
    L28:
        if (this.jdl == false) goto L30;
    L32:
        float r11 = r7.getX();
        float r12 = r7.getY();
        int r3 = com.bytedance.sdk.component.adexpress.sh.no.nf(com.bytedance.sdk.component.adexpress.sh.qam(), Math.abs(this.sh - this.qam));
        if (this.sh > this.qam) goto L35;
    L39:
        float r13 = Math.abs(r11 - this.qam);
        float r14 = Math.abs(r12 - this.nf);
        if (r13 >= 8.0f) goto L42;
    L43:
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r15 = this.wc;
        if (r15 == null) goto L47;
        r15.nf();
        this.xi = true;
        goto L47
    L42:
        if (r14 >= 8.0f) goto L47;
    L35:
        if (r3 <= this.no) goto L39;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r4 = this.wc;
        if (r4 == null) goto L39;
        r4.qam();
        this.xi = true;
        goto L39
    L30:
        if (this.qgq == true) goto L32;
        return false;
    }

    public lej(com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r3, int r4) {
        this.no = 5;
        this.qgq = true;
        this.wc = r3;
        if (r4 <= 0) goto L6;
        this.no = r4;
        return;
    }
}
