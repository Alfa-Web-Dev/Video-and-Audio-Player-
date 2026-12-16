package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1724f1 extends Enum<EnumC1724f1> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC1724f1[] A03 = null;
    public static final EnumC1724f1 A04 = null;
    public static final EnumC1724f1 A05 = null;
    public static final EnumC1724f1 A06 = null;
    public final String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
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
        A01 = new byte[]{99, 116, 99, 107, 110, 99, 96, 110, 103, 125, 124, 108, 125, 114, 103, 122, 101, 118, 108, 114, 119, 108, 127, 114, 106, 124, 102, 103, 105, 114, 114, 98, 110, 112, 124, 113, 113, 0, 23, 0, 8, 13, 0, 3, 13, 4, 44, 45, 29, 44, 35, 54, 43, 52, 39, 29, 35, 38, 29, 46, 35, 59, 45, 55, 54, 43, 48, 48, 0, 44, 50, 62, 51, 51};
        if (A02[3].charAt(28) != 'L') goto L5;
        A02[6] = "yw";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"YotGzB", "vsIS7NXYgiAbF4rLaahac", "Gskj2bStDtfNdzDdRe0hP24NDR2IpNEh", "oK8ItqR6UoxvIOFM7x85SOaiyNHULhPY", "o1G33SUpx5mnfpgWjDd1nYNG2RlEgzpj", "XWwbNlOGXItiEE2sGKxxfB9q5lH48KSv", "87nuLIKIZqBBcXVSFSOV", "vURZxB8V7SUFjdRy9aiCBcJV1"};
        A01();
        A04 = new EnumC1724f1(A00(0, 9, 20), 0, A00(37, 9, 87));
        A06 = new EnumC1724f1(A00(28, 9, 11), 1, A00(65, 9, 105));
        A05 = new EnumC1724f1(A00(9, 19, 5), 2, A00(46, 19, 116));
        A03 = A02();
    }

    public EnumC1724f1(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1724f1[] A02() {
        return new EnumC1724f1[]{A04, A06, A05};
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.A00;
    }

    public static EnumC1724f1 valueOf(String r3) {
        return (EnumC1724f1) Enum.valueOf(EnumC1724f1.class, r3);
    }

    public static EnumC1724f1[] values() {
        return (EnumC1724f1[]) A03.clone();
    }
}
