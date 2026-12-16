package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1897hr {
    public static byte[] A00;
    public static final C1896hq A01 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 64);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{115, 114, 82, 121, 111, 104, 121, 120, 76, 110, 121, 79, 127, 110, 115, 112, 112, 6, 7, 39, 12, 26, 29, 12, 13, 58, 10, 27, 6, 5, 5, 119, 118, 86, 125, 107, 108, 125, 124, 75, 123, 106, 119, 116, 116, 89, 123, 123, 125, 104, 108, 125, 124, 126, 127, 66, 101, 112, 99, 101, 95, 116, 98, 101, 116, 117, 66, 114, 99, 126, 125, 125, 85, 84, 105, 78, 85, 74, 116, 95, 73, 78, 95, 94, 105, 89, 72, 85, 86, 86};
    }

    static {
        A01();
        A01 = new C7V();
    }

    public static void A02(ViewParent r3, View r4, int r5) {
        if (0 != 0) goto L5;
        if (r5 != 0) goto L9;
        A01.A02(r3, r4);
        return;
    L9:
        return;
    L5:
        throw new NullPointerException(A00(72, 18, 122));
    }

    public static void A03(ViewParent r3, View r4, int r5, int r6, int r7, int r8, int r9) {
        if (0 != 0) goto L5;
        if (r9 != 0) goto L9;
        A01.A03(r3, r4, r5, r6, r7, r8);
        return;
    L9:
        return;
    L5:
        throw new NullPointerException(A00(17, 14, 41));
    }

    public static void A04(ViewParent r3, View r4, int r5, int r6, int[] r7, int r8) {
        if (0 != 0) goto L5;
        if (r8 != 0) goto L9;
        A01.A04(r3, r4, r5, r6, r7);
        return;
    L9:
        return;
    L5:
        throw new NullPointerException(A00(0, 17, 92));
    }

    public static void A05(ViewParent r3, View r4, View r5, int r6, int r7) {
        if (0 != 0) goto L5;
        if (r7 != 0) goto L9;
        A01.A05(r3, r4, r5, r6);
        return;
    L9:
        return;
    L5:
        throw new NullPointerException(A00(31, 22, 88));
    }

    public static boolean A06(ViewParent r3, View r4, float r5, float r6) {
        return A01.A06(r3, r4, r5, r6);
    }

    public static boolean A07(ViewParent r3, View r4, float r5, float r6, boolean r7) {
        return A01.A07(r3, r4, r5, r6, r7);
    }

    public static boolean A08(ViewParent r3, View r4, View r5, int r6, int r7) {
        if (0 != 0) goto L5;
        if (r7 == 0) goto L8;
        return false;
    L8:
        return A01.A08(r3, r4, r5, r6);
    L5:
        throw new NullPointerException(A00(53, 19, 81));
    }
}
