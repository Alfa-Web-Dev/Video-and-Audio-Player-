package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class XB extends IOException {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 95);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-101, -127, 39, 64, 55, 74, 66, 55, 53, 70, 55, 54, -14};
    }

    public XB(Throwable r5) {
        super(A00(2, 11, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) + r5.getClass().getSimpleName() + A00(0, 2, 2) + r5.getMessage(), r5);
    }
}
