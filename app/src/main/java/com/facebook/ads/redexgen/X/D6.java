package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class D6 implements InterfaceC2460r8 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 6);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{94, 73, 73, 84, 73, 118, 94, 72, 72, 90, 92, 94};
    }

    public D6() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void ADH() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void AE6() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void AEd(int r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void AEz(float r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void AH4(boolean r3) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void AHU() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void AHb(String r4) {
        C1g.A09(r4, A00(0, 12, 61));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void ALx() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2460r8
    public final void ALy(float r3) {
    }
}
