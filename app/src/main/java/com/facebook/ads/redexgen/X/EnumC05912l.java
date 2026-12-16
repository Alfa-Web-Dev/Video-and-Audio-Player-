package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC05912l extends Enum<EnumC05912l> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC05912l[] A01 = null;
    public static final EnumC05912l A02 = null;
    public static final EnumC05912l A03 = null;
    public static final EnumC05912l A04 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 5);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-77, -86, -69, -86, -73, -60, -73, -86, -84, -82, -72, -71, -86, -73, -86, -87, 123, 110, 112, 114, 124, 125, 110, 123, 110, 109, 105, 98, 102, 89, 91, 93, 103, 104, 89, 102, 89, 88};
    }

    static {
        A01();
        A02 = new EnumC05912l(A00(0, 16, 96), 0);
        A03 = new EnumC05912l(A00(16, 10, 36), 1);
        A04 = new EnumC05912l(A00(26, 12, 15), 2);
        A01 = A02();
    }

    public EnumC05912l(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC05912l[] A02() {
        return new EnumC05912l[]{A02, A03, A04};
    }

    public static EnumC05912l valueOf(String r3) {
        return (EnumC05912l) Enum.valueOf(EnumC05912l.class, r3);
    }

    public static EnumC05912l[] values() {
        return (EnumC05912l[]) A01.clone();
    }
}
