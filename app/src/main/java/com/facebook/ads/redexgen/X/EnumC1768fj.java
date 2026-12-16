package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1768fj extends Enum<EnumC1768fj> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC1768fj[] A03 = null;
    public static final EnumC1768fj A04 = null;
    public static final EnumC1768fj A05 = null;
    public final String A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 76);
        String[] r8 = A02;
        String r9 = r8[2];
        String r10 = r8[3];
        if (r9.charAt(31) != r10.charAt(31)) goto L8;
        String[] r11 = A02;
        r11[2] = "lLINjPSI7KynJ6Z03rXFIgcUMrVc0i0I";
        r11[3] = "WuF6uC9vMpC4p9fN33UW4I9vqGxizPCI";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{25, 13, 12, 23, 7, 11, 19, 17, 8, 7, 23, 22, 7, 14, 17, 28, 29, 23, 7, 29, 22, 28, 68, 91, 86, 87, 93, 77, 84, 93, 64, 81, 87, 77, 70, 91, 95, 87, 77, 87, 92, 86};
    }

    static {
        A02 = new String[]{"uWeYqRqj2CFddaK1TEbbXELMXn1", "pwHLR6E7O8pCQEo2Mdq2SIJTtAJsUy1b", "hzLxTv7mFlWS1jMhemum6kg3dZSMAgOI", "fLAfUk9iUPLdjKf71Gd3YKMhyYHXnvWI", "S7n3yA9UQyVOq9dOcIqrhChCL6ten", "TvghY6oRatwNhskHrQ5x3iw7tpebf6gH", "qf5wewW9IstP4QCsRPqhuigoLiQSUPC2", "ByvIinkqPsCgY7QXgHZrWkdUD8Lcf6oa"};
        A02();
        String r3 = A01(0, 22, 20);
        A04 = new EnumC1768fj(r3, 0, r3);
        String r4 = A01(22, 20, 94);
        A05 = new EnumC1768fj(r4, 1, r4);
        A03 = A03();
    }

    public EnumC1768fj(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC1768fj A00(String r5) {
        EnumC1768fj[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        EnumC1768fj r7 = r4[r6];
        if (r7.A00.equalsIgnoreCase(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return A04;
    }

    public static /* synthetic */ EnumC1768fj[] A03() {
        EnumC1768fj[] r5 = new EnumC1768fj[2];
        EnumC1768fj r4 = A04;
        if (A02[4].length() != 29) goto L5;
        String[] r3 = A02;
        r3[6] = "f80i3KOQjsW6P8tLVdIzmwewPXrTfxh0";
        r3[7] = "jKvyurir8soCACtK72T4v7dMdJCULeIM";
        r5[0] = r4;
        r5[1] = A05;
        return r5;
    L5:
        throw new RuntimeException();
    }

    public static EnumC1768fj valueOf(String r3) {
        return (EnumC1768fj) Enum.valueOf(EnumC1768fj.class, r3);
    }

    public static EnumC1768fj[] values() {
        return (EnumC1768fj[]) A03.clone();
    }
}
