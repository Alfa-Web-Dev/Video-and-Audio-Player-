package com.bytedance.adsdk.nf.wc;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    private int nf;
    private float qam;

    public sh() {
    }

    public void qam(float r3) {
        float r4 = this.qam + r3;
        this.qam = r4;
        int r5 = this.nf + 1;
        this.nf = r5;
        if (r5 != Integer.MAX_VALUE) goto L6;
        this.qam = r4 / 2.0f;
        this.nf = r5 / 2;
        return;
    }
}
