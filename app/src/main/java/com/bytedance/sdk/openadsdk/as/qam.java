package com.bytedance.sdk.openadsdk.as;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class qam {
    private static final int[] qam = null;
    private int lej;
    private int[] nf;

    static {
        qam = new int[0];
    }

    public qam() {
        this.lej = 0;
        this.nf = qam;
    }

    private static int[] lej(int r3) {
        return new int[(r3 + 31) / 32];
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof qam) == true) goto L5;
        return false;
    L5:
        qam r5 = (qam) r4;
        if (this.lej == r5.lej) goto L8;
    L11:
        return false;
    L8:
        if (Arrays.equals(this.nf, r5.nf) == false) goto L11;
        return true;
    }

    public int hashCode() {
        return (this.lej * 31) + Arrays.hashCode(this.nf);
    }

    public int nf() {
        return (this.lej + 7) / 8;
    }

    public int qam() {
        return this.lej;
    }

    private void nf(int r4) {
        if (r4 <= (this.nf.length * 32)) goto L6;
        int[] r5 = lej((int) Math.ceil(r4 / 0.75f));
        int[] r3 = this.nf;
        System.arraycopy(r3, 0, r5, 0, r3.length);
        this.nf = r5;
        return;
    }

    public boolean qam(int r3) {
        int r4 = this.nf[r3 / 32];
        if (((1 << (r3 & 31)) & r4) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void qam(boolean r5) {
        nf(this.lej + 1);
        if (r5 == false) goto L5;
        int[] r6 = this.nf;
        int r3 = this.lej;
        int r4 = r3 / 32;
        r6[r4] = (1 << (r3 & 31)) | r6[r4];
    L5:
        this.lej++;
    }

    public void nf(qam r5) {
        if (this.lej != r5.lej) goto L10;
        int r3 = 0;
    L5:
        int[] r4 = this.nf;
        if (r3 >= r4.length) goto L8;
        r4[r3] = r4[r3] ^ r5.nf[r3];
        r3 = r3 + 1;
        goto L5
    L8:
        return;
    L10:
        throw new IllegalArgumentException("Sizes don't match");
    }

    public void qam(int r7, int r8) {
        if (r8 < 0) goto L14;
        if (r8 > 32) goto L14;
        int r3 = this.lej;
        nf(r3 + r8);
        int r9 = r8 - 1;
    L6:
        if (r9 < 0) goto L11;
        if (((1 << r9) & r7) == 0) goto L10;
        int[] r4 = this.nf;
        int r5 = r3 / 32;
        r4[r5] = r4[r5] | (1 << (r3 & 31));
    L10:
        r3 = r3 + 1;
        r9 = r9 - 1;
        goto L6
    L11:
        this.lej = r3;
        return;
    L14:
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public void qam(qam r4) {
        int r3 = r4.lej;
        nf(this.lej + r3);
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        qam(r4.qam(r5));
        r5 = r5 + 1;
        goto L3
    }

    public void qam(int r7, byte[] r8, int r9, int r10) {
        int r3 = 0;
    L3:
        if (r3 >= r10) goto L12;
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= 8) goto L11;
        if (qam(r7) == false) goto L10;
        r5 = r5 | (1 << (7 - r4));
    L10:
        r7 = r7 + 1;
        r4 = r4 + 1;
        goto L6
    L11:
        r8[r9 + r3] = (byte) r5;
        r3 = r3 + 1;
        goto L3
    }
}
