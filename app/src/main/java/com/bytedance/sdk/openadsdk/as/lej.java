package com.bytedance.sdk.openadsdk.as;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class lej {
    private final int lej;
    private final int nf;
    private final byte[][] qam;

    public lej(int r3, int r4) {
        this.qam = (byte[][]) Array.newInstance(Byte.TYPE, new int[]{r4, r3});
        this.nf = r3;
        this.lej = r4;
    }

    public byte[][] lej() {
        return this.qam;
    }

    public int nf() {
        return this.nf;
    }

    public int qam() {
        return this.lej;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(((this.nf * 2) * this.lej) + 2);
        int r4 = 0;
    L4:
        if (r4 >= this.lej) goto L18;
        byte[] r5 = this.qam[r4];
        int r6 = 0;
    L7:
        if (r6 >= this.nf) goto L16;
        byte r7 = r5[r6];
        if (r7 != 0) goto L11;
        r3.append(" 0");
    L15:
        r6 = r6 + 1;
        goto L7
    L11:
        if (r7 == 1) goto L13;
        r3.append("  ");
        goto L15
    L13:
        r3.append(" 1");
        goto L15
    L16:
        r3.append('\n');
        r4 = r4 + 1;
        goto L4
    L18:
        return r3.toString();
    }

    public byte qam(int r3, int r4) {
        return this.qam[r4][r3];
    }

    public void qam(int r3, int r4, int r5) {
        this.qam[r4][r3] = (byte) r5;
    }

    public void qam(int r3, int r4, boolean r5) {
        this.qam[r4][r3] = r5 ? 1 : 0;
    }

    public void qam(byte r5) {
        byte[][] r3 = this.qam;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        Arrays.fill(r3[r6], r5);
        r6 = r6 + 1;
        goto L3
    }
}
