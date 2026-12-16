package com.bytedance.sdk.openadsdk.as;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class nf {
    private int lej;
    private int nf;
    private int qam;
    private int[] sh;

    public nf(int r3, int r4) {
        if (r3 <= 0) goto L8;
        if (r4 <= 0) goto L8;
        this.qam = r3;
        this.nf = r4;
        int r5 = (r3 + 31) / 32;
        this.lej = r5;
        this.sh = new int[r5 * r4];
        return;
    L8:
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof nf) == true) goto L5;
        return false;
    L5:
        nf r5 = (nf) r4;
        if (this.qam == r5.qam) goto L8;
    L15:
        return false;
    L8:
        if (this.nf != r5.nf) goto L15;
        if (this.lej != r5.lej) goto L15;
        if (Arrays.equals(this.sh, r5.sh) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r3 = this.qam;
        return (((((((r3 * 31) + r3) * 31) + this.nf) * 31) + this.lej) * 31) + Arrays.hashCode(this.sh);
    }

    public boolean qam(int r3, int r4) {
        int r5 = (r4 * this.lej) + (r3 / 32);
        if (((this.sh[r5] >>> (r3 & 31)) & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void qam(int r8, int r9, int r10, int r11) {
        if (r9 < 0) goto L21;
        if (r8 < 0) goto L21;
        if (r11 <= 0) goto L19;
        if (r10 <= 0) goto L19;
        int r12 = r10 + r8;
        int r13 = r11 + r9;
        if (r13 > this.nf) goto L17;
        if (r12 > this.qam) goto L17;
    L10:
        if (r9 >= r13) goto L15;
        int r3 = this.lej * r9;
        int r4 = r8;
    L12:
        if (r4 >= r12) goto L14;
        int[] r5 = this.sh;
        int r6 = (r4 / 32) + r3;
        r5[r6] = r5[r6] | (1 << (r4 & 31));
        r4 = r4 + 1;
        goto L12
    L14:
        r9 = r9 + 1;
        goto L10
    L15:
        return;
    L17:
        throw new IllegalArgumentException("The region must fit inside the matrix");
    L19:
        throw new IllegalArgumentException("Height and width must be at least 1");
    L21:
        throw new IllegalArgumentException("Left and top must be nonnegative");
    }
}
