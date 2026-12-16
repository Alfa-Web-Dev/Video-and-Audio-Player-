package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.net.UnknownHostException;
import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class MV {
    public static int A00;
    public static MU A01;
    public static boolean A02;
    public static byte[] A03;
    public static final Object A04 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 66);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A03 = new byte[]{93, -103, -116, -94, -94, -44, -44, -44, -44, -82, -57, -60, -57, -56, -48, -57, -95, -56, -52, -51, -98, -47, -68, -66, -55, -51, -62, -56, -57, 121, -127, -57, -56, 121, -57, -66, -51, -48, -56, -53, -60, -126};
    }

    static {
        A03();
        A04 = new Object();
        A00 = 0;
        A02 = true;
        A01 = MU.A00;
    }

    @Pure
    public static String A01(String r4, Throwable r5) {
        String r6 = A02(r5);
        if (TextUtils.isEmpty(r6) == true) goto L6;
        StringBuilder r3 = new StringBuilder().append(r4);
        String r7 = A00(2, 3, 64);
        StringBuilder r8 = r3.append(r7);
        String throwableString = A00(1, 1, 77);
        return r8.append(r6.replace(throwableString, r7)).append('\n').toString();
    L6:
        return r4;
    }

    @Pure
    public static String A02(Throwable r6) {
        Object r5 = A04;
        monitor-enter(r5);
        if (r6 != null) goto L9;
        monitor-exit(r5);     // Catch: Throwable -> L21
        return null;
    L9:
        if (A0B(r6) == false) goto L14;
        String r3 = A00(9, 33, 23);     // Catch: Throwable -> L21
        monitor-exit(r5);     // Catch: Throwable -> L21
        return r3;
    L14:
        if (A02 == true) goto L18;
        String r4 = r6.getMessage();     // Catch: Throwable -> L21
        monitor-exit(r5);     // Catch: Throwable -> L21
        return r4;
    L18:
        String r7 = Log.getStackTraceString(r6).trim().replace(A00(0, 1, 18), A00(5, 4, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE));     // Catch: Throwable -> L21
        monitor-exit(r5);     // Catch: Throwable -> L21
        return r7;
    L21:
        th = move-exception;
        throw th;
    }

    @Pure
    public static void A04(String r3, String r4) {
        Object r5 = A04;
        monitor-enter(r5);
        int r6 = A00;     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Pure
    public static void A05(String r3, String r4) {
        Object r5 = A04;
        monitor-enter(r5);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (A00 > 3) goto L7;
        A01.A6q(r3, r4);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r5);     // Catch: Throwable -> L9
    }

    @Pure
    public static void A06(String r3, String r4) {
        Object r5 = A04;
        monitor-enter(r5);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (A00 > 1) goto L7;
        A01.AAX(r3, r4);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r5);     // Catch: Throwable -> L9
    }

    @Pure
    public static void A07(String r3, String r4) {
        Object r5 = A04;
        monitor-enter(r5);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (A00 > 2) goto L7;
        A01.AM7(r3, r4);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r5);     // Catch: Throwable -> L9
    }

    @Pure
    public static void A08(String r3, String r4, Throwable r5) {
        A05(r3, A01(r4, r5));
    }

    @Pure
    public static void A09(String r3, String r4, Throwable r5) {
        A06(r3, A01(r4, r5));
    }

    @Pure
    public static void A0A(String r3, String r4, Throwable r5) {
        A07(r3, A01(r4, r5));
    }

    @Pure
    public static boolean A0B(Throwable r3) {
    L2:
        if (r3 == null) goto L8;
        if ((r3 instanceof UnknownHostException) == true) goto L5;
        r3 = r3.getCause();
        goto L2
    L5:
        return true;
    L8:
        return false;
    }
}
