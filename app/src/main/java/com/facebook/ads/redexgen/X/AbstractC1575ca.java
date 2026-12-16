package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1575ca {
    public static byte[] A00;
    public static final Pattern A01 = null;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 104);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{12, 25, 43, 94, 86, 75, 73, 90, 75, 74, 6, 61, 43, 40, 60, 58, 58, 20, 6, 45, 85, 90, 6, -2, 19, 32, 17, 19, 28, 34, 15, 21, 19, 33, -50, 27, 35, 33, 34, -50, 19, 28, 18, -50, 37, 23, 34, 22, -50, -45, -11, -29, -32, -12, -14, -14, 5, -41, -54, -70, -69, -64, -79, -108, -57, -116, 117, -55, -102, -106, -107, -85, -112};
    }

    static {
        A03();
        A01 = Pattern.compile(A02(58, 15, 4));
    }

    public static float A00(String r3) throws NumberFormatException {
        if (r3.endsWith(A02(0, 1, 127)) == false) goto L7;
        return Float.parseFloat(r3.substring(0, r3.length() - 1)) / 100.0f;
    L7:
        throw new NumberFormatException(A02(23, 27, 70));
    }

    public static long A01(String r10) throws NumberFormatException {
        long r8 = 0;
        String[] r6 = N1.A1P(r10, A02(56, 2, 65));
        int r7 = 0;
        String[] r5 = N1.A1O(r6[0], A02(1, 1, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        int r4 = r5.length;
    L3:
        if (r7 >= r4) goto L5;
        long value = Long.parseLong(r5[r7]);
        r8 = (60 * r8) + value;
        r7 = r7 + 1;
        goto L3
    L5:
        long r9 = r8 * 1000;
        if (r6.length != 2) goto L9;
        long value2 = Long.parseLong(r6[1]);
        r9 = r9 + value2;
    L9:
        return 1000 * r9;
    }

    public static void A04(C1084Mk r4) throws L9 {
        int r3 = r4.A09();
        if (A05(r4) == false) goto L5;
        return;
    L5:
        r4.A0f(r3);
        throw L9.A01(A02(2, 21, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE) + r4.A0T(), null);
    }

    public static boolean A05(C1084Mk r3) {
        String r4 = r3.A0T();
        if (r4 == null) goto L8;
        String line = A02(50, 6, 54);
        if (r4.startsWith(line) == false) goto L8;
        return true;
    L8:
        return false;
    }
}
