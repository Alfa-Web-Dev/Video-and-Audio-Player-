package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1491bE extends Enum<EnumC1491bE> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC1491bE[] A01 = null;
    public static final EnumC1491bE A02 = null;
    public static final EnumC1491bE A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 77);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{33, 32, 43, 55, 52, 44};
    }

    static {
        A01();
        A02 = new EnumC1491bE(A00(0, 3, 35), 0);
        A03 = new EnumC1491bE(A00(3, 3, 46), 1);
        A01 = A02();
    }

    public EnumC1491bE(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1491bE[] A02() {
        return new EnumC1491bE[]{A02, A03};
    }

    public static EnumC1491bE valueOf(String r3) {
        return (EnumC1491bE) Enum.valueOf(EnumC1491bE.class, r3);
    }

    public static EnumC1491bE[] values() {
        return (EnumC1491bE[]) A01.clone();
    }
}
