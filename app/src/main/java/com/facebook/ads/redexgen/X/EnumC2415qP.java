package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2415qP extends Enum<EnumC2415qP> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC2415qP[] A02 = null;
    public static final EnumC2415qP A03 = null;
    public static final EnumC2415qP A04 = null;
    public static final EnumC2415qP A05 = null;
    public static final EnumC2415qP A06 = null;
    public static final EnumC2415qP A07 = null;
    public static final EnumC2415qP A08 = null;
    public final int A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 61);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-85, -83, -96, -89, -86, -93, -67, -112, -91, -36, -34, -47, -40, -37, -44, -18, -62, -42, -45, -43, -56, -49, -46, -53, -27, -70, -51, -26, -24, -37, -30, -27, -34, -8, -30, -25, -19, -34, -21, -25, -34, -19, -90, -89, -90, -99, -34, -41, -44, -41, -40, -32, -41};
    }

    static {
        A01();
        A08 = new EnumC2415qP(A00(46, 7, 76), 0, 0);
        A07 = new EnumC2415qP(A00(42, 4, 27), 1, 0);
        A06 = new EnumC2415qP(A00(27, 15, 92), 2, 1);
        A03 = new EnumC2415qP(A00(0, 9, 33), 3, 2);
        A04 = new EnumC2415qP(A00(9, 9, 82), 4, 3);
        A05 = new EnumC2415qP(A00(18, 9, 73), 5, 4);
        A02 = A02();
    }

    public EnumC2415qP(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC2415qP[] A02() {
        return new EnumC2415qP[]{A08, A07, A06, A03, A04, A05};
    }

    public static EnumC2415qP valueOf(String r3) {
        return (EnumC2415qP) Enum.valueOf(EnumC2415qP.class, r3);
    }

    public static EnumC2415qP[] values() {
        return (EnumC2415qP[]) A02.clone();
    }
}
