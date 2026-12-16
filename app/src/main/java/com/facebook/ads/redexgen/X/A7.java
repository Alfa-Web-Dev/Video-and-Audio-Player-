package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class A7 extends XQ {
    public static byte[] A00;
    public static final C1338Wx A01 = null;
    public static final A7 A02 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 95);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{49, 61, 54, 55, 49, 28, 51, 63, 55, 12, 29, 10, 14, 27, 6, 1, 8, 42, 25, 10, 1, 27, 25, 5, 31, 24, 9, 15};
    }

    static {
        A01();
        A01 = new C1338Wx(null);
        A02 = new A7();
    }

    public A7() {
    }

    @Override // com.facebook.ads.redexgen.X.XQ
    public final void A06(XS r4, int r5) {
        C1g.A09(r4, A00(9, 13, 48));
    }

    @Override // com.facebook.ads.redexgen.X.XQ
    public final void A07(XR r4, int r5) {
        C1g.A09(r4, A00(22, 6, 53));
    }

    @Override // com.facebook.ads.redexgen.X.XQ
    public final void A08(XR r4, int r5) {
        C1g.A09(r4, A00(22, 6, 53));
    }

    @Override // com.facebook.ads.redexgen.X.XQ
    public final void A09(XR r4, int r5) {
        C1g.A09(r4, A00(22, 6, 53));
    }

    @Override // com.facebook.ads.redexgen.X.XQ
    public final void A0A(boolean r4, String r5, XR r6, int r7) {
        C1g.A09(r5, A00(0, 9, 13));
        C1g.A09(r6, A00(22, 6, 53));
    }
}
