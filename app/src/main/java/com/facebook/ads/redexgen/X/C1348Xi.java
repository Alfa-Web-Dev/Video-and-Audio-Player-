package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.os.Build;
import java.io.IOException;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1348Xi {

    @Nullable
    public static Boolean A00;
    public static byte[] A01;
    public static String[] A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A02[7].length() == 10) goto L9;
        A02[4] = "WWz9zUhHie5KzcqaHj0gFq9CVY8U4TXe";
        r7[r8] = (byte) ((r3 - r6) - 116);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{13, 40, 48, 51, 44, 43, -25, 59, 54, -25, 46, 44, 59, -25, 52, 44, 43, 48, 40, -25, 10, 54, 43, 44, 42, -41, -12, 1, -2, -44, 7, -2, -28, 3, -8, -5, 72, 55, 64, 54, 65, 68, 0, 69, 55, 53, -1, 51, 59, 56, 68, 53, -1, 70, 68, 51, 64, 69, 56, 55, 68, -1, 68, 55, 67, 71, 55, 69, 70, 0, 72, 51, 62, 71, 55, -9, -22, -27, -26, -16, -80, -30, -9, -28};
    }

    static {
        A02 = new String[]{"COJT3Ht5GS5DviuoQsY0eUjzIwjorJIa", "KBA3B2vQrMkk1T1ECRHKppGaISS58FLJ", "DIJhqJXHzKoFbLNtnMpoR0mawG1sdcrM", "lXYWj0HqmpfQw5Mbf3kCyocur4fqj8yL", "rF2cAXGN7HDl9dO17vXNMVr3RxlU43pT", "u8sd7ZPm9Uy5FNhmSi9D1hMnSmIC4d5Q", "KrEnRbZlUfY6oyVBQsCbDMbOJFxUCI6c", "6z"};
        A01();
        A00 = null;
    }

    public static boolean A02() {
        if (A00 != null) goto L5;
        A00 = false;
    L15:
        e = move-exception;
        YF.A02(A00(25, 11, 27), A00(0, 25, 83), e);
    L17:
        boolean r3 = A00.booleanValue();
        String[] r4 = A02;
        String r5 = r4[0];
        String r6 = r4[6];
        if (r5.charAt(16) != r6.charAt(16)) goto L20;
        String[] r7 = A02;
        r7[2] = "X45FL7aCy4osP7eSkysCa9E9ZIVY3fmt";
        r7[3] = "vFq4yMjCczUZK27q7zxp8BZbnmEfjH6e";
        return r3;
    L20:
        throw new RuntimeException();
    L8:
        if (Build.VERSION.SDK_INT < 31) goto L17;
        MediaCodec r8 = MediaCodec.createDecoderByType(A00(75, 9, 13));     // Catch: IOException -> L15
        A00 = Boolean.valueOf(r8.getSupportedVendorParameters().contains(A00(36, 39, 94)));     // Catch: Throwable -> L12
        r8.release();     // Catch: IOException -> L15
        goto L17
    L12:
        th = move-exception;
        r8.release();     // Catch: IOException -> L15
        throw th;     // Catch: IOException -> L15
    L5:
        return A00.booleanValue();
    }

    public static boolean A03(int r3, int r4) {
        if (r3 < 480) goto L11;
        if (r4 < 480) goto L11;
        if (r3 > 3840) goto L11;
        if (r4 > 2160) goto L11;
        return true;
    L11:
        return false;
    }
}
