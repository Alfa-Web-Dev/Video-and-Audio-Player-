package com.bytedance.sdk.component.nf.qam.nf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class no extends sh {
    final transient byte[][] no;
    final transient int[] qgq;

    no(qam r8, int r9) {
        super(null);
        xi.qam(r8.nf, 0, r9);
        jdl r3 = r8.qam;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r9) goto L9;
        int r7 = r3.lej;
        int r10 = r3.nf;
        if (r7 == r10) goto L8;
        r5 = r5 + (r7 - r10);
        r6 = r6 + 1;
        r3 = r3.wc;
        goto L3
    L8:
        throw new AssertionError("s.limit == s.pos");
    L9:
        this.no = new byte[r6][];
        this.qgq = new int[r6 * 2];
        jdl r11 = r8.qam;
        int r12 = 0;
    L10:
        if (r4 >= r9) goto L15;
        byte[][] r13 = this.no;
        r13[r12] = r11.qam;
        int r14 = r11.lej;
        int r15 = r11.nf;
        r4 = r4 + (r14 - r15);
        if (r4 <= r9) goto L14;
        r4 = r9;
    L14:
        int[] r16 = this.qgq;
        r16[r12] = r4;
        r16[r13.length + r12] = r15;
        r11.sh = true;
        r12 = r12 + 1;
        r11 = r11.wc;
        goto L10
    }

    private sh jdl() {
        return new sh(sh());
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof sh) == false) goto L12;
        sh r6 = (sh) r5;
        if (r6.lej() != lej()) goto L12;
        if (qam(0, r6, 0, lej()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public int hashCode() {
        int r3 = this.jdl;
        if (r3 == 0) goto L5;
        return r3;
    L5:
        int r4 = this.no.length;
        int r5 = 0;
        int r6 = 1;
        int r7 = 0;
    L6:
        if (r5 >= r4) goto L11;
        byte[] r8 = this.no[r5];
        int[] r9 = this.qgq;
        int r10 = r9[r4 + r5];
        int r11 = r9[r5];
        int r12 = (r11 - r7) + r10;
    L8:
        if (r10 >= r12) goto L10;
        r6 = (r6 * 31) + r8[r10];
        r10 = r10 + 1;
        goto L8
    L10:
        r5 = r5 + 1;
        r7 = r11;
        goto L6
    L11:
        this.jdl = r6;
        return r6;
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public int lej() {
        return this.qgq[this.no.length - 1];
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public String nf() {
        return jdl().nf();
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public String qam() {
        return jdl().qam();
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public byte[] sh() {
        int[] r3 = this.qgq;
        byte[][] r4 = this.no;
        byte[] r5 = new byte[r3[r4.length - 1]];
        int r6 = r4.length;
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r7 >= r6) goto L5;
        int[] r9 = this.qgq;
        int r10 = r9[r6 + r7];
        int r11 = r9[r7];
        System.arraycopy(this.no[r7], r10, r5, r8, r11 - r8);
        r7 = r7 + 1;
        r8 = r11;
        goto L3
    L5:
        return r5;
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public String toString() {
        return jdl().toString();
    }

    private int nf(int r4) {
        int r5 = Arrays.binarySearch(this.qgq, 0, this.no.length, r4 + 1);
        if (r5 < 0) goto L6;
        return r5;
    L6:
        return ~r5;
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public sh qam(int r3, int r4) {
        return jdl().qam(r3, r4);
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public byte qam(int r8) {
        xi.qam(this.qgq[this.no.length - 1], r8, 1);
        int r3 = nf(r8);
        if (r3 != 0) goto L5;
        int r4 = 0;
    L6:
        int[] r5 = this.qgq;
        byte[][] r6 = this.no;
        return r6[r3][(r8 - r4) + r5[r6.length + r3]];
    L5:
        r4 = this.qgq[r3 - 1];
        goto L6
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public boolean qam(int r8, sh r9, int r10, int r11) {
        if (r8 >= 0) goto L5;
    L18:
        return false;
    L5:
        if (r8 > (lej() - r11)) goto L18;
        int r3 = nf(r8);
    L8:
        if (r11 <= 0) goto L16;
        if (r3 != 0) goto L11;
        int r4 = 0;
    L12:
        int r5 = Math.min(r11, ((this.qgq[r3] - r4) + r4) - r8);
        int[] r6 = this.qgq;
        byte[][] r7 = this.no;
        if (r9.qam(r10, r7[r3], (r8 - r4) + r6[r7.length + r3], r5) == false) goto L14;
        r8 = r8 + r5;
        r10 = r10 + r5;
        r11 = r11 - r5;
        r3 = r3 + 1;
        goto L8
    L14:
        return false;
    L11:
        r4 = this.qgq[r3 - 1];
        goto L12
    L16:
        return true;
    }

    @Override // com.bytedance.sdk.component.nf.qam.nf.sh
    public boolean qam(int r8, byte[] r9, int r10, int r11) {
        if (r8 >= 0) goto L5;
    L21:
        return false;
    L5:
        if (r8 > (lej() - r11)) goto L21;
        if (r10 < 0) goto L21;
        if (r10 > (r9.length - r11)) goto L21;
        int r3 = nf(r8);
    L11:
        if (r11 <= 0) goto L19;
        if (r3 != 0) goto L14;
        int r4 = 0;
    L15:
        int r5 = Math.min(r11, ((this.qgq[r3] - r4) + r4) - r8);
        int[] r6 = this.qgq;
        byte[][] r7 = this.no;
        if (xi.qam(r7[r3], (r8 - r4) + r6[r7.length + r3], r9, r10, r5) == false) goto L17;
        r8 = r8 + r5;
        r10 = r10 + r5;
        r11 = r11 - r5;
        r3 = r3 + 1;
        goto L11
    L17:
        return false;
    L14:
        r4 = this.qgq[r3 - 1];
        goto L15
    L19:
        return true;
    }
}
