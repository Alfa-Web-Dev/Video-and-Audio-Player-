package com.bytedance.adsdk.nf;

/* JADX INFO: loaded from: classes2.dex */
class nf {
    static final Object[] lej = null;
    static final long[] nf = null;
    static final int[] qam = null;

    static {
        qam = new int[0];
        nf = new long[0];
        lej = new Object[0];
    }

    static int qam(int[] r3, int r4, int r5) {
        int r6 = r4 - 1;
        int r7 = 0;
    L3:
        if (r7 > r6) goto L11;
        int r8 = (r7 + r6) >>> 1;
        int r9 = r3[r8];
        if (r9 < r5) goto L6;
        if (r9 <= r5) goto L9;
        r6 = r8 - 1;
        goto L3
    L9:
        return r8;
    L6:
        r7 = r8 + 1;
        goto L3
    L11:
        return ~r7;
    }
}
