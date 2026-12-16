package com.facebook.ads.redexgen.X;

import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class YZ {
    public static byte[] A00;
    public static String[] A01;
    public static final int[] A02 = null;
    public static final int[] A03 = null;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 80);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{11, 11, 13, -22, 50, 47, 43, 46, 47, 60, -22, 51, 56, 61, 63, 48, 48, 51, 45, 51, 47, 56, 62, -22, 46, 43, 62, 43, -85, -85, -83, -118, -46, -49, -53, -50, -49, -36, -118, -31, -36, -39, -40, -47, -118, -67, -53, -41, -38, -42, -45, -40, -47, -118, -80, -36, -49, -37, -33, -49, -40, -51, -29, -118, -77, -40, -50, -49, -30, -57, -25, -23, -37, -6, -17, -14, 32, 57, 48, 67, 59, 48, 46, 63, 48, 47, -21, 49, 61, 44, 56, 48, 23, 48, 57, 50, 63, 51, 17, 55, 44, 50, -21, 8, -21, -4, -53, -28, -23, -21, -26, -26, -27, -24, -22, -37, -38, -106, -41, -21, -38, -33, -27, -106, -27, -40, -32, -37, -39, -22, -106, -22, -17, -26, -37, -80, -106, -35, -10, -5, -3, -8, -8, -9, -6, -4, -19, -20, -88, -19, -8, -53, -9, -10, -18, -15, -17, -62, -88, 19, 22, -38, 7, -44, -38, -42, -44};
    }

    static {
        A01 = new String[]{"uuSVMLghs8q9OLJzME4LRyTxKtLJyKZc", "NoL5cUva3x4B6cDjXWxaV85VGb83sEPW", "nQuBJlVWNhkjf38OerZOfq", "APG6v1lFDIL", "mJvX2cdXegXmUgymjOjM2QAD3Wlu", "6gG5W2UkAkKN5YXWl1CUKyDCGHNwtXZi", "hUMEM081Chz4PfFQBxQjMIPVTlP2", "ZMJprWT5QW9amg"};
        A05();
        A03 = new int[]{96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};
        A02 = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static int A00(C1083Mj r3) {
        int r4 = r3.A04(5);
        if (r4 != 31) goto L6;
        int audioObjectType = r3.A04(6);
        return audioObjectType + 32;
    L6:
        return r4;
    }

    public static int A01(C1083Mj r5) throws L9 {
        int r4 = r5.A04(4);
        if (r4 != 15) goto L9;
        if (r5.A01() < 24) goto L14;
        int frequencyIndex = r5.A04(24);
        return frequencyIndex;
    L14:
        throw L9.A01(A04(0, 28, 122), null);
    L9:
        if (r4 >= 13) goto L18;
        int[] r3 = A03;
        String[] r6 = A01;
        String r7 = r6[7];
        String r8 = r6[2];
        int samplingFrequency = r7.length();
        int frequencyIndex2 = r8.length();
        if (samplingFrequency == frequencyIndex2) goto L16;
        A01[6] = "omyqKKWnOV5flqvWibXBjRe2HASB";
        int frequencyIndex3 = r3[r4];
        return frequencyIndex3;
    L16:
        throw new RuntimeException();
    L18:
        throw L9.A01(A04(28, 41, 26), null);
    }

    public static YY A02(C1083Mj r8, boolean r9) throws L9 {
        int r4 = A00(r8);
        int r5 = A01(r8);
        int r6 = r8.A04(4);
        String r3 = A04(WebmConstants.MkvEbmlElement.CHANNELS, 8, 86) + r4;
        if (r4 != 5) goto L5;
    L6:
        r5 = A01(r8);
        r4 = A00(r8);
        if (r4 != 22) goto L9;
        r6 = r8.A04(4);
    L9:
        if (r9 == false) goto L19;
        switch(r4) {
            case 1: goto L13;
            case 2: goto L13;
            case 3: goto L13;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L13;
            case 7: goto L13;
            case 8: goto L12;
            case 9: goto L12;
            case 10: goto L12;
            case 11: goto L12;
            case 12: goto L12;
            case 13: goto L12;
            case 14: goto L12;
            case 15: goto L12;
            case 16: goto L12;
            case 17: goto L13;
            case 18: goto L12;
            case 19: goto L13;
            case 20: goto L13;
            case 21: goto L13;
            case 22: goto L13;
            case 23: goto L13;
            default: goto L12;
        };
    L13:
        A06(r8, r4, r6);
        int sampleRateHz = A01[1].charAt(25);
        if (sampleRateHz != 98) goto L16;
        A01[0] = "GxyC1SXuFebBMxwwM46g60fWrkLQdBoe";
        switch(r4) {
            case 17: goto L23;
            case 18: goto L19;
            case 19: goto L23;
            case 20: goto L23;
            case 21: goto L23;
            case 22: goto L23;
            case 23: goto L23;
            default: goto L19;
        };
    L23:
        int r7 = r8.A04(2);
        if (r7 == 2) goto L31;
        if (r7 != 3) goto L19;
    L31:
        throw L9.A00(A04(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 22, 56) + r7);
    L16:
        throw new RuntimeException();
    L12:
        throw L9.A00(A04(106, 31, 38) + r4);
    L19:
        int channelCount = A02[r6];
        if (channelCount == (-1)) goto L29;
        return new YY(r5, channelCount, r3, null);
    L29:
        throw L9.A01(null, null);
    L5:
        if (r4 != 29) goto L9;
        goto L6
    }

    public static YY A03(byte[] r3) throws L9 {
        return A02(new C1083Mj(r3), false);
    }

    public static void A06(C1083Mj r6, int r7, int r8) {
        boolean frameLengthFlag = r6.A0H();
        if (frameLengthFlag == false) goto L5;
        MV.A07(A04(69, 7, 54), A04(76, 30, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
    L5:
        boolean frameLengthFlag2 = r6.A0H();
        if (frameLengthFlag2 == false) goto L8;
        r6.A09(14);
    L8:
        boolean dependsOnCoreDecoder = r6.A0H();
        if (r8 == 0) goto L33;
        if (r7 == 6) goto L13;
        if (r7 == 20) goto L13;
    L14:
        if (dependsOnCoreDecoder == true) goto L16;
        return;
    L16:
        if (r7 != 22) goto L19;
        r6.A09(16);
    L19:
        if (A01[3].length() != 11) goto L21;
        A01[3] = "dyeqwrnkJvf";
        if (r7 != 17) goto L25;
    L29:
        r6.A09(3);
    L30:
        r6.A09(1);
        return;
    L25:
        if (r7 == 19) goto L29;
        if (r7 == 20) goto L29;
        if (r7 != 23) goto L30;
    L21:
        throw new RuntimeException();
    L13:
        r6.A09(3);
        goto L14
    L33:
        throw new UnsupportedOperationException();
    }

    public static byte[] A07(int r3, int r4, int r5) {
        return new byte[]{(byte) (((r3 << 3) & 248) | ((r4 >> 1) & 7)), (byte) (((r4 << 7) & 128) | ((r5 << 3) & AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL))};
    }
}
