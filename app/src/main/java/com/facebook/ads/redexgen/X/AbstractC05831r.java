package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AbstractC05831r {
    public static byte[] A00;

    static {
        A0F();
    }

    public static String A0D(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 104);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0F() {
        A00 = new byte[]{-15, -25, -20, -27, -22, -29, -14, -19, -20, -54, -25, -15, -14, -90, -84, -84, -84, -89};
    }

    public static final <T> List<T> A0E(T r3) {
        List<T> r4 = Collections.singletonList(r3);
        C1g.A08(r4, A0D(0, 18, 22));
        return r4;
    }
}
