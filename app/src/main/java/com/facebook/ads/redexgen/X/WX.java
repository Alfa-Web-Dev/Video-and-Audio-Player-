package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class WX {
    public static byte[] A03;
    public final int A00;
    public final C1268Tz A01;
    public final int[] A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 108);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{-14, 1, 0, -15, 18, 19, 22, 27, 22, 33, 22, 28, 27, 38, 78, 81, 85, 90, 1, 85, 83, 66, 68, 76, 84, 1, 66, 83, 70, 1, 79, 80, 85, 1, 66, 77, 77, 80, 88, 70, 69};
    }

    public WX(C1268Tz r3, int... r4) {
        this(r3, r4, 0);
    }

    public WX(C1268Tz r6, int[] r7, int r8) {
        if (r7.length != 0) goto L5;
        IllegalArgumentException r4 = new IllegalArgumentException();
        MV.A08(A00(0, 13, 65), A00(13, 28, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), r4);
    L5:
        this.A01 = r6;
        this.A02 = r7;
        this.A00 = r8;
    }
}
