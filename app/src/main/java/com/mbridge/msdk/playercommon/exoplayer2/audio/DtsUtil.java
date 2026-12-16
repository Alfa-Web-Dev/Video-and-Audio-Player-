package com.mbridge.msdk.playercommon.exoplayer2.audio;

import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import androidx.mediarouter.media.MediaRouterJellybean;
import com.google.android.material.internal.ViewUtils;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class DtsUtil {
    private static final int[] CHANNELS_BY_AMODE = null;
    private static final byte FIRST_BYTE_14B_BE = 31;
    private static final byte FIRST_BYTE_14B_LE = -1;
    private static final byte FIRST_BYTE_BE = 127;
    private static final byte FIRST_BYTE_LE = -2;
    private static final int[] SAMPLE_RATE_BY_SFREQ = null;
    private static final int SYNC_VALUE_14B_BE = 536864768;
    private static final int SYNC_VALUE_14B_LE = -14745368;
    private static final int SYNC_VALUE_BE = 2147385345;
    private static final int SYNC_VALUE_LE = -25230976;
    private static final int[] TWICE_BITRATE_KBPS_BY_RATE = null;

    static {
        CHANNELS_BY_AMODE = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        SAMPLE_RATE_BY_SFREQ = new int[]{-1, 8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, OpusUtil.SAMPLE_RATE, -1, -1};
        TWICE_BITRATE_KBPS_BY_RATE = new int[]{64, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 128, 192, 224, 256, RendererCapabilities.DECODER_SUPPORT_MASK, 448, 512, 640, ViewUtils.EDGE_TO_EDGE_FLAGS, MediaRouterJellybean.DEVICE_OUT_BLUETOOTH, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    }

    private DtsUtil() {
    }

    public static int getDtsFrameSize(byte[] r7) {
        boolean r3 = false;
        byte r4 = r7[0];
        if (r4 != (-2)) goto L5;
        int r5 = ((r7[4] & 3) << 12) | ((r7[7] & 255) << 4);
        byte r8 = r7[6];
    L9:
        int r9 = (((r8 & 240) >> 4) | r5) + 1;
    L14:
        if (r3 == true) goto L16;
        return r9;
    L16:
        return (r9 * 16) / 14;
    L5:
        if (r4 != (-1)) goto L7;
        int r6 = ((r7[7] & 3) << 12) | ((r7[6] & 255) << 4);
        byte r10 = r7[9];
    L11:
        r9 = (((r10 & 60) >> 2) | r6) + 1;
        r3 = true;
        goto L14
    L7:
        if (r4 == 31) goto L10;
        r5 = ((r7[5] & 3) << 12) | ((r7[6] & 255) << 4);
        r8 = r7[7];
        goto L9
    L10:
        r6 = ((r7[6] & 3) << 12) | ((r7[7] & 255) << 4);
        r10 = r7[8];
        goto L11
    }

    private static ParsableBitArray getNormalizedFrameHeader(byte[] r5) {
        if (r5[0] == 127) goto L5;
        byte[] r6 = Arrays.copyOf(r5, r5.length);
        if (isLittleEndianFrameHeader(r6) == false) goto L12;
        int r3 = 0;
    L10:
        if (r3 >= (r6.length - 1)) goto L12;
        byte r4 = r6[r3];
        int r7 = r3 + 1;
        r6[r3] = r6[r7];
        r6[r7] = r4;
        r3 = r3 + 2;
    L12:
        ParsableBitArray r8 = new ParsableBitArray(r6);
        if (r6[0] != 31) goto L18;
        ParsableBitArray r9 = new ParsableBitArray(r6);
    L16:
        if (r9.bitsLeft() < 16) goto L18;
        r9.skipBits(2);
        r8.putInt(r9.readBits(14), 14);
    L18:
        r8.reset(r6);
        return r8;
    L5:
        return new ParsableBitArray(r5);
    }

    private static boolean isLittleEndianFrameHeader(byte[] r3) {
        byte r4 = r3[0];
        if (r4 != (-2)) goto L5;
        return true;
    L5:
        if (r4 == (-1)) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean isSyncWord(int r3) {
        if (r3 != SYNC_VALUE_BE) goto L5;
        return true;
    L5:
        if (r3 != SYNC_VALUE_LE) goto L7;
        return true;
    L7:
        if (r3 != SYNC_VALUE_14B_BE) goto L9;
        return true;
    L9:
        if (r3 == SYNC_VALUE_14B_LE) goto L17;
        return false;
    L17:
        return true;
    }

    public static int parseDtsAudioSampleCount(byte[] r6) {
        byte r3 = r6[0];
        if (r3 != (-2)) goto L5;
        int r4 = (r6[5] & 1) << 6;
        byte r7 = r6[4];
    L9:
        int r8 = r7 & 252;
    L16:
        return (((r8 >> 2) | r4) + 1) * 32;
    L5:
        if (r3 != (-1)) goto L7;
        r4 = (r6[4] & 7) << 4;
        byte r9 = r6[7];
    L12:
        r8 = r9 & 60;
        goto L16
    L7:
        if (r3 == 31) goto L11;
        r4 = (r6[4] & 1) << 6;
        r7 = r6[5];
        goto L9
    L11:
        r4 = (r6[5] & 7) << 4;
        r9 = r6[6];
        goto L12
    }

    public static Format parseDtsFormat(byte[] r14, String r15, String r16, DrmInitData r17) {
        ParsableBitArray r18 = getNormalizedFrameHeader(r14);
        r18.skipBits(60);
        int r3 = r18.readBits(6);
        int r4 = CHANNELS_BY_AMODE[r3];
        int r5 = r18.readBits(4);
        int r9 = SAMPLE_RATE_BY_SFREQ[r5];
        int r6 = r18.readBits(5);
        int[] r7 = TWICE_BITRATE_KBPS_BY_RATE;
        if (r6 < r7.length) goto L6;
        int r8 = -1;
    L5:
        int r10 = r8;
        r18.skipBits(10);
        if (r18.readBits(2) <= 0) goto L10;
        int r19 = 1;
    L12:
        return Format.createAudioSampleFormat(r15, "audio/vnd.dts", null, r10, -1, r4 + r19, r9, null, r17, 0, r16);
    L10:
        r19 = 0;
        goto L12
    L6:
        r8 = (r7[r6] * 1000) / 2;
        goto L5
    }

    public static int parseDtsAudioSampleCount(ByteBuffer r3) {
        int r4 = r3.position();
        byte r5 = r3.get(r4);
        if (r5 != (-2)) goto L5;
        int r6 = (r3.get(r4 + 5) & 1) << 6;
        byte r7 = r3.get(r4 + 4);
    L9:
        int r8 = r7 & 252;
    L16:
        return (((r8 >> 2) | r6) + 1) * 32;
    L5:
        if (r5 != (-1)) goto L7;
        r6 = (r3.get(r4 + 4) & 7) << 4;
        byte r9 = r3.get(r4 + 7);
    L12:
        r8 = r9 & 60;
        goto L16
    L7:
        if (r5 == 31) goto L11;
        r6 = (r3.get(r4 + 4) & 1) << 6;
        r7 = r3.get(r4 + 5);
        goto L9
    L11:
        r6 = (r3.get(r4 + 5) & 7) << 4;
        r9 = r3.get(r4 + 6);
        goto L12
    }
}
