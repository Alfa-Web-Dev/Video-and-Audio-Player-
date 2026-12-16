package com.bytedance.sdk.component.nih;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lej implements View.OnTouchListener {
    private int nf;
    private ViewConfiguration qam;

    public lej() {
        this.nf = -1;
    }

    abstract void qam(View.OnTouchListener r3);

    boolean qam(float r3, float r4, float r5, float r6, Context r7) {
        if (this.qam != null) goto L6;
        this.qam = ViewConfiguration.get(r7);
    L6:
        if (this.nf != (-1)) goto L9;
        this.nf = this.qam.getScaledTouchSlop();
    L9:
        if (Math.abs(r3 - r5) <= this.nf) goto L11;
        return false;
    L11:
        if (Math.abs(r4 - r6) > this.nf) goto L16;
        return true;
    L16:
        return false;
    }
}
