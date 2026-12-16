package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2493rf extends Enum<EnumC2493rf> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2493rf[] A01 = null;
    public static final EnumC2493rf A02 = null;
    public static final EnumC2493rf A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 74);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{90, 89, 81, 60, 58, 63, 63, 61, 42, 60, 60};
    }

    static {
        A01();
        A02 = new EnumC2493rf(A00(0, 3, 92), 0);
        A03 = new EnumC2493rf(A00(3, 8, 37), 1);
        A01 = A02();
    }

    public EnumC2493rf(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2493rf[] A02() {
        return new EnumC2493rf[]{A02, A03};
    }

    public static EnumC2493rf valueOf(String r3) {
        return (EnumC2493rf) Enum.valueOf(EnumC2493rf.class, r3);
    }

    public static EnumC2493rf[] values() {
        return (EnumC2493rf[]) A01.clone();
    }
}
