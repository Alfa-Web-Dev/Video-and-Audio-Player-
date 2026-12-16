package com.bytedance.sdk.component.adexpress.dynamic.lej.qam;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class sh implements View.OnTouchListener {
    private boolean dvi;
    private boolean jdl;
    private float lej;
    private float nf;
    private int nih;
    private float no;
    private float qam;
    private boolean qgq;
    private float sh;
    private float wc;
    private com.bytedance.sdk.component.adexpress.dynamic.lej.qgq xi;

    public sh(com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r3, int r4, boolean r5) {
        this.jdl = true;
        this.xi = r3;
        this.nih = r4;
        this.dvi = r5;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r4, MotionEvent r5) {
        int r6 = r5.getAction();
        if (r6 != 0) goto L5;
        this.qam = r5.getX();
        this.nf = r5.getY();
        this.wc = r5.getY();
        this.jdl = true;
    L40:
        return true;
    L5:
        if (r6 == 1) goto L18;
        if (r6 != 2) goto L40;
        float r7 = r5.getY();
        this.no = r7;
        if (Math.abs(r7 - this.wc) <= 10.0f) goto L12;
        this.qgq = true;
    L12:
        this.sh = r5.getX();
        this.lej = r5.getY();
        if (Math.abs(this.sh - this.qam) <= 8.0f) goto L15;
    L16:
        this.jdl = false;
        goto L40
    L15:
        if (Math.abs(this.lej - this.nf) <= 8.0f) goto L40;
    L18:
        if (this.qgq == true) goto L23;
        if (this.jdl == true) goto L23;
        return false;
    L23:
        if (this.dvi == true) goto L27;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r8 = this.xi;
        if (r8 == null) goto L27;
        r8.qam();
    L27:
        int r9 = com.bytedance.sdk.component.adexpress.sh.no.nf(com.bytedance.sdk.component.adexpress.sh.qam(), Math.abs(this.no - this.wc));
        if ((this.no - this.wc) >= 0.0f) goto L35;
        if (r9 <= this.nih) goto L35;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r10 = this.xi;
        if (r10 == null) goto L35;
        r10.qam();
    L35:
        if (this.jdl == false) goto L40;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r11 = this.xi;
        if (r11 == null) goto L40;
        r11.qam();
        goto L40
    }
}
