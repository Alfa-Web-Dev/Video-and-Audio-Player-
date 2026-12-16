package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C05821l {
    public static byte[] A00;
    public static final Integer A01 = null;
    public static final C05821l A02 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 81);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-7, -22, -15, 5, -17, -12, -6, -60, -47, -57, -43, -46, -52, -57, -111, -46, -42, -111, -91, -40, -52, -49, -57, -121, -71, -88, -75, -74, -84, -78, -79};
    }

    static {
        A01();
        A02 = new C05821l();
        Integer r4 = null;
        Object r3 = Class.forName(A00(7, 24, 18)).getField(A00(0, 7, 85)).get(null);     // Catch: Throwable -> L7
        if ((r3 instanceof Integer) == false) goto L6;
        Integer r5 = (Integer) r3;     // Catch: Throwable -> L7
    L8:
        if (r5 != null) goto L10;
    L14:
        A01 = r4;
        return;
    L10:
        if (r5.intValue() <= 0) goto L16;
        boolean r6 = true;
    L12:
        if (r6 == false) goto L14;
        r4 = r5;
        goto L14
    L16:
        r6 = false;
        goto L12
    L6:
        r5 = null;
    L7:
        r5 = null;
        goto L8
    }

    public C05821l() {
    }
}
