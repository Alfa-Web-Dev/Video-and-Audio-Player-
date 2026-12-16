package com.bytedance.sdk.openadsdk.as;

/* JADX INFO: loaded from: classes3.dex */
public final class xi {
    public static final xi qam = null;
    private final int jdl;
    private final int[] lej;
    private final int[] nf;
    private final nih sh;
    private final int wc;

    static {
        qam = new xi(285, 256, 0);
    }

    public xi(int r5, int r6, int r7) {
        this.jdl = r6;
        this.wc = r7;
        this.nf = new int[r6];
        this.lej = new int[r6];
        int r3 = 1;
        int r4 = 0;
    L3:
        if (r4 >= r6) goto L8;
        this.nf[r4] = r3;
        r3 = r3 * 2;
        if (r3 < r6) goto L7;
        r3 = (r3 ^ r5) & (r6 - 1);
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        int r8 = 0;
    L10:
        if (r8 >= (r6 - 1)) goto L12;
        this.lej[this.nf[r8]] = r8;
        r8 = r8 + 1;
        goto L10
    L12:
        this.sh = new nih(this, new int[]{0});
    }

    static int nf(int r3, int r4) {
        return r3 ^ r4;
    }

    int lej(int r3, int r4) {
        if (r3 == 0) goto L7;
        if (r4 == 0) goto L9;
        int[] r5 = this.nf;
        int[] r6 = this.lej;
        return r5[(r6[r3] + r6[r4]) % (this.jdl - 1)];
    L9:
        return 0;
    L7:
        return 0;
    }

    nih qam() {
        return this.sh;
    }

    int nf(int r4) {
        if (r4 == 0) goto L6;
        return this.nf[(this.jdl - this.lej[r4]) - 1];
    L6:
        throw new ArithmeticException();
    }

    nih qam(int r3, int r4) {
        if (r3 < 0) goto L9;
        if (r4 == 0) goto L5;
        int[] r5 = new int[r3 + 1];
        r5[0] = r4;
        return new nih(this, r5);
    L5:
        return this.sh;
    L9:
        throw new IllegalArgumentException();
    }

    public int nf() {
        return this.wc;
    }

    int qam(int r3) {
        return this.nf[r3];
    }
}
