package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import androidx.mediarouter.media.MediaRouterJellybean;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import com.google.android.material.internal.ViewUtils;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.jaudiotagger.audio.mp3.MPEGFrameHeader;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1383Yt {
    public static byte[] A00;
    public static String[] A01;
    public static final int[] A02 = null;
    public static final int[] A03 = null;
    public static final int[] A04 = null;

    public static String A05(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 26;
        if (A01[4].charAt(15) != 'X') goto L8;
        A01[4] = "AJoXbhRQuybif1WXqT0ioUQAqPv2Quyv";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A06() {
        A00 = new byte[]{-70, -50, -67, -62, -56, -120, -49, -57, -67, -121, -67, -51, -52};
    }

    static {
        A01 = new String[]{"XD1VVcqNSBFJbwW6eHZsmBMHnupZn01K", "N1oSAR1IK", "3lVSFIQXYXjEQOPdqX0UeKbtKj53aBPQ", "aHeQsfUZHyw0JkmIGhjZxkVg5EpF", "gRNVicHale59LaAXZrmmSJnj5ElYjvrb", "a7fW6ld7vJRE7ntXdjWzxUPW8W6dKgcq", "BA3H9nXCXT8w4D4Bib1SSz39xArljIew", "zOC5JwQQuoKAyO9HRsx"};
        A06();
        A02 = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        A03 = new int[]{-1, 8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, OpusUtil.SAMPLE_RATE, -1, -1};
        A04 = new int[]{64, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 128, 192, 224, 256, RendererCapabilities.DECODER_SUPPORT_MASK, 448, 512, 640, ViewUtils.EDGE_TO_EDGE_FLAGS, MediaRouterJellybean.DEVICE_OUT_BLUETOOTH, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    }

    public static int A00(ByteBuffer r3) {
        int r4 = r3.position();
        int position = r3.get(r4);
        switch(position) {
            case -2: goto L11;
            case -1: goto L10;
            case 31: goto L9;
            default: goto L4;
        };
    L4:
        int position2 = r4 + 4;
        int r5 = (r3.get(position2) & 1) << 6;
        int position3 = r4 + 5;
        int nblks = r5 | ((r3.get(position3) & MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3) >> 2);
    L5:
        int r6 = nblks + 1;
        String[] r7 = A01;
        String r8 = r7[0];
        String r9 = r7[6];
        int nblks2 = r8.charAt(13);
        int position4 = r9.charAt(13);
        if (nblks2 == position4) goto L13;
        String[] r10 = A01;
        r10[0] = "0PGqiVran1cRjQqCheO3Ah5n2J7tLg40";
        r10[6] = "TkdEi1fiF4is4vTW1kKg89pxvAF4cNNG";
        int position5 = r6 * 32;
        return position5;
    L13:
        throw new RuntimeException();
    L9:
        int position6 = r4 + 5;
        int r11 = (r3.get(position6) & 7) << 4;
        int position7 = r4 + 6;
        nblks = r11 | ((r3.get(position7) & 60) >> 2);
        goto L5
    L10:
        int position8 = r4 + 4;
        int r12 = (r3.get(position8) & 7) << 4;
        int position9 = r4 + 7;
        nblks = r12 | ((r3.get(position9) & 60) >> 2);
        goto L5
    L11:
        int position10 = r4 + 5;
        int r13 = (r3.get(position10) & 1) << 6;
        int position11 = r4 + 4;
        nblks = r13 | ((r3.get(position11) & MPEGFrameHeader.SYNC_BIT_ANDSAMPING_BYTE3) >> 2);
        goto L5
    }

    public static int A01(byte[] r6) {
        boolean r5 = false;
        switch(r6[0]) {
            case -2: goto L10;
            case -1: goto L9;
            case 31: goto L8;
            default: goto L4;
        };
    L4:
        int r3 = ((((r6[5] & 3) << 12) | ((r6[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4)) | ((r6[7] & 240) >> 4)) + 1;
    L5:
        if (r5 == true) goto L7;
        return r3;
    L7:
        return (r3 * 16) / 14;
    L8:
        r3 = ((((r6[6] & 3) << 12) | ((r6[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4)) | ((r6[8] & 60) >> 2)) + 1;
        r5 = true;
        goto L5
    L9:
        r3 = ((((r6[7] & 3) << 12) | ((r6[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4)) | ((r6[9] & 60) >> 2)) + 1;
        r5 = true;
        goto L5
    L10:
        r3 = ((((r6[4] & 3) << 12) | ((r6[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4)) | ((r6[6] & 240) >> 4)) + 1;
        goto L5
    }

    public static int A02(byte[] r5) {
        switch(r5[0]) {
            case -2: goto L9;
            case -1: goto L8;
            case 31: goto L7;
            default: goto L4;
        };
    L4:
        int r3 = ((r5[4] & 1) << 6) | ((r5[5] & 252) >> 2);
    L5:
        int nblks = r3 + 1;
        return nblks * 32;
    L7:
        r3 = ((r5[5] & 7) << 4) | ((r5[6] & 60) >> 2);
        goto L5
    L8:
        r3 = ((r5[4] & 7) << 4) | ((r5[7] & 60) >> 2);
        goto L5
    L9:
        int nblks2 = r5[5];
        r3 = ((nblks2 & 1) << 6) | ((r5[4] & 252) >> 2);
        goto L5
    }

    public static C1278Uk A03(byte[] r6, String r7, String r8, DrmInitData r9) {
        C1083Mj r3 = A04(r6);
        r3.A09(60);
        int amode = r3.A04(6);
        int bitrate = A02[amode];
        int amode2 = r3.A04(4);
        int rate = A03[amode2];
        int amode3 = r3.A04(5);
        if (amode3 < A04.length) goto L11;
        int r4 = -1;
    L5:
        r3.A09(10);
        int amode4 = r3.A04(2);
        if (amode4 <= 0) goto L10;
        int amode5 = 1;
    L8:
        int bitrate2 = bitrate + amode5;
        return new C1029Ke().A0y(r7).A11(A05(0, 13, 63)).A0a(r4).A0b(bitrate2).A0m(rate).A0u(r9).A10(r8).A14();
    L10:
        amode5 = 0;
        goto L8
    L11:
        r4 = (A04[amode3] * 1000) / 2;
        goto L5
    }

    public static C1083Mj A04(byte[] r6) {
        if (r6[0] == 127) goto L5;
        byte[] r4 = Arrays.copyOf(r6, r6.length);
        if (A08(r4) == false) goto L12;
        int r3 = 0;
    L10:
        if (r3 >= (r4.length - 1)) goto L12;
        byte r5 = r4[r3];
        r4[r3] = r4[r3 + 1];
        r4[r3 + 1] = r5;
        r3 = r3 + 2;
    L12:
        C1083Mj r7 = new C1083Mj(r4);
        if (r4[0] != 31) goto L18;
        C1083Mj r8 = new C1083Mj(r4);
    L16:
        if (r8.A01() < 16) goto L18;
        r8.A09(2);
        r7.A0B(r8.A04(14), 14);
    L18:
        r7.A0D(r4);
        return r7;
    L5:
        return new C1083Mj(r6);
    }

    public static boolean A07(int r3) {
        if (r3 != 2147385345) goto L5;
    L10:
        return true;
    L5:
        if (r3 == (-25230976)) goto L10;
        if (r3 == 536864768) goto L10;
        if (r3 == (-14745368)) goto L10;
        return false;
    }

    public static boolean A08(byte[] r3) {
        if (r3[0] != (-2)) goto L5;
    L6:
        return true;
    L5:
        if (r3[0] == (-1)) goto L6;
        return false;
    }
}
