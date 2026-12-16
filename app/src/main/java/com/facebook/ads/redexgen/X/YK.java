package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class YK {
    public static YJ A00;
    public static byte[] A01;
    public static final int A02 = 0;
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final YK A08 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 74);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{40, 41, 48, 41, 43, 37, 56, 41, -39, -41, -26, -69, -32, -27, -26, -45, -32, -43, -41, -102, -96, -96, -96, -101};
    }

    static {
        A01();
        A08 = new YK();
        A06 = 2;
        A03 = 3;
        A05 = 4;
        A07 = 5;
        A04 = 6;
        A02 = 7;
        AA r3 = AA.A00();
        C1g.A08(r3, A00(8, 16, 40));
        A00 = r3;
    }

    public YK() {
    }

    @JvmStatic
    public static final void A02(YJ r3) {
        C1g.A09(r3, A00(0, 8, 122));
        A00 = r3;
    }
}
