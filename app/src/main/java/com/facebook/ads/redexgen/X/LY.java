package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class LY extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 3);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-55, -30, -36, -43, -30, -40, -32, -39, -40, -108, -38, -29, -26, -31, -43, -24, -82, -108};
    }

    public LY(LX r5) {
        super(A00(0, 18, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) + r5);
    }
}
