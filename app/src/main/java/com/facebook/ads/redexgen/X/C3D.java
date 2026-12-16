package com.facebook.ads.redexgen.X;

import androidx.media3.common.PlaybackException;
import com.google.common.math.ElementTypesAreNonnullByDefault;
import com.inmobi.media.core.config.models.AdConfig;
import java.math.RoundingMode;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class C3D {
    public static int[] A00;
    public static byte[] A01;
    public static String[] A02;
    public static final byte[] A03 = null;
    public static final int[] A04 = null;
    public static final int[] A05 = null;
    public static final int[] A06 = null;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A02[1].charAt(28) == '5') goto L11;
        String[] r9 = A02;
        r9[6] = "BDIiZFGi6hgSnKmuGtSqDB6yHVUb97Qx";
        r9[7] = "6in5GNkPaOW1nchr315bnpnxufKtPvky";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) + NetError.ERR_SSL_BAD_RECORD_MAC_ALERT);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        byte[] r3 = {-18, -33, 33, 56, -33, 57, 36, 49, 46};
        String[] r4 = A02;
        String r5 = r4[6];
        String r6 = r4[7];
        if (r5.charAt(12) != r6.charAt(12)) goto L5;
        A02[5] = "lJxR098gmGx4fTGNNjNIxN1tgVh8b";
        A01 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"3UTkfwn6K7hub3oSykDR4YWc4JYZPG6B", "bBZzgUXqdJt0bIhPLXTZPSKPZqrRCxQc", "LN0PxDb", "rv9BRS9egSNnouL6XGxaWxl8aaFKUaGh", "c0VUAQb", "IFPSnDIjLqN07mJ9dnRJCEZ58x", "JBc5EwwssPT7nZDSNoBNSDq4zcJOv5mi", "eMc8QEGJeDPknecFPTmxaVoTObn48C1Z"};
        A02();
        A03 = new byte[]{9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};
        A05 = new int[]{1, 10, 100, 1000, 10000, 100000, PlaybackException.CUSTOM_ERROR_CODE_BASE, 10000000, 100000000, 1000000000};
        A04 = new int[]{3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};
        A06 = new int[]{1, 1, 2, 6, 24, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};
        A00 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};
    }

    public static int A00(int p3, int q3, RoundingMode mode) {
        WZ.A04(mode);
        if (q3 == 0) goto L49;
        int cmpRemToHalfDivisor = p3 / q3;
        int div = q3 * cmpRemToHalfDivisor;
        int signum = p3 - div;
        if (signum != 0) goto L7;
        return cmpRemToHalfDivisor;
    L7:
        boolean r4 = true;
        int r5 = ((p3 ^ q3) >> 31) | 1;
        int[] r3 = C3E.A00;
        int div2 = mode.ordinal();
        switch(r3[div2]) {
            case 1: goto L41;
            case 2: goto L43;
            case 3: goto L38;
            case 4: goto L37;
            case 5: goto L34;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L11;
            default: goto L10;
        };
    L11:
        int rem = Math.abs(signum);
        int div3 = Math.abs(q3);
        int rem2 = rem - (div3 - rem);
        if (rem2 == 0) goto L14;
        if (rem2 > 0) goto L44;
        r4 = false;
    L44:
        if (r4 == true) goto L46;
        return cmpRemToHalfDivisor;
    L46:
        return cmpRemToHalfDivisor + r5;
    L14:
        if (mode == RoundingMode.HALF_UP) goto L44;
        RoundingMode r6 = RoundingMode.HALF_EVEN;
        if (A02[3].charAt(18) != 120) goto L18;
        String[] r7 = A02;
        r7[6] = "AzJBOuukzTnanyKlIQNVu2JNI20j7ONA";
        r7[7] = "HWLYW3FSSeuUnArC75ETIJeUAFyLzkLa";
        if (mode != r6) goto L29;
        int rem3 = 1;
    L22:
        int div4 = cmpRemToHalfDivisor & 1;
        if (div4 == 0) goto L28;
        int div5 = 1;
    L26:
        if ((rem3 & div5) != 0) goto L44;
        r4 = false;
        goto L44
    L28:
        div5 = 0;
        goto L26
    L29:
        rem3 = 0;
        goto L22
    L18:
        throw new RuntimeException();
    L34:
        if (r5 > 0) goto L44;
        r4 = false;
        goto L44
    L37:
        r4 = true;
        goto L44
    L38:
        if (r5 < 0) goto L44;
        r4 = false;
        goto L44
    L41:
        if (signum != 0) goto L47;
    L42:
        C3C.A02(r4);
        goto L43
    L47:
        r4 = false;
    L43:
        r4 = false;
        goto L44
    L10:
        throw new AssertionError();
    L49:
        throw new ArithmeticException(A01(0, 9, 65));
    }
}
