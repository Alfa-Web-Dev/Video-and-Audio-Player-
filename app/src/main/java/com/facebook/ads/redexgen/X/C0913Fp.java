package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0913Fp implements InterfaceC2605tT {
    public static byte[] A01;
    public final /* synthetic */ C0911Fn A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 27);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-62, -64, -78, -65, -84, -81, -62, -77, -77, -78, -65, -78, -79, -84, -80, -71, -74, -80, -72, -84, -74, -82, -81, -84, -78, -59, -63, -78, -65, -69, -82, -71, -84, -69, -82, -61, -74, -76, -82, -63, -74, -68, -69};
    }

    public C0913Fp(C0911Fn r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2605tT
    public final void AEP() {
        this.A00.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2605tT
    public final void AG5() {
        this.A00.A0K(A00(0, 43, 50));
    }
}
