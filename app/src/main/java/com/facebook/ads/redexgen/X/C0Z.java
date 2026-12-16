package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class C0Z extends AbstractC05710w {
    public static byte[] A00;

    static {
        A06();
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A00 = new byte[]{10, 66, 94, 95, 69, 8, 76, 94, 97, 68, 94, 89, 5, 3, 3, 3, 4};
    }

    public static final <T> List<T> A05(T[] r3) {
        C1g.A09(r3, A04(0, 6, 70));
        List<T> r4 = AbstractC05841s.A00(r3);
        C1g.A08(r4, A04(6, 11, 93));
        return r4;
    }
}
