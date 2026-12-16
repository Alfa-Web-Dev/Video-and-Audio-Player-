package com.bytedance.sdk.openadsdk.sh.qam.qam;

/* JADX INFO: loaded from: classes3.dex */
public final class jdl {
    private static byte[] lej;
    private static final byte[] nf = null;
    private static final byte[] qam = null;
    private static byte[] sh;

    static {
        qam = new byte[]{105, -42, 73, -118, 67, -35, 89, -76, 122, -9, 45, 88, 34, 76, 10, 55};
        nf = new byte[]{105, -42, 73, -118, 67, -35, 89, -76, 122, -9, 45, 88, 34, 76, 10, 55, 44, -67, 12, 10, 55, 44, 99, 123, 32, 3, 49, -34, 61, 22, 72, 33};
        lej = null;
        sh = null;
    }

    public static byte[] nf() {
        if (sh != null) goto L10;
        byte[] r3 = new byte[nf.length];
        int r4 = 0;
    L5:
        byte[] r5 = nf;
        if (r4 >= r5.length) goto L8;
        r3[r4] = (byte) (r5[r4] ^ 20);
        r4 = r4 + 1;
        goto L5
    L8:
        sh = r3;
    L10:
        return sh;
    }

    public static byte[] qam() {
        if (lej != null) goto L10;
        byte[] r3 = new byte[qam.length];
        int r4 = 0;
    L5:
        byte[] r5 = qam;
        if (r4 >= r5.length) goto L8;
        r3[r4] = (byte) (r5[r4] ^ 20);
        r4 = r4 + 1;
        goto L5
    L8:
        lej = r3;
    L10:
        return lej;
    }
}
