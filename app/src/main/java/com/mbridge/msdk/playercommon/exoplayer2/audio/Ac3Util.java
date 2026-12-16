package com.mbridge.msdk.playercommon.exoplayer2.audio;

import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableBitArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class Ac3Util {
    private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT = 1536;
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD = null;
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = null;
    private static final int[] CHANNEL_COUNT_BY_ACMOD = null;
    private static final int[] SAMPLE_RATE_BY_FSCOD = null;
    private static final int[] SAMPLE_RATE_BY_FSCOD2 = null;
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = null;
    public static final int TRUEHD_RECHUNK_SAMPLE_COUNT = 16;
    public static final int TRUEHD_SYNCFRAME_PREFIX_LENGTH = 10;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class SyncFrameInfo {
        public static final int STREAM_TYPE_TYPE0 = 0;
        public static final int STREAM_TYPE_TYPE1 = 1;
        public static final int STREAM_TYPE_TYPE2 = 2;
        public static final int STREAM_TYPE_UNDEFINED = -1;
        public final int channelCount;
        public final int frameSize;
        public final String mimeType;
        public final int sampleCount;
        public final int sampleRate;
        public final int streamType;

        @Retention(RetentionPolicy.SOURCE)
        public @interface StreamType {
        }

        /* synthetic */ SyncFrameInfo(String r3, int r4, int r5, int r6, int r7, int r8, AnonymousClass1 r9) {
            this(r3, r4, r5, r6, r7, r8);
        }

        private SyncFrameInfo(String r3, int r4, int r5, int r6, int r7, int r8) {
            this.mimeType = r3;
            this.streamType = r4;
            this.channelCount = r5;
            this.sampleRate = r6;
            this.frameSize = r7;
            this.sampleCount = r8;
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

    public static int findTrueHdSyncframeOffset(ByteBuffer r5) {
        int r3 = r5.position();
        int r4 = r5.limit() - 10;
        int r6 = r3;
    L3:
        if (r6 > r4) goto L9;
        if ((r5.getInt(r6 + 4) & (-16777217)) == (-1167101192)) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        return r6 - r3;
    L9:
        return -1;
    }

    public static int getAc3SyncframeAudioSampleCount() {
        return AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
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

    public static Format parseAc3AnnexFFormat(ParsableByteArray r13, String r14, String r15, DrmInitData r16) {
        int r3 = (r13.readUnsignedByte() & 192) >> 6;
        int r8 = SAMPLE_RATE_BY_FSCOD[r3];
        int r17 = r13.readUnsignedByte();
        int r4 = CHANNEL_COUNT_BY_ACMOD[(r17 & 56) >> 3];
        if ((r17 & 4) == 0) goto L6;
        r4 = r4 + 1;
    L6:
        return Format.createAudioSampleFormat(r14, "audio/ac3", null, -1, -1, r4, r8, null, r16, 0, r15);
    }

    public static SyncFrameInfo parseAc3SyncframeInfo(ParsableBitArray r18) {
        int r3 = r18.getPosition();
        r18.skipBits(40);
        if (r18.readBits(5) != 16) goto L5;
        boolean r4 = true;
    L6:
        r18.setPosition(r3);
        int r5 = -1;
        if (r4 == false) goto L156;
        r18.skipBits(16);
        int r6 = r18.readBits(2);
        if (r6 == 0) goto L15;
        if (r6 == 1) goto L14;
        if (r6 != 2) goto L16;
        r5 = 2;
    L16:
        r18.skipBits(3);
        int r7 = (r18.readBits(11) + 1) * 2;
        int r11 = r18.readBits(2);
        if (r11 != 3) goto L19;
        int r13 = 6;
        int r14 = SAMPLE_RATE_BY_FSCOD2[r18.readBits(2)];
        int r12 = 3;
    L20:
        int r15 = r13 * 256;
        int r8 = r18.readBits(3);
        boolean r16 = r18.readBit();
        int r17 = CHANNEL_COUNT_BY_ACMOD[r8] + (r16 ? 1 : 0);
        r18.skipBits(10);
        if (r18.readBit() == false) goto L23;
        r18.skipBits(8);
    L23:
        if (r8 != 0) goto L27;
        r18.skipBits(5);
        if (r18.readBit() == false) goto L27;
        r18.skipBits(8);
    L27:
        if (r5 != 1) goto L32;
        if (r18.readBit() == false) goto L32;
        r18.skipBits(16);
    L32:
        if (r18.readBit() == false) goto L122;
        if (r8 <= 2) goto L36;
        r18.skipBits(2);
    L36:
        if ((r8 & 1) == 0) goto L40;
        if (r8 <= 2) goto L40;
        r18.skipBits(6);
    L40:
        if ((r8 & 4) == 0) goto L42;
        r18.skipBits(6);
    L42:
        if (r16 == true) goto L44;
    L46:
        if (r5 != 0) goto L122;
        if (r18.readBit() == false) goto L50;
        r18.skipBits(6);
    L50:
        if (r8 != 0) goto L55;
        if (r18.readBit() == false) goto L55;
        r18.skipBits(6);
    L55:
        if (r18.readBit() == false) goto L57;
        r18.skipBits(6);
    L57:
        int r9 = r18.readBits(2);
        if (r9 != 1) goto L60;
        r18.skipBits(5);
    L103:
        if (r8 >= 2) goto L112;
        if (r18.readBit() == false) goto L107;
        r18.skipBits(14);
    L107:
        if (r8 != 0) goto L112;
        if (r18.readBit() == false) goto L112;
        r18.skipBits(14);
    L112:
        if (r18.readBit() == false) goto L122;
        if (r12 != 0) goto L115;
        r18.skipBits(5);
        goto L122
    L115:
        int r10 = 0;
    L116:
        if (r10 >= r13) goto L122;
        if (r18.readBit() == false) goto L120;
        r18.skipBits(5);
    L120:
        r10 = r10 + 1;
        goto L116
    L60:
        if (r9 != 2) goto L63;
        r18.skipBits(12);
        goto L103
    L63:
        if (r9 != 3) goto L103;
        int r19 = r18.readBits(5);
        if (r18.readBit() == false) goto L96;
        r18.skipBits(5);
        if (r18.readBit() == false) goto L70;
        r18.skipBits(4);
    L70:
        if (r18.readBit() == false) goto L73;
        r18.skipBits(4);
    L73:
        if (r18.readBit() == false) goto L76;
        r18.skipBits(4);
    L76:
        if (r18.readBit() == false) goto L79;
        r18.skipBits(4);
    L79:
        if (r18.readBit() == false) goto L82;
        r18.skipBits(4);
    L82:
        if (r18.readBit() == false) goto L85;
        r18.skipBits(4);
    L85:
        if (r18.readBit() == false) goto L88;
        r18.skipBits(4);
    L88:
        if (r18.readBit() == false) goto L96;
        if (r18.readBit() == false) goto L93;
        r18.skipBits(4);
    L93:
        if (r18.readBit() == false) goto L96;
        r18.skipBits(4);
    L96:
        if (r18.readBit() == false) goto L102;
        r18.skipBits(5);
        if (r18.readBit() == false) goto L102;
        r18.skipBits(7);
        if (r18.readBit() == false) goto L102;
        r18.skipBits(8);
    L102:
        r18.skipBits((r19 + 2) * 8);
        r18.byteAlign();
        goto L103
    L44:
        if (r18.readBit() == false) goto L46;
        r18.skipBits(5);
    L122:
        if (r18.readBit() == false) goto L138;
        r18.skipBits(5);
        if (r8 != 2) goto L126;
        r18.skipBits(4);
    L126:
        if (r8 < 6) goto L129;
        r18.skipBits(2);
    L129:
        if (r18.readBit() == false) goto L131;
        r18.skipBits(8);
    L131:
        if (r8 == 0) goto L133;
    L135:
        int r20 = 3;
        if (r11 >= 3) goto L139;
        r18.skipBit();
    L139:
        if (r5 != 0) goto L142;
        if (r12 == r20) goto L142;
        r18.skipBit();
    L142:
        if (r5 != 2) goto L148;
        if (r12 != r20) goto L145;
    L146:
        r18.skipBits(6);
        goto L148
    L145:
        if (r18.readBit() == true) goto L146;
    L148:
        if (r18.readBit() == true) goto L150;
    L155:
        String r21 = "audio/eac3";
    L168:
        return new SyncFrameInfo(r21, r5, r17, r14, r7, r15, null);
    L150:
        if (r18.readBits(6) != 1) goto L155;
        if (r18.readBits(8) != 1) goto L155;
        r21 = "audio/eac3-joc";
        goto L168
    L133:
        if (r18.readBit() == false) goto L135;
        r18.skipBits(8);
        goto L135
    L138:
        r20 = 3;
        goto L139
    L19:
        r12 = r18.readBits(2);
        r13 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[r12];
        r14 = SAMPLE_RATE_BY_FSCOD[r11];
        goto L20
    L14:
        r5 = 1;
        goto L16
    L15:
        r5 = 0;
        goto L16
    L156:
        r18.skipBits(32);
        int r22 = r18.readBits(2);
        r7 = getAc3SyncframeSize(r22, r18.readBits(6));
        r18.skipBits(8);
        int r23 = r18.readBits(3);
        if ((r23 & 1) == 0) goto L162;
        if (r23 == 1) goto L162;
        r18.skipBits(2);
    L162:
        if ((r23 & 4) == 0) goto L164;
        r18.skipBits(2);
    L164:
        if (r23 != 2) goto L166;
        r18.skipBits(2);
    L166:
        r14 = SAMPLE_RATE_BY_FSCOD[r22];
        r17 = CHANNEL_COUNT_BY_ACMOD[r23] + (r18.readBit() ? 1 : 0);
        r21 = "audio/ac3";
        r15 = AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
        goto L168
    L5:
        r4 = false;
        goto L6
    }

    public static int parseAc3SyncframeSize(byte[] r3) {
        if (r3.length >= 5) goto L6;
        return -1;
    L6:
        byte r4 = r3[4];
        return getAc3SyncframeSize((r4 & 192) >> 6, r4 & 63);
    }

    public static Format parseEAc3AnnexFFormat(ParsableByteArray r14, String r15, String r16, DrmInitData r17) {
        r14.skipBytes(2);
        int r3 = (r14.readUnsignedByte() & 192) >> 6;
        int r9 = SAMPLE_RATE_BY_FSCOD[r3];
        int r4 = r14.readUnsignedByte();
        int r5 = CHANNEL_COUNT_BY_ACMOD[(r4 & 14) >> 1];
        if ((r4 & 1) == 0) goto L6;
        r5 = r5 + 1;
    L6:
        if (((r14.readUnsignedByte() & 30) >> 1) > 0) goto L8;
    L10:
        int r8 = r5;
        if (r14.bytesLeft() > 0) goto L13;
    L16:
        String r18 = "audio/eac3";
    L18:
        return Format.createAudioSampleFormat(r15, r18, null, -1, -1, r8, r9, null, r17, 0, r16);
    L13:
        if ((r14.readUnsignedByte() & 1) == 0) goto L16;
        r18 = "audio/eac3-joc";
        goto L18
    L8:
        if ((2 & r14.readUnsignedByte()) == 0) goto L10;
        r5 = r5 + 2;
        goto L10
    }

    public static int parseEAc3SyncframeAudioSampleCount(ByteBuffer r3) {
        int r4 = 6;
        if (((r3.get(r3.position() + 4) & 192) >> 6) == 3) goto L7;
        r4 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[(r3.get(r3.position() + 4) & 48) >> 4];
    L7:
        return r4 * 256;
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
