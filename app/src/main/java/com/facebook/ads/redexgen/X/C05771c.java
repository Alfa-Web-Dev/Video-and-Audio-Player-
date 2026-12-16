package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C05771c {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 102);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{0, 4, 9, 1, -2, 3, -61, -1, 11, 2, -61, -5, 10, 3, -8, 9, -2, 4, 3, 8, -61};
    }

    public C05771c() {
    }

    public final String A02(InterfaceC05590k r5) {
        String r3 = r5.getClass().getGenericInterfaces()[0].toString();
        String r4 = A00(0, 21, 47);
        if (r3.startsWith(r4) == true) goto L5;
        return r3;
    L5:
        return r3.substring(r4.length());
    }

    public final String A03(C0V r3) {
        return A02(r3);
    }
}
