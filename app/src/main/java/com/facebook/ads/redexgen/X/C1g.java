package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1g, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1g {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 4);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{-119, -42, -34, -36, -35, -119, -41, -40, -35, -119, -53, -50, -119, -41, -34, -43, -43, -87, -99, -19, -34, -17, -34, -22, -30, -15, -30, -17, -99, 74, -52, -35, -18, -35, -23, -31, -16, -31, -18, -100, -17, -20, -31, -33, -27, -30, -27, -31, -32, -100, -35, -17, -100, -22, -21, -22, -87, -22, -15, -24, -24, -100, -27, -17, -100, -22, -15, -24, -24, -74, -100, -23, -31, -16, -28, -21, -32, -100};
    }

    public C1g() {
    }

    public static String A01(String r6) {
        StackTraceElement[] r3 = Thread.currentThread().getStackTrace();
        String r4 = C1g.class.getName();
        int r5 = 0;
    L4:
        if (r3[r5].getClassName().equals(r4) == true) goto L7;
        r5 = r5 + 1;
    L7:
        if (r3[r5].getClassName().equals(r4) == false) goto L9;
        r5 = r5 + 1;
        goto L7
    L9:
        StackTraceElement r7 = r3[r5];
        String methodName = r7.getClassName();
        String className = r7.getMethodName();
        return A00(30, 48, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL) + methodName + A00(29, 1, 24) + className + A00(17, 12, Sdk.SDKError.Reason.TPAT_ERROR_VALUE) + r6;
    }

    public static <T extends Throwable> T A02(T r3) {
        return (T) A03(r3, C1g.class.getName());
    }

    public static <T extends Throwable> T A03(T throwable, String r6) {
        StackTraceElement[] r4 = throwable.getStackTrace();
        int i3 = r4.length;
        int lastIntrinsic = -1;
        int size = 0;
    L3:
        if (size >= i3) goto L8;
        if (r6.equals(r4[size].getClassName()) == false) goto L7;
        lastIntrinsic = size;
    L7:
        size = size + 1;
        goto L3
    L8:
        StackTraceElement[] stackTrace = (StackTraceElement[]) Arrays.copyOfRange(r4, lastIntrinsic + 1, i3);
        throwable.setStackTrace(stackTrace);
        return throwable;
    }

    public static void A05() {
        throw ((NullPointerException) A02(new NullPointerException()));
    }

    public static void A06(Object r3) {
        if (r3 != null) goto L5;
        A05();
        throw null;
    }

    public static void A07(Object r3, String r4) {
        if (r3 != null) goto L5;
        A0A(r4);
        throw null;
    }

    public static void A08(Object r3, String r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw ((NullPointerException) A02(new NullPointerException(r4 + A00(0, 17, 101))));
    }

    public static void A09(Object r3, String r4) {
        if (r3 != null) goto L5;
        A0B(r4);
        throw null;
    }

    public static void A0A(String r3) {
        throw ((NullPointerException) A02(new NullPointerException(r3)));
    }

    public static void A0B(String r3) {
        throw ((NullPointerException) A02(new NullPointerException(A01(r3))));
    }

    public static boolean A0C(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.equals(r4);
    }
}
