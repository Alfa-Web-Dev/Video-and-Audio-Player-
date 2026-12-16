package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class C2X {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 101);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{43, 13, 8, 29, 10, 88, 27, 25, 20, 20, 11, 88, 15, 17, 12, 16, 88, 28, 29, 30, 25, 13, 20, 12, 88, 25, 10, 31, 13, 21, 29, 22, 12, 11, 88, 22, 23, 12, 88, 11, 13, 8, 8, 23, 10, 12, 29, 28, 88, 17, 22, 88, 12, 16, 17, 11, 88, 12, 25, 10, 31, 29, 12, 84, 88, 30, 13, 22, 27, 12, 17, 23, 22, 66, 88, 26, 29, 31, 17, 22, 45, 8, 28, 25, 12, 29};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void A02(AnonymousClass12 r3, long r4, List r5, Map r6, int r7, Object r8) {
        if (r8 != null) goto L9;
        if ((r7 & 4) == 0) goto L6;
        r6 = C0X.A02();
    L6:
        r3.A58(r4, r5, r6);
        return;
    L9:
        throw new UnsupportedOperationException(A00(0, 86, 29));
    }
}
