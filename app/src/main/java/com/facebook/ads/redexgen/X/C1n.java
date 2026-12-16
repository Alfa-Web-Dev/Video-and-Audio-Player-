package com.facebook.ads.redexgen.X;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1n, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public class C1n {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 87);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{9, 7, 27, 25, 11, -24, -5, -26, -24, -13, -9, -20, -14, -15};
    }

    public C1n() {
    }

    public void A05(Throwable r4, Throwable r5) {
        C1g.A09(r4, A03(0, 5, 79));
        C1g.A09(r5, A03(5, 9, 44));
        Method r3 = C1o.A01;
        if (r3 == null) goto L6;
        r3.invoke(r4, new Object[]{r5});
        return;
    }
}
