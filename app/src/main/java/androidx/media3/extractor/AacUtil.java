package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.UnstableApi;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AacUtil {
    public static final int AAC_ELD_MAX_RATE_BYTES_PER_SECOND = 8000;
    public static final int AAC_HE_AUDIO_SAMPLE_COUNT = 2048;
    public static final int AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND = 16000;
    public static final int AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND = 7000;
    public static final int AAC_LC_AUDIO_SAMPLE_COUNT = 1024;
    public static final int AAC_LC_MAX_RATE_BYTES_PER_SECOND = 100000;
    public static final int AAC_LD_AUDIO_SAMPLE_COUNT = 512;
    public static final int AAC_XHE_AUDIO_SAMPLE_COUNT = 1024;
    public static final int AAC_XHE_MAX_RATE_BYTES_PER_SECOND = 256000;
    public static final int AUDIO_OBJECT_TYPE_AAC_ELD = 23;
    public static final int AUDIO_OBJECT_TYPE_AAC_ER_BSAC = 22;
    public static final int AUDIO_OBJECT_TYPE_AAC_LC = 2;
    public static final int AUDIO_OBJECT_TYPE_AAC_PS = 29;
    public static final int AUDIO_OBJECT_TYPE_AAC_SBR = 5;
    public static final int AUDIO_OBJECT_TYPE_AAC_XHE = 42;
    private static final int AUDIO_OBJECT_TYPE_ESCAPE = 31;
    private static final int AUDIO_SPECIFIC_CONFIG_CHANNEL_CONFIGURATION_INVALID = -1;
    private static final int[] AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = null;
    private static final int AUDIO_SPECIFIC_CONFIG_FREQUENCY_INDEX_ARBITRARY = 15;
    private static final int[] AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = null;
    private static final String CODECS_STRING_PREFIX = "mp4a.40.";
    private static final String TAG = "AacUtil";

    /* JADX INFO: renamed from: androidx.media3.extractor.AacUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AacAudioObjectType {
    }

    public static final class Config {
        public final int channelCount;
        public final String codecs;
        public final int sampleRateHz;

        /* synthetic */ Config(int r3, int r4, String r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        private Config(int r3, int r4, String r5) {
            this.sampleRateHz = r3;
            this.channelCount = r4;
            this.codecs = r5;
        }
    }

    static {
        AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = new int[]{96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};
        AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    private AacUtil() {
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
        return buildAudioSpecificConfig(2, r4, r9);
    L21:
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + r6 + ", " + r7);
    }

    public static byte[] buildAudioSpecificConfig(int r3, int r4, int r5) {
        return new byte[]{(byte) (((r3 << 3) & 248) | ((r4 >> 1) & 7)), (byte) (((r4 << 7) & 128) | ((r5 << 3) & AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL))};
    }

    private static int getAudioObjectType(ParsableBitArray r3) {
        int r4 = r3.readBits(5);
        if (r4 == 31) goto L5;
        return r4;
    L5:
        return r3.readBits(6) + 32;
    }

    private static int getSamplingFrequency(ParsableBitArray r3) throws ParserException {
        int r4 = r3.readBits(4);
        if (r4 != 15) goto L11;
        if (r3.bitsLeft() < 24) goto L9;
        return r3.readBits(24);
    L9:
        throw ParserException.createForMalformedContainer("AAC header insufficient data", null);
    L11:
        if (r4 >= 13) goto L15;
        return AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE[r4];
    L15:
        throw ParserException.createForMalformedContainer("AAC header wrong Sampling Frequency Index", null);
    }

    public static Config parseAudioSpecificConfig(byte[] r3) throws ParserException {
        return parseAudioSpecificConfig(new ParsableBitArray(r3), false);
    }

    private static void parseGaSpecificConfig(ParsableBitArray r3, int r4, int r5) {
        if (r3.readBit() == false) goto L6;
        Log.w(TAG, "Unexpected frameLengthFlag = 1");
    L6:
        if (r3.readBit() == false) goto L8;
        r3.skipBits(14);
    L8:
        boolean r6 = r3.readBit();
        if (r5 == 0) goto L29;
        if (r4 == 6) goto L13;
        if (r4 == 20) goto L13;
    L14:
        if (r6 == true) goto L16;
        return;
    L16:
        if (r4 != 22) goto L19;
        r3.skipBits(16);
    L19:
        if (r4 != 17) goto L21;
    L25:
        r3.skipBits(3);
    L26:
        r3.skipBits(1);
        return;
    L21:
        if (r4 == 19) goto L25;
        if (r4 == 20) goto L25;
        if (r4 != 23) goto L26;
    L13:
        r3.skipBits(3);
        goto L14
    L29:
        throw new UnsupportedOperationException();
    }

    public static Config parseAudioSpecificConfig(ParsableBitArray r7, boolean r8) throws ParserException {
        int r3 = getAudioObjectType(r7);
        int r4 = getSamplingFrequency(r7);
        int r5 = r7.readBits(4);
        String r6 = CODECS_STRING_PREFIX + r3;
        if (r3 != 5) goto L5;
    L6:
        r4 = getSamplingFrequency(r7);
        r3 = getAudioObjectType(r7);
        if (r3 != 22) goto L9;
        r5 = r7.readBits(4);
    L9:
        if (r8 == true) goto L11;
    L33:
        int r9 = AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE[r5];
        AnonymousClass1 r10 = null;
        if (r9 == (-1)) goto L38;
        return new Config(r4, r9, r6, r10);
    L38:
        throw ParserException.createForMalformedContainer(null, null);
    L11:
        if (r3 == 1) goto L24;
        if (r3 == 2) goto L24;
        if (r3 == 3) goto L24;
        if (r3 == 4) goto L24;
        if (r3 == 6) goto L24;
        if (r3 == 7) goto L24;
        if (r3 == 17) goto L24;
        switch(r3) {
            case 19: goto L24;
            case 20: goto L24;
            case 21: goto L24;
            case 22: goto L24;
            case 23: goto L24;
            default: goto L23;
        };
    L23:
        throw ParserException.createForUnsupportedContainerFeature("Unsupported audio object type: " + r3);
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
        int r11 = r7.readBits(2);
        if (r11 == 2) goto L32;
        if (r11 != 3) goto L33;
    L32:
        throw ParserException.createForUnsupportedContainerFeature("Unsupported epConfig: " + r11);
    L5:
        if (r3 != 29) goto L9;
        goto L6
    }
}
