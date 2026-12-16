package androidx.media3.common;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.dataflow.qual.Pure;
import org.jaudiotagger.audio.ogg.util.VorbisHeader;

/* JADX INFO: loaded from: classes2.dex */
public final class MimeTypes {
    public static final String APPLICATION_AIT = "application/vnd.dvb.ait";

    @UnstableApi
    public static final String APPLICATION_CAMERA_MOTION = "application/x-camera-motion";
    public static final String APPLICATION_CEA608 = "application/cea-608";
    public static final String APPLICATION_CEA708 = "application/cea-708";

    @UnstableApi
    public static final String APPLICATION_DEPTH_METADATA = "application/x-depth-metadata";
    public static final String APPLICATION_DVBSUBS = "application/dvbsubs";

    @UnstableApi
    public static final String APPLICATION_EMSG = "application/x-emsg";

    @UnstableApi
    public static final String APPLICATION_EXIF = "application/x-exif";

    @UnstableApi
    public static final String APPLICATION_EXTERNALLY_LOADED_IMAGE = "application/x-image-uri";

    @UnstableApi
    public static final String APPLICATION_ICY = "application/x-icy";
    public static final String APPLICATION_ID3 = "application/id3";
    public static final String APPLICATION_M3U8 = "application/x-mpegURL";
    public static final String APPLICATION_MATROSKA = "application/x-matroska";

    @UnstableApi
    public static final String APPLICATION_MEDIA3_CUES = "application/x-media3-cues";

    @UnstableApi
    public static final String APPLICATION_META = "application/meta";
    public static final String APPLICATION_MP4 = "application/mp4";
    public static final String APPLICATION_MP4CEA608 = "application/x-mp4-cea-608";
    public static final String APPLICATION_MP4VTT = "application/x-mp4-vtt";
    public static final String APPLICATION_MPD = "application/dash+xml";
    public static final String APPLICATION_PGS = "application/pgs";

    @Deprecated
    public static final String APPLICATION_RAWCC = "application/x-rawcc";
    public static final String APPLICATION_RTSP = "application/x-rtsp";

    @UnstableApi
    public static final String APPLICATION_SCTE35 = "application/x-scte35";
    public static final String APPLICATION_SDP = "application/sdp";
    public static final String APPLICATION_SS = "application/vnd.ms-sstr+xml";
    public static final String APPLICATION_SUBRIP = "application/x-subrip";
    public static final String APPLICATION_TTML = "application/ttml+xml";
    public static final String APPLICATION_TX3G = "application/x-quicktime-tx3g";
    public static final String APPLICATION_VOBSUB = "application/vobsub";
    public static final String APPLICATION_WEBM = "application/webm";
    public static final String AUDIO_AAC = "audio/mp4a-latm";
    public static final String AUDIO_AC3 = "audio/ac3";
    public static final String AUDIO_AC4 = "audio/ac4";
    public static final String AUDIO_ALAC = "audio/alac";
    public static final String AUDIO_ALAW = "audio/g711-alaw";
    public static final String AUDIO_AMR = "audio/amr";
    public static final String AUDIO_AMR_NB = "audio/3gpp";
    public static final String AUDIO_AMR_WB = "audio/amr-wb";
    public static final String AUDIO_DTS = "audio/vnd.dts";
    public static final String AUDIO_DTS_EXPRESS = "audio/vnd.dts.hd;profile=lbr";
    public static final String AUDIO_DTS_HD = "audio/vnd.dts.hd";

    @UnstableApi
    public static final String AUDIO_DTS_X = "audio/vnd.dts.uhd;profile=p2";

    @UnstableApi
    public static final String AUDIO_EXOPLAYER_MIDI = "audio/x-exoplayer-midi";
    public static final String AUDIO_E_AC3 = "audio/eac3";
    public static final String AUDIO_E_AC3_JOC = "audio/eac3-joc";
    public static final String AUDIO_FLAC = "audio/flac";

    @UnstableApi
    public static final String AUDIO_IAMF = "audio/iamf";

