package androidx.media3.extractor.ts;

import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.material.internal.ViewUtils;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.math.LongMath;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
final class MpeghUtil {
    private static final int MHAS_SYNC_WORD = 12583333;

    /* JADX INFO: renamed from: androidx.media3.extractor.ts.MpeghUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class MhasPacketHeader {
        public static final int PACTYPE_EARCON = 19;
        public static final int PACTYPE_PCMCONFIG = 20;
        public static final int PACTYPE_PCMDATA = 21;
        public static final int PACTYP_AUDIOSCENEINFO = 3;
        public static final int PACTYP_AUDIOTRUNCATION = 17;
        public static final int PACTYP_BUFFERINFO = 14;
        public static final int PACTYP_CRC16 = 9;
        public static final int PACTYP_CRC32 = 10;
        public static final int PACTYP_DESCRIPTOR = 11;
        public static final int PACTYP_FILLDATA = 0;
        public static final int PACTYP_GENDATA = 18;
        public static final int PACTYP_GLOBAL_CRC16 = 15;
        public static final int PACTYP_GLOBAL_CRC32 = 16;
        public static final int PACTYP_LOUDNESS = 22;
        public static final int PACTYP_LOUDNESS_DRC = 13;
        public static final int PACTYP_MARKER = 8;
        public static final int PACTYP_MPEGH3DACFG = 1;
        public static final int PACTYP_MPEGH3DAFRAME = 2;
        public static final int PACTYP_SYNC = 6;
        public static final int PACTYP_SYNCGAP = 7;
        public static final int PACTYP_USERINTERACTION = 12;
        public long packetLabel;
        public int packetLength;
        public int packetType;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public MhasPacketHeader() {
        }
    }

    public static class Mpegh3daConfig {

        @Nullable
        public final byte[] compatibleProfileLevelSet;
        public final int profileLevelIndication;
        public final int samplingFrequency;
        public final int standardFrameLength;

        /* synthetic */ Mpegh3daConfig(int r3, int r4, int r5, byte[] r6, AnonymousClass1 r7) {
            this(r3, r4, r5, r6);
        }

