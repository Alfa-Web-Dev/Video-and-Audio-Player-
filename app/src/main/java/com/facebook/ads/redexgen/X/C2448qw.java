package com.facebook.ads.redexgen.X;

import android.os.PowerManager;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2448qw {
    public static byte[] A00;
    public static final String A01 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 23);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{100, -105, -126, -124, -113, -109, -120, -114, -115, 63, -120, -115, 63, -110, -126, -111, -124, -124, -115, 63, -120, -115, -109, -124, -111, -128, -126, -109, -120, -107, -124, 63, -126, -121, -124, -126, -118, 75, 63, -128, -110, -110, -108, -116, -120, -115, -122, 63, -120, -115, -109, -124, -111, -128, -126, -109, -120, -107, -124, 77, -103, -104, -96, -114, -101, -46, -55, -45, -53, -39};
    }

    static {
        A01();
        A01 = C2448qw.class.getSimpleName();
    }

    public C2448qw() {
    }

    public static boolean A02(C0952Hc r3) {
        if (A03(r3) == true) goto L5;
    L8:
        return false;
    L5:
        if (C2449qx.A03(r3) == false) goto L8;
        return true;
    }

    public static boolean A03(C0952Hc r8) {
        if (r8 != null) goto L10;
        return true;
    L10:
        return ((PowerManager) r8.getSystemService(A00(60, 5, 18))).isInteractive();
    L7:
        e = move-exception;
        Log.e(A01, A00(0, 60, 8), e);
        InterfaceC2127le r5 = r8.A08();
        int r4 = AbstractC2128lf.A2S;
        C2129lg r3 = new C2129lg(e);
        r5.ABz(A00(65, 5, 73), r4, r3);
        return true;
    }
}
