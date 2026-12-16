package org.jaudiotagger.audio.mp4.atom;

import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4EsdsBox extends AbstractMp4Box {
    public static final int AVERAGE_BITRATE_LENGTH = 4;
    public static final int BUFFER_SIZE_LENGTH = 3;
    public static final int CHANNEL_FLAGS_LENGTH = 1;
    public static final int CONFIG_TYPE_LENGTH = 1;
    public static final int DESCRIPTOR_OBJECT_TYPE_LENGTH = 1;
    public static final int DESCRIPTOR_TYPE_LENGTH = 1;
    public static final int ES_ID_LENGTH = 2;
    private static final int FILLER_END = 254;
    private static final int FILLER_OTHER = 129;
    private static final int FILLER_START = 128;
    public static final int MAX_BITRATE_LENGTH = 4;
    public static final int OBJECT_TYPE_LENGTH = 1;
    public static final int OTHER_FLAG_LENGTH = 3;
    private static final int SECTION_FIVE = 5;
    private static final int SECTION_FOUR = 4;
    private static final int SECTION_SIX = 6;
    private static final int SECTION_THREE = 3;
    public static final int STREAM_PRIORITY_LENGTH = 1;
    public static final int STREAM_TYPE_LENGTH = 1;
    public static final int VERSION_FLAG_LENGTH = 1;
    private static Map<Integer, AudioProfile> audioProfileMap;
    private static Map<Integer, Kind> kindMap;
    private AudioProfile audioProfile;
    private int avgBitrate;
    private Kind kind;
    private int maxBitrate;
    private int numberOfChannels;

    public static final enum AudioProfile extends Enum<AudioProfile> {
        private static final /* synthetic */ AudioProfile[] $VALUES = null;
        public static final AudioProfile CELP = null;
        public static final AudioProfile HILN = null;
        public static final AudioProfile HVXC = null;
        public static final AudioProfile LOW_COMPLEXITY = null;
        public static final AudioProfile MAIN = null;
        public static final AudioProfile MAIN_SYNTHESIS = null;
        public static final AudioProfile SCALEABLE = null;
        public static final AudioProfile TTSI = null;
        public static final AudioProfile TWIN_VQ = null;
        public static final AudioProfile T_F = null;
        public static final AudioProfile T_F_LC = null;
        public static final AudioProfile T_F_MAIN = null;
        public static final AudioProfile WAVETABLE = null;
        private String description;
        private int id;

        static {
            AudioProfile r3 = new AudioProfile("MAIN", 0, 1, "Main");
            MAIN = r3;
            AudioProfile r4 = new AudioProfile("LOW_COMPLEXITY", 1, 2, "Low Complexity");
            LOW_COMPLEXITY = r4;
            AudioProfile r5 = new AudioProfile("SCALEABLE", 2, 3, "Scaleable Sample rate");
            SCALEABLE = r5;
            AudioProfile r6 = new AudioProfile("T_F", 3, 4, "T/F");
            T_F = r6;
            AudioProfile r7 = new AudioProfile("T_F_MAIN", 4, 5, "T/F Main");
            T_F_MAIN = r7;
            AudioProfile r8 = new AudioProfile("T_F_LC", 5, 6, "T/F LC");
            T_F_LC = r8;
            AudioProfile r9 = new AudioProfile("TWIN_VQ", 6, 7, "TWIN");
            TWIN_VQ = r9;
            AudioProfile r10 = new AudioProfile("CELP", 7, 8, "CELP");
            CELP = r10;
            AudioProfile r11 = new AudioProfile("HVXC", 8, 9, "HVXC");
            HVXC = r11;
            AudioProfile r12 = new AudioProfile("HILN", 9, 10, "HILN");
            HILN = r12;
            AudioProfile r13 = new AudioProfile("TTSI", 10, 11, "TTSI");
            TTSI = r13;
            AudioProfile r14 = new AudioProfile("MAIN_SYNTHESIS", 11, 12, "MAIN_SYNTHESIS");
            MAIN_SYNTHESIS = r14;
            AudioProfile r15 = new AudioProfile("WAVETABLE", 12, 13, "WAVETABLE");
            WAVETABLE = r15;
            $VALUES = new AudioProfile[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15};
        }

        private AudioProfile(String r3, int r4, int r5, String r6) {
            super(r3, r4);
            this.id = r5;
            this.description = r6;
        }

        public static AudioProfile valueOf(String r3) {
            return (AudioProfile) Enum.valueOf(AudioProfile.class, r3);
        }

        public static AudioProfile[] values() {
            return (AudioProfile[]) $VALUES.clone();
        }

        public String getDescription() {
            return this.description;
        }

        public int getId() {
            return this.id;
        }
    }

    public static final enum Kind extends Enum<Kind> {
        private static final /* synthetic */ Kind[] $VALUES = null;
        public static final Kind ADPCM_AUDIO = null;
        public static final Kind ALAW_AUDIO = null;
        public static final Kind DOLBY_V3_AUDIO = null;
        public static final Kind H261_VIDEO = null;
        public static final Kind H263_VIDEO = null;
        public static final Kind H264_VIDEO = null;
        public static final Kind JPEG_VIDEO = null;
        public static final Kind MPEG1_ADTS = null;
        public static final Kind MPEG1_VIDEO = null;
        public static final Kind MPEG2_422_VIDEO = null;
        public static final Kind MPEG2_ADTS_MAIN = null;
        public static final Kind MPEG2_HIGH_VIDEO = null;
        public static final Kind MPEG2_MAIN_VIDEO = null;
        public static final Kind MPEG2_SIMPLE_VIDEO = null;
        public static final Kind MPEG2_SNR_VIDEO = null;
        public static final Kind MPEG2_SPATIAL_VIDEO = null;
        public static final Kind MPEG4_ADTS_LOW_COMPLEXITY = null;
        public static final Kind MPEG4_ADTS_MAIN = null;
        public static final Kind MPEG4_ADTS_SCALEABLE_SAMPLING = null;
        public static final Kind MPEG4_AUDIO = null;
        public static final Kind MPEG4_AVC_PPS = null;
        public static final Kind MPEG4_AVC_SPS = null;
        public static final Kind MPEG4_VIDEO = null;
        public static final Kind MULAW_AUDIO = null;
        public static final Kind PCM_BIG_ENDIAN_AUDIO = null;
        public static final Kind PCM_LITTLE_ENDIAN_AUDIO = null;
        public static final Kind PRIVATE_AUDIO = null;
        public static final Kind PRIVATE_VIDEO = null;
        public static final Kind V1 = null;
        public static final Kind V2 = null;
        public static final Kind VORBIS_AUDIO = null;
        public static final Kind YV12_VIDEO = null;
        private int id;

        static {
            Kind r3 = new Kind("V1", 0, 1);
            V1 = r3;
            Kind r4 = new Kind("V2", 1, 2);
            V2 = r4;
            Kind r5 = new Kind("MPEG4_VIDEO", 2, 32);
            MPEG4_VIDEO = r5;
            Kind r6 = new Kind("MPEG4_AVC_SPS", 3, 33);
            MPEG4_AVC_SPS = r6;
            Kind r7 = new Kind("MPEG4_AVC_PPS", 4, 34);
            MPEG4_AVC_PPS = r7;
            Kind r8 = new Kind("MPEG4_AUDIO", 5, 64);
            MPEG4_AUDIO = r8;
            Kind r9 = new Kind("MPEG2_SIMPLE_VIDEO", 6, 96);
            MPEG2_SIMPLE_VIDEO = r9;
            Kind r10 = new Kind("MPEG2_MAIN_VIDEO", 7, 97);
            MPEG2_MAIN_VIDEO = r10;
            Kind r11 = new Kind("MPEG2_SNR_VIDEO", 8, 98);
            MPEG2_SNR_VIDEO = r11;
            Kind r12 = new Kind("MPEG2_SPATIAL_VIDEO", 9, 99);
            MPEG2_SPATIAL_VIDEO = r12;
            Kind r13 = new Kind("MPEG2_HIGH_VIDEO", 10, 100);
            MPEG2_HIGH_VIDEO = r13;
            Kind r14 = new Kind("MPEG2_422_VIDEO", 11, 101);
            MPEG2_422_VIDEO = r14;
            Kind r15 = new Kind("MPEG4_ADTS_MAIN", 12, 102);
            MPEG4_ADTS_MAIN = r15;
            Kind r16 = new Kind("MPEG4_ADTS_LOW_COMPLEXITY", 13, 103);
            MPEG4_ADTS_LOW_COMPLEXITY = r16;
            Kind r17 = new Kind("MPEG4_ADTS_SCALEABLE_SAMPLING", 14, 104);
            MPEG4_ADTS_SCALEABLE_SAMPLING = r17;
            Kind r18 = new Kind("MPEG2_ADTS_MAIN", 15, 105);
            MPEG2_ADTS_MAIN = r18;
            Kind r19 = new Kind("MPEG1_VIDEO", 16, 106);
            MPEG1_VIDEO = r19;
            Kind r20 = new Kind("MPEG1_ADTS", 17, 107);
            MPEG1_ADTS = r20;
            Kind r21 = new Kind("JPEG_VIDEO", 18, 108);
            JPEG_VIDEO = r21;
            Kind r22 = new Kind("PRIVATE_AUDIO", 19, 192);
            PRIVATE_AUDIO = r22;
            Kind r23 = new Kind("PRIVATE_VIDEO", 20, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE);
            PRIVATE_VIDEO = r23;
            Kind r24 = new Kind("PCM_LITTLE_ENDIAN_AUDIO", 21, 224);
            PCM_LITTLE_ENDIAN_AUDIO = r24;
            Kind r25 = new Kind("VORBIS_AUDIO", 22, 225);
            VORBIS_AUDIO = r25;
            Kind r26 = new Kind("DOLBY_V3_AUDIO", 23, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE);
            DOLBY_V3_AUDIO = r26;
            Kind r27 = new Kind("ALAW_AUDIO", 24, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE);
            ALAW_AUDIO = r27;
            Kind r28 = new Kind("MULAW_AUDIO", 25, 228);
            MULAW_AUDIO = r28;
            Kind r29 = new Kind("ADPCM_AUDIO", 26, 229);
            ADPCM_AUDIO = r29;
            Kind r30 = new Kind("PCM_BIG_ENDIAN_AUDIO", 27, 230);
            PCM_BIG_ENDIAN_AUDIO = r30;
            Kind r31 = new Kind("YV12_VIDEO", 28, 240);
            YV12_VIDEO = r31;
            Kind r32 = new Kind("H264_VIDEO", 29, WebmConstants.MkvEbmlElement.CUE_CLUSTER_POSITION);
            H264_VIDEO = r32;
            Kind r33 = new Kind("H263_VIDEO", 30, 242);
            H263_VIDEO = r33;
            Kind r34 = new Kind("H261_VIDEO", 31, 243);
            H261_VIDEO = r34;
            $VALUES = new Kind[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34};
        }

        private Kind(String r3, int r4, int r5) {
            super(r3, r4);
            this.id = r5;
        }

        public static Kind valueOf(String r3) {
            return (Kind) Enum.valueOf(Kind.class, r3);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }

        public int getId() {
            return this.id;
        }
    }

    static {
        kindMap = new HashMap();
        Kind[] r3 = Kind.values();
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        Kind r7 = r3[r6];
        kindMap.put(Integer.valueOf(r7.getId()), r7);
        r6 = r6 + 1;
        goto L3
    L5:
        audioProfileMap = new HashMap();
        AudioProfile[] r8 = AudioProfile.values();
        int r9 = r8.length;
    L6:
        if (r5 >= r9) goto L8;
        AudioProfile r10 = r8[r5];
        audioProfileMap.put(Integer.valueOf(r10.getId()), r10);
        r5 = r5 + 1;
        goto L6
    }

    public Mp4EsdsBox(Mp4BoxHeader r4, ByteBuffer r5) {
        this.header = r4;
        r5.order(ByteOrder.BIG_ENDIAN);
        r5.position(r5.position() + 4);
        if (r5.get() != 3) goto L6;
        processSectionHeader(r5);
        r5.position(r5.position() + 3);
    L6:
        if (r5.get() != 4) goto L9;
        processSectionHeader(r5);
        this.kind = kindMap.get(Integer.valueOf(r5.get()));
        r5.position(r5.position() + 4);
        this.maxBitrate = r5.getInt();
        this.avgBitrate = r5.getInt();
    L9:
        if (r5.get() != 5) goto L12;
        processSectionHeader(r5);
        this.audioProfile = audioProfileMap.get(Integer.valueOf(r5.get() >> 3));
        this.numberOfChannels = (r5.get() << 1) >> 4;
        return;
    }

    public AudioProfile getAudioProfile() {
        return this.audioProfile;
    }

    public int getAvgBitrate() {
        return this.avgBitrate;
    }

    public Kind getKind() {
        return this.kind;
    }

    public int getMaxBitrate() {
        return this.maxBitrate;
    }

    public int getNumberOfChannels() {
        return this.numberOfChannels;
    }

    public int processSectionHeader(ByteBuffer r4) {
        byte r3 = r4.get();
        int r5 = r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r5 != 128) goto L5;
    L11:
        r4.get();
        r4.get();
        return Utils.u(r4.get());
    L5:
        if (r5 == 129) goto L11;
        if (r5 == FILLER_END) goto L11;
        return Utils.u(r3);
    }
}
