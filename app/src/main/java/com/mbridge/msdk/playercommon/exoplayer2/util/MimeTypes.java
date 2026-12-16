package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import org.jaudiotagger.audio.ogg.util.VorbisHeader;

/* JADX INFO: loaded from: classes5.dex */
public final class MimeTypes {
    public static final String APPLICATION_CAMERA_MOTION = "application/x-camera-motion";
    public static final String APPLICATION_CEA608 = "application/cea-608";
    public static final String APPLICATION_CEA708 = "application/cea-708";
    public static final String APPLICATION_DVBSUBS = "application/dvbsubs";
    public static final String APPLICATION_EMSG = "application/x-emsg";
    public static final String APPLICATION_EXIF = "application/x-exif";
    public static final String APPLICATION_ID3 = "application/id3";
    public static final String APPLICATION_M3U8 = "application/x-mpegURL";
    public static final String APPLICATION_MP4 = "application/mp4";
    public static final String APPLICATION_MP4CEA608 = "application/x-mp4-cea-608";
    public static final String APPLICATION_MP4VTT = "application/x-mp4-vtt";
    public static final String APPLICATION_MPD = "application/dash+xml";
    public static final String APPLICATION_PGS = "application/pgs";
    public static final String APPLICATION_RAWCC = "application/x-rawcc";
    public static final String APPLICATION_SCTE35 = "application/x-scte35";
    public static final String APPLICATION_SS = "application/vnd.ms-sstr+xml";
    public static final String APPLICATION_SUBRIP = "application/x-subrip";
    public static final String APPLICATION_TTML = "application/ttml+xml";
    public static final String APPLICATION_TX3G = "application/x-quicktime-tx3g";
    public static final String APPLICATION_VOBSUB = "application/vobsub";
    public static final String APPLICATION_WEBM = "application/webm";
    public static final String AUDIO_AAC = "audio/mp4a-latm";
    public static final String AUDIO_AC3 = "audio/ac3";
    public static final String AUDIO_ALAC = "audio/alac";
    public static final String AUDIO_ALAW = "audio/g711-alaw";
    public static final String AUDIO_AMR_NB = "audio/3gpp";
    public static final String AUDIO_AMR_WB = "audio/amr-wb";
    public static final String AUDIO_DTS = "audio/vnd.dts";
    public static final String AUDIO_DTS_EXPRESS = "audio/vnd.dts.hd;profile=lbr";
    public static final String AUDIO_DTS_HD = "audio/vnd.dts.hd";
    public static final String AUDIO_E_AC3 = "audio/eac3";
    public static final String AUDIO_E_AC3_JOC = "audio/eac3-joc";
    public static final String AUDIO_FLAC = "audio/flac";
    public static final String AUDIO_MLAW = "audio/g711-mlaw";
    public static final String AUDIO_MP4 = "audio/mp4";
    public static final String AUDIO_MPEG = "audio/mpeg";
    public static final String AUDIO_MPEG_L1 = "audio/mpeg-L1";
    public static final String AUDIO_MPEG_L2 = "audio/mpeg-L2";
    public static final String AUDIO_MSGSM = "audio/gsm";
    public static final String AUDIO_OPUS = "audio/opus";
    public static final String AUDIO_RAW = "audio/raw";
    public static final String AUDIO_TRUEHD = "audio/true-hd";
    public static final String AUDIO_UNKNOWN = "audio/x-unknown";
    public static final String AUDIO_VORBIS = "audio/vorbis";
    public static final String AUDIO_WEBM = "audio/webm";
    public static final String BASE_TYPE_APPLICATION = "application";
    public static final String BASE_TYPE_AUDIO = "audio";
    public static final String BASE_TYPE_TEXT = "text";
    public static final String BASE_TYPE_VIDEO = "video";
    public static final String TEXT_SSA = "text/x-ssa";
    public static final String TEXT_VTT = "text/vtt";
    public static final String VIDEO_H263 = "video/3gpp";
    public static final String VIDEO_H264 = "video/avc";
    public static final String VIDEO_H265 = "video/hevc";
    public static final String VIDEO_MP4 = "video/mp4";
    public static final String VIDEO_MP4V = "video/mp4v-es";
    public static final String VIDEO_MPEG = "video/mpeg";
    public static final String VIDEO_MPEG2 = "video/mpeg2";
    public static final String VIDEO_UNKNOWN = "video/x-unknown";
    public static final String VIDEO_VC1 = "video/wvc1";
    public static final String VIDEO_VP8 = "video/x-vnd.on2.vp8";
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