    @UnstableApi
    public static final String AUDIO_MATROSKA = "audio/x-matroska";
    public static final String AUDIO_MIDI = "audio/midi";
    public static final String AUDIO_MLAW = "audio/g711-mlaw";
    public static final String AUDIO_MP4 = "audio/mp4";
    public static final String AUDIO_MPEG = "audio/mpeg";
    public static final String AUDIO_MPEGH_MHA1 = "audio/mha1";
    public static final String AUDIO_MPEGH_MHM1 = "audio/mhm1";
    public static final String AUDIO_MPEG_L1 = "audio/mpeg-L1";
    public static final String AUDIO_MPEG_L2 = "audio/mpeg-L2";
    public static final String AUDIO_MSGSM = "audio/gsm";
    public static final String AUDIO_OGG = "audio/ogg";
    public static final String AUDIO_OPUS = "audio/opus";
    public static final String AUDIO_RAW = "audio/raw";
    public static final String AUDIO_TRUEHD = "audio/true-hd";

    @UnstableApi
    public static final String AUDIO_UNKNOWN = "audio/x-unknown";
    public static final String AUDIO_VORBIS = "audio/vorbis";
    public static final String AUDIO_WAV = "audio/wav";
    public static final String AUDIO_WEBM = "audio/webm";

    @UnstableApi
    public static final String BASE_TYPE_APPLICATION = "application";

    @UnstableApi
    public static final String BASE_TYPE_AUDIO = "audio";

    @UnstableApi
    public static final String BASE_TYPE_IMAGE = "image";

    @UnstableApi
    public static final String BASE_TYPE_TEXT = "text";

    @UnstableApi
    public static final String BASE_TYPE_VIDEO = "video";

    @UnstableApi
    public static final String CODEC_E_AC3_JOC = "ec+3";

    @UnstableApi
    public static final String IMAGE_AVIF = "image/avif";

    @UnstableApi
    public static final String IMAGE_BMP = "image/bmp";

    @UnstableApi
    public static final String IMAGE_HEIC = "image/heic";

    @UnstableApi
    public static final String IMAGE_HEIF = "image/heif";
    public static final String IMAGE_JPEG = "image/jpeg";

    @UnstableApi
    public static final String IMAGE_JPEG_R = "image/jpeg_r";

    @UnstableApi
    public static final String IMAGE_PNG = "image/png";

    @UnstableApi
    public static final String IMAGE_RAW = "image/raw";

    @UnstableApi
    public static final String IMAGE_WEBP = "image/webp";
    private static final Pattern MP4A_RFC_6381_CODEC_PATTERN = null;
    public static final String TEXT_SSA = "text/x-ssa";

    @UnstableApi
    public static final String TEXT_UNKNOWN = "text/x-unknown";
    public static final String TEXT_VTT = "text/vtt";

    @UnstableApi
    public static final String VIDEO_APV = "video/apv";
    public static final String VIDEO_AV1 = "video/av01";
    public static final String VIDEO_AVI = "video/x-msvideo";
    public static final String VIDEO_DIVX = "video/divx";
    public static final String VIDEO_DOLBY_VISION = "video/dolby-vision";

    @UnstableApi
    public static final String VIDEO_FLV = "video/x-flv";
    public static final String VIDEO_H263 = "video/3gpp";
    public static final String VIDEO_H264 = "video/avc";
    public static final String VIDEO_H265 = "video/hevc";

    @UnstableApi
    public static final String VIDEO_MATROSKA = "video/x-matroska";
    public static final String VIDEO_MJPEG = "video/mjpeg";
    public static final String VIDEO_MP2T = "video/mp2t";
    public static final String VIDEO_MP4 = "video/mp4";
    public static final String VIDEO_MP42 = "video/mp42";
    public static final String VIDEO_MP43 = "video/mp43";
    public static final String VIDEO_MP4V = "video/mp4v-es";
    public static final String VIDEO_MPEG = "video/mpeg";
    public static final String VIDEO_MPEG2 = "video/mpeg2";

    @UnstableApi
    public static final String VIDEO_MV_HEVC = "video/mv-hevc";
    public static final String VIDEO_OGG = "video/ogg";
    public static final String VIDEO_PS = "video/mp2p";

    @UnstableApi
    public static final String VIDEO_QUICK_TIME = "video/quicktime";

    @UnstableApi
    public static final String VIDEO_RAW = "video/raw";

    @UnstableApi
    public static final String VIDEO_UNKNOWN = "video/x-unknown";
    public static final String VIDEO_VC1 = "video/wvc1";

    @UnstableApi
    public static final String VIDEO_VP8 = "video/x-vnd.on2.vp8";

