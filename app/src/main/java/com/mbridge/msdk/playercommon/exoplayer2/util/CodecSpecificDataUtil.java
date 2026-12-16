package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.util.Pair;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class CodecSpecificDataUtil {
    private static final int AUDIO_OBJECT_TYPE_AAC_LC = 2;
    private static final int AUDIO_OBJECT_TYPE_ER_BSAC = 22;
    private static final int AUDIO_OBJECT_TYPE_ESCAPE = 31;
    private static final int AUDIO_OBJECT_TYPE_PS = 29;
    private static final int AUDIO_OBJECT_TYPE_SBR = 5;
    private static final int AUDIO_SPECIFIC_CONFIG_CHANNEL_CONFIGURATION_INVALID = -1;
    private static final int[] AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = null;
    private static final int AUDIO_SPECIFIC_CONFIG_FREQUENCY_INDEX_ARBITRARY = 15;
    private static final int[] AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = null;
    private static final byte[] NAL_START_CODE = null;

    static {
        NAL_START_CODE = new byte[]{0, 0, 0, 1};
        AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = new int[]{96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};
        AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    private CodecSpecificDataUtil() {
    }

    public static byte[] buildAacAudioSpecificConfig(int r3, int r4, int r5) {
        return new byte[]{(byte) (((r3 << 3) & 248) | ((r4 >> 1) & 7)), (byte) (((r4 << 7) & 128) | ((r5 << 3) & AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL))};
    }

    public static byte[] buildAacLcAudioSpecificConfig(int r6, int r7) {
        int r3 = 0;
        int r4 = -1;
        int r5 = 0;
    L3:
        int[] r8 = AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE;
        if (r5 >= r8.length) goto L9;
        if (r6 != r8[r5]) goto L8;
        r4 = r5;
    L8:
        r5 = r5 + 1;
        goto L3
    L9:
        int r9 = -1;
    L10:
        int[] r10 = AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE;
        if (r3 >= r10.length) goto L16;
        if (r7 != r10[r3]) goto L15;
        r9 = r3;
    L15:
        r3 = r3 + 1;
        goto L10
    L16:
        if (r6 == (-1)) goto L21;
        if (r9 == (-1)) goto L21;
        return buildAacAudioSpecificConfig(2, r4, r9);
    L21:
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + r6 + ", " + r7);
    }

    public static byte[] buildNalUnit(byte[] r4, int r5, int r6) {
        byte[] r3 = NAL_START_CODE;
        byte[] r7 = new byte[r3.length + r6];
        System.arraycopy(r3, 0, r7, 0, r3.length);
        System.arraycopy(r4, r5, r7, r3.length, r6);
        return r7;
    }

    private static int findNalStartCode(byte[] r3, int r4) {
        int r5 = r3.length - NAL_START_CODE.length;
    L3:
        if (r4 > r5) goto L8;
        if (isNalStartCode(r3, r4) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    private static int getAacAudioObjectType(ParsableBitArray r3) {
        int r4 = r3.readBits(5);
        if (r4 == 31) goto L5;
        return r4;
    L5:
        return r3.readBits(6) + 32;
    }

    private static int getAacSamplingFrequency(ParsableBitArray r3) {
        int r4 = r3.readBits(4);
        if (r4 != 15) goto L7;
        return r3.readBits(24);
    L7:
        if (r4 >= 13) goto L9;
        boolean r5 = true;
    L10:
        Assertions.checkArgument(r5);
        return AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE[r4];
    L9:
        r5 = false;
        goto L10
    }

    private static boolean isNalStartCode(byte[] r4, int r5) {
        if ((r4.length - r5) > NAL_START_CODE.length) goto L5;
        return false;
    L5:
        int r3 = 0;
    L6:
        byte[] r6 = NAL_START_CODE;
        if (r3 >= r6.length) goto L12;
        if (r4[r5 + r3] != r6[r3]) goto L10;
        r3 = r3 + 1;
        goto L6
    L10:
        return false;
    L12:
        return true;
    }

    public static Pair<Integer, Integer> parseAacAudioSpecificConfig(byte[] r3) throws ParserException {
        return parseAacAudioSpecificConfig(new ParsableBitArray(r3), false);
    }

    private static void parseGaSpecificConfig(ParsableBitArray r4, int r5, int r6) {
        r4.skipBits(1);
        if (r4.readBit() == false) goto L5;
        r4.skipBits(14);
    L5:
        boolean r3 = r4.readBit();
        if (r6 == 0) goto L26;
        if (r5 == 6) goto L10;
        if (r5 == 20) goto L10;
    L11:
        if (r3 == true) goto L13;
        return;
    L13:
        if (r5 != 22) goto L16;
        r4.skipBits(16);
    L16:
        if (r5 != 17) goto L18;
    L22:
        r4.skipBits(3);
    L23:
        r4.skipBits(1);
        return;
    L18:
        if (r5 == 19) goto L22;
        if (r5 == 20) goto L22;
        if (r5 != 23) goto L23;
    L10:
        r4.skipBits(3);
        goto L11
    L26:
        throw new UnsupportedOperationException();
    }

    public static byte[][] splitNalUnits(byte[] r7) {
        if (isNalStartCode(r7, 0) == true) goto L6;
        return null;
    L6:
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L7:
        r3.add(Integer.valueOf(r4));
        r4 = findNalStartCode(r7, r4 + NAL_START_CODE.length);
        if (r4 != (-1)) goto L7;
        byte[][] r5 = new byte[r3.size()][];
        int r6 = 0;
    L11:
        if (r6 >= r3.size()) goto L17;
        int r8 = ((Integer) r3.get(r6)).intValue();
        if (r6 >= (r3.size() - 1)) goto L15;
        int r9 = ((Integer) r3.get(r6 + 1)).intValue();
    L16:
        int r10 = r9 - r8;
        byte[] r11 = new byte[r10];
        System.arraycopy(r7, r8, r11, 0, r10);
        r5[r6] = r11;
        r6 = r6 + 1;
        goto L11
    L15:
        r9 = r7.length;
        goto L16
    L17:
        return r5;
    }

    public static Pair<Integer, Integer> parseAacAudioSpecificConfig(ParsableBitArray r7, boolean r8) throws ParserException {
        int r3 = getAacAudioObjectType(r7);
        int r4 = getAacSamplingFrequency(r7);
        int r5 = r7.readBits(4);
        if (r3 != 5) goto L5;
    L6:
        r4 = getAacSamplingFrequency(r7);
        r3 = getAacAudioObjectType(r7);
        if (r3 != 22) goto L9;
        r5 = r7.readBits(4);
    L9:
        boolean r6 = true;
        if (r8 == true) goto L12;
    L33:
        int r9 = AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE[r5];
        if (r9 != (-1)) goto L37;
        r6 = false;
    L37:
        Assertions.checkArgument(r6);
        return Pair.create(Integer.valueOf(r4), Integer.valueOf(r9));
    L12:
        if (r3 != 6) goto L14;
    L24:
        parseGaSpecificConfig(r7, r3, r5);
        switch(r3) {
            case 17: goto L27;
            case 18: goto L33;
            case 19: goto L27;
            case 20: goto L27;
            case 21: goto L27;
            case 22: goto L27;
            case 23: goto L27;
            default: goto L33;
        };
    L27:
        int r10 = r7.readBits(2);
        if (r10 == 2) goto L32;
        if (r10 != 3) goto L33;
    L32:
        throw new ParserException("Unsupported epConfig: " + r10);
    L14:
        if (r3 == 7) goto L24;
        if (r3 == 17) goto L24;
        if (r3 == 1) goto L24;
        if (r3 == 2) goto L24;
        if (r3 == 3) goto L24;
        if (r3 == 4) goto L24;
        switch(r3) {
            case 19: goto L24;
            case 20: goto L24;
            case 21: goto L24;
            case 22: goto L24;
            case 23: goto L24;
            default: goto L23;
        };
    L23:
        throw new ParserException("Unsupported audio object type: " + r3);
    L5:
        if (r3 != 29) goto L9;
        goto L6
    }
}
