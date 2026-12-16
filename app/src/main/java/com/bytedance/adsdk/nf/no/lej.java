package com.bytedance.adsdk.nf.no;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private float nf;
    private float qam;

    public lej(float r3, float r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public float nf() {
        return this.nf;
    }

    public float qam() {
        return this.qam;
    }

    public String toString() {
        return qam() + "x" + nf();
    }

    public boolean nf(float r3, float r4) {
        if (this.qam == r3) goto L5;
        return false;
    L5:
        if (this.nf != r4) goto L10;
        return true;
    L10:
        return false;
    }

    public void qam(float r3, float r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public lej() {
        this(1.0f, 1.0f);
    }
}
