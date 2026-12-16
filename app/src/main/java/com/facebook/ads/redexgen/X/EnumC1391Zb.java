package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1391Zb extends Enum<EnumC1391Zb> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC1391Zb[] A01 = null;
    public static final EnumC1391Zb A02 = null;
    public static final EnumC1391Zb A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 40);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-124, -115, -118, -122, -113, -107, -96, -112, -104, -113, -122, -123, -112, -126, -113, -109, -126, -113, -100, -116, -108, -117, -126, -127};
    }

    static {
        A01();
        A02 = new EnumC1391Zb(A00(0, 12, 25), 0);
        A03 = new EnumC1391Zb(A00(12, 12, 21), 1);
        A01 = A02();
    }

    public EnumC1391Zb(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1391Zb[] A02() {
        return new EnumC1391Zb[]{A02, A03};
    }

    public static EnumC1391Zb valueOf(String r3) {
        return (EnumC1391Zb) Enum.valueOf(EnumC1391Zb.class, r3);
    }

    public static EnumC1391Zb[] values() {
        return (EnumC1391Zb[]) A01.clone();
    }
}
