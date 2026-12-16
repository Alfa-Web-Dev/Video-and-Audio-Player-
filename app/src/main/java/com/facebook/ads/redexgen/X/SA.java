package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SA implements InterfaceC1176Qk {
    public static byte[] A01;
    public final /* synthetic */ C3Y A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 55);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{71, 115, 98, 111, 105, 38, 117, 111, 104, 109, 38, 99, 116, 116, 105, 116, 41, 1, 0, 13, 5, 39, 11, 0, 1, 7, 37, 17, 0, 13, 11, 54, 1, 10, 0, 1, 22, 1, 22, 110, 111, 82, 109, 100, 100, 113, 108, 109, 84, 98, 104, 102, 118, 115};
    }

    public SA(C3Y r3) {
        this.A00 = r3;
    }

    public /* synthetic */ SA(C3Y r3, RF r4) {
        this(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AE2(Exception r5) {
        MV.A08(A00(16, 23, 83), A00(0, 16, 49), r5);
        C3Y.A06(this.A00).A0D(r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AE3(C1172Qg r3) {
        C3Y.A06(this.A00).A0B(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AE4(C1172Qg r3) {
        C3Y.A06(this.A00).A0C(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AG8() {
        C3Y.A05(this.A00);
        if (0 == 0) goto L6;
        C3Y.A05(this.A00);
        throw new NullPointerException(A00(46, 8, 52));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AG9() {
        C3Y.A05(this.A00);
        if (0 == 0) goto L6;
        C3Y.A05(this.A00);
        throw new NullPointerException(A00(39, 7, 54));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AGT(long r3) {
        C3Y.A06(this.A00).A03(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AGU() {
        this.A00.A26();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AH6(boolean r3) {
        C3Y.A06(this.A00).A0I(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1176Qk
    public final void AHT(int r7, long r8, long r10) {
        C3Y.A06(this.A00).A01(r7, r8, r10);
    }
}
