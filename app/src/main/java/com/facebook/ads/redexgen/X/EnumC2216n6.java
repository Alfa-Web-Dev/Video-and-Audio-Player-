package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2216n6 extends Enum<EnumC2216n6> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2216n6[] A01 = null;
    public static final EnumC2216n6 A02 = null;
    public static final EnumC2216n6 A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 54);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{39, 54, 34, 36, 50, 51, 46, 50, 63, 39, 55, 48, 57};
    }

    static {
        A01();
        A03 = new EnumC2216n6(A00(6, 7, 72), 0);
        A02 = new EnumC2216n6(A00(0, 6, 65), 1);
        A01 = A02();
    }

    public EnumC2216n6(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2216n6[] A02() {
        return new EnumC2216n6[]{A03, A02};
    }

    public static EnumC2216n6 valueOf(String r3) {
        return (EnumC2216n6) Enum.valueOf(EnumC2216n6.class, r3);
    }

    public static EnumC2216n6[] values() {
        return (EnumC2216n6[]) A01.clone();
    }
}
