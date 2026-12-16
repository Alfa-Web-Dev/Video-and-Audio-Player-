package com.facebook.ads.redexgen.X;

import android.view.Surface;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1089Mp {
    public static byte[] A04;
    public static String[] A05;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Surface A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 93);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{42, 45, 36, 32, 41, 47, 28, 47, 36, 42, 41, -1, 32, 34, 45, 32, 32, 46, -37, 40, 48, 46, 47, -37, 29, 32, -37, -21, -25, -37, -12, -21, -25, -37, -20, -13, -21, -25, -37, 42, 45, -37, -19, -14, -21};
    }

    static {
        A05 = new String[]{"8Drr5WLvQGx8oFvXaNe23nlg0Kt", "Z9ORLkUQ41ja2LRe53CMFiFK9ShXK0gI", "UrF1BwZm0HEl6dfjvHQX6icCF4Zr9uQT", "bDSGCJXLT05FSy6ySCKVWKMH7MZz", "ND9XA4mApKBLic6nviKaBY3E5dScltWM", "eTPOGPqPo6TJ", "9Pp12", "PksKtj07FDic680KNPQ0CB3EI3hQ6y6y"};
        A01();
    }

    public C1089Mp(Surface r3, int r4, int r5) {
        this(r3, r4, r5, 0);
    }

    public C1089Mp(Surface r5, int r6, int r7, int r8) {
        if (r8 != 0) goto L5;
    L10:
        boolean r3 = true;
    L11:
        AbstractC1062Ln.A09(r3, A00(0, 45, 94));
        this.A03 = r5;
        this.A02 = r6;
        this.A00 = r7;
        this.A01 = r8;
        return;
    L5:
        if (r8 == 90) goto L10;
        if (r8 == 180) goto L10;
        if (r8 == 270) goto L10;
        r3 = false;
        goto L11
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L5;
        return true;
    L5:
        boolean r3 = r6 instanceof C1089Mp;
        String[] r4 = A05;
        String r5 = r4[6];
        String r7 = r4[3];
        if (r5.length() == r7.length()) goto L21;
        String[] r8 = A05;
        r8[6] = "6PP9d";
        r8[3] = "u4tCD9pwtLBKy34p2pkoM93Q11Uz";
        if (r3 == true) goto L10;
        return false;
    L10:
        C1089Mp r9 = (C1089Mp) r6;
        if (this.A02 == r9.A02) goto L13;
    L19:
        return false;
    L13:
        if (this.A00 != r9.A00) goto L19;
        if (this.A01 != r9.A01) goto L19;
        if (this.A03.equals(r9.A03) == false) goto L19;
        return true;
    L21:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A03.hashCode();
        int r3 = result * 31;
        int result2 = this.A02;
        int result3 = (((r3 + result2) * 31) + this.A00) * 31;
        int result4 = this.A01;
        return result3 + result4;
    }
}
