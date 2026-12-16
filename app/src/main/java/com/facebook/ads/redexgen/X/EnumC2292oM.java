package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2292oM extends Enum<EnumC2292oM> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC2292oM[] A02 = null;
    public static final EnumC2292oM A03 = null;
    public static final EnumC2292oM A04 = null;
    public static final EnumC2292oM A05 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 78);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-6, -3, 12, -95, -82, -82, -85, -82, -77, -84, -87, -84, -83, -75, -84};
    }

    static {
        A01 = new String[]{"VuOovEj", "3eqzG4MpGQsFKmJ1FhAh1Rs0IcmzaMq", "8cPXHFZMAhqCVbZy4MjUAoM8KWnfaV1Q", "pvg87rAUJ4VavSXCfB3", "cAuwKKs5SgmlS2VyUZD8JcNhiRW4eE8b", "84VVqR3", "FSvMC9", "g2tS5KUkBwjmj9FX6fx8zjNZH"};
        A01();
        A05 = new EnumC2292oM(A00(8, 7, 16), 0);
        A04 = new EnumC2292oM(A00(3, 5, 14), 1);
        A03 = new EnumC2292oM(A00(0, 3, 107), 2);
        A02 = A02();
    }

    public EnumC2292oM(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2292oM[] A02() {
        EnumC2292oM[] r3 = new EnumC2292oM[3];
        if (A01[7].length() == 23) goto L7;
        String[] r4 = A01;
        r4[3] = "nCVJTFbqHQDUH6AeYka";
        r4[1] = "KzTBah8wNBFEYgBLEYyogGWDRrVA0Hr";
        r3[0] = A05;
        r3[1] = A04;
        r3[2] = A03;
        return r3;
    L7:
        throw new RuntimeException();
    }

    public static EnumC2292oM valueOf(String r3) {
        return (EnumC2292oM) Enum.valueOf(EnumC2292oM.class, r3);
    }

    public static EnumC2292oM[] values() {
        return (EnumC2292oM[]) A02.clone();
    }
}
