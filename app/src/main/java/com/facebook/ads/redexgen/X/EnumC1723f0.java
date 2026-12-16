package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1723f0 extends Enum<EnumC1723f0> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC1723f0[] A02 = null;
    public static final EnumC1723f0 A03 = null;
    public static final EnumC1723f0 A04 = null;
    public static final EnumC1723f0 A05 = null;
    public final String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 53);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{126, -119, -119, -38, -50, -37, -30, -50, -39, -71, -70, -71, -80, -105, -94, -94, -12, -24, -11, -4, -24, -13, -90, -89, -90, -99};
    }

    static {
        A01();
        String r3 = A00(13, 3, 1);
        A03 = new EnumC1723f0(A00(0, 3, 8), 0, r3);
        String r4 = A00(22, 4, 3);
        A05 = new EnumC1723f0(A00(9, 4, 54), 1, r4);
        String r5 = A00(16, 6, 82);
        A04 = new EnumC1723f0(A00(3, 6, 88), 2, r5);
        A02 = A02();
    }

    public EnumC1723f0(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1723f0[] A02() {
        return new EnumC1723f0[]{A03, A05, A04};
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.A00;
    }

    public static EnumC1723f0 valueOf(String r3) {
        return (EnumC1723f0) Enum.valueOf(EnumC1723f0.class, r3);
    }

    public static EnumC1723f0[] values() {
        return (EnumC1723f0[]) A02.clone();
    }
}
