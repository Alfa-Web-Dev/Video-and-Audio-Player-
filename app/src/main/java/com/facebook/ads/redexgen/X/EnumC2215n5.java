package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2215n5 extends Enum<EnumC2215n5> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC2215n5[] A02 = null;
    public static final EnumC2215n5 A03 = null;
    public static final EnumC2215n5 A04 = null;
    public static final EnumC2215n5 A05 = null;
    public static final EnumC2215n5 A06 = null;
    public static final EnumC2215n5 A07 = null;
    public static final EnumC2215n5 A08 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 86);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{0, -5, 3, 6, -1, -2, -43, -40, -48, -48, -50, -51, -55, -52, -60, -60, -58, -53, -60, -70, -67, -75, -75, -73, -68, -75, -51, -70, -77, -63, -63, -51, -63, -62, -64, -73, -79, -62, -92, -91, -86, -75, -94, -91, -99, -99, -101, -102, -73, -84, -75, -85, -80, -75, -82};
        if (A01[2].length() == 4) goto L7;
        String[] r3 = A01;
        r3[1] = "Y6chWCHiEHN0DdaKB8VVwvMQijKJ1yIC";
        r3[6] = "jbJMvCo49VWYI4oJAoDoWItgvmTGViMF";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"CoeI5qxpy1nzBU2HqPuBP2EjNKXl", "2QVULSr2cnp6GdJqlDXRW8b5XXXh3hMX", "813w1lpmsq", "162t", "yQveOSeoJgK3GG", "9w5E8CzY6m1n4hygXrseg7VRB7EsZT51", "L2DlJsKGhh650sdNsXzHdsi3nonkomMk", "9e896LaDKrRwUGEGxpikTCFLA2EDc0Ve"};
        A01();
        A07 = new EnumC2215n5(A00(38, 10, 0), 0);
        A08 = new EnumC2215n5(A00(48, 7, 17), 1);
        A05 = new EnumC2215n5(A00(12, 7, 39), 2);
        A06 = new EnumC2215n5(A00(19, 19, 24), 3);
        A04 = new EnumC2215n5(A00(6, 6, 51), 4);
        A03 = new EnumC2215n5(A00(0, 6, 100), 5);
        A02 = A02();
    }

    public EnumC2215n5(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2215n5[] A02() {
        return new EnumC2215n5[]{A07, A08, A05, A06, A04, A03};
    }

    public static EnumC2215n5 valueOf(String r3) {
        return (EnumC2215n5) Enum.valueOf(EnumC2215n5.class, r3);
    }

    public static EnumC2215n5[] values() {
        return (EnumC2215n5[]) A02.clone();
    }
}
