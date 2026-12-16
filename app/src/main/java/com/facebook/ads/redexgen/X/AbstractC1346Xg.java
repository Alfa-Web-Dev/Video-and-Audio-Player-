package com.facebook.ads.redexgen.X;

import android.media.MediaFormat;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Random;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1346Xg {
    public static String A00;
    public static String A01;
    public static byte[] A02;
    public static String[] A03;
    public static final Random A04 = null;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A03[2].length() != 17) goto L6;
        String[] r9 = A03;
        r9[5] = "tRipBKfLxfcOAbp5jY85J69CUK5P6qug";
        r9[6] = "XS93st5xmSZCDsoFoWroRwEKvJDMxisd";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 86);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A02 = new byte[]{-17, 10, 18, 21, 14, 13, -55, 29, 24, -55, 27, 14, 29, 27, 18, 14, 31, 14, -55, -10, 14, 13, 18, 10, -17, 24, 27, 22, 10, 29, -7, 22, 35, 32, -10, 41, 32, 6, 37, 26, 29, -39, -5, -8, 1, 2, -74, -36, -3, -22, -3, -2, -4, -77, -59, -44, -128, -95, -87, -128, -90, -78, -93, -128, -79, -90, -92, -128, -52, -59, -42, -59, -52, -128, -44, -49, -128, -123, -60, 7, 25, 40, -44, -11, -3, -44, -6, 6, -9, -44, 38, 25, 37, 41, 25, 39, 40, -44, 40, 35, -44, -27, -65, -47, -32, -116, -83, -75, -116, -78, -66, -81, -116, -30, -43, -48, -47, -37, -116, -48, -31, -34, -51, -32, -43, -37, -38, -116, -32, -37, -116, -111, -48, 47, 44, 48, 46, 47, 59, -18, -29, -25, -33, -23, -17, -18, -39, -18, -20, -13, -29, -24, -31, -39, -18, -23, -39, -32, -29, -24, -34, -39, -19, -33, -31, -25, -33, -24, -18, -39, -29, -24, -39, -23, -29, -26, 44, 27, 36, 26, 37, 40, -28, 41, 27, 25, -29, 23, 31, 28, 40, 25, -29, 42, 40, 23, 36, 41, 28, 27, 40, -29, 40, 27, 39, 43, 27, 41, 42, -28, 44, 23, 34, 43, 27, 58, 41, 50, 40, 51, 54, -14, 55, 41, 39, -15, 37, 45, 42, 54, 39, -15, 58, 45, 40, 41, 51, -15, 40, 57, 54, 37, 56, 45, 51, 50, -14, 58, 37, 48, 57, 41, -24, -41, -32, -42, -31, -28, -96, -27, -41, -43, -97, -45, -37, -40, -28, -43, -97, -24, -37, -42, -41, -31, -97, -29, -40, -42, -97, -34, -41, -24, -41, -34, -96, -24, -45, -34, -25, -41, 55, 41, 36, 52, 40};
    }

    static {
        A03 = new String[]{"xp5Wj", "GehrftXkjUqldHyaKWqhVP0RoL5s97Vx", "6euHN6uZlwkrSLcvG", "8KRH2FVHutNKERp7KTStOWFeAEA2hq7i", "EyttUuimKFSVW81nRtergFMTXOzaUkeq", "sj5BhB81HTTwpSzD0mo0UW5uRhldLlnD", "z8sSMx2S87HDSgU1L3ZYQbYVAy6K9dLe", "lnZDHYOkr1x0AKfoPwqOSemY99EERDSn"};
        A02();
        A00 = A01(41, 12, 51);
        A01 = A01(139, 37, 36);
        A04 = new Random();
    }

    public static int A00(int r3, int r4) {
        if (r4 == 0) goto L6;
        return (int) (((Math.pow(2.0d, r3 - 1) * ((double) r4)) * 1000.0d) + ((double) A04.nextInt(2000)));
    L6:
        return (int) Math.min((((long) (r3 - 1)) * 1000) + 500, 5000);
    }

    public static void A03(XK r6, MediaFormat r7) {
        String r3 = A01(30, 11, 91);
        if (r6.A01 == true) goto L21;
        return;
    L21:
    L18:
        e = move-exception;
        YF.A02(r3, A01(0, 30, 83), e);
        return;
    L6:
        if (C1348Xi.A02() == true) goto L8;
        return;
    L8:
        if (r6.A0V == true) goto L10;
    L12:
        long videoDurationUs = r6.A00;     // Catch: ClassCastException -> L16 Throwable -> L18
        if (videoDurationUs <= 0) goto L15;
        r7.setLong(A01(215, 37, 110), videoDurationUs);     // Catch: ClassCastException -> L16 Throwable -> L18
        YF.A01(r3, A01(102, 31, 22), Long.valueOf(videoDurationUs));     // Catch: ClassCastException -> L16 Throwable -> L18
    L15:
        r7.setInteger(A01(MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3, 38, 28), r6.A02);     // Catch: ClassCastException -> L16 Throwable -> L18
        YF.A01(r3, A01(53, 26, 10), Integer.valueOf(r6.A02));     // Catch: ClassCastException -> L16 Throwable -> L18
        r7.setInteger(A01(WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 39, 96), 1);     // Catch: ClassCastException -> L16 Throwable -> L18
        YF.A00(r3, A01(79, 23, 94));     // Catch: ClassCastException -> L16 Throwable -> L18
        return;
    L10:
        if (C1348Xi.A03(r7.getInteger(A01(290, 5, 106)), r7.getInteger(A01(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 6, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE))) == true) goto L12;
    }

    public static boolean A04(XK r3, int r4, int r5, int r6, int r7) {
        if (r3.A01 == true) goto L5;
    L10:
        return false;
    L5:
        if (r3.A0V == false) goto L10;
        if (C1348Xi.A03(r4, r5) == C1348Xi.A03(r6, r7)) goto L10;
        return true;
    }
}
