package com.bytedance.adsdk.ugeno.nf.nf;

/* JADX INFO: loaded from: classes2.dex */
final class sh {
    private int cd;
    private final float[] dvi;
    private final float[] jdl;
    private final nf.sh[] lej;
    private final int[] mug;
    private final nf.lej nf;
    private final float[] nih;
    private final float[] no;
    private final float[] oe;
    private final nf qam;
    private final float[] qgq;
    private final float[] qi;
    private int qz;
    private int rmk;
    private final float[] sh;
    private final float[] wc;
    private final float[] xi;
    private int xp;

    sh(nf r5) {
        this.qam = r5;
        this.nf = r5.qam();
        nf.sh[] r6 = (nf.sh[]) r5.nf().toArray(new nf.sh[0]);
        this.lej = r6;
        this.sh = new float[600];
        this.jdl = new float[600];
        this.wc = new float[600];
        this.no = new float[600];
        this.qgq = new float[600];
        this.xi = new float[600];
        this.nih = new float[600];
        this.dvi = new float[600];
        this.oe = new float[600];
        this.mug = new int[600];
        this.qi = new float[r6.length];
        int r7 = (int) (System.nanoTime() ^ ((long) System.identityHashCode(this)));
        if (r7 != 0) goto L6;
        r7 = 305441741;
    L6:
        this.rmk = r7;
    }

    private void lej(float r10) {
        nf.sh[] r3 = this.lej;
        float[] r4 = this.qi;
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L17;
        nf.sh r6 = r3[r5];
        float r7 = r6.nf;
        if (r7 <= 0.0f) goto L16;
        r4[r5] = r4[r5] + (r7 * r10);
    L8:
        float r8 = r4[r5];
        if (r8 < 1.0f) goto L14;
        if (this.cd >= 600) goto L14;
        r4[r5] = r8 - 1.0f;
        qam(r5, r6);
    L14:
        if (this.cd < 600) goto L16;
        r4[r5] = 0.0f;
    L16:
        r5 = r5 + 1;
        goto L4
    }

    nf nf() {
        return this.qam;
    }

    void qam(int r3, int r4) {
        this.xp = r3;
        this.qz = r4;
    }

    private void nf(float r14) {
        float[] r3 = this.sh;
        float[] r4 = this.jdl;
        float[] r5 = this.wc;
        float[] r6 = this.no;
        float[] r7 = this.qgq;
        float[] r8 = this.xi;
        float[] r9 = this.dvi;
        float[] r10 = this.oe;
        int r11 = 0;
    L4:
        if (r11 >= this.cd) goto L15;
        float r12 = r7[r11] + r14;
        if (r12 >= r8[r11]) goto L7;
        float r13 = r9[r11] + (r10[r11] * r14);
        if (r13 <= 0.0f) goto L10;
        if (r13 <= 1.0f) goto L14;
        r13 = 1.0f;
    L14:
        r7[r11] = r12;
        r9[r11] = r13;
        r3[r11] = r3[r11] + (r5[r11] * r14);
        r4[r11] = r4[r11] + (r6[r11] * r14);
        r11 = r11 + 1;
        goto L4
    L10:
        qam(r11);
        goto L4
    L7:
        qam(r11);
        goto L4
    }

    nf.sh[] qam() {
        return this.lej;
    }

    void qam(float r3) {
        if (this.xp > 0) goto L5;
        return;
    L5:
        if (this.qz > 0) goto L7;
        return;
    L7:
        if (this.lej.length == 0) goto L13;
        nf(r3);
        lej(r3);
        return;
    }

    private void qam(int r4) {
        int r3 = this.cd - 1;
        this.cd = r3;
        if (r4 == r3) goto L6;
        float[] r5 = this.sh;
        r5[r4] = r5[r3];
        float[] r6 = this.jdl;
        r6[r4] = r6[r3];
        float[] r7 = this.wc;
        r7[r4] = r7[r3];
        float[] r8 = this.no;
        r8[r4] = r8[r3];
        float[] r9 = this.qgq;
        r9[r4] = r9[r3];
        float[] r10 = this.xi;
        r10[r4] = r10[r3];
        float[] r11 = this.nih;
        r11[r4] = r11[r3];
        float[] r12 = this.dvi;
        r12[r4] = r12[r3];
        float[] r13 = this.oe;
        r13[r4] = r13[r3];
        int[] r14 = this.mug;
        r14[r4] = r14[r3];
        return;
    }

    private float lej() {
        int r3 = this.rmk;
        int r4 = r3 ^ (r3 << 13);
        int r5 = r4 ^ (r4 >>> 17);
        int r6 = r5 ^ (r5 << 5);
        if (r6 != 0) goto L5;
        r6 = -1640531527;
    L5:
        this.rmk = r6;
        return (r6 >>> 8) * 5.9604645E-8f;
    }

