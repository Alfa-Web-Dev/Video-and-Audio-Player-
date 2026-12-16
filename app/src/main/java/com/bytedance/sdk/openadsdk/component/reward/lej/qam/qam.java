package com.bytedance.sdk.openadsdk.component.reward.lej.qam;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes3.dex */
public class qam implements com.bytedance.sdk.component.nih.jdl {
    private boolean nf;
    private sh qam;

    public qam(sh r3) {
        this.nf = false;
        this.qam = r3;
        if (r3 != null) goto L6;
        this.nf = false;
        return;
    L6:
        this.nf = r3.sh();
    }

    @Override // com.bytedance.sdk.component.nih.jdl
    public boolean nf(MotionEvent r3) {
        if (this.nf == true) goto L5;
        return false;
    L5:
        if (qam(this.qam, r3.getX(), r3.getY()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.component.nih.jdl
    public boolean qam(MotionEvent r3) {
        if (qam(this.qam, r3.getX(), r3.getY()) == true) goto L5;
    L7:
        this.nf = false;
        return false;
    L5:
        if (this.nf == false) goto L7;
        return false;
    }

    public void qam(boolean r3) {
        this.nf = r3;
    }

    public boolean qam(sh r3, float r4, float r5) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return r3.qam(r4, r5);
    }
}
