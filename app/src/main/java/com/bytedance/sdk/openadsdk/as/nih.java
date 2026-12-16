package com.bytedance.sdk.openadsdk.as;

/* JADX INFO: loaded from: classes3.dex */
final class nih {
    private final int[] nf;
    private final xi qam;

    nih(xi r4, int[] r5) {
        if (r5.length == 0) goto L20;
        this.qam = r4;
        int r6 = r5.length;
        int r3 = 1;
        if (r6 > 1) goto L7;
    L17:
        this.nf = r5;
        return;
    L7:
        if (r5[0] != 0) goto L17;
    L8:
        if (r3 >= r6) goto L12;
        if (r5[r3] != 0) goto L12;
        r3 = r3 + 1;
    L12:
        if (r3 != r6) goto L15;
        this.nf = new int[]{0};
        return;
    L15:
        int[] r7 = new int[r6 - r3];
        this.nf = r7;
        System.arraycopy(r5, r3, r7, 0, r7.length);
        return;
    L20:
        throw new IllegalArgumentException();
    }

    boolean lej() {
        if (this.nf[0] != 0) goto L6;
        return true;
    L6:
        return false;
    }

    int nf() {
        return this.nf.length - 1;
    }

    int[] qam() {
        return this.nf;
    }

    nih[] lej(nih r8) {
        if (this.qam.equals(r8.qam) == false) goto L17;
        if (r8.lej() == true) goto L15;
        nih r3 = this.qam.qam();
        int r4 = r8.qam(r8.nf());
        int r5 = this.qam.nf(r4);
        nih r6 = this;
    L8:
        if (r6.nf() < r8.nf()) goto L13;
        if (r6.lej() == true) goto L13;
        int r7 = r6.nf() - r8.nf();
        int r9 = this.qam.lej(r6.qam(r6.nf()), r5);
        nih r10 = r8.qam(r7, r9);
        r3 = r3.qam(this.qam.qam(r7, r9));
        r6 = r6.qam(r10);
    L13:
        return new nih[]{r3, r6};
    L15:
        throw new IllegalArgumentException("Divide by 0");
    L17:
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    nih nf(nih r13) {
        if (this.qam.equals(r13.qam) == false) goto L20;
        if (lej() == true) goto L18;
        if (r13.lej() == true) goto L18;
        int[] r3 = this.nf;
        int r4 = r3.length;
        int[] r14 = r13.nf;
        int r5 = r14.length;
        int[] r6 = new int[(r4 + r5) - 1];
        int r7 = 0;
    L10:
        if (r7 >= r4) goto L16;
        int r8 = r3[r7];
        int r9 = 0;
    L12:
        if (r9 >= r5) goto L14;
        int r10 = r7 + r9;
        r6[r10] = xi.nf(r6[r10], this.qam.lej(r8, r14[r9]));
        r9 = r9 + 1;
        goto L12
    L14:
        r7 = r7 + 1;
        goto L10
    L16:
        return new nih(this.qam, r6);
    L18:
        return this.qam.qam();
    L20:
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    int qam(int r3) {
        int[] r4 = this.nf;
        return r4[(r4.length - 1) - r3];
    }

    nih qam(nih r8) {
        if (this.qam.equals(r8.qam) == false) goto L21;
        if (lej() == false) goto L8;
        return r8;
    L8:
        if (r8.lej() == false) goto L10;
        return this;
    L10:
        int[] r3 = this.nf;
        int[] r9 = r8.nf;
        if (r3.length > r9.length) goto L14;
        r3 = r9;
        r9 = r3;
    L14:
        int[] r4 = new int[r3.length];
        int r5 = r3.length - r9.length;
        System.arraycopy(r3, 0, r4, 0, r5);
        int r6 = r5;
    L16:
        if (r6 >= r3.length) goto L19;
        r4[r6] = xi.nf(r9[r6 - r5], r3[r6]);
        r6 = r6 + 1;
        goto L16
    L19:
        return new nih(this.qam, r4);
    L21:
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    nih qam(int r5, int r6) {
        if (r5 < 0) goto L12;
        if (r6 == 0) goto L5;
        int r3 = this.nf.length;
        int[] r7 = new int[r5 + r3];
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L10;
        r7[r4] = this.qam.lej(this.nf[r4], r6);
        r4 = r4 + 1;
        goto L7
    L10:
        return new nih(this.qam, r7);
    L5:
        return this.qam.qam();
    L12:
        throw new IllegalArgumentException();
    }
}
