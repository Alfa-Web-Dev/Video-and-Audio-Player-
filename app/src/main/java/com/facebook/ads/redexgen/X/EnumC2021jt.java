package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2021jt extends Enum<EnumC2021jt> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2021jt[] A01 = null;
    public static final EnumC2021jt A02 = null;
    public static final EnumC2021jt A03 = null;
    public static final EnumC2021jt A04 = null;
    public static final EnumC2021jt A05 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 103);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-36, -38, -21, -24, -18, -20, -34, -27, -5, -1, -13, -7, -9, 42, 35, 32, 35, 36, 44, 35, -53, -66, -71, -70, -60};
    }

    static {
        A01();
        A04 = new EnumC2021jt(A00(13, 7, 110), 0);
        A05 = new EnumC2021jt(A00(20, 5, 14), 1);
        A03 = new EnumC2021jt(A00(8, 5, 75), 2);
        A02 = new EnumC2021jt(A00(0, 8, 50), 3);
        A01 = A02();
    }

    public EnumC2021jt(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2021jt[] A02() {
        return new EnumC2021jt[]{A04, A05, A03, A02};
    }

    public static EnumC2021jt valueOf(String r3) {
        return (EnumC2021jt) Enum.valueOf(EnumC2021jt.class, r3);
    }

    public static EnumC2021jt[] values() {
        return (EnumC2021jt[]) A01.clone();
    }
}
