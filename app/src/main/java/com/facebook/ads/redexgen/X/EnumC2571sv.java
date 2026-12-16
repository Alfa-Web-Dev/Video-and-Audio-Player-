package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2571sv extends Enum<EnumC2571sv> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2571sv[] A01 = null;
    public static final EnumC2571sv A02 = null;
    public static final EnumC2571sv A03 = null;
    public static final EnumC2571sv A04 = null;
    public static final EnumC2571sv A05 = null;
    public static final EnumC2571sv A06 = null;
    public static final EnumC2571sv A07 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 93);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-56, -47, -57, -30, -58, -60, -43, -57, -39, -36, -27, -26, -25, -14, -42, -44, -27, -41, 18, 10, 9, 14, 26, 18, 36, 23, 10, 8, 25, 6, 19, 12, 17, 10, -62, -75, -56, -67, -54, -71, 12, 14, 1, 27, 14, 1, 19, -3, 14, 0, 27, 15, -1, 14, 1, 1, 10, -70, -83, -65, -87, -70, -84, -57, -69, -67, -85, -85, -83, -69, -69, -57, -69, -85, -70, -83, -83, -74};
    }

    static {
        A01();
        A03 = new EnumC2571sv(A00(8, 10, 54), 0);
        A02 = new EnumC2571sv(A00(0, 8, 38), 1);
        A07 = new EnumC2571sv(A00(57, 21, 11), 2);
        A06 = new EnumC2571sv(A00(40, 17, 95), 3);
        A04 = new EnumC2571sv(A00(18, 16, 104), 4);
        A05 = new EnumC2571sv(A00(34, 6, 23), 5);
        A01 = A02();
    }

    public EnumC2571sv(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2571sv[] A02() {
        return new EnumC2571sv[]{A03, A02, A07, A06, A04, A05};
    }

    public static EnumC2571sv valueOf(String r3) {
        return (EnumC2571sv) Enum.valueOf(EnumC2571sv.class, r3);
    }

    public static EnumC2571sv[] values() {
        return (EnumC2571sv[]) A01.clone();
    }
}
