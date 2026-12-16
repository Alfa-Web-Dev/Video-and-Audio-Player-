package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2252ng implements Serializable {
    public static byte[] A03;
    public final String A00;
    public final String A01;
    public final String A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 89);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{-78, -90, -17, -13, -25, -19, -21, -37, -8, -14, -61, -59, -71, 12, 14, -5, 13, 2, 13, 5, -2, -42, 7, 48, 38, 5, 35, 52, 38, 15, 39, 54, 35, 38, 35, 54, 35, 11, 54, 39, 47, -22, 54, 43, 54, 46, 39, -1};
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C2252ng) == true) goto L8;
        return false;
    L8:
        C2252ng r6 = (C2252ng) r5;
        if (C1g.A0C(this.A02, r6.A02) == true) goto L12;
        return false;
    L12:
        if (C1g.A0C(this.A01, r6.A01) == true) goto L15;
        return false;
    L15:
        if (C1g.A0C(this.A00, r6.A00) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = 0;
        if (this.A02 != null) goto L14;
        int r4 = 0;
    L5:
        int r5 = r4 * 31;
        if (this.A01 != null) goto L13;
        int r6 = 0;
    L8:
        int r7 = (r5 + r6) * 31;
        if (this.A00 == null) goto L11;
        r3 = this.A00.hashCode();
    L11:
        return r7 + r3;
    L13:
        r6 = this.A01.hashCode();
        goto L8
    L14:
        r4 = this.A02.hashCode();
        goto L5
    }

    public final String toString() {
        return A00(22, 26, 105) + this.A02 + A00(11, 11, 64) + this.A01 + A00(0, 11, 45) + this.A00 + ')';
    }

    public C2252ng(String r3, String r4, String r5) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = r5;
    }

    public final String A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A02;
    }
}
