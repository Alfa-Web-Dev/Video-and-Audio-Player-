package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2410qK {
    public static byte[] A00;
    public static final Pattern A01 = null;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A07() {
        A00 = new byte[]{89, 45, 2, 90, 16, 5, 45, 2, 90, 42, 16, 92, 11, 95, 44, 90, 88, 42, 48, 92, 43, 44, 95, 91, 120, 78, 73, 73, 94, 85, 79, 27, 72, 79, 90, 88, 80, 27, 79, 73, 90, 88, 94, 33, 45, 47, 108, 36, 35, 33, 39, 32, 45, 45, 41, 108, 35, 38, 49};
    }

    static {
        A07();
        A01 = Pattern.compile(A02(0, 24, 13));
    }

    public static String A00() {
        return A06(new Exception(A02(24, 19, 71)), -1, -1, false);
    }

    public static String A01(int r4) {
        if (r4 > 0) goto L5;
        return null;
    L5:
        float rate = new Random().nextFloat();
        if (rate < (1.0f / r4)) goto L8;
        return null;
    L8:
        return A00();
    }

    public static String A03(Context r3, Throwable r4) {
        int r5 = C2205mv.A0K(r3);
        int maxStacktraceLines = C2205mv.A01(r3);
        return A06(r4, r5, maxStacktraceLines, C2205mv.A1h(r3));
    }

    public static String A04(String r3) {
        Matcher r4 = A01.matcher(r3);
        if (r4.matches() == true) goto L5;
        return r3;
    L5:
        return r4.group(1);
    }

    public static /* synthetic */ String A05(String r3) {
        return A04(r3);
    }

    public static String A06(Throwable r5, int r6, int r7, boolean r8) {
        String r4 = A02(0, 0, 122);
        if (r5 != null) goto L15;
        return r4;
    L15:
        G2 r3 = new G2(null);     // Catch: Exception -> L14
        InterfaceC2408qI r9 = r3;
        if (r7 < 0) goto L8;
        r9 = new G0(r9, r7);     // Catch: Exception -> L14
    L8:
        if (r6 < 0) goto L10;
        r9 = new C0923Fz(r9, r6, r6);     // Catch: Exception -> L14
    L10:
        if (r8 == false) goto L12;
        r9 = new G1(r9);     // Catch: Exception -> L14
    L12:
        G3 r10 = new G3(r3, 1, r9);     // Catch: Exception -> L14
        r5.printStackTrace(new PrintWriter(new C2409qJ(r10)));     // Catch: Exception -> L14
        r10.flush();     // Catch: Exception -> L14
        return r3.toString();
    L14:
        return r4;
    }

    public static boolean A08(C2407qH r4) {
        String middle = r4.A02();
        if (middle != null) goto L6;
        return false;
    L6:
        if (A0A(middle) == false) goto L8;
        return true;
    L8:
        Iterator<String> r3 = r4.A01().iterator();
    L10:
        if (r3.hasNext() == false) goto L14;
        if (A0A(r3.next()) == false) goto L10;
        return true;
    L14:
        Iterator<String> r5 = r4.A00().iterator();
    L16:
        if (r5.hasNext() == false) goto L20;
        if (A0A(r5.next()) == false) goto L16;
        return true;
    L20:
        return false;
    }

    public static /* synthetic */ boolean A09(C2407qH r3) {
        return A08(r3);
    }

    public static boolean A0A(String r3) {
        return r3.contains(A02(43, 16, 62));
    }

    public static /* synthetic */ boolean A0B(String r3) {
        return A0A(r3);
    }
}
