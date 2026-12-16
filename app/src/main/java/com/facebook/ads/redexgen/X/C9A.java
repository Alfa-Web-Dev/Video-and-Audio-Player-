package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C9A implements T8 {
    public static byte[] A00;
    public static final NN A01 = null;
    public static final C9A A02 = null;

    public static /* synthetic */ C9A A00() {
        return new C9A();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 108);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-33, -5, -16, -14, -12, -9, -2, -5, -13, -12, 1, -45, -16, 3, -16, -30, -2, 4, 1, -14, -12, -81, -14, -16, -3, -3, -2, 3, -81, -15, -12, -81, -2, -1, -12, -3, -12, -13};
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final /* synthetic */ Map A9W() {
        return NM.A00(this);
    }

    static {
        A02();
        A02 = new C9A();
        A01 = new C1242Sy();
    }

    public C9A() {
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final void A4T(InterfaceC1108Ni r3) {
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final Uri AA2() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final long AHw(NX r4) throws IOException {
        throw new IOException(A01(0, 38, 35));
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final void close() {
    }

    @Override // com.facebook.ads.redexgen.X.KR
    public final int read(byte[] r3, int r4, int r5) {
        throw new UnsupportedOperationException();
    }
}
