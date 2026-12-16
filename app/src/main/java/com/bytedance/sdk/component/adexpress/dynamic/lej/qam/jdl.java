package com.bytedance.sdk.component.adexpress.dynamic.lej.qam;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class jdl implements View.OnTouchListener {
    private int jdl;
    private boolean lej;
    private float nf;
    private float qam;
    private com.bytedance.sdk.component.adexpress.dynamic.lej.qgq sh;

    public jdl(com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r3, int r4) {
        this.sh = r3;
        this.jdl = r4;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r4, MotionEvent r5) {
        int r6 = r5.getAction();
        if (r6 == 0) goto L21;
        if (r6 == 1) goto L12;
        if (r6 != 2) goto L22;
        float r7 = r5.getY();
        this.nf = r7;
        if (Math.abs(r7 - this.qam) <= 10.0f) goto L22;
        this.lej = true;
    L22:
        return true;
    L12:
        if (this.lej == true) goto L14;
        return false;
    L14:
        int r8 = com.bytedance.sdk.component.adexpress.sh.no.nf(com.bytedance.sdk.component.adexpress.sh.qam(), Math.abs(this.nf - this.qam));
        if ((this.nf - this.qam) >= 0.0f) goto L22;
        if (r8 <= this.jdl) goto L22;
        com.bytedance.sdk.component.adexpress.dynamic.lej.qgq r9 = this.sh;
        if (r9 == null) goto L22;
        r9.qam();
        this.qam = 0.0f;
        this.nf = 0.0f;
        this.lej = false;
        goto L22
    L21:
        this.qam = r5.getY();
        goto L22
    }
}