    static {
        customMimeTypes = new ArrayList();
    }

    private MimeTypes() {
    }

    @Nullable
    public static String getAudioMediaMimeType(@Nullable String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        String[] r6 = Util.split(r5, ",");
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

    public static int getEncoding(String r4) {
        r4.getClass();
        byte r3 = -1;
        switch(r4.hashCode()) {
            case -2123537834: goto L26;
            case -1095064472: goto L22;
            case 187078296: goto L18;
            case 1504578661: goto L14;
            case 1505942594: goto L10;
            case 1556697186: goto L6;
            default: goto L29;
        };
    L29:
        switch(r3) {
            case 0: goto L38;
            case 1: goto L36;
            case 2: goto L35;
            case 3: goto L38;
            case 4: goto L33;
            case 5: goto L31;
            default: goto L30;
        };
    L30:
        return 0;
    L31:
        return 14;
    L33:
        return 8;
    L35:
        return 5;
    L36:
        return 7;
    L38:
        return 6;
    L6:
        if (r4.equals("audio/true-hd") == false) goto L29;
        r3 = 5;
        goto L29
    L10:
        if (r4.equals("audio/vnd.dts.hd") == false) goto L29;
        r3 = 4;
        goto L29
    L14:
        if (r4.equals("audio/eac3") == false) goto L29;
        r3 = 3;
        goto L29
    L18:
        if (r4.equals("audio/ac3") == false) goto L29;
        r3 = 2;
        goto L29
    L22:
        if (r4.equals("audio/vnd.dts") == false) goto L29;
        r3 = 1;
        goto L29
    L26:
        if (r4.equals("audio/eac3-joc") == false) goto L29;
        r3 = 0;
        goto L29
    }

    @Nullable
    public static String getMediaMimeType(@Nullable String r3) {
        String r4 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        String r5 = r3.trim();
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
        if (r5.startsWith("vp9") == false) goto L18;
        return "video/x-vnd.on2.vp9";
    L18:
        if (r5.startsWith("vp09") == false) goto L21;
        return "video/x-vnd.on2.vp9";
    L21:
        if (r5.startsWith("vp8") == false) goto L23;
        return "video/x-vnd.on2.vp8";
    L23:
        if (r5.startsWith("vp08") == false) goto L26;
        return "video/x-vnd.on2.vp8";
    L26:
        if (r5.startsWith("mp4a") == false) goto L37;
        if (r5.startsWith("mp4a.") == false) goto L33;
        String r6 = r5.substring(5);
        if (r6.length() < 2) goto L33;
        r4 = getMimeTypeFromMp4ObjectType(Integer.parseInt(Util.toUpperInvariant(r6.substring(0, 2)), 16));     // Catch: NumberFormatException -> L86
    L33:
        if (r4 != null) goto L89;
        return "audio/mp4a-latm";
    L89:
        return r4;
    L37:
        if (r5.startsWith("ac-3") == false) goto L39;
        return "audio/ac3";
    L39:
        if (r5.startsWith("dac3") == false) goto L42;
        return "audio/ac3";
    L42:
        if (r5.startsWith("ec-3") == false) goto L44;
        return "audio/eac3";
    L44:
        if (r5.startsWith("dec3") == false) goto L47;
        return "audio/eac3";
    L47:
        if (r5.startsWith(androidx.media3.common.MimeTypes.CODEC_E_AC3_JOC) == false) goto L51;
        return "audio/eac3-joc";
    L51:
        if (r5.startsWith("dtsc") == false) goto L53;
        return "audio/vnd.dts";
    L53:
        if (r5.startsWith("dtse") == false) goto L56;
        return "audio/vnd.dts";
    L56:
        if (r5.startsWith("dtsh") == false) goto L58;
        return "audio/vnd.dts.hd";
    L58:
        if (r5.startsWith("dtsl") == false) goto L61;
        return "audio/vnd.dts.hd";
    L61:
        if (r5.startsWith("opus") == false) goto L65;
        return "audio/opus";
    L65:
        if (r5.startsWith(VorbisHeader.CAPTURE_PATTERN) == false) goto L69;
        return "audio/vorbis";
    L69:
        return getCustomMimeTypeForCodec(r5);
    }

    @Nullable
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
        if (r3 != 165) goto L17;
        return "audio/ac3";
    L17:
        if (r3 == 166) goto L34;
        switch(r3) {
            case 96: goto L32;
            case 97: goto L32;
            case 98: goto L32;
            case 99: goto L32;
            case 100: goto L32;
            case 101: goto L32;
            case 102: goto L50;
            case 103: goto L50;
            case 104: goto L50;
            case 105: goto L30;
            case 106: goto L28;
            case 107: goto L30;
            default: goto L19;
        };
    L19:
        switch(r3) {
            case 169: goto L26;
            case 170: goto L24;
            case 171: goto L24;
            case 172: goto L26;
            case 173: goto L22;
            default: goto L20;
        };
    L20:
        return null;
    L22:
        return "audio/opus";
    L24:
        return "audio/vnd.dts.hd";
    L26:
        return "audio/vnd.dts";
    L28:
        return "video/mpeg";
    L30:
        return "audio/mpeg";
    L32:
        return "video/mpeg2";
    L50:
        return "audio/mp4a-latm";
    L34:
        return "audio/eac3";
    }

