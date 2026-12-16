package com.bytedance.adsdk.ugeno.nf.nf;

/* JADX INFO: loaded from: classes2.dex */
final class wc {
    float[] jdl;
    float[] lej;
    int nf;
    float[] no;
    int qam;
    int[] qgq;
    float[] sh;
    float[] wc;
    int[] xi;

    wc() {
    }

    void qam(int r3) {
        float[] r4 = this.lej;
        if (r4 != null) goto L5;
    L8:
        this.lej = new float[r3];
        this.sh = new float[r3];
        this.jdl = new float[r3];
        this.wc = new float[r3];
        this.no = new float[r3];
        this.qgq = new int[r3];
        this.xi = new int[r3];
        return;
    L5:
        if (r4.length < r3) goto L8;
    }
}
