package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2213n3 extends Enum<EnumC2213n3> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2213n3[] A01 = null;
    public static final EnumC2213n3 A02 = null;
    public static final EnumC2213n3 A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 84);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-75, -72, -86, -83, -78, -73, -80, -50, -63, -67, -64, -43};
    }

    static {
        A01();
        A02 = new EnumC2213n3(A00(0, 7, 21), 0);
        A03 = new EnumC2213n3(A00(7, 5, 40), 1);
        A01 = A02();
    }

    public EnumC2213n3(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2213n3[] A02() {
        return new EnumC2213n3[]{A02, A03};
    }

    public static EnumC2213n3 valueOf(String r3) {
        return (EnumC2213n3) Enum.valueOf(EnumC2213n3.class, r3);
    }

    public static EnumC2213n3[] values() {
        return (EnumC2213n3[]) A01.clone();
    }
}
