package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1454ad {
    public static byte[] A05;
    public C1476az A00;
    public EnumC1455ae A01;
    public String A02;
    public String A03;
    public byte[] A04;

    static {
        A03();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 21);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A05 = new byte[]{119};
    }

    public AbstractC1454ad(String r5, C1446aV r6, C1476az r7) {
        this.A03 = A02(0, 0, 77);
        if (r5 == null) goto L5;
        this.A03 = r5;
    L5:
        if (r6 != null) goto L7;
    L9:
        this.A00 = r7;
        return;
    L7:
        if (r6.A06().isEmpty() == true) goto L9;
        this.A03 += A02(0, 1, 35) + r6.A06();
        goto L9
    }

    public final C1476az A04() {
        return this.A00;
    }

    public final EnumC1455ae A05() {
        return this.A01;
    }

    public final String A06() {
        return this.A02;
    }

    public final String A07() {
        return this.A03;
    }

    public final byte[] A08() {
        return this.A04;
    }
}