    @UnstableApi
    public static final String VIDEO_VP9 = "video/x-vnd.on2.vp9";
    public static final String VIDEO_WEBM = "video/webm";
    private static final ArrayList<CustomMimeType> customMimeTypes = null;

    private static final class CustomMimeType {
        public final String codecPrefix;
        public final String mimeType;
        public final int trackType;

        public CustomMimeType(String r3, String r4, int r5) {
            this.mimeType = r3;
            this.codecPrefix = r4;
            this.trackType = r5;
        }
    }

    @VisibleForTesting
    static final class Mp4aObjectType {
        public final int audioObjectTypeIndication;
        public final int objectTypeIndication;

        public Mp4aObjectType(int r3, int r4) {
            this.objectTypeIndication = r3;
            this.audioObjectTypeIndication = r4;
        }

        public int getEncoding() {
            int r3 = this.audioObjectTypeIndication;
            if (r3 != 2) goto L5;
            return 10;
        L5:
            if (r3 != 5) goto L7;
            return 11;
        L7:
            if (r3 != 29) goto L9;
            return 12;
        L9:
            if (r3 != 42) goto L11;
            return 16;
        L11:
            if (r3 != 22) goto L13;
            return 1073741824;
        L13:
            if (r3 == 23) goto L16;
            return 0;
        L16:
            return 15;
        }
    }

    static {
        customMimeTypes = new ArrayList();
        MP4A_RFC_6381_CODEC_PATTERN = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");
    }

    private MimeTypes() {
    }

    @UnstableApi
    public static boolean allSamplesAreSyncSamples(@Nullable String r4, @Nullable String r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        byte r3 = -1;
        switch(r4.hashCode()) {
            case -2123537834: goto L49;
            case -432837260: goto L45;
            case -432837259: goto L41;
            case -53558318: goto L37;
            case 187078296: goto L33;
            case 187094639: goto L29;
            case 1504578661: goto L25;
            case 1504619009: goto L21;
            case 1504831518: goto L17;
            case 1903231877: goto L13;
            case 1903589369: goto L9;
            default: goto L52;
        };
    L52:
        switch(r3) {
            case 0: goto L65;
            case 1: goto L65;
            case 2: goto L65;
            case 3: goto L54;
            case 4: goto L65;
            case 5: goto L65;
            case 6: goto L65;
            case 7: goto L65;
            case 8: goto L65;
            case 9: goto L65;
            case 10: goto L65;
            default: goto L53;
        };
    L53:
        return false;
    L54:
        if (r5 != null) goto L56;
        return false;
    L56:
        Mp4aObjectType r6 = getObjectTypeFromMp4aRFC6381CodecString(r5);
        if (r6 != null) goto L59;
        return false;
    L59:
        int r7 = r6.getEncoding();
        if (r7 != 0) goto L62;
    L64:
        return false;
    L62:
        if (r7 == 16) goto L64;
        return true;
    L65:
        return true;
    L9:
        if (r4.equals("audio/g711-mlaw") == false) goto L52;
        r3 = 10;
        goto L52
    L13:
        if (r4.equals("audio/g711-alaw") == false) goto L52;
        r3 = 9;
        goto L52
    L17:
        if (r4.equals("audio/mpeg") == false) goto L52;
        r3 = 8;
        goto L52
    L21:
        if (r4.equals("audio/flac") == false) goto L52;
        r3 = 7;
        goto L52
    L25:
        if (r4.equals("audio/eac3") == false) goto L52;
        r3 = 6;
        goto L52
    L29:
        if (r4.equals("audio/raw") == false) goto L52;
        r3 = 5;
        goto L52
    L33:
        if (r4.equals("audio/ac3") == false) goto L52;
        r3 = 4;
        goto L52
    L37:
        if (r4.equals("audio/mp4a-latm") == false) goto L52;
        r3 = 3;
        goto L52
    L41:
        if (r4.equals("audio/mpeg-L2") == false) goto L52;
        r3 = 2;
        goto L52
    L45:
        if (r4.equals("audio/mpeg-L1") == false) goto L52;
        r3 = 1;
        goto L52
    L49:
        if (r4.equals("audio/eac3-joc") == false) goto L52;
        r3 = 0;
        goto L52
    }

    @VisibleForTesting
    @UnstableApi
    public static void clearRegisteredCustomMimeTypes() {
        customMimeTypes.clear();
    }

