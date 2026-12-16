package com.facebook.ads.redexgen.X;

import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1845gz {
    public static final int[] A00 = null;
    public static final long[] A01 = null;
    public static final Object[] A02 = null;

    static {
        A00 = new int[0];
        A01 = new long[0];
        A02 = new Object[0];
    }

    public static int A00(int r3) {
        return A01(r3 * 8) / 8;
    }

    public static int A01(int r3) {
        int r4 = 4;
    L4:
        if (r4 >= 32) goto L10;
        int i3 = 1 << r4;
        if (r3 <= (i3 - 12)) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        int i4 = (1 << r4) - 12;
        return i4;
    L10:
        return r3;
    }

    public static int A02(int[] r4, int r5, int r6) {
        int midVal = 0;
        int mid = r5 - 1;
    L3:
        if (midVal > mid) goto L10;
        int lo = midVal + mid;
        int hi = lo >>> 1;
        int lo2 = r4[hi];
        if (lo2 < r6) goto L6;
        if (lo2 <= r6) goto L9;
        mid = hi - 1;
        goto L3
    L9:
        return hi;
    L6:
        midVal = hi + 1;
        goto L3
    L10:
        int lo3 = ~midVal;
        return lo3;
    }

    public static int A03(long[] r6, int r7, long r8) {
        int r5 = 0;
        int r4 = r7 - 1;
    L3:
        if (r5 > r4) goto L11;
        int lo = r5 + r4;
        int r3 = lo >>> 1;
        long r9 = r6[r3];
        if (r9 < r8) goto L6;
        if (r9 <= r8) goto L10;
        r4 = r3 - 1;
        goto L3
    L10:
        return r3;
    L6:
        r5 = r3 + 1;
        goto L3
    L11:
        int lo2 = ~r5;
        return lo2;
    }

    public static boolean A04(@Nullable Object r3, Object r4) {
        if (r3 == r4) goto L6;
        if (r3 != null) goto L5;
    L8:
        return false;
    L5:
        if (r3.equals(r4) == false) goto L8;
    L6:
        return true;
    }
}
