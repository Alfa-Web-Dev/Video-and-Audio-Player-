package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.telephony.TelephonyManager;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1075Mb {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 59);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{121, 97, 102, 103, 108};
    }

    static {
        A01 = new String[]{"UOE", "OzW9X87JasmLstSP6B", "jnOtrEq1Da7DJLynCCVCLwS6SsKHs48l", "O2cSMO4CMvoJi034LwMavfQrBP3oFOAr", "zXr7HORls", "4U8gssiG", "b2wBHpmftLYpfuS3DNRk2GImOTPjiSVl", "vEOiOSf3kJqR3tF"};
        A01();
    }

    public static void A02(Context r3, C1078Me r4) {
        TelephonyManager r5 = (TelephonyManager) AbstractC1062Ln.A01((TelephonyManager) r3.getSystemService(A00(0, 5, 50)));     // Catch: RuntimeException -> L3
        C1074Ma callback = new C1074Ma(r4);     // Catch: RuntimeException -> L3
        r5.registerTelephonyCallback(r3.getMainExecutor(), callback);     // Catch: RuntimeException -> L3
        r5.unregisterTelephonyCallback(callback);     // Catch: RuntimeException -> L3
        return;
    L4:
        if (A01[0].length() == 3) goto L7;
        RuntimeException e3 = new RuntimeException();
        throw e3;
    L7:
        String[] r6 = A01;
        r6[4] = "OOzuyXFjn";
        r6[1] = "Tl4vHdte33mqirbzG0";
        C1078Me.A08(r4, 5);
    }
}
