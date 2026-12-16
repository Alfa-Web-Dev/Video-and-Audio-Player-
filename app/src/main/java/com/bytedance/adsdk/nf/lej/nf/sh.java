package com.bytedance.adsdk.nf.lej.nf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    private final int[] nf;
    private final float[] qam;

    public sh(float[] r3, int[] r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public int lej() {
        return this.nf.length;
    }

    public int[] nf() {
        return this.nf;
    }

    public float[] qam() {
        return this.qam;
    }

    public void qam(sh r5, sh r6, float r7) {
        if (r5.nf.length != r6.nf.length) goto L10;
        int r3 = 0;
    L6:
        if (r3 >= r5.nf.length) goto L8;
        this.qam[r3] = com.bytedance.adsdk.nf.wc.jdl.qam(r5.qam[r3], r6.qam[r3], r7);
        this.nf[r3] = com.bytedance.adsdk.nf.wc.nf.qam(r7, r5.nf[r3], r6.nf[r3]);
        r3 = r3 + 1;
        goto L6
    L8:
        return;
    L10:
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + r5.nf.length + " vs " + r6.nf.length + ")");
    }

    public sh qam(float[] r4) {
        int[] r3 = new int[r4.length];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L7;
        r3[r5] = qam(r4[r5]);
        r5 = r5 + 1;
        goto L4
    L7:
        return new sh(r4, r3);
    }

    private int qam(float r6) {
        int r3 = Arrays.binarySearch(this.qam, r6);
        if (r3 >= 0) goto L5;
        int r4 = -(r3 + 1);
        if (r4 == 0) goto L9;
        int[] r5 = this.nf;
        if (r4 == (r5.length - 1)) goto L13;
        float[] r7 = this.qam;
        int r8 = r4 - 1;
        float r9 = r7[r8];
        return com.bytedance.adsdk.nf.wc.nf.qam((r6 - r9) / (r7[r4] - r9), r5[r8], r5[r4]);
    L13:
        return r5[r5.length - 1];
    L9:
        return this.nf[0];
    L5:
        return this.nf[r3];
    }
}
