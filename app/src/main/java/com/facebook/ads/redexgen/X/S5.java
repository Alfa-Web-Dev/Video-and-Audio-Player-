package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class S5 implements InterfaceC1110Nk {
    public static byte[] A00;
    public static final boolean A01 = false;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 86);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{47, 40, 58, 44, 99, 100, 118, 111, 31, 51, 63, 36, 49, 48};
    }

    static {
        A01();
        String r3 = N1.A05;
        if (A00(8, 6, 8).equals(r3) == false) goto L11;
        String r4 = N1.A06;
        if (A00(4, 4, 116).equals(r4) == true) goto L8;
        String r5 = N1.A06;
        if (A00(0, 4, 56).equals(r5) == false) goto L11;
    L8:
        boolean r6 = true;
    L9:
        A01 = r6;
        return;
    L11:
        r6 = false;
        goto L9
    }
}
