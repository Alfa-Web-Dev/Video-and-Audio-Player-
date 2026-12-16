package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1603d2 {
    public static byte[] A05;
    public int A00;
    public String A01;
    public final int A02;
    public final int A03;
    public final String A04;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 84);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A05 = new byte[]{98, 84, 86, 93, 86, 65, 82, 71, 86, 125, 86, 68, 122, 87, 27, 26, 19, 94, 70, 64, 71, 19, 81, 86, 19, 80, 82, 95, 95, 86, 87, 19, 81, 86, 85, 92, 65, 86, 19, 65, 86, 71, 65, 90, 86, 69, 90, 93, 84, 19, 90, 87, 64, 29};
    }

    public C1603d2(int r3, int r4) {
        this(Integer.MIN_VALUE, r3, r4);
    }

    public C1603d2(int r7, int r8, int r9) {
        String r5 = A00(0, 0, 59);
        if (r7 == Integer.MIN_VALUE) goto L7;
        String r3 = r7 + A00(0, 1, 25);
    L5:
        this.A04 = r3;
        this.A02 = r8;
        this.A03 = r9;
        this.A00 = Integer.MIN_VALUE;
        this.A01 = r5;
        return;
    L7:
        r3 = r5;
        goto L5
    }

    private void A01() {
        if (this.A00 == Integer.MIN_VALUE) goto L6;
        return;
    L6:
        throw new IllegalStateException(A00(1, 53, 103));
    }

    public final int A03() {
        A01();
        return this.A00;
    }

    public final String A04() {
        A01();
        return this.A01;
    }

    public final void A05() {
        if (this.A00 != Integer.MIN_VALUE) goto L7;
        int r3 = this.A02;
    L5:
        this.A00 = r3;
        this.A01 = this.A04 + this.A00;
        return;
    L7:
        r3 = this.A00 + this.A03;
        goto L5
    }
}
