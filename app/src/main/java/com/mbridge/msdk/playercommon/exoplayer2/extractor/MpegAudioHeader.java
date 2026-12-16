package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.muxer.WebmConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.vungle.ads.internal.protos.Sdk;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public final class MpegAudioHeader {
    private static final int[] BITRATE_V1_L1 = null;
    private static final int[] BITRATE_V1_L2 = null;
    private static final int[] BITRATE_V1_L3 = null;
    private static final int[] BITRATE_V2 = null;
    private static final int[] BITRATE_V2_L1 = null;
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    private static final String[] MIME_TYPE_BY_LAYER = null;
    private static final int[] SAMPLING_RATE_V1 = null;
    public int bitrate;
    public int channels;
    public int frameSize;
    public String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;

    static {
        MIME_TYPE_BY_LAYER = new String[]{"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
        SAMPLING_RATE_V1 = new int[]{44100, OpusUtil.SAMPLE_RATE, 32000};
        BITRATE_V1_L1 = new int[]{32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, RendererCapabilities.DECODER_SUPPORT_MASK, 416, 448};
        BITRATE_V2_L1 = new int[]{32, 48, 56, 64, 80, 96, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 128, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 160, WebmConstants.MkvEbmlElement.PIXEL_WIDTH, 192, 224, 256};
        BITRATE_V1_L2 = new int[]{32, 48, 56, 64, 80, 96, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 128, 160, 192, 224, 256, 320, RendererCapabilities.DECODER_SUPPORT_MASK};
        BITRATE_V1_L3 = new int[]{32, 40, 48, 56, 64, 80, 96, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 128, 160, 192, 224, 256, 320};
        BITRATE_V2 = new int[]{8, 16, 24, 32, 40, 48, 56, 64, 80, 96, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 128, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 160};
    }

    public MpegAudioHeader() {
    }

    public static int getFrameSize(int r7) {
        if ((r7 & (-2097152)) == (-2097152)) goto L5;
        return -1;
    L5:
        int r3 = (r7 >>> 19) & 3;
        if (r3 != 1) goto L8;
        return -1;
    L8:
        int r4 = (r7 >>> 17) & 3;
        if (r4 != 0) goto L11;
        return -1;
    L11:
        int r5 = (r7 >>> 12) & 15;
        if (r5 == 0) goto L43;
        if (r5 == 15) goto L43;
        int r6 = (r7 >>> 10) & 3;
        if (r6 != 3) goto L18;
        return -1;
    L18:
        int r8 = SAMPLING_RATE_V1[r6];
        if (r3 != 2) goto L21;
        r8 = r8 / 2;
    L23:
        int r9 = (r7 >>> 9) & 1;
        if (r4 != 3) goto L30;
        if (r3 != 3) goto L27;
        int r10 = BITRATE_V1_L1[r5 - 1];
    L29:
        return (((r10 * 12000) / r8) + r9) * 4;
    L27:
        r10 = BITRATE_V2_L1[r5 - 1];
        goto L29
    L30:
        if (r3 != 3) goto L34;
        if (r4 != 2) goto L33;
        int r11 = BITRATE_V1_L2[r5 - 1];
    L35:
        int r12 = 144000;
        if (r3 == 3) goto L38;
        if (r4 != 1) goto L42;
        r12 = DefaultOggSeeker.MATCH_RANGE;
    L42:
        return ((r12 * r11) / r8) + r9;
    L38:
        return ((r11 * 144000) / r8) + r9;
    L33:
        r11 = BITRATE_V1_L3[r5 - 1];
        goto L35
    L34:
        r11 = BITRATE_V2[r5 - 1];
        goto L35
    L21:
        if (r3 != 0) goto L23;
        r8 = r8 / 4;
    L43:
        return -1;
    }

    public static boolean populateHeader(int r11, MpegAudioHeader r12) {
        if ((r11 & (-2097152)) == (-2097152)) goto L5;
        return false;
    L5:
        int r4 = (r11 >>> 19) & 3;
        if (r4 != 1) goto L8;
        return false;
    L8:
        int r3 = (r11 >>> 17) & 3;
        if (r3 != 0) goto L11;
        return false;
    L11:
        int r5 = (r11 >>> 12) & 15;
        if (r5 == 0) goto L48;
        if (r5 == 15) goto L48;
        int r6 = (r11 >>> 10) & 3;
        if (r6 != 3) goto L18;
        return false;
    L18:
        int r7 = SAMPLING_RATE_V1[r6];
        int r8 = 2;
        if (r4 != 2) goto L22;
        r7 = r7 / 2;
    L21:
        int r9 = r7;
        int r10 = (r11 >>> 9) & 1;
        if (r3 != 3) goto L30;
        if (r4 != 3) goto L28;
        int r13 = BITRATE_V1_L1[r5 - 1];
    L29:
        int r14 = (((r13 * 12000) / r9) + r10) * 4;
        int r15 = 384;
    L43:
        String r16 = MIME_TYPE_BY_LAYER[3 - r3];
        if (((r11 >> 6) & 3) != 3) goto L46;
        r8 = 1;
    L46:
        r12.setValues(r4, r16, r14, r9, r8, r13 * 1000, r15);
        return true;
    L28:
        r13 = BITRATE_V2_L1[r5 - 1];
        goto L29
    L30:
        int r17 = 144000;
        int r18 = 1152;
        if (r4 != 3) goto L37;
        if (r3 != 2) goto L34;
        r13 = BITRATE_V1_L2[r5 - 1];
    L35:
        int r19 = (144000 * r13) / r9;
    L36:
        r14 = r19 + r10;
        r15 = r18;
        goto L43
    L34:
        r13 = BITRATE_V1_L3[r5 - 1];
        goto L35
    L37:
        r13 = BITRATE_V2[r5 - 1];
        if (r3 != 1) goto L40;
        r18 = 576;
    L40:
        if (r3 != 1) goto L42;
        r17 = DefaultOggSeeker.MATCH_RANGE;
    L42:
        r19 = (r17 * r13) / r9;
        goto L36
    L22:
        if (r4 != 0) goto L21;
        r7 = r7 / 4;
    L48:
        return false;
    }

    private void setValues(int r3, String r4, int r5, int r6, int r7, int r8, int r9) {
        this.version = r3;
        this.mimeType = r4;
        this.frameSize = r5;
        this.sampleRate = r6;
        this.channels = r7;
        this.bitrate = r8;
        this.samplesPerFrame = r9;
    }
}
