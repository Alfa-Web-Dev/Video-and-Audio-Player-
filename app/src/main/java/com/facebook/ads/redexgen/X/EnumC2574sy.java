package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2574sy extends Enum<EnumC2574sy> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2574sy[] A01 = null;
    public static final EnumC2574sy A02 = null;
    public static final EnumC2574sy A03 = null;
    public static final EnumC2574sy A04 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 76);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{8, 13, 22, 10, 1, 6, 0, 10, 12, 107, 122, 109, 108, 97, 124, 119, 100, 97, 102, 109, 119, 126, 25, 89, 72, 95, 94, 83, 78, 69, 86, 83, 84, 95, 69, 76, 40, 69, 91, 84, 83, 87, 91, 78, 83, 85, 84};
    }

    static {
        A01();
        A03 = new EnumC2574sy(A00(9, 14, 100), 0);
        A02 = new EnumC2574sy(A00(0, 9, 5), 1);
        A04 = new EnumC2574sy(A00(23, 24, 86), 2);
        A01 = A02();
    }

    public EnumC2574sy(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2574sy[] A02() {
        return new EnumC2574sy[]{A03, A02, A04};
    }

    public static EnumC2574sy valueOf(String r3) {
        return (EnumC2574sy) Enum.valueOf(EnumC2574sy.class, r3);
    }

    public static EnumC2574sy[] values() {
        return (EnumC2574sy[]) A01.clone();
    }
}
