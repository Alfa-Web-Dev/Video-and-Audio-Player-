package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AbstractC05580j extends AbstractC05761b {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 38);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-87, -57, -44, -44, -43, -38, -122, -40, -43, -37, -44, -54, -122, -76, -57, -76, -122, -36, -57, -46, -37, -53, -108};
    }

    public static final int A00(float r3) {
        if (Float.isNaN(r3) == true) goto L7;
        return Math.round(r3);
    L7:
        throw new IllegalArgumentException(A01(0, 23, 64));
    }
}
