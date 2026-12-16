package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1179Qn extends Exception {
    public static byte[] A03;
    public final int A00;
    public final C1278Uk A01;
    public final boolean A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 72);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{125, 73, 88, 85, 83, 104, 78, 93, 95, 87, 28, 75, 78, 85, 72, 89, 28, 90, 93, 85, 80, 89, 88, 6, 28};
    }

    public C1179Qn(int r5, C1278Uk r6, boolean r7) {
        super(A00(0, 25, 116) + r5);
        this.A02 = r7;
        this.A00 = r5;
        this.A01 = r6;
    }
}