    @Nullable
    private static String getTopLevelType(@Nullable String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = r3.indexOf(47);
        if (r4 == (-1)) goto L10;
        return r3.substring(0, r4);
    L10:
        throw new IllegalArgumentException("Invalid mime type: " + r3);
    }

    public static int getTrackType(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return -1;
    L7:
        if (isAudio(r3) == false) goto L11;
        return 1;
    L11:
        if (isVideo(r3) == false) goto L15;
        return 2;
    L15:
        if (isText(r3) == false) goto L17;
        return 3;
    L17:
        if ("application/cea-608".equals(r3) == false) goto L19;
        return 3;
    L19:
        if ("application/cea-708".equals(r3) == false) goto L21;
        return 3;
    L21:
        if ("application/x-mp4-cea-608".equals(r3) == false) goto L23;
        return 3;
    L23:
        if ("application/x-subrip".equals(r3) == false) goto L25;
        return 3;
    L25:
        if ("application/ttml+xml".equals(r3) == false) goto L27;
        return 3;
    L27:
        if ("application/x-quicktime-tx3g".equals(r3) == false) goto L29;
        return 3;
    L29:
        if ("application/x-mp4-vtt".equals(r3) == false) goto L31;
        return 3;
    L31:
        if ("application/x-rawcc".equals(r3) == false) goto L33;
        return 3;
    L33:
        if ("application/vobsub".equals(r3) == false) goto L35;
        return 3;
    L35:
        if ("application/pgs".equals(r3) == false) goto L37;
        return 3;
    L37:
        if ("application/dvbsubs".equals(r3) == false) goto L40;
        return 3;
    L40:
        if ("application/id3".equals(r3) == false) goto L42;
        return 4;
    L42:
        if ("application/x-emsg".equals(r3) == false) goto L44;
        return 4;
    L44:
        if ("application/x-scte35".equals(r3) == false) goto L46;
        return 4;
    L46:
        if ("application/x-camera-motion".equals(r3) == false) goto L49;
        return 4;
    L49:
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

    public static int getTrackTypeOfCodec(String r3) {
        return getTrackType(getMediaMimeType(r3));
    }

    @Nullable
    public static String getVideoMediaMimeType(@Nullable String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        String[] r6 = Util.split(r5, ",");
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

    public static boolean isApplication(String r3) {
        return "application".equals(getTopLevelType(r3));
    }

    public static boolean isAudio(String r3) {
        return "audio".equals(getTopLevelType(r3));
    }

    public static boolean isText(String r3) {
        return "text".equals(getTopLevelType(r3));
    }

    public static boolean isVideo(String r3) {
        return "video".equals(getTopLevelType(r3));
    }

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
