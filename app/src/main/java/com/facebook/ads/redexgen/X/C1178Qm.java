package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1178Qm extends Exception {
    public static byte[] A02;
    public final long A00;
    public final long A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 35);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{56, 52, 115, 123, 96, 52, 21, 46, 37, 56, 48, 37, 35, 52, 37, 36, 96, 33, 53, 36, 41, 47, 96, 52, 50, 33, 35, 43, 96, 52, 41, 45, 37, 51, 52, 33, 45, 48, 96, 36, 41, 51, 35, 47, 46, 52, 41, 46, 53, 41, 52, 57, 122, 96, 37, 56, 48, 37, 35, 52, 37, 36, 96};
    }

    public C1178Qm(long r5, long r7) {
        super(A00(6, 57, 99) + r7 + A00(0, 6, 55) + r5);
        this.A00 = r5;
        this.A01 = r7;
    }
}
