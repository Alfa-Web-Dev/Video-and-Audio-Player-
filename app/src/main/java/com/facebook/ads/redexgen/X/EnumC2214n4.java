package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2214n4 extends Enum<EnumC2214n4> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2214n4[] A01 = null;
    public static final EnumC2214n4 A02 = null;
    public static final EnumC2214n4 A03 = null;
    public static final EnumC2214n4 A04 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 14);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{98, 101, 92, 90, 92, 97, 84, 95, -49, -47, -66, -49, -63, -51, -47, -63, -54, -48, 122, 109, 105, 123, 101, 102, 109, 112, 109, 120, 125};
    }

    static {
        A01();
        A02 = new EnumC2214n4(A00(0, 8, 5), 0);
        A03 = new EnumC2214n4(A00(8, 10, 110), 1);
        A04 = new EnumC2214n4(A00(18, 11, 22), 2);
        A01 = A02();
    }

    public EnumC2214n4(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2214n4[] A02() {
        return new EnumC2214n4[]{A02, A03, A04};
    }

    public static EnumC2214n4 valueOf(String r3) {
        return (EnumC2214n4) Enum.valueOf(EnumC2214n4.class, r3);
    }

    public static EnumC2214n4[] values() {
        return (EnumC2214n4[]) A01.clone();
    }
}
