package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2362pX extends Enum<EnumC2362pX> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2362pX[] A01 = null;
    public static final EnumC2362pX A02 = null;
    public static final EnumC2362pX A03 = null;
    public static final EnumC2362pX A04 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 107);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-68, -63, -68, -57, -68, -76, -65, -68, -51, -72, -73, -13, -8, -13, -2, -13, -21, -10, -13, 4, -13, -8, -15, 24, 25, 30, 41, 19, 24, 19, 30, 19, 11, 22, 19, 36, 15, 14};
    }

    static {
        A01();
        A04 = new EnumC2362pX(A00(23, 15, 95), 0);
        A03 = new EnumC2362pX(A00(11, 12, 63), 1);
        A02 = new EnumC2362pX(A00(0, 11, 8), 2);
        A01 = A02();
    }

    public EnumC2362pX(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2362pX[] A02() {
        return new EnumC2362pX[]{A04, A03, A02};
    }

    public static EnumC2362pX valueOf(String r3) {
        return (EnumC2362pX) Enum.valueOf(EnumC2362pX.class, r3);
    }

    public static EnumC2362pX[] values() {
        return (EnumC2362pX[]) A01.clone();
    }
}
