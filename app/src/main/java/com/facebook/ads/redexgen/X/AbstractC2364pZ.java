package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2364pZ {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[4].length() == 32) goto L11;
        A01[3] = "3CeGKeDXQp3iPDSxma";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 48);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A00 = new byte[]{53, 50, 62, 61, 120, 115, 120, 79, 65, 78, 35, 32, 43, 44};
    }

    static {
        A01 = new String[]{"qlsA4b", "67e9iwzDrWlSyrDJbKSCmibkhy79S6", "PGi2Xb0wv", "J3ucdY8b8p3u3V6sA2PqEAJioQHUL0", "SJ5yf7X3dl1YMLufO1Dqs6IGxXnF", "EpW0UnvJeecOqPtxyPHdBfv9qvjqcM", "7jpxoFlH6T04gMSo5Hymor2x0z0Gqz", "P5sy298PFyff2D1X1NbXkEJYzuYuZ05R"};
        A02();
    }

    public static String A00(float r4) {
        if (A03(r4) == false) goto L11;
        if (A01[5].length() == 12) goto L9;
        A01[2] = "LWaKw2Hdc";
        return A01(10, 4, 42);
    L9:
        throw new RuntimeException();
    L11:
        if (A05(r4) == false) goto L15;
        return A01(0, 4, 52);
    L15:
        if (A04(r4) == false) goto L19;
        return A01(4, 3, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
    L19:
        return A01(7, 3, 75);
    }

    public static boolean A03(float r3) {
        if (r3 > 0.7f) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A04(float r3) {
        if (r3 != 1.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A05(float r3) {
        if (r3 < 1.2f) goto L6;
        return true;
    L6:
        return false;
    }
}
