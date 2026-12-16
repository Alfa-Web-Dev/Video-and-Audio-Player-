package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.29, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AnonymousClass29 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{29, 85, 73, 72, 82, 31, 47, 50, 41, 47, 58, 62, 35, 37, 36};
    }

    public static final void A02(Throwable r3, Throwable r4) {
        C1g.A09(r3, A00(0, 6, 92));
        C1g.A09(r4, A00(6, 9, 55));
        if (r3 == r4) goto L6;
        C1m.A02.A05(r3, r4);
        return;
    }
}