    private void nf(int r13) {
        float r3 = this.nf.xi.qam(this.xp);
        float r4 = this.nf.nih.qam(this.qz);
        if (r3 >= 0.0f) goto L5;
        float r8 = 0.0f;
    L7:
        if (r4 >= 0.0f) goto L9;
        float r9 = 0.0f;
    L10:
        float r5 = this.nf.no.qam(this.xp);
        float r6 = this.nf.qgq.qam(this.qz);
        float r7 = r8 / 2.0f;
        float r10 = r5 - r7;
        float r11 = r9 / 2.0f;
        float r12 = r6 - r11;
        nf.lej r14 = this.nf;
        int r15 = r14.sh;
        int r16 = r14.jdl;
        if (r15 != 2) goto L18;
        if (r16 != 1) goto L15;
        qam(r13, r10, r12, r8, r9);
        return;
    L15:
        this.sh[r13] = (lej() * r8) + r10;
        this.jdl[r13] = r12 + (lej() * r9);
        return;
    L18:
        if (r15 != 3) goto L20;
    L27:
        float r17 = lej() * 6.2831855f;
        if (r16 != 1) goto L30;
        float r18 = 1.0f;
    L31:
        double r19 = r17;
        this.sh[r13] = r5 + ((((float) Math.cos(r19)) * r7) * r18);
        this.jdl[r13] = r6 + ((((float) Math.sin(r19)) * r11) * r18);
        return;
    L30:
        r18 = (float) Math.sqrt(lej());
        goto L31
    L20:
        if (r15 == 4) goto L27;
        if (r15 != 1) goto L25;
        this.sh[r13] = (lej() * r8) + r10;
        this.jdl[r13] = r6;
        return;
    L25:
        this.sh[r13] = r5;
        this.jdl[r13] = r6;
        return;
    L9:
        r9 = r4;
        goto L10
    L5:
        r8 = r3;
        goto L7
    }

    private void qam(int r10, nf.sh r11) {
        int r3 = this.cd;
        this.cd = r3 + 1;
        float r4 = qam(r11.lej, r11.sh);
        if (r4 >= 0.01f) goto L5;
        r4 = 0.01f;
    L5:
        float r5 = qam(r11.jdl, r11.wc);
        if (r5 >= 0.0f) goto L8;
        r5 = 0.0f;
    L8:
        float r6 = qam(r11.no, r11.qgq);
        if (r6 >= 0.0f) goto L11;
        r6 = 0.0f;
    L11:
        float r7 = lej() * 6.2831855f;
        float r8 = (float) Math.toRadians(r11.xi);
        if (r8 <= 0.0f) goto L15;
        r7 = r7 + ((lej() - 0.5f) * r8);
    L15:
        if (r11.nih <= 0.0f) goto L17;
        float r9 = lej() * r11.nih;
    L18:
        float r12 = 1.0f - r9;
        if (r12 >= 0.0f) goto L21;
        r12 = 0.0f;
    L21:
        this.qgq[r3] = 0.0f;
        this.xi[r3] = r4;
        this.nih[r3] = r5;
        double r13 = r7;
        this.wc[r3] = ((float) Math.cos(r13)) * r6;
        this.no[r3] = ((float) Math.sin(r13)) * r6;
        this.dvi[r3] = r12;
        this.oe[r3] = r11.dvi;
        this.mug[r3] = r10;
        nf(r3);
        return;
    L17:
        r9 = 0.0f;
        goto L18
    }

    private void qam(int r5, float r6, float r7, float r8, float r9) {
        float r3 = r8 + r9;
        float r4 = r3 * 2.0f;
        if (r4 > 0.0f) goto L6;
        this.sh[r5] = r6;
        this.jdl[r5] = r7;
        return;
    L6:
        float r10 = lej() * r4;
        if (r10 >= r8) goto L11;
        this.sh[r5] = r6 + r10;
        this.jdl[r5] = r7;
        return;
    L11:
        if (r10 >= r3) goto L14;
        this.sh[r5] = r6 + r8;
        this.jdl[r5] = r7 + (r10 - r8);
        return;
    L14:
        float r11 = 2.0f * r8;
        if (r10 >= (r11 + r9)) goto L18;
        this.sh[r5] = (r6 + r8) - ((r10 - r8) - r9);
        this.jdl[r5] = r7 + r9;
        return;
    L18:
        this.sh[r5] = r6;
        this.jdl[r5] = (r7 + r9) - ((r10 - r11) - r9);
    }

    private float qam(float r3, float r4) {
        if (r4 > 0.0f) goto L6;
        return r3;
    L6:
        return r3 + (((lej() * 2.0f) - 1.0f) * r4);
    }

    void qam(wc r5) {
        int r3 = this.cd;
        r5.qam(600);
        r5.qam = r3;
        System.arraycopy(this.sh, 0, r5.lej, 0, r3);
        System.arraycopy(this.jdl, 0, r5.sh, 0, r3);
        System.arraycopy(this.nih, 0, r5.jdl, 0, r3);
        System.arraycopy(this.dvi, 0, r5.wc, 0, r3);
        System.arraycopy(this.qgq, 0, r5.no, 0, r3);
        System.arraycopy(this.mug, 0, r5.qgq, 0, r3);
        r5.nf = this.nf.wc;
    }
}
