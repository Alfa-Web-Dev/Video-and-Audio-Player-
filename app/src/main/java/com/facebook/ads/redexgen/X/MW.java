package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MW {
    public static byte[] A02;
    public static String[] A03;
    public int A00;
    public long[] A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 24);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{107, 95, -78, -88, -71, -92, 95, -88, -78, 95, -32, 5, 13, -8, 3, 0, -5, -73, 0, 5, -5, -4, 15, -73};
    }

    static {
        A03 = new String[]{"n75oYGFtTuGt2YJaCez2YbXfKlRn3vY9", "Hf0r08oLMm8RX", "qHu3e7WEGyARpnInFf5oGKXaypsG6w4V", "fhLP6kjmi5Gj1MqqNE0k4MnQT6IGLVD6", "N1fKv13", "qBI1Ust2gVyUXax5EpDE0loBHoBPs7GC", "3nQQ7LAdDtlLNQI7eZ5AXwCigqn4NxNo", "W8B22LYFohqQsOaA3iJ1CURzmZTfsGj4"};
        A01();
    }

    public MW() {
        this(32);
    }

    public MW(int r3) {
        this.A01 = new long[r3];
    }

    public final int A02() {
        return this.A00;
    }

    public final long A03(int r5) {
        if (r5 < 0) goto L8;
        if (r5 >= this.A00) goto L8;
        return this.A01[r5];
    L8:
        throw new IndexOutOfBoundsException(A00(10, 14, 127) + r5 + A00(0, 10, 39) + this.A00);
    }

    public final void A04(long r4) {
        if (this.A00 != this.A01.length) goto L5;
        this.A01 = Arrays.copyOf(this.A01, this.A00 * 2);
    L5:
        long[] r3 = this.A01;
        int r5 = this.A00;
        this.A00 = r5 + 1;
        r3[r5] = r4;
        if (A03[1].length() == 6) goto L10;
        A03[3] = "b7q39rG5ZVH5MtiYGPDltqUaSTW5SWPr";
        return;
    L10:
        throw new RuntimeException();
    }

    public final long[] A05() {
        return Arrays.copyOf(this.A01, this.A00);
    }
}
