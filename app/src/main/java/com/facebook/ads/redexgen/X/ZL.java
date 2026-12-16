package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ZL {
    public static byte[] A02;
    public static final ZL A03 = null;
    public final long A00;
    public final long A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 66);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{78, 66, 18, 13, 17, 11, 22, 11, 13, 12, 95, 93, 114, 111, 107, 99, 83, 117, 59, 112};
    }

    static {
        A01();
        A03 = new ZL(0, 0);
    }

    public ZL(long r3, long r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        ZL r8 = (ZL) r7;
        if (this.A01 == r8.A01) goto L13;
    L15:
        return false;
    L13:
        if (this.A00 != r8.A00) goto L15;
        return true;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }

    public final String toString() {
        return A00(11, 8, 68) + this.A01 + A00(0, 11, 32) + this.A00 + A00(19, 1, 111);
    }
}
