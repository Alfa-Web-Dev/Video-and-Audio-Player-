package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class XQ {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 70);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{7, 19, 8, 9, 7, -14, 5, 17, 9, -44, -48, -42, -45, -60, -58};
    }

    public abstract void A06(XS r3, int r4);

    public abstract void A07(XR r3, int r4);

    public abstract void A08(XR r3, int r4);

    public abstract void A09(XR r3, int r4);

    public abstract void A0A(boolean r3, String r4, XR r5, int r6);

    public XQ() {
    }

    private final long A02() {
        return A9.A00().ADW();
    }

    public final XS A05(boolean r7, String r8, XR r9) {
        C1g.A09(r8, A03(0, 9, 94));
        C1g.A09(r9, A03(9, 6, 27));
        return new XS(A02(), r7, r8, r9);
    }
}
