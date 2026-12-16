package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1118Ns extends IllegalStateException {
    public static byte[] A02;
    public final int A00;
    public final int A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{72, 84, 72, 86, 44, 27, 8, 8, 11, 28, 78, 26, 1, 1, 78, 29, 3, 15, 2, 2, 78, 70};
    }

    public C1118Ns(int r5, int r6) {
        super(A00(4, 18, 37) + r5 + A00(0, 3, 35) + r6 + A00(3, 1, 52));
        this.A00 = r5;
        this.A01 = r6;
    }
}
