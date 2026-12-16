package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0932Gi implements InterfaceC1502bP {
    public static byte[] A01;
    public final /* synthetic */ C2097lA A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 96);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{109, 79, 64, 9, 90, 14, 74, 71, 93, 94, 79, 90, 77, 70, 14, 77, 65, 91, 64, 90, 75, 92, 93, 0, 6, 43, 49, 50, 35, 54, 33, 42, 39, 38, 98, 33, 45, 55, 44, 54, 39, 48, 49, 108, 98, 16, 39, 49, 50, 45, 44, 49, 39, 120, 98};
    }

    public C0932Gi(C2097lA r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1502bP
    public final void AES(InterfaceC1504bR r5) {
        if (this.A00.A05().AB6() == false) goto L7;
        if (r5 == null) goto L8;
        String r3 = A00(24, 31, 34) + r5.A7d();
        return;
    L8:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1502bP
    public final void AEs(Exception r5) {
        if (this.A00.A05().AB6() == false) goto L6;
        Log.e(C2237nR.A00(), A00(0, 24, 78), r5);
        return;
    }
}
