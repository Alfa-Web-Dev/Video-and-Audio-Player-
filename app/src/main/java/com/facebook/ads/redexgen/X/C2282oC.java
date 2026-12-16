package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2282oC {
    public static byte[] A03;
    public final int A00;
    public final int A01;
    public final C1737fE A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{-27, -29, -12, -26, -27, -16, -10, 12, 10, 27, 13, 18, 23, 13};
    }

    public C2282oC(int r3, int r4, C1737fE r5) {
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
    }

    public final int A02() {
        return this.A01;
    }

    public final C1737fE A03() {
        return this.A02;
    }

    public final Map<String, String> A04() {
        HashMap r4 = new HashMap();
        StringBuilder r3 = new StringBuilder().append(this.A01);
        String r5 = A00(0, 0, 12);
        r4.put(A00(7, 7, 94), r3.append(r5).toString());
        r4.put(A00(0, 7, 55), this.A00 + r5);
        return r4;
    }
}