        private Mpegh3daConfig(int r3, int r4, int r5, @Nullable byte[] r6) {
            this.profileLevelIndication = r3;
            this.samplingFrequency = r4;
            this.standardFrameLength = r5;
            this.compatibleProfileLevelSet = r6;
        }
    }

    private MpeghUtil() {
    }

    private static int getOutputFrameLength(int r3) throws ParserException {
        if (r3 != 0) goto L4;
        return ViewUtils.EDGE_TO_EDGE_FLAGS;
    L4:
        if (r3 != 1) goto L6;
        return 1024;
    L6:
        if (r3 != 2) goto L8;
        return 2048;
    L8:
        if (r3 != 3) goto L10;
        return 2048;
    L10:
        if (r3 != 4) goto L14;
        return 4096;
    L14:
        throw ParserException.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + r3);
    }

    private static double getResamplingRatio(int r3) throws ParserException {
        switch(r3) {
            case 14700: goto L11;
            case 16000: goto L11;
            case 22050: goto L9;
            case 24000: goto L9;
            case 29400: goto L7;
            case 32000: goto L7;
            case 44100: goto L5;
            case 48000: goto L5;
            case 58800: goto L7;
            case 64000: goto L7;
            case 88200: goto L5;
            case 96000: goto L5;
            default: goto L4;
        };
    L5:
        return 1.0d;
    L7:
        return 1.5d;
    L9:
        return 2.0d;
    L11:
        return 3.0d;
    L4:
        throw ParserException.createForUnsupportedContainerFeature("Unsupported sampling rate " + r3);
    }

    private static int getSamplingFrequency(int r3) throws ParserException {
        switch(r3) {
            case 0: goto L55;
            case 1: goto L53;
            case 2: goto L51;
            case 3: goto L49;
            case 4: goto L47;
            case 5: goto L45;
            case 6: goto L43;
            case 7: goto L41;
            case 8: goto L39;
            case 9: goto L37;
            case 10: goto L35;
            case 11: goto L33;
            case 12: goto L31;
            case 13: goto L4;
            case 14: goto L4;
            case 15: goto L29;
            case 16: goto L27;
            case 17: goto L25;
            case 18: goto L23;
            case 19: goto L21;
            case 20: goto L19;
            case 21: goto L17;
            case 22: goto L15;
            case 23: goto L13;
            case 24: goto L11;
            case 25: goto L9;
            case 26: goto L7;
            case 27: goto L5;
            default: goto L4;
        };
    L5:
        return 9600;
    L7:
        return 12800;
    L9:
        return 14400;
    L11:
        return 17075;
    L13:
        return 19200;
    L15:
        return 20000;
    L17:
        return 25600;
    L19:
        return 28800;
    L21:
        return 34150;
    L23:
        return 38400;
    L25:
        return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
    L27:
        return 51200;
    L29:
        return 57600;
    L31:
        return 7350;
    L33:
        return 8000;
    L35:
        return 11025;
    L37:
        return 12000;
    L39:
        return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
    L41:
        return 22050;
    L43:
        return 24000;
    L45:
        return 32000;
    L47:
        return 44100;
    L49:
        return OpusUtil.SAMPLE_RATE;
    L51:
        return 64000;
    L53:
        return 88200;
    L55:
        return 96000;
    L4:
        throw ParserException.createForUnsupportedContainerFeature("Unsupported sampling rate index " + r3);
    }

    private static int getSbrRatioIndex(int r3) throws ParserException {
        if (r3 != 0) goto L4;
        return 0;
    L4:
        if (r3 == 1) goto L17;
        int r4 = 2;
        if (r3 == 2) goto L14;
        r4 = 3;
        if (r3 == 3) goto L14;
        if (r3 != 4) goto L13;
        return 1;
    L13:
        throw ParserException.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + r3);
    L14:
        return r4;
    L17:
        return 0;
    }

    public static boolean isSyncWord(int r3) {
        if ((r3 & ViewCompat.MEASURED_SIZE_MASK) != MHAS_SYNC_WORD) goto L6;
        return true;
    L6:
        return false;
    }

    public static int parseAudioTruncationInfo(ParsableBitArray r3) {
        if (r3.readBit() == false) goto L6;
        r3.skipBits(2);
        return r3.readBits(13);
    L6:
        return 0;
    }

    public static boolean parseMhasPacketHeader(ParsableBitArray r7, MhasPacketHeader r8) throws ParserException {
        r7.getBytePosition();
        int r3 = readEscapedIntValue(r7, 3, 8, 8);
        r8.packetType = r3;
        if (r3 != (-1)) goto L5;
        return false;
    L5:
        long r4 = readEscapedLongValue(r7, 2, 8, 32);
        r8.packetLabel = r4;
        if (r4 != (-1)) goto L9;
        return false;
    L9:
        if (r4 > 16) goto L29;
        if (r4 != 0) goto L24;
        int r5 = r8.packetType;
        if (r5 == 1) goto L23;
        if (r5 == 2) goto L21;
        if (r5 != 17) goto L24;
        throw ParserException.createForMalformedContainer("AudioTruncation packet with invalid packet label 0", null);
    L21:
        throw ParserException.createForMalformedContainer("Mpegh3daFrame packet with invalid packet label 0", null);
    L23:
        throw ParserException.createForMalformedContainer("Mpegh3daConfig packet with invalid packet label 0", null);
    L24:
        int r9 = readEscapedIntValue(r7, 11, 24, 24);
        r8.packetLength = r9;
        if (r9 == (-1)) goto L27;
        return true;
    L27:
        return false;
    L29:
        throw ParserException.createForUnsupportedContainerFeature("Contains sub-stream with an invalid packet label " + r8.packetLabel);
    }

    public static Mpegh3daConfig parseMpegh3daConfig(ParsableBitArray r12) throws ParserException {
        int r3 = r12.readBits(8);
        int r4 = r12.readBits(5);
        if (r4 != 31) goto L5;
        int r5 = r12.readBits(24);
    L6:
        int r6 = r12.readBits(3);
        int r7 = getOutputFrameLength(r6);
        int r8 = getSbrRatioIndex(r6);
        r12.skipBits(2);
        skipSpeakerConfig3d(r12);
        skipMpegh3daDecoderConfig(r12, parseSignals3d(r12), r8);
        byte[] r9 = null;
        if (r12.readBit() == false) goto L18;
        int r10 = readEscapedIntValue(r12, 2, 4, 8) + 1;
        int r11 = 0;
    L9:
        if (r11 >= r10) goto L18;
        int r13 = readEscapedIntValue(r12, 4, 8, 16);
        int r14 = readEscapedIntValue(r12, 4, 8, 16);
        if (r13 != 7) goto L16;
        int r15 = r12.readBits(4) + 1;
        r12.skipBits(4);
        byte[] r16 = new byte[r15];
        int r17 = 0;
    L13:
        if (r17 >= r15) goto L15;
        r16[r17] = (byte) r12.readBits(8);
        r17 = r17 + 1;
        goto L13
    L15:
        r9 = r16;
    L17:
        r11 = r11 + 1;
        goto L9
    L16:
        r12.skipBits(r14 * 8);
    L18:
        byte[] r18 = r9;
        double r19 = getResamplingRatio(r5);
        return new Mpegh3daConfig(r3, (int) (((double) r5) * r19), (int) (((double) r7) * r19), r18, null);
    L5:
        r5 = getSamplingFrequency(r4);
        goto L6
    }

    private static boolean parseMpegh3daCoreConfig(ParsableBitArray r3) {
        r3.skipBits(3);
        boolean r4 = r3.readBit();
        if (r4 == false) goto L5;
        r3.skipBits(13);
    L5:
        return r4;
    }

    private static int parseSignals3d(ParsableBitArray r7) {
        int r3 = r7.readBits(5);
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= (r3 + 1)) goto L13;
        int r6 = r7.readBits(3);
        r5 = r5 + (readEscapedIntValue(r7, 5, 8, 16) + 1);
        if (r6 == 0) goto L10;
        if (r6 == 2) goto L10;
    L12:
        r4 = r4 + 1;
    L10:
        if (r7.readBit() == false) goto L12;
        skipSpeakerConfig3d(r7);
        goto L12
    L13:
        return r5;
    }

    private static int readEscapedIntValue(ParsableBitArray r4, int r5, int r6, int r7) {
        if (Math.max(Math.max(r5, r6), r7) > 31) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.d(r3);
        int r8 = (1 << r5) - 1;
        int r9 = (1 << r6) - 1;
        IntMath.b(IntMath.b(r8, r9), 1 << r7);
        if (r4.bitsLeft() >= r5) goto L9;
        return -1;
    L9:
        int r10 = r4.readBits(r5);
        if (r10 == r8) goto L12;
        return r10;
    L12:
        if (r4.bitsLeft() >= r6) goto L14;
        return -1;
    L14:
        int r11 = r4.readBits(r6);
        int r12 = r10 + r11;
        if (r11 == r9) goto L17;
        return r12;
    L17:
        if (r4.bitsLeft() >= r7) goto L20;
        return -1;
    L20:
        return r12 + r4.readBits(r7);
    L5:
        r3 = false;
        goto L6
    }

    private static long readEscapedLongValue(ParsableBitArray r8, int r9, int r10, int r11) {
        if (Math.max(Math.max(r9, r10), r11) > 63) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.d(r3);
        long r4 = (1 << r9) - 1;
        long r5 = (1 << r10) - 1;
        LongMath.a(LongMath.a(r4, r5), 1 << r11);
        if (r8.bitsLeft() >= r9) goto L9;
        return -1;
    L9:
        long r6 = r8.readBitsToLong(r9);
        if (r6 == r4) goto L12;
        return r6;
    L12:
        if (r8.bitsLeft() >= r10) goto L14;
        return -1;
    L14:
        long r12 = r8.readBitsToLong(r10);
        long r7 = r6 + r12;
        if (r12 == r5) goto L17;
        return r7;
    L17:
        if (r8.bitsLeft() >= r11) goto L20;
        return -1;
    L20:
        return r7 + r8.readBitsToLong(r11);
    L5:
        r3 = false;
        goto L6
    }

    private static void skipMpegh3daDecoderConfig(ParsableBitArray r13, int r14, int r15) {
        int r3 = readEscapedIntValue(r13, 4, 8, 16) + 1;
        r13.skipBit();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L46;
        int r8 = r13.readBits(2);
        if (r8 != 0) goto L7;
        parseMpegh3daCoreConfig(r13);
        if (r15 <= 0) goto L45;
        skipSbrConfig(r13);
    L45:
        r6 = r6 + 1;
        goto L3
    L7:
        if (r8 == 1) goto L17;
        if (r8 != 3) goto L45;
        readEscapedIntValue(r13, 4, 8, 16);
        int r7 = readEscapedIntValue(r13, 4, 8, 16);
        if (r13.readBit() == false) goto L13;
        readEscapedIntValue(r13, 8, 16, 0);
    L13:
        r13.skipBit();
        if (r7 <= 0) goto L45;
        r13.skipBits(r7 * 8);
        goto L45
    L17:
        if (parseMpegh3daCoreConfig(r13) == false) goto L19;
        r13.skipBit();
    L19:
        if (r15 <= 0) goto L21;
        skipSbrConfig(r13);
        int r9 = r13.readBits(2);
    L22:
        if (r9 <= 0) goto L31;
        r13.skipBits(6);
        int r11 = r13.readBits(2);
        r13.skipBits(4);
        if (r13.readBit() == false) goto L26;
        r13.skipBits(5);
    L26:
        if (r9 == 2) goto L28;
        if (r9 == 3) goto L28;
    L29:
        if (r11 != 2) goto L31;
        r13.skipBit();
    L28:
        r13.skipBits(6);
    L31:
        int r10 = ((int) Math.floor(Math.log(r14 - 1) / Math.log(2.0d))) + 1;
        int r12 = r13.readBits(2);
        if (r12 <= 0) goto L37;
        if (r13.readBit() == false) goto L37;
        r13.skipBits(r10);
    L37:
        if (r13.readBit() == false) goto L39;
        r13.skipBits(r10);
    L39:
        if (r15 != 0) goto L45;
        if (r12 != 0) goto L45;
        r13.skipBit();
        goto L45
    L21:
        r9 = 0;
        goto L22
    }

    private static void skipMpegh3daFlexibleSpeakerConfig(ParsableBitArray r10, int r11) {
        boolean r3 = r10.readBit();
        int r4 = 5;
        if (r3 == false) goto L5;
        int r5 = 1;
    L7:
        if (r3 == false) goto L9;
        r4 = 7;
    L9:
        if (r3 == false) goto L11;
        int r6 = 8;
    L12:
        int r7 = 0;
    L13:
        if (r7 >= r11) goto L33;
        if (r10.readBit() == false) goto L18;
        r10.skipBits(7);
        int r8 = 0;
    L27:
        if (r8 == 0) goto L32;
        if (r8 == 180) goto L32;
        if (r10.readBit() == false) goto L32;
        r7 = r7 + 1;
    L32:
        r7 = r7 + 1;
        goto L13
    L18:
        if (r10.readBits(2) == 3) goto L20;
    L22:
        r8 = r10.readBits(r6) * r5;
        if (r8 == 0) goto L26;
        if (r8 == 180) goto L26;
        r10.skipBit();
    L26:
        r10.skipBit();
        goto L27
    L20:
        if ((r10.readBits(r4) * r5) == 0) goto L22;
        r10.skipBit();
        goto L22
    L33:
        return;
    L11:
        r6 = 6;
        goto L12
    L5:
        r5 = 5;
        goto L7
    }

    private static void skipSbrConfig(ParsableBitArray r3) {
        r3.skipBits(3);
        r3.skipBits(8);
        boolean r4 = r3.readBit();
        boolean r5 = r3.readBit();
        if (r4 == false) goto L5;
        r3.skipBits(5);
    L5:
        if (r5 == false) goto L8;
        r3.skipBits(6);
        return;
    }

    private static void skipSpeakerConfig3d(ParsableBitArray r5) {
        int r3 = r5.readBits(2);
        if (r3 != 0) goto L6;
        r5.skipBits(6);
        return;
    L6:
        int r4 = readEscapedIntValue(r5, 5, 8, 16) + 1;
        if (r3 != 1) goto L10;
        r5.skipBits(r4 * 7);
        return;
    L10:
        if (r3 != 2) goto L13;
        skipMpegh3daFlexibleSpeakerConfig(r5, r4);
        return;
    }
}
