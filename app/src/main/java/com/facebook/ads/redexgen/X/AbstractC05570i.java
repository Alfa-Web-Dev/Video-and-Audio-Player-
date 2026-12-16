package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AbstractC05570i extends AbstractC05751a {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 26);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{61, -122, -112, 61, -119, -126, -112, -112, 61, -111, -123, 126, -117, 61, -118, -122, -117, -122, -118, -110, -118, 61, 117, -109, -96, -96, -95, -90, 82, -107, -95, -105, -92, -107, -105, 82, -88, -109, -98, -89, -105, 82, -90, -95, 82, -109, -96, 82, -105, -97, -94, -90, -85, 82, -92, -109, -96, -103, -105, 108, 82, -97, -109, -86, -101, -97, -89, -97, 82};
    }

    public static final long A00(long r3, long r4, long r6) {
        if (r4 > r6) goto L12;
        if (r3 >= r4) goto L8;
        return r4;
    L8:
        if (r3 <= r6) goto L10;
        return r6;
    L10:
        return r3;
    L12:
        throw new IllegalArgumentException(A01(22, 47, 24) + r6 + A01(0, 22, 3) + r4 + '.');
    }
}
