package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2418qS {
    public static byte[] A00;
    public static final InterfaceC2417qR A01 = null;

    static {
        A08();
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 25);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A08() {
        A00 = new byte[]{-76, -67, -62, -11, 84, 81, 85, 86, 87, -83, -53, -40, -111, -34, -118, -48, -39, -36, -41, -53, -34, -118, -34, -45, -41, -49, -104};
    }

    public C2418qS() {
    }

    public static long A00() {
        if (A01 == null) goto L7;
        return A01.A6M();
    L7:
        return System.currentTimeMillis();
    }

    public static long A01(long r3) {
        return A02(r3, System.currentTimeMillis());
    }

    public static long A02(long r3, long r5) {
        if (r3 != (-1)) goto L6;
        return -1;
    L6:
        return r5 - r3;
    }

    public static String A03(double r5) {
        return String.format(Locale.US, A04(0, 4, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), new Object[]{Double.valueOf(r5)});
    L4:
        e = move-exception;
        Log.e(C2418qS.class.getSimpleName(), A04(9, 18, 81), e);
        return A04(4, 5, 10);
    }

    public static String A05(long r3) {
        return String.valueOf(A01(r3));
    }

    @Deprecated
    public static String A06(long r4) {
        return A03(r4 / 1000.0d);
    }

    public static String A07(long r3) {
        return Long.toString(r3);
    }
}
