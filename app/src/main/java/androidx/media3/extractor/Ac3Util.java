package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Ac3Util {
    public static final int AC3_MAX_RATE_BYTES_PER_SECOND = 80000;
    private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT = 1536;
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD = null;
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = null;
    private static final int[] CHANNEL_COUNT_BY_ACMOD = null;
    public static final int E_AC3_MAX_RATE_BYTES_PER_SECOND = 768000;
    private static final int[] SAMPLE_RATE_BY_FSCOD = null;
    private static final int[] SAMPLE_RATE_BY_FSCOD2 = null;
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = null;
    public static final int TRUEHD_MAX_RATE_BYTES_PER_SECOND = 3062500;
    public static final int TRUEHD_RECHUNK_SAMPLE_COUNT = 16;
    public static final int TRUEHD_SYNCFRAME_PREFIX_LENGTH = 10;

    /* JADX INFO: renamed from: androidx.media3.extractor.Ac3Util$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class SyncFrameInfo {
        public static final int STREAM_TYPE_TYPE0 = 0;
        public static final int STREAM_TYPE_TYPE1 = 1;
        public static final int STREAM_TYPE_TYPE2 = 2;
        public static final int STREAM_TYPE_UNDEFINED = -1;
        public final int bitrate;
        public final int channelCount;
        public final int frameSize;

        @Nullable
        public final String mimeType;
        public final int sampleCount;
        public final int sampleRate;
        public final int streamType;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface StreamType {
        }

        /* synthetic */ SyncFrameInfo(String r3, int r4, int r5, int r6, int r7, int r8, int r9, AnonymousClass1 r10) {
            this(r3, r4, r5, r6, r7, r8, r9);
        }

        private SyncFrameInfo(@Nullable String r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            this.mimeType = r3;
            this.streamType = r4;
            this.channelCount = r5;
            this.sampleRate = r6;
            this.frameSize = r7;
            this.sampleCount = r8;
            this.bitrate = r9;
        }
    }

    static {
        BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = new int[]{1, 2, 3, 6};
        SAMPLE_RATE_BY_FSCOD = new int[]{OpusUtil.SAMPLE_RATE, 44100, 32000};
        SAMPLE_RATE_BY_FSCOD2 = new int[]{24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};
        CHANNEL_COUNT_BY_ACMOD = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        BITRATE_BY_HALF_FRMSIZECOD = new int[]{32, 40, 48, 56, 64, 80, 96, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 128, 160, 192, 224, 256, 320, RendererCapabilities.DECODER_SUPPORT_MASK, 448, 512, 576, 640};
        SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = new int[]{69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, WebmConstants.MkvEbmlElement.TRACK_ENTRY, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    }

    private Ac3Util() {
    }

    private static int calculateEac3Bitrate(int r3, int r4, int r5) {
        return (r3 * r4) / (r5 * 32);
    }

    public static int findTrueHdSyncframeOffset(ByteBuffer r5) {
        int r3 = r5.position();
        int r4 = r5.limit() - 10;
        int r6 = r3;
    L3:
        if (r6 > r4) goto L9;
        if ((Util.getBigEndianInt(r5, r6 + 4) & (-2)) == (-126718022)) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        return r6 - r3;
    L9:
        return -1;
    }

    private static int getAc3SyncframeSize(int r4, int r5) {
        int r3 = r5 / 2;
        if (r4 < 0) goto L20;
        int[] r6 = SAMPLE_RATE_BY_FSCOD;
        if (r4 >= r6.length) goto L22;
        if (r5 < 0) goto L23;
        int[] r7 = SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1;
        if (r3 >= r7.length) goto L24;
        int r8 = r6[r4];
        if (r8 == 44100) goto L13;
        int r9 = BITRATE_BY_HALF_FRMSIZECOD[r3];
        if (r8 != 32000) goto L19;
        return r9 * 6;
    L19:
        return r9 * 4;
    L13:
        return (r7[r3] + (r5 % 2)) * 2;
    L24:
        return -1;
    L23:
        return -1;
    L22:
        return -1;
    L20:
        return -1;
    }

    public static Format parseAc3AnnexFFormat(ParsableByteArray r5, String r6, @Nullable String r7, @Nullable DrmInitData r8) {
        ParsableBitArray r3 = new ParsableBitArray();
        r3.reset(r5);
        int r4 = r3.readBits(2);
        int r9 = SAMPLE_RATE_BY_FSCOD[r4];
        r3.skipBits(8);
        int r10 = CHANNEL_COUNT_BY_ACMOD[r3.readBits(3)];
        if (r3.readBits(1) == 0) goto L5;
        r10 = r10 + 1;
    L5:
        int r11 = r3.readBits(5);
        int r12 = BITRATE_BY_HALF_FRMSIZECOD[r11] * 1000;
        r3.byteAlign();
        r5.setPosition(r3.getBytePosition());
        return new Format.Builder().setId(r6).setSampleMimeType("audio/ac3").setChannelCount(r10).setSampleRate(r9).setDrmInitData(r8).setLanguage(r7).setAverageBitrate(r12).setPeakBitrate(r12).build();
    }

    public static int parseAc3SyncframeAudioSampleCount(ByteBuffer r3) {
        int r4 = 3;
        if (((r3.get(r3.position() + 5) & 248) >> 3) > 10) goto L5;
        return AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
    L5:
        if (((r3.get(r3.position() + 4) & 192) >> 6) == 3) goto L9;
        r4 = (r3.get(r3.position() + 4) & 48) >> 4;
    L9:
        return BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[r4] * 256;
    }

    public static SyncFrameInfo parseAc3SyncframeInfo(ParsableBitArray r30) {
        int r3 = r30.getPosition();
        r30.skipBits(40);
        if (r30.readBits(5) <= 10) goto L5;
        boolean r4 = true;
    L6:
        r30.setPosition(r3);
        int r5 = -1;
        if (r4 == false) goto L159;
        r30.skipBits(16);
        int r11 = r30.readBits(2);
        if (r11 == 0) goto L15;
        if (r11 == 1) goto L14;
        if (r11 != 2) goto L16;
        r5 = 2;
    L16:
        r30.skipBits(3);
        int r12 = (r30.readBits(11) + 1) * 2;
        int r13 = r30.readBits(2);
        if (r13 != 3) goto L19;
        int r14 = SAMPLE_RATE_BY_FSCOD2[r30.readBits(2)];
        int r15 = 3;
        int r16 = 6;
    L20:
        int r6 = r16 * 256;
        int r17 = calculateEac3Bitrate(r12, r14, r16);
        int r8 = r30.readBits(3);
        boolean r18 = r30.readBit();
        int r19 = CHANNEL_COUNT_BY_ACMOD[r8] + (r18 ? 1 : 0);
        r30.skipBits(10);
        if (r30.readBit() == false) goto L23;
        r30.skipBits(8);
    L23:
        if (r8 != 0) goto L27;
        r30.skipBits(5);
        if (r30.readBit() == false) goto L27;
        r30.skipBits(8);
    L27:
        if (r5 != 1) goto L32;
        if (r30.readBit() == false) goto L32;
        r30.skipBits(16);
    L32:
        if (r30.readBit() == false) goto L123;
        if (r8 <= 2) goto L36;
        r30.skipBits(2);
    L36:
        if ((r8 & 1) == 0) goto L39;
        if (r8 <= 2) goto L39;
        int r7 = 6;
        r30.skipBits(6);
    L41:
        if ((r8 & 4) == 0) goto L43;
        r30.skipBits(r7);
    L43:
        if (r18 == true) goto L45;
    L47:
        if (r5 != 0) goto L123;
        if (r30.readBit() == false) goto L51;
        int r9 = 6;
        r30.skipBits(6);
    L52:
        if (r8 != 0) goto L57;
        if (r30.readBit() == false) goto L57;
        r30.skipBits(r9);
    L57:
        if (r30.readBit() == false) goto L59;
        r30.skipBits(r9);
    L59:
        int r10 = r30.readBits(2);
        if (r10 != 1) goto L62;
        r30.skipBits(5);
    L104:
        if (r8 >= 2) goto L113;
        if (r30.readBit() == false) goto L108;
        r30.skipBits(14);
    L108:
        if (r8 != 0) goto L113;
        if (r30.readBit() == false) goto L113;
        r30.skipBits(14);
    L113:
        if (r30.readBit() == false) goto L123;
        if (r15 != 0) goto L116;
        r30.skipBits(5);
        goto L123
    L116:
        int r20 = 0;
    L117:
        if (r20 >= r16) goto L123;
        if (r30.readBit() == false) goto L121;
        r30.skipBits(5);
    L121:
        r20 = r20 + 1;
        goto L117
    L62:
        if (r10 != 2) goto L64;
        r30.skipBits(12);
        goto L104
    L64:
        if (r10 != 3) goto L104;
        int r21 = r30.readBits(5);
        if (r30.readBit() == false) goto L97;
        r30.skipBits(5);
        if (r30.readBit() == false) goto L71;
        r30.skipBits(4);
    L71:
        if (r30.readBit() == false) goto L74;
        r30.skipBits(4);
    L74:
        if (r30.readBit() == false) goto L77;
        r30.skipBits(4);
    L77:
        if (r30.readBit() == false) goto L80;
        r30.skipBits(4);
    L80:
        if (r30.readBit() == false) goto L83;
        r30.skipBits(4);
    L83:
        if (r30.readBit() == false) goto L86;
        r30.skipBits(4);
    L86:
        if (r30.readBit() == false) goto L89;
        r30.skipBits(4);
    L89:
        if (r30.readBit() == false) goto L97;
        if (r30.readBit() == false) goto L94;
        r30.skipBits(4);
    L94:
        if (r30.readBit() == false) goto L97;
        r30.skipBits(4);
    L97:
        if (r30.readBit() == false) goto L103;
        r30.skipBits(5);
        if (r30.readBit() == false) goto L103;
        r30.skipBits(7);
        if (r30.readBit() == false) goto L103;
        r30.skipBits(8);
    L103:
        r30.skipBits((r21 + 2) * 8);
        r30.byteAlign();
        goto L104
    L51:
        r9 = 6;
        goto L52
    L45:
        if (r30.readBit() == false) goto L47;
        r30.skipBits(5);
    L39:
        r7 = 6;
    L123:
        if (r30.readBit() == false) goto L139;
        r30.skipBits(5);
        if (r8 != 2) goto L128;
        r30.skipBits(4);
    L128:
        if (r8 < 6) goto L131;
        r30.skipBits(2);
    L131:
        if (r30.readBit() == false) goto L133;
        r30.skipBits(8);
    L133:
        if (r8 == 0) goto L135;
    L137:
        if (r13 >= 3) goto L139;
        r30.skipBit();
        goto L139
    L135:
        if (r30.readBit() == false) goto L137;
        r30.skipBits(8);
    L139:
        if (r5 != 0) goto L142;
        if (r15 == 3) goto L142;
        r30.skipBit();
    L142:
        if (r5 != 2) goto L147;
        if (r15 != 3) goto L145;
    L146:
        int r22 = 6;
        r30.skipBits(6);
    L150:
        if (r30.readBit() == true) goto L152;
    L156:
        String r23 = "audio/eac3";
    L157:
        String r24 = r23;
        int r27 = r17;
    L180:
        return new SyncFrameInfo(r24, r5, r19, r14, r12, r6, r27, null);
    L152:
        if (r30.readBits(r22) != 1) goto L156;
        if (r30.readBits(8) != 1) goto L156;
        r23 = "audio/eac3-joc";
        goto L157
    L145:
        if (r30.readBit() == true) goto L146;
    L147:
        r22 = 6;
        goto L150
    L19:
        int r110 = r30.readBits(2);
        int r111 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[r110];
        r15 = r110;
        r14 = SAMPLE_RATE_BY_FSCOD[r13];
        r16 = r111;
        goto L20
    L14:
        r5 = 1;
        goto L16
    L15:
        r5 = 0;
        goto L16
    L159:
        r30.skipBits(32);
        int r25 = r30.readBits(2);
        if (r25 != 3) goto L163;
        String r26 = null;
    L164:
        int r28 = r30.readBits(6);
        int r29 = BITRATE_BY_HALF_FRMSIZECOD[r28 / 2] * 1000;
        r12 = getAc3SyncframeSize(r25, r28);
        r30.skipBits(8);
        int r31 = r30.readBits(3);
        if ((r31 & 1) == 0) goto L170;
        if (r31 == 1) goto L170;
        r30.skipBits(2);
    L170:
        if ((r31 & 4) == 0) goto L172;
        r30.skipBits(2);
    L172:
        if (r31 != 2) goto L174;
        r30.skipBits(2);
    L174:
        int[] r32 = SAMPLE_RATE_BY_FSCOD;
        if (r25 >= r32.length) goto L177;
        r14 = r32[r25];
    L178:
        r19 = CHANNEL_COUNT_BY_ACMOD[r31] + (r30.readBit() ? 1 : 0);
        r6 = AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
        r24 = r26;
        r27 = r29;
        goto L180
    L177:
        r14 = -1;
        goto L178
    L163:
        r26 = "audio/ac3";
        goto L164
    L5:
        r4 = false;
        goto L6
    }

    public static int parseAc3SyncframeSize(byte[] r4) {
        if (r4.length >= 6) goto L7;
        return -1;
    L7:
        if (((r4[5] & 248) >> 3) <= 10) goto L10;
        int r3 = (r4[2] & 7) << 8;
        return (((r4[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r3) + 1) * 2;
    L10:
        byte r5 = r4[4];
        return getAc3SyncframeSize((r5 & 192) >> 6, r5 & 63);
    }

    public static Format parseEAc3AnnexFFormat(ParsableByteArray r7, String r8, @Nullable String r9, @Nullable DrmInitData r10) {
        ParsableBitArray r3 = new ParsableBitArray();
        r3.reset(r7);
        int r4 = r3.readBits(13) * 1000;
        r3.skipBits(3);
        int r5 = r3.readBits(2);
        int r6 = SAMPLE_RATE_BY_FSCOD[r5];
        r3.skipBits(10);
        int r11 = CHANNEL_COUNT_BY_ACMOD[r3.readBits(3)];
        if (r3.readBits(1) == 0) goto L5;
        r11 = r11 + 1;
    L5:
        r3.skipBits(3);
        int r12 = r3.readBits(4);
        r3.skipBits(1);
        if (r12 <= 0) goto L12;
        r3.skipBits(6);
        if (r3.readBits(1) == 0) goto L10;
        r11 = r11 + 2;
    L10:
        r3.skipBits(1);
    L12:
        if (r3.bitsLeft() <= 7) goto L16;
        r3.skipBits(7);
        if (r3.readBits(1) == 0) goto L16;
        String r13 = "audio/eac3-joc";
    L17:
        r3.byteAlign();
        r7.setPosition(r3.getBytePosition());
        return new Format.Builder().setId(r8).setSampleMimeType(r13).setChannelCount(r11).setSampleRate(r6).setDrmInitData(r10).setLanguage(r9).setPeakBitrate(r4).build();
    L16:
        r13 = "audio/eac3";
        goto L17
    }

    public static int parseTrueHdSyncframeAudioSampleCount(byte[] r6) {
        boolean r3 = false;
        if (r6[4] == (-8)) goto L5;
    L19:
        return 0;
    L5:
        if (r6[5] != 114) goto L19;
        if (r6[6] != 111) goto L19;
        byte r4 = r6[7];
        if ((r4 & 254) != 186) goto L19;
        if ((r4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 187) goto L14;
        r3 = true;
    L14:
        if (r3 == false) goto L16;
        char r5 = '\t';
    L18:
        return 40 << ((r6[r5] >> 4) & 7);
    L16:
        r5 = '\b';
        goto L18
    }

    public static int parseTrueHdSyncframeAudioSampleCount(ByteBuffer r3, int r4) {
        if ((r3.get((r3.position() + r4) + 7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 187) goto L5;
        boolean r5 = true;
    L6:
        int r6 = r3.position() + r4;
        if (r5 == false) goto L9;
        int r7 = 9;
    L11:
        return 40 << ((r3.get(r6 + r7) >> 4) & 7);
    L9:
        r7 = 8;
        goto L11
    L5:
        r5 = false;
        goto L6
    }
}
