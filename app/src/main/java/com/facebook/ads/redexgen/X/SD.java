package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SD implements InterfaceC1184Qs {
    public static byte[] A01;
    public final /* synthetic */ SC A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 95);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-20, -32, -81, -48, -47, -52, -32, -41, -33, -84, -32, -49, -44, -38, -66, -44, -39, -42, 27, 57, 64, 65, 68, 59, 64, 57, -14, 59, 63, 66, 65, 69, 69, 59, 52, 62, 75, -14, 62, 51, 68, 57, 55, -14, 51, 71, 54, 59, 65, -14, 62, 51, 70, 55, 64, 53, 75, 12, -14, 15, 44, 49, 46, 37, 43, 49, 47, -36, 29, 49, 32, 37, 43, -36, 48, 37, 41, 33, 47, 48, 29, 41, 44, -36, -28, 34, 46, 29, 41, 33, -36, 44, 43, 47, 37, 48, 37, 43, 42, -36, 41, 37, 47, 41, 29, 48, 31, 36, -27, -10, -36, 37, 66, 71, 68, 59, 65, 71, 69, -14, 51, 71, 54, 59, 65, -14, 70, 59, 63, 55, 69, 70, 51, 63, 66, -14, -6, 69, 75, 69, 70, 55, 63, -14, 53, 62, 65, 53, 61, -14, 63, 59, 69, 63, 51, 70, 53, 58, -5, 12, -14};
    }

    public SD(SC r3) {
        this.A00 = r3;
    }

    public /* synthetic */ SD(SC r3, R0 r4) {
        this(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Qs
    public final void AFP(long r5) {
        MV.A07(A00(2, 16, 12), A00(18, 41, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) + r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Qs
    public final void AGT(long r3) {
        if (SC.A0J(this.A00) == null) goto L6;
        SC.A0J(this.A00).AGT(r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Qs
    public final void AGV(long r6, long r8, long r10, long r12) {
        StringBuilder r4 = new StringBuilder().append(A00(59, 52, 93)).append(r6);
        String r3 = A00(0, 2, 97);
        String r5 = r4.append(r3).append(r8).append(r3).append(r10).append(r3).append(r12).append(r3).append(SC.A0A(this.A00)).append(r3).append(SC.A0B(this.A00)).toString();
        if (SC.A0v == true) goto L7;
        String message = A00(2, 16, 12);
        MV.A07(message, r5);
        return;
    L7:
        throw new R7(r5, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Qs
    public final void AHH(long r6, long r8, long r10, long r12) {
        StringBuilder r4 = new StringBuilder().append(A00(111, 50, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE)).append(r6);
        String r3 = A00(0, 2, 97);
        String r5 = r4.append(r3).append(r8).append(r3).append(r10).append(r3).append(r12).append(r3).append(SC.A0A(this.A00)).append(r3).append(SC.A0B(this.A00)).toString();
        if (SC.A0v == true) goto L7;
        String message = A00(2, 16, 12);
        MV.A07(message, r5);
        return;
    L7:
        throw new R7(r5, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1184Qs
    public final void AHS(int r7, long r8) {
        if (SC.A0J(this.A00) == null) goto L6;
        long r4 = SystemClock.elapsedRealtime() - SC.A0C(this.A00);
        SC.A0J(this.A00).AHT(r7, r8, r4);
        return;
    }
}
