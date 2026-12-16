package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class MpegAudioUtil {
    private static final int[] BITRATE_V1_L1 = null;
    private static final int[] BITRATE_V1_L2 = null;
    private static final int[] BITRATE_V1_L3 = null;
    private static final int[] BITRATE_V2 = null;
    private static final int[] BITRATE_V2_L1 = null;
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    public static final int MAX_RATE_BYTES_PER_SECOND = 40000;
    private static final String[] MIME_TYPE_BY_LAYER = null;
    private static final int SAMPLES_PER_FRAME_L1 = 384;
    private static final int SAMPLES_PER_FRAME_L2 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V1 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V2 = 576;
    private static final int[] SAMPLING_RATE_V1 = null;

    public static final class Header {
        public int bitrate;
        public int channels;
        public int frameSize;

        @Nullable
        public String mimeType;
        public int sampleRate;
        public int samplesPerFrame;
        public int version;

        public Header() {
        }

        public boolean setForHeaderData(int r9) {
            if (MpegAudioUtil.access$000(r9) == true) goto L5;
            return false;
        L5:
            int r3 = (r9 >>> 19) & 3;
            if (r3 != 1) goto L8;
            return false;
        L8:
            int r4 = (r9 >>> 17) & 3;
            if (r4 != 0) goto L11;
            return false;
        L11:
            int r5 = (r9 >>> 12) & 15;
            if (r5 == 0) goto L44;
            if (r5 == 15) goto L44;
            int r6 = (r9 >>> 10) & 3;
            if (r6 != 3) goto L18;
            return false;
        L18:
            this.version = r3;
            this.mimeType = MpegAudioUtil.access$100()[3 - r4];
            int r7 = MpegAudioUtil.access$200()[r6];
            this.sampleRate = r7;
            int r8 = 2;
            if (r3 != 2) goto L21;
            this.sampleRate = r7 / 2;
        L23:
            int r10 = (r9 >>> 9) & 1;
            this.samplesPerFrame = MpegAudioUtil.access$300(r3, r4);
            if (r4 != 3) goto L29;
            if (r3 != 3) goto L27;
            int r11 = MpegAudioUtil.access$400()[r5 - 1];
        L28:
            this.bitrate = r11;
            this.frameSize = (((r11 * 12) / this.sampleRate) + r10) * 4;
        L40:
            if (((r9 >> 6) & 3) != 3) goto L42;
            r8 = 1;
        L42:
            this.channels = r8;
            return true;
        L27:
            r11 = MpegAudioUtil.access$500()[r5 - 1];
            goto L28
        L29:
            int r12 = IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
            if (r3 != 3) goto L35;
            if (r4 != 2) goto L33;
            int r13 = MpegAudioUtil.access$600()[r5 - 1];
        L34:
            this.bitrate = r13;
            this.frameSize = ((r13 * IjkMediaMeta.FF_PROFILE_H264_HIGH_444) / this.sampleRate) + r10;
            goto L40
        L33:
            r13 = MpegAudioUtil.access$700()[r5 - 1];
            goto L34
        L35:
            int r14 = MpegAudioUtil.access$800()[r5 - 1];
            this.bitrate = r14;
            if (r4 != 1) goto L38;
            r12 = 72;
        L38:
            this.frameSize = ((r12 * r14) / this.sampleRate) + r10;
            goto L40
        L21:
            if (r3 != 0) goto L23;
            this.sampleRate = r7 / 4;
        L44:
            return false;
        }

        public Header(Header r3) {
            this.version = r3.version;
            this.mimeType = r3.mimeType;
            this.frameSize = r3.frameSize;
            this.sampleRate = r3.sampleRate;
            this.channels = r3.channels;
            this.bitrate = r3.bitrate;
            this.samplesPerFrame = r3.samplesPerFrame;
        }
    }

    static {
        MIME_TYPE_BY_LAYER = new String[]{"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
        SAMPLING_RATE_V1 = new int[]{44100, OpusUtil.SAMPLE_RATE, 32000};
        BITRATE_V1_L1 = new int[]{32000, 64000, 96000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};
        BITRATE_V2_L1 = new int[]{32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000, 176000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};
        BITRATE_V1_L2 = new int[]{32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};
        BITRATE_V1_L3 = new int[]{32000, MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};
        BITRATE_V2 = new int[]{8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000};
    }

    private MpegAudioUtil() {
    }

    static /* synthetic */ boolean access$000(int r3) {
        return isMagicPresent(r3);
    }

    static /* synthetic */ String[] access$100() {
        return MIME_TYPE_BY_LAYER;
    }

    static /* synthetic */ int[] access$200() {
        return SAMPLING_RATE_V1;
    }

    static /* synthetic */ int access$300(int r3, int r4) {
        return getFrameSizeInSamples(r3, r4);
    }

    static /* synthetic */ int[] access$400() {
        return BITRATE_V1_L1;
    }

    static /* synthetic */ int[] access$500() {
        return BITRATE_V2_L1;
    }

    static /* synthetic */ int[] access$600() {
        return BITRATE_V1_L2;
    }

    static /* synthetic */ int[] access$700() {
        return BITRATE_V1_L3;
    }

    static /* synthetic */ int[] access$800() {
        return BITRATE_V2;
    }

    public static int getFrameSize(int r7) {
        if (isMagicPresent(r7) == true) goto L5;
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
        return (((r10 * 12) / r8) + r9) * 4;
    L27:
        r10 = BITRATE_V2_L1[r5 - 1];
        goto L29
    L30:
        if (r3 != 3) goto L34;
        if (r4 != 2) goto L33;
        int r11 = BITRATE_V1_L2[r5 - 1];
    L35:
        int r12 = IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
        if (r3 == 3) goto L38;
        if (r4 != 1) goto L42;
        r12 = 72;
    L42:
        return ((r12 * r11) / r8) + r9;
    L38:
        return ((r11 * IjkMediaMeta.FF_PROFILE_H264_HIGH_444) / r8) + r9;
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

    private static int getFrameSizeInSamples(int r3, int r4) {
        if (r4 != 1) goto L5;
        if (r3 != 3) goto L14;
        return 1152;
    L14:
        return SAMPLES_PER_FRAME_L3_V2;
    L5:
        if (r4 == 2) goto L11;
        if (r4 != 3) goto L10;
        return 384;
    L10:
        throw new IllegalArgumentException();
    L11:
        return 1152;
    }

    private static boolean isMagicPresent(int r3) {
        if ((r3 & (-2097152)) != (-2097152)) goto L6;
        return true;
    L6:
        return false;
    }

    public static int parseMpegAudioFrameSampleCount(int r6) {
        if (isMagicPresent(r6) == true) goto L5;
        return -1;
    L5:
        int r3 = (r6 >>> 19) & 3;
        if (r3 != 1) goto L8;
        return -1;
    L8:
        int r4 = (r6 >>> 17) & 3;
        if (r4 != 0) goto L11;
        return -1;
    L11:
        int r5 = (r6 >>> 12) & 15;
        int r7 = (r6 >>> 10) & 3;
        if (r5 == 0) goto L18;
        if (r5 == 15) goto L18;
        if (r7 == 3) goto L18;
        return getFrameSizeInSamples(r3, r4);
    L18:
        return -1;
    }
}
