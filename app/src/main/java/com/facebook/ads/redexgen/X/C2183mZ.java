package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2183mZ {
    public static byte[] A02;
    public static String[] A03;
    public final int A00;
    public final int A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 35);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{-85, -48, -40, -61, -50, -53, -58, -126, -53, -48, -58, -57, -38, -90, -57, -50, -42, -61, -126, -118, -121, -58, -114, -126, -53, -48, -58, -57, -38, -126, -97, -126, -121, -58, -117, -88, -85, -82, -89, 98, 106, 103, -90, 107, 98, 126, 98, 111, 115, -93, -90, -87, -94, 93, 122, 93, 98, -95, 93, 99, 99, 93, -90, -85, -95, -94, -75, 93, 122, 93, 98, -95, -51, -48, -45, -52, -121, -92, -92, -121, -108, -104, -121, -115, -115, -121, -48, -43, -53, -52, -33, -121, -92, -121, -116, -53};
    }

    static {
        A03 = new String[]{"x3S2W4LbSFe5E5feiuJV3xvLrDJW5MIT", "c6l", "kksKjEgnZRd2qIBKnSBjD5FFw", "r4XHqvELKUQNiUGngs8vqNM0Mk3b9MGe", "kvUI2sJVOm05aD2rNLnp8ceY2vExoctW", "R5zC7nE0u0bj6wUda1FjOq7V7", "PNiW5N8GwPzy1zueKCYWrY6DC52FHCY", "sp7WuMlrQg67lkIbNPhafgU9zVWwTylU"};
        A01();
    }

    public C2183mZ() {
        this(-1, -1);
    }

    public C2183mZ(int r8, int r9) {
        if (r8 < (-1)) goto L15;
        if (r8 < 0) goto L6;
        if (r9 >= 0) goto L6;
        throw new IllegalArgumentException(String.format(Locale.US, A00(49, 23, 26), new Object[]{Integer.valueOf(r8), Integer.valueOf(r9)}));
    L6:
        if (r8 != (-1)) goto L8;
        if (r9 == (-1)) goto L8;
        throw new IllegalArgumentException(String.format(Locale.US, A00(72, 24, 68), new Object[]{Integer.valueOf(r9)}));
    L8:
        this.A00 = r8;
        this.A01 = r9;
        return;
    L15:
        throw new IllegalArgumentException(String.format(Locale.US, A00(35, 14, 31), new Object[]{Integer.valueOf(r8)}));
    }

    public final int A02() {
        return this.A00;
    }

    public final int A03() {
        return this.A01;
    }

    public final int A04(C2183mZ r3) {
        if (this.A00 == r3.A00) goto L7;
        return this.A00 - r3.A00;
    L7:
        return this.A01 - r3.A01;
    }

    public final C2183mZ A05(int r6) {
        if ((this.A01 + r6) < 0) goto L7;
        return new C2183mZ(this.A00, this.A01 + r6);
    L7:
        throw new IllegalArgumentException(String.format(Locale.US, A00(0, 35, 63), new Object[]{Integer.valueOf(r6), Integer.valueOf(this.A01)}));
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C2183mZ) == true) goto L5;
        return false;
    L5:
        C2183mZ r8 = (C2183mZ) r7;
        int r4 = r8.A00;
        int r3 = this.A00;
        if (A03[4].charAt(2) != 'U') goto L8;
        String[] r5 = A03;
        r5[2] = "8FF357LC7LaQaiaU3dBgrFv1B";
        r5[5] = "tq4t252ij5wfM6c4Cr38q8OJQ";
        if (r4 == r3) goto L12;
        return false;
    L12:
        if (r8.A01 != this.A01) goto L16;
        return true;
    L16:
        return false;
    L8:
        throw new RuntimeException();
    }

    public final int hashCode() {
        return (this.A00 * 2) + (this.A01 * 3);
    }
}
