package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class LX {
    public static byte[] A04;
    public static String[] A05;
    public static final LX A06 = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A05[6].charAt(6) == '3') goto L11;
        String[] r9 = A05;
        r9[3] = "4ZZgN8xeAw0cFRyheKJMg39BT1WRDNAW";
        r9[1] = "ocOBMf9xCie5v5Y0Oa9LoKPXyh26gpNk";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 72);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A04 = new byte[]{114, 126, 61, 54, 63, 48, 48, 59, 50, 29, 49, 43, 48, 42, 99, 103, 107, 46, 37, 40, 36, 47, 34, 37, 44, 118, 24, 44, 61, 48, 54, 31, 54, 43, 52, 56, 45, 2, 42, 56, 52, 41, 53, 60, 11, 56, 45, 60, 100};
    }

    static {
        A05 = new String[]{"uWNDACmPW3zFQ4BFSfuuvWWr5ux0g", "fZSP8RrW04C1FgjA2gzGxSfX1ndIoaX1", "wpTLrBPixK7", "fRtIcAa3Ka1f8JoN5yfQJ8ZbRwp1Ndux", "", "v1utpb2p4pl33V2eBNHIzubFoK7StmOi", "DJ7td455ng05vV7nMXy31osyi9twcH3U", "Q9tJ9k35dpQnuFfRmL2RQq600FqbBnti"};
        A01();
        A06 = new LX(-1, -1, -1);
    }

    public LX(int r3, int r4, int r5) {
        this.A03 = r3;
        this.A01 = r4;
        this.A02 = r5;
        if (N1.A15(r5) == false) goto L7;
        int r6 = N1.A06(r5, r4);
    L5:
        this.A00 = r6;
        return;
    L7:
        r6 = -1;
        goto L5
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof LX) == true) goto L8;
        return false;
    L8:
        LX r5 = (LX) r4;
        if (this.A03 == r5.A03) goto L11;
    L15:
        return false;
    L11:
        if (this.A01 != r5.A01) goto L15;
        if (this.A02 != r5.A02) goto L15;
        return true;
    }

    public final int hashCode() {
        return A5.A00(new Object[]{Integer.valueOf(this.A03), Integer.valueOf(this.A01), Integer.valueOf(this.A02)});
    }

    public final String toString() {
        return A00(26, 23, 17) + this.A03 + A00(0, 15, 22) + this.A01 + A00(15, 11, 3) + this.A02 + ']';
    }
}
