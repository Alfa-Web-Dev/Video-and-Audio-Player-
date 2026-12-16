package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1342Xb extends Exception {
    public static byte[] A01;
    public final String A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 20);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{6, 10, 1, 0, 6, 43, 4, 8, 0};
    }

    public C1342Xb(String r4, Throwable r5) {
        C1g.A09(r4, A00(0, 9, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));
        super(r5);
        this.A00 = r4;
    }
}
