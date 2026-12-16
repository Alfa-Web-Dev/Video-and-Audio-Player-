package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2184ma extends Enum<EnumC2184ma> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2184ma[] A01 = null;
    public static final EnumC2184ma A02 = null;
    public static final EnumC2184ma A03 = null;
    public static final EnumC2184ma A04 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 19);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{58, 57, 40, 63, 52, 57, 56, 35, 46, 57, 63, 51, 46, 56, 47, 67, 64, 81, 70, 77, 90, 71, 80, 67, 67, 64, 87, 90, 81, 74, 74, 90, 86, 72, 68, 73, 73, 77, 76, 92, 81, 70, 64, 76, 81, 71, 80, 92, 87, 76, 92, 69, 70, 87, 64, 75};
    }

    static {
        A01();
        A02 = new EnumC2184ma(A00(0, 15, 111), 0);
        A04 = new EnumC2184ma(A00(37, 19, 16), 1);
        A03 = new EnumC2184ma(A00(15, 22, 22), 2);
        A01 = A02();
    }

    public EnumC2184ma(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2184ma[] A02() {
        return new EnumC2184ma[]{A02, A04, A03};
    }

    public static EnumC2184ma valueOf(String r3) {
        return (EnumC2184ma) Enum.valueOf(EnumC2184ma.class, r3);
    }

    public static EnumC2184ma[] values() {
        return (EnumC2184ma[]) A01.clone();
    }
}
