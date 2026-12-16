package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class TK extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 49);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{40, 15, 7, 2, 11, 10, 78, 26, 1, 78, 31, 27, 11, 28, 23, 78, 27, 0, 10, 11, 28, 2, 23, 7, 0, 9, 78, 3, 11, 10, 7, 15, 78, 13, 1, 10, 11, 13, 29};
    }

    public TK(Throwable r4) {
        super(A00(0, 39, 95), r4);
    }

    public /* synthetic */ TK(Throwable r3, TI r4) {
        this(r3);
    }
}