    @UnstableApi
    public static boolean containsCodecsCorrespondingToMimeType(@Nullable String r3, String r4) {
        if (getCodecsCorrespondingToMimeType(r3, r4) == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Nullable
    @UnstableApi
    public static String getAudioMediaMimeType(@Nullable String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        String[] r6 = Util.splitCodecs(r5);
        int r3 = r6.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L13;
        String r7 = getMediaMimeType(r6[r4]);
        if (r7 == null) goto L12;
        if (isAudio(r7) == false) goto L12;
        return r7;
    L12:
        r4 = r4 + 1;
        goto L6
    L13:
        return null;
    }

    @Nullable
    @UnstableApi
    public static String getCodecsCorrespondingToMimeType(@Nullable String r6, @Nullable String r7) {
        if (r6 == null) goto L19;
        if (r7 == null) goto L19;
        String[] r8 = Util.splitCodecs(r6);
        StringBuilder r3 = new StringBuilder();
        int r4 = r8.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L16;
        String r9 = r8[r5];
        if (r7.equals(getMediaMimeType(r9)) == false) goto L14;
        if (r3.length() <= 0) goto L13;
        r3.append(",");
    L13:
        r3.append(r9);
    L14:
        r5 = r5 + 1;
        goto L7
    L16:
        if (r3.length() <= 0) goto L19;
        return r3.toString();
    L19:
        return null;
    }

    @Nullable
    private static String getCustomMimeTypeForCodec(String r4) {
        int r3 = customMimeTypes.size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L9;
        CustomMimeType r6 = customMimeTypes.get(r5);
        if (r4.startsWith(r6.codecPrefix) == true) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        return r6.mimeType;
    L9:
        return null;
    }

    @UnstableApi
    public static int getEncoding(String r8, @Nullable String r9) {
        r8.getClass();
        byte r7 = -1;
        switch(r8.hashCode()) {
            case -2123537834: goto L50;
            case -1365340241: goto L46;
            case -1095064472: goto L42;
            case -53558318: goto L38;
            case 187078296: goto L34;
            case 187078297: goto L30;
            case 550520934: goto L26;
            case 1504578661: goto L22;
            case 1504831518: goto L18;
            case 1504891608: goto L14;
            case 1505942594: goto L10;
            case 1556697186: goto L6;
            default: goto L53;
        };
    L53:
        switch(r7) {
            case 0: goto L76;
            case 1: goto L75;
            case 2: goto L74;
            case 3: goto L67;
            case 4: goto L66;
            case 5: goto L64;
            case 6: goto L62;
            case 7: goto L61;
            case 8: goto L60;
            case 9: goto L58;
            case 10: goto L57;
            case 11: goto L55;
            default: goto L54;
        };
    L54:
        return 0;
    L55:
        return 14;
    L57:
        return 8;
    L58:
        return 20;
    L60:
        return 9;
    L61:
        return 6;
    L62:
        return 30;
    L64:
        return 17;
    L66:
        return 5;
    L67:
        if (r9 != null) goto L69;
        return 0;
    L69:
        Mp4aObjectType r10 = getObjectTypeFromMp4aRFC6381CodecString(r9);
        if (r10 != null) goto L73;
        return 0;
    L73:
        return r10.getEncoding();
    L74:
        return 7;
    L75:
        return 8;
    L76:
        return 18;
    L6:
        if (r8.equals("audio/true-hd") == false) goto L53;
        r7 = 11;
        goto L53
    L10:
        if (r8.equals("audio/vnd.dts.hd") == false) goto L53;
        r7 = 10;
        goto L53
    L14:
        if (r8.equals("audio/opus") == false) goto L53;
        r7 = 9;
        goto L53
    L18:
        if (r8.equals("audio/mpeg") == false) goto L53;
        r7 = 8;
        goto L53
    L22:
        if (r8.equals("audio/eac3") == false) goto L53;
        r7 = 7;
        goto L53
    L26:
        if (r8.equals(AUDIO_DTS_X) == false) goto L53;
        r7 = 6;
        goto L53
    L30:
        if (r8.equals(AUDIO_AC4) == false) goto L53;
        r7 = 5;
        goto L53
    L34:
        if (r8.equals("audio/ac3") == false) goto L53;
        r7 = 4;
        goto L53
    L38:
        if (r8.equals("audio/mp4a-latm") == false) goto L53;
        r7 = 3;
        goto L53
    L42:
        if (r8.equals("audio/vnd.dts") == false) goto L53;
        r7 = 2;
        goto L53
    L46:
        if (r8.equals("audio/vnd.dts.hd;profile=lbr") == false) goto L53;
        r7 = 1;
        goto L53
    L50:
        if (r8.equals("audio/eac3-joc") == false) goto L53;
        r7 = 0;
        goto L53
    }

    @Nullable
    @UnstableApi
    public static String getMediaMimeType(@Nullable String r3) {
        String r4 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        String r5 = Ascii.f(r3.trim());
        if (r5.startsWith("avc1") == false) goto L8;
        return "video/avc";
    L8:
        if (r5.startsWith("avc3") == false) goto L11;
        return "video/avc";
    L11:
        if (r5.startsWith("hev1") == false) goto L13;
        return "video/hevc";
    L13:
        if (r5.startsWith("hvc1") == false) goto L16;
        return "video/hevc";
    L16:
        if (r5.startsWith("dvav") == false) goto L18;
        return VIDEO_DOLBY_VISION;
    L18:
        if (r5.startsWith("dva1") == false) goto L20;
        return VIDEO_DOLBY_VISION;
    L20:
        if (r5.startsWith("dvhe") == false) goto L22;
        return VIDEO_DOLBY_VISION;
    L22:
        if (r5.startsWith("dvh1") == false) goto L25;
        return VIDEO_DOLBY_VISION;
    L25:
        if (r5.startsWith("av01") == false) goto L29;
        return "video/av01";
    L29:
        if (r5.startsWith("vp9") == false) goto L31;
        return "video/x-vnd.on2.vp9";
    L31:
        if (r5.startsWith("vp09") == false) goto L34;
        return "video/x-vnd.on2.vp9";
    L34:
        if (r5.startsWith("vp8") == false) goto L36;
        return "video/x-vnd.on2.vp8";
    L36:
        if (r5.startsWith("vp08") == false) goto L39;
        return "video/x-vnd.on2.vp8";
    L39:
        if (r5.startsWith("mp4a") == false) goto L50;
        if (r5.startsWith("mp4a.") == false) goto L45;
        Mp4aObjectType r6 = getObjectTypeFromMp4aRFC6381CodecString(r5);
        if (r6 == null) goto L45;
        r4 = getMimeTypeFromMp4ObjectType(r6.objectTypeIndication);
    L45:
        if (r4 != null) goto L48;
        return "audio/mp4a-latm";
    L48:
        return r4;
    L50:
        if (r5.startsWith("mha1") == false) goto L54;
        return AUDIO_MPEGH_MHA1;
    L54:
        if (r5.startsWith("mhm1") == false) goto L58;
        return AUDIO_MPEGH_MHM1;
    L58:
        if (r5.startsWith("ac-3") == false) goto L60;
        return "audio/ac3";
    L60:
        if (r5.startsWith("dac3") == false) goto L63;
        return "audio/ac3";
    L63:
        if (r5.startsWith("ec-3") == false) goto L65;
        return "audio/eac3";
    L65:
        if (r5.startsWith("dec3") == false) goto L68;
        return "audio/eac3";
    L68:
        if (r5.startsWith(CODEC_E_AC3_JOC) == false) goto L72;
        return "audio/eac3-joc";
    L72:
        if (r5.startsWith("ac-4") == false) goto L74;
        return AUDIO_AC4;
    L74:
        if (r5.startsWith("dac4") == false) goto L77;
        return AUDIO_AC4;
    L77:
        if (r5.startsWith("dtsc") == false) goto L81;
        return "audio/vnd.dts";
    L81:
        if (r5.startsWith("dtse") == false) goto L85;
        return "audio/vnd.dts.hd;profile=lbr";
    L85:
        if (r5.startsWith("dtsh") == false) goto L87;
        return "audio/vnd.dts.hd";
    L87:
        if (r5.startsWith("dtsl") == false) goto L90;
        return "audio/vnd.dts.hd";
    L90:
        if (r5.startsWith("dtsx") == false) goto L94;
        return AUDIO_DTS_X;
    L94:
        if (r5.startsWith("opus") == false) goto L98;
        return "audio/opus";
    L98:
        if (r5.startsWith(VorbisHeader.CAPTURE_PATTERN) == false) goto L102;
        return "audio/vorbis";
    L102:
        if (r5.startsWith("flac") == false) goto L106;
        return "audio/flac";
    L106:
        if (r5.startsWith("stpp") == false) goto L110;
        return "application/ttml+xml";
    L110:
        if (r5.startsWith("wvtt") == false) goto L114;
        return "text/vtt";
    L114:
        if (r5.contains("cea708") == false) goto L118;
        return "application/cea-708";
    L118:
        if (r5.contains("eia608") == false) goto L120;
        return "application/cea-608";
    L120:
        if (r5.contains("cea608") == false) goto L123;
        return "application/cea-608";
    L123:
        return getCustomMimeTypeForCodec(r5);
    }

    @Nullable
    @UnstableApi
    public static String getMimeTypeFromMp4ObjectType(int r3) {
        if (r3 != 32) goto L5;
        return "video/mp4v-es";
    L5:
        if (r3 != 33) goto L7;
        return "video/avc";
    L7:
        if (r3 != 35) goto L9;
        return "video/hevc";
    L9:
        if (r3 != 64) goto L11;
        return "audio/mp4a-latm";
    L11:
        if (r3 != 163) goto L13;
        return "video/wvc1";
    L13:
        if (r3 != 177) goto L15;
        return "video/x-vnd.on2.vp9";
    L15:
        if (r3 != 221) goto L17;
        return "audio/vorbis";
    L17:
        if (r3 != 165) goto L19;
        return "audio/ac3";
    L19:
        if (r3 == 166) goto L40;
        switch(r3) {
            case 96: goto L38;
            case 97: goto L38;
            case 98: goto L38;
            case 99: goto L38;
            case 100: goto L38;
            case 101: goto L38;
            case 102: goto L58;
            case 103: goto L58;
            case 104: goto L58;
            case 105: goto L36;
            case 106: goto L34;
            case 107: goto L36;
            case 108: goto L32;
            default: goto L21;
        };
    L21:
        switch(r3) {
            case 169: goto L30;
            case 170: goto L28;
            case 171: goto L28;
            case 172: goto L30;
            case 173: goto L26;
            case 174: goto L24;
            default: goto L22;
        };
    L22:
        return null;
    L24:
        return AUDIO_AC4;
    L26:
        return "audio/opus";
    L28:
        return "audio/vnd.dts.hd";
    L30:
        return "audio/vnd.dts";
    L32:
        return "image/jpeg";
    L34:
        return "video/mpeg";
    L36:
        return "audio/mpeg";
    L38:
        return "video/mpeg2";
    L58:
        return "audio/mp4a-latm";
    L40:
        return "audio/eac3";
    }

    @Nullable
    @UnstableApi
    public static Byte getMp4ObjectTypeFromMimeType(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1003765268: goto L14;
            case -53558318: goto L10;
            case 1187890754: goto L6;
            default: goto L17;
        };
    L17:
        switch(r4) {
            case 0: goto L25;
            case 1: goto L23;
            case 2: goto L21;
            default: goto L18;
        };
    L18:
        return null;
    L21:
        return (byte) 32;
    L23:
        return (byte) 64;
    L25:
        return (byte) -35;
    L6:
        if (r3.equals("video/mp4v-es") == false) goto L17;
        r4 = 2;
        goto L17
    L10:
        if (r3.equals("audio/mp4a-latm") == false) goto L17;
        r4 = 1;
        goto L17
    L14:
        if (r3.equals("audio/vorbis") == false) goto L17;
        r4 = 0;
        goto L17
    }

    @Nullable
    @VisibleForTesting
    static Mp4aObjectType getObjectTypeFromMp4aRFC6381CodecString(String r3) {
        Matcher r4 = MP4A_RFC_6381_CODEC_PATTERN.matcher(r3);
        if (r4.matches() == true) goto L5;
        return null;
    L5:
        String r5 = (String) Preconditions.t(r4.group(1));
        String r6 = r4.group(2);
        int r7 = Integer.parseInt(r5, 16);     // Catch: NumberFormatException -> L13
        if (r6 == null) goto L10;
        int r8 = Integer.parseInt(r6);     // Catch: NumberFormatException -> L13
    L12:
        return new Mp4aObjectType(r7, r8);
    L10:
        r8 = 0;
    L16:
        return null;
    }

    @Nullable
    @UnstableApi
    public static String getTextMediaMimeType(@Nullable String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        String[] r6 = Util.splitCodecs(r5);
        int r3 = r6.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L13;
        String r7 = getMediaMimeType(r6[r4]);
        if (r7 == null) goto L12;
        if (isText(r7) == false) goto L12;
        return r7;
    L12:
        r4 = r4 + 1;
        goto L6
    L13:
        return null;
    }

    @Nullable
    @UnstableApi
    private static String getTopLevelType(@Nullable String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = r3.indexOf(47);
        if (r4 != (-1)) goto L9;
        return null;
    L9:
        return r3.substring(0, r4);
    }

    @UnstableApi
    public static int getTrackType(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return -1;
    L7:
        if (isAudio(r3) == false) goto L11;
        return 1;
    L11:
        if (isVideo(r3) == false) goto L15;
        return 2;
    L15:
        if (isText(r3) == false) goto L19;
        return 3;
    L19:
        if (isImage(r3) == false) goto L23;
        return 4;
    L23:
        if ("application/id3".equals(r3) == false) goto L25;
        return 5;
    L25:
        if ("application/x-emsg".equals(r3) == false) goto L27;
        return 5;
    L27:
        if ("application/x-scte35".equals(r3) == false) goto L29;
        return 5;
    L29:
        if (APPLICATION_ICY.equals(r3) == false) goto L31;
        return 5;
    L31:
        if (APPLICATION_AIT.equals(r3) == false) goto L33;
        return 5;
    L33:
        if (APPLICATION_META.equals(r3) == false) goto L36;
        return 5;
    L36:
        if ("application/x-camera-motion".equals(r3) == false) goto L40;
        return 6;
    L40:
        return getTrackTypeForCustomMimeType(r3);
    }

    private static int getTrackTypeForCustomMimeType(String r4) {
        int r3 = customMimeTypes.size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L9;
        CustomMimeType r6 = customMimeTypes.get(r5);
        if (r4.equals(r6.mimeType) == true) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        return r6.trackType;
    L9:
        return -1;
    }

    @UnstableApi
    public static int getTrackTypeOfCodec(String r3) {
        return getTrackType(getMediaMimeType(r3));
    }

    @Nullable
    @UnstableApi
    public static String getVideoMediaMimeType(@Nullable String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        String[] r6 = Util.splitCodecs(r5);
        int r3 = r6.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L13;
        String r7 = getMediaMimeType(r6[r4]);
        if (r7 == null) goto L12;
        if (isVideo(r7) == false) goto L12;
        return r7;
    L12:
        r4 = r4 + 1;
        goto L6
    L13:
        return null;
    }

    @UnstableApi
    public static boolean isAudio(@Nullable String r3) {
        return "audio".equals(getTopLevelType(r3));
    }

    @UnstableApi
    public static boolean isDolbyVisionCodec(@Nullable String r5, @Nullable String r6) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.startsWith("dvhe") == false) goto L8;
    L34:
        return true;
    L8:
        if (r5.startsWith("dvh1") == true) goto L34;
        if (r6 != null) goto L13;
        return false;
    L13:
        if (r6.startsWith("dvhe") == false) goto L17;
        if (r5.startsWith("hev1") == false) goto L17;
    L32:
        return true;
    L17:
        if (r6.startsWith("dvh1") == false) goto L21;
        if (r5.startsWith("hvc1") == true) goto L32;
    L21:
        if (r6.startsWith("dvav") == false) goto L25;
        if (r5.startsWith("avc3") == true) goto L32;
    L25:
        if (r6.startsWith("dva1") == false) goto L29;
        if (r5.startsWith("avc1") == true) goto L32;
    L29:
        if (r6.startsWith("dav1") == true) goto L31;
    L33:
        return false;
    L31:
        if (r5.startsWith("av01") == false) goto L33;
        goto L32
    }

    @UnstableApi
    public static boolean isImage(@Nullable String r3) {
        if ("image".equals(getTopLevelType(r3)) == false) goto L5;
        return true;
    L5:
        if (APPLICATION_EXTERNALLY_LOADED_IMAGE.equals(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @UnstableApi
    public static boolean isMatroska(@Nullable String r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.startsWith("video/webm") == false) goto L8;
        return true;
    L8:
        if (r3.startsWith("audio/webm") == false) goto L10;
        return true;
    L10:
        if (r3.startsWith("application/webm") == false) goto L12;
        return true;
    L12:
        if (r3.startsWith(VIDEO_MATROSKA) == false) goto L14;
        return true;
    L14:
        if (r3.startsWith(AUDIO_MATROSKA) == false) goto L16;
        return true;
    L16:
        if (r3.startsWith(APPLICATION_MATROSKA) == true) goto L25;
        return false;
    L25:
        return true;
    }

    @UnstableApi
    @Pure
    public static boolean isText(@Nullable String r3) {
        if ("text".equals(getTopLevelType(r3)) == false) goto L5;
        return true;
    L5:
        if (APPLICATION_MEDIA3_CUES.equals(r3) == false) goto L7;
        return true;
    L7:
        if ("application/cea-608".equals(r3) == false) goto L9;
        return true;
    L9:
        if ("application/cea-708".equals(r3) == false) goto L11;
        return true;
    L11:
        if ("application/x-mp4-cea-608".equals(r3) == false) goto L13;
        return true;
    L13:
        if ("application/x-subrip".equals(r3) == false) goto L15;
        return true;
    L15:
        if ("application/ttml+xml".equals(r3) == false) goto L17;
        return true;
    L17:
        if ("application/x-quicktime-tx3g".equals(r3) == false) goto L19;
        return true;
    L19:
        if ("application/x-mp4-vtt".equals(r3) == false) goto L21;
        return true;
    L21:
        if ("application/x-rawcc".equals(r3) == false) goto L23;
        return true;
    L23:
        if ("application/vobsub".equals(r3) == false) goto L25;
        return true;
    L25:
        if ("application/pgs".equals(r3) == false) goto L27;
        return true;
    L27:
        if ("application/dvbsubs".equals(r3) == true) goto L44;
        return false;
    L44:
        return true;
    }

    @UnstableApi
    public static boolean isVideo(@Nullable String r3) {
        return "video".equals(getTopLevelType(r3));
    }

    @UnstableApi
    public static String normalizeMimeType(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = Ascii.f(r3);
        r4.getClass();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case -1833600100: goto L33;
            case -1007807498: goto L29;
            case -979095690: goto L25;
            case -586683234: goto L21;
            case -432836268: goto L17;
            case -432836267: goto L13;
            case 187090231: goto L9;
            default: goto L36;
        };
    L36:
        switch(r5) {
            case 0: goto L50;
            case 1: goto L48;
            case 2: goto L46;
            case 3: goto L44;
            case 4: goto L42;
            case 5: goto L40;
            case 6: goto L38;
            default: goto L37;
        };
    L37:
        return r4;
    L38:
        return "audio/mpeg";
    L40:
        return "audio/mpeg-L2";
    L42:
        return "audio/mpeg-L1";
    L44:
        return AUDIO_WAV;
    L46:
        return "application/x-mpegURL";
    L48:
        return "audio/flac";
    L50:
        return VIDEO_MV_HEVC;
    L9:
        if (r4.equals("audio/mp3") == false) goto L36;
        r5 = 6;
        goto L36
    L13:
        if (r4.equals("audio/mpeg-l2") == false) goto L36;
        r5 = 5;
        goto L36
    L17:
        if (r4.equals("audio/mpeg-l1") == false) goto L36;
        r5 = 4;
        goto L36
    L21:
        if (r4.equals("audio/x-wav") == false) goto L36;
        r5 = 3;
        goto L36
    L25:
        if (r4.equals("application/x-mpegurl") == false) goto L36;
        r5 = 2;
        goto L36
    L29:
        if (r4.equals("audio/x-flac") == false) goto L36;
        r5 = 1;
        goto L36
    L33:
        if (r4.equals("video/x-mvhevc") == false) goto L36;
        r5 = 0;
        goto L36
    }

    @UnstableApi
    public static void registerCustomMimeType(String r3, String r4, int r5) {
        CustomMimeType r6 = new CustomMimeType(r3, r4, r5);
        int r7 = customMimeTypes.size();
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L8;
        ArrayList<CustomMimeType> r9 = customMimeTypes;
        if (r3.equals(r9.get(r8).mimeType) == true) goto L6;
        r8 = r8 + 1;
        goto L3
    L6:
        r9.remove(r8);
    L8:
        customMimeTypes.add(r6);
    }
}
