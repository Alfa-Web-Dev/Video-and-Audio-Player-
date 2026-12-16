package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class ZA {
    public static byte[] A00;
    public static String[] A01;
    public static final int[] A02 = null;
    public static final int[] A03 = null;
    public static final int[] A04 = null;
    public static final int[] A05 = null;
    public static final int[] A06 = null;
    public static final int[] A07 = null;
    public static final String[] A08 = null;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 69);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{-21, -1, -18, -13, -7, -71, -9, -6, -17, -15, -35, -15, -32, -27, -21, -85, -23, -20, -31, -29, -87, -56, -83, -76, -56, -73, -68, -62, -126, -64, -61, -72, -70, -128, -97, -123};
    }

    static {
        A01 = new String[]{"REXdgQyfN8K2", "jZv5gDNyIP4NmQkuTkGxaa3Uz7VAicPa", "qumYO81heERej7", "RzOWJ2I2a28CgfW0aJf9LKAspnVDDF3N", "anaX8lyWWDLfxvWcx", "atBIg4LOFdzuCjJQI", "3TwRo3EPYyOgwxlZoixvJf", "LtHqRvcrNEs63EuEYuOQH"};
        A05();
        A08 = new String[]{A04(10, 13, 55), A04(23, 13, 14), A04(0, 10, 69)};
        A07 = new int[]{44100, OpusUtil.SAMPLE_RATE, 32000};
        A02 = new int[]{32000, 64000, 96000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};
        A06 = new int[]{32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000, 176000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};
        A03 = new int[]{32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};
        A04 = new int[]{32000, MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};
        A05 = new int[]{8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000};
    }

    public static int A00(int r10) {
        if (A06(r10) == true) goto L5;
        return -1;
    L5:
        int r7 = (r10 >>> 19) & 3;
        if (r7 != 1) goto L8;
        return -1;
    L8:
        int layer = (r10 >>> 17) & 3;
        if (layer != 0) goto L11;
        return -1;
    L11:
        int bitrate = (r10 >>> 12) & 15;
        if (bitrate == 0) goto L14;
        if (bitrate == 15) goto L14;
        int r3 = (r10 >>> 10) & 3;
        if (r3 != 3) goto L18;
        return -1;
    L18:
        int r4 = A07[r3];
        if (r7 != 2) goto L28;
        r4 = r4 / 2;
    L21:
        int r11 = (r10 >>> 9) & 1;
        if (layer != 3) goto L30;
        if (r7 != 3) goto L27;
        int version = bitrate - 1;
        int version2 = A02[version];
    L26:
        return (((version2 * 12) / r4) + r11) * 4;
    L27:
        int version3 = bitrate - 1;
        version2 = A06[version3];
        goto L26
    L30:
        if (r7 != 3) goto L39;
        if (layer != 2) goto L36;
        int version4 = bitrate - 1;
        int samplingRate = A03[version4];
    L33:
        if (r7 != 3) goto L40;
        int version5 = samplingRate * IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
        return (version5 / r4) + r11;
    L40:
        if (layer != 1) goto L44;
        int version6 = 72;
    L43:
        return ((version6 * samplingRate) / r4) + r11;
    L44:
        version6 = IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
        goto L43
    L36:
        int[] r9 = A04;
        int padding = bitrate - 1;
        int samplingRate2 = A01[1].charAt(3);
        if (samplingRate2 == 80) goto L46;
        String[] r5 = A01;
        r5[4] = "26EO3q6izvhU6pTqY";
        r5[5] = "BtgZYgs6NCmG30OOA";
        samplingRate = r9[padding];
        goto L33
    L46:
        throw new RuntimeException();
    L39:
        int version7 = bitrate - 1;
        samplingRate = A05[version7];
        goto L33
    L28:
        if (r7 != 0) goto L21;
        r4 = r4 / 4;
    L14:
        return -1;
    }

    public static int A01(int r7) {
        if (A06(r7) == true) goto L5;
        return -1;
    L5:
        int r5 = (r7 >>> 19) & 3;
        if (r5 != 1) goto L8;
        return -1;
    L8:
        int layer = (r7 >>> 17) & 3;
        if (layer != 0) goto L11;
        return -1;
    L11:
        int r3 = (r7 >>> 12) & 15;
        int version = r7 >>> 10;
        int version2 = version & 3;
        if (r3 == 0) goto L15;
        if (r3 == 15) goto L15;
        if (version2 == 3) goto L15;
        int layer2 = A02(r5, layer);
        String[] r4 = A01;
        String r6 = r4[0];
        String r8 = r4[7];
        int r9 = r6.length();
        int version3 = r8.length();
        if (r9 == version3) goto L21;
        String[] r10 = A01;
        r10[0] = "Zesk7NIJQTHx";
        r10[7] = "LIvxfY0UDFK1BhCv6i1Jn";
        return layer2;
    L21:
        throw new RuntimeException();
    L15:
        return -1;
    }

    public static int A02(int r3, int r4) {
        switch(r4) {
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        return RendererCapabilities.DECODER_SUPPORT_MASK;
    L8:
        return 1152;
    L5:
        throw new IllegalArgumentException();
    L10:
        if (r3 != 3) goto L12;
        return 1152;
    L12:
        return 576;
    }

    public static /* synthetic */ int A03(int r3, int r4) {
        return A02(r3, r4);
    }

    public static boolean A06(int r3) {
        if ((r3 & (-2097152)) != (-2097152)) goto L6;
        return true;
    L6:
        return false;
    }

    public static /* synthetic */ boolean A07(int r3) {
        return A06(r3);
    }

    public static /* synthetic */ int[] A08() {
        return A07;
    }

    public static /* synthetic */ int[] A09() {
        return A02;
    }

    public static /* synthetic */ int[] A0A() {
        return A06;
    }

    public static /* synthetic */ int[] A0B() {
        return A03;
    }

    public static /* synthetic */ int[] A0C() {
        return A04;
    }

    public static /* synthetic */ int[] A0D() {
        return A05;
    }

    public static /* synthetic */ String[] A0E() {
        String[] r3 = A08;
        if (A01[1].charAt(3) == 'P') goto L7;
        A01[3] = "bO1TDqrS4ZwK4Pf07wZFi65T1IcYdtbw";
        return r3;
    L7:
        throw new RuntimeException();
    }
}
