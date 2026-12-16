package androidx.media3.common;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FileTypes {
    public static final int AC3 = 0;
    public static final int AC4 = 1;
    public static final int ADTS = 2;
    public static final int AMR = 3;
    public static final int AVI = 16;
    public static final int AVIF = 21;
    public static final int BMP = 19;
    private static final String EXTENSION_AAC = ".aac";
    private static final String EXTENSION_AC3 = ".ac3";
    private static final String EXTENSION_AC4 = ".ac4";
    private static final String EXTENSION_ADTS = ".adts";
    private static final String EXTENSION_AMR = ".amr";
    private static final String EXTENSION_AVI = ".avi";
    private static final String EXTENSION_AVIF = ".avif";
    private static final String EXTENSION_BMP = ".bmp";
    private static final String EXTENSION_DIB = ".dib";
    private static final String EXTENSION_EC3 = ".ec3";
    private static final String EXTENSION_FLAC = ".flac";
    private static final String EXTENSION_FLV = ".flv";
    private static final String EXTENSION_HEIC = ".heic";
    private static final String EXTENSION_HEIF = ".heif";
    private static final String EXTENSION_JPEG = ".jpeg";
    private static final String EXTENSION_JPG = ".jpg";
    private static final String EXTENSION_M2P = ".m2p";
    private static final String EXTENSION_MID = ".mid";
    private static final String EXTENSION_MIDI = ".midi";
    private static final String EXTENSION_MP3 = ".mp3";
    private static final String EXTENSION_MP4 = ".mp4";
    private static final String EXTENSION_MPEG = ".mpeg";
    private static final String EXTENSION_MPG = ".mpg";
    private static final String EXTENSION_OPUS = ".opus";
    private static final String EXTENSION_PNG = ".png";
    private static final String EXTENSION_PREFIX_CMF = ".cmf";
    private static final String EXTENSION_PREFIX_M4 = ".m4";
    private static final String EXTENSION_PREFIX_MK = ".mk";
    private static final String EXTENSION_PREFIX_MP4 = ".mp4";
    private static final String EXTENSION_PREFIX_OG = ".og";
    private static final String EXTENSION_PREFIX_TS = ".ts";
    private static final String EXTENSION_PS = ".ps";
    private static final String EXTENSION_SMF = ".smf";
    private static final String EXTENSION_TS = ".ts";
    private static final String EXTENSION_VTT = ".vtt";
    private static final String EXTENSION_WAV = ".wav";
    private static final String EXTENSION_WAVE = ".wave";
    private static final String EXTENSION_WEBM = ".webm";
    private static final String EXTENSION_WEBP = ".webp";
    private static final String EXTENSION_WEBVTT = ".webvtt";
    public static final int FLAC = 4;
    public static final int FLV = 5;

    @VisibleForTesting
    static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final int HEIF = 20;
    public static final int JPEG = 14;
    public static final int MATROSKA = 6;
    public static final int MIDI = 15;
    public static final int MP3 = 7;
    public static final int MP4 = 8;
    public static final int OGG = 9;
    public static final int PNG = 17;
    public static final int PS = 10;
    public static final int TS = 11;
    public static final int UNKNOWN = -1;
    public static final int WAV = 12;
    public static final int WEBP = 18;
    public static final int WEBVTT = 13;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    private FileTypes() {
    }

    public static int inferFileTypeFromMimeType(@Nullable String r24) {
        if (r24 != null) goto L5;
        return -1;
    L5:
        String r3 = MimeTypes.normalizeMimeType(r24);
        r3.getClass();
        switch(r3.hashCode()) {
            case -2123537834: goto L133;
            case -1662384011: goto L129;
            case -1662384007: goto L125;
            case -1662095187: goto L121;
            case -1606874997: goto L117;
            case -1487656890: goto L113;
            case -1487464693: goto L109;
            case -1487464690: goto L105;
            case -1487394660: goto L101;
            case -1487018032: goto L97;
            case -1248337486: goto L93;
            case -1079884372: goto L89;
            case -1004728940: goto L85;
            case -879272239: goto L81;
            case -879258763: goto L77;
            case -387023398: goto L73;
            case -43467528: goto L69;
            case 13915911: goto L65;
            case 187078296: goto L61;
            case 187078297: goto L57;
            case 187078669: goto L53;
            case 187090232: goto L49;
            case 187091926: goto L45;
            case 187099443: goto L41;
            case 1331848029: goto L37;
            case 1503095341: goto L33;
            case 1504578661: goto L29;
            case 1504619009: goto L25;
            case 1504824762: goto L21;
            case 1504831518: goto L17;
            case 1505118770: goto L13;
            case 2039520277: goto L9;
            default: goto L7;
        };
    L7:
        byte r4 = -1;
    L136:
        switch(r4) {
            case 0: goto L158;
            case 1: goto L157;
            case 2: goto L156;
            case 3: goto L155;
            case 4: goto L154;
            case 5: goto L153;
            case 6: goto L152;
            case 7: goto L152;
            case 8: goto L151;
            case 9: goto L150;
            case 10: goto L149;
            case 11: goto L148;
            case 12: goto L147;
            case 13: goto L146;
            case 14: goto L145;
            case 15: goto L155;
            case 16: goto L155;
            case 17: goto L144;
            case 18: goto L158;
            case 19: goto L143;
            case 20: goto L154;
            case 21: goto L149;
            case 22: goto L142;
            case 23: goto L141;
            case 24: goto L149;
            case 25: goto L154;
            case 26: goto L158;
            case 27: goto L140;
            case 28: goto L139;
            case 29: goto L138;
            case 30: goto L155;
            case 31: goto L155;
            default: goto L137;
        };
    L137:
        return -1;
    L138:
        return 7;
    L139:
        return 15;
    L140:
        return 4;
    L141:
        return 12;
    L142:
        return 9;
    L143:
        return 1;
    L144:
        return 5;
    L145:
        return 17;
    L146:
        return 19;
    L147:
        return 13;
    L148:
        return 16;
    L149:
        return 8;
    L150:
        return 18;
    L151:
        return 14;
    L152:
        return 20;
    L153:
        return 21;
    L154:
        return 3;
    L155:
        return 6;
    L156:
        return 11;
    L157:
        return 10;
    L158:
        return 0;
    L9:
        if (r3.equals(MimeTypes.VIDEO_MATROSKA) == false) goto L159;
        r4 = 31;
        goto L136
    L159:
        r4 = -1;
        goto L136
    L13:
        if (r3.equals("audio/webm") == false) goto L160;
        r4 = 30;
        goto L136
    L160:
        r4 = -1;
        goto L136
    L17:
        if (r3.equals("audio/mpeg") == false) goto L161;
        r4 = 29;
        goto L136
    L161:
        r4 = -1;
        goto L136
    L21:
        if (r3.equals(MimeTypes.AUDIO_MIDI) == false) goto L162;
        r4 = 28;
        goto L136
    L162:
        r4 = -1;
        goto L136
    L25:
        if (r3.equals("audio/flac") == false) goto L163;
        r4 = 27;
        goto L136
    L163:
        r4 = -1;
        goto L136
    L29:
        if (r3.equals("audio/eac3") == false) goto L164;
        r4 = 26;
        goto L136
    L164:
        r4 = -1;
        goto L136
    L33:
        if (r3.equals("audio/3gpp") == false) goto L165;
        r4 = 25;
        goto L136
    L165:
        r4 = -1;
        goto L136
    L37:
        if (r3.equals("video/mp4") == false) goto L166;
        r4 = 24;
        goto L136
    L166:
        r4 = -1;
        goto L136
    L41:
        if (r3.equals(MimeTypes.AUDIO_WAV) == false) goto L167;
        r4 = 23;
        goto L136
    L167:
        r4 = -1;
        goto L136
    L45:
        if (r3.equals(MimeTypes.AUDIO_OGG) == false) goto L168;
        r4 = 22;
        goto L136
    L168:
        r4 = -1;
        goto L136
    L49:
        if (r3.equals("audio/mp4") == false) goto L169;
        r4 = 21;
        goto L136
    L169:
        r4 = -1;
        goto L136
    L53:
        if (r3.equals(MimeTypes.AUDIO_AMR) == false) goto L170;
        r4 = 20;
        goto L136
    L170:
        r4 = -1;
        goto L136
    L57:
        if (r3.equals(MimeTypes.AUDIO_AC4) == false) goto L171;
        r4 = 19;
        goto L136
    L171:
        r4 = -1;
        goto L136
    L61:
        if (r3.equals("audio/ac3") == false) goto L172;
        r4 = 18;
        goto L136
    L172:
        r4 = -1;
        goto L136
    L65:
        if (r3.equals(MimeTypes.VIDEO_FLV) == false) goto L173;
        r4 = 17;
        goto L136
    L173:
        r4 = -1;
        goto L136
    L69:
        if (r3.equals("application/webm") == false) goto L174;
        r4 = 16;
        goto L136
    L174:
        r4 = -1;
        goto L136
    L73:
        if (r3.equals(MimeTypes.AUDIO_MATROSKA) == false) goto L175;
        r4 = 15;
        goto L136
    L175:
        r4 = -1;
        goto L136
    L77:
        if (r3.equals("image/png") == false) goto L176;
        r4 = 14;
        goto L136
    L176:
        r4 = -1;
        goto L136
    L81:
        if (r3.equals("image/bmp") == false) goto L177;
        r4 = 13;
        goto L136
    L177:
        r4 = -1;
        goto L136
    L85:
        if (r3.equals("text/vtt") == false) goto L178;
        r4 = 12;
        goto L136
    L178:
        r4 = -1;
        goto L136
    L89:
        if (r3.equals(MimeTypes.VIDEO_AVI) == false) goto L179;
        r4 = 11;
        goto L136
    L179:
        r4 = -1;
        goto L136
    L93:
        if (r3.equals("application/mp4") == false) goto L180;
        r4 = 10;
        goto L136
    L180:
        r4 = -1;
        goto L136
    L97:
        if (r3.equals(MimeTypes.IMAGE_WEBP) == false) goto L181;
        r4 = 9;
        goto L136
    L181:
        r4 = -1;
        goto L136
    L101:
        if (r3.equals("image/jpeg") == false) goto L182;
        r4 = 8;
        goto L136
    L182:
        r4 = -1;
        goto L136
    L105:
        if (r3.equals(MimeTypes.IMAGE_HEIF) == false) goto L183;
        r4 = 7;
        goto L136
    L183:
        r4 = -1;
        goto L136
    L109:
        if (r3.equals(MimeTypes.IMAGE_HEIC) == false) goto L184;
        r4 = 6;
        goto L136
    L184:
        r4 = -1;
        goto L136
    L113:
        if (r3.equals(MimeTypes.IMAGE_AVIF) == false) goto L185;
        r4 = 5;
        goto L136
    L185:
        r4 = -1;
        goto L136
    L117:
        if (r3.equals("audio/amr-wb") == false) goto L186;
        r4 = 4;
        goto L136
    L186:
        r4 = -1;
        goto L136
    L121:
        if (r3.equals("video/webm") == false) goto L187;
        r4 = 3;
        goto L136
    L187:
        r4 = -1;
        goto L136
    L125:
        if (r3.equals(MimeTypes.VIDEO_MP2T) == false) goto L188;
        r4 = 2;
        goto L136
    L188:
        r4 = -1;
        goto L136
    L129:
        if (r3.equals(MimeTypes.VIDEO_PS) == false) goto L189;
        r4 = 1;
        goto L136
    L189:
        r4 = -1;
        goto L136
    L133:
        if (r3.equals("audio/eac3-joc") == false) goto L190;
        r4 = 0;
        goto L136
    L190:
        r4 = -1;
        goto L136
    }

    public static int inferFileTypeFromResponseHeaders(Map<String, List<String>> r3) {
        List<String> r4 = r3.get("Content-Type");
        if (r4 != null) goto L5;
    L8:
        String r5 = null;
    L10:
        return inferFileTypeFromMimeType(r5);
    L5:
        if (r4.isEmpty() == true) goto L8;
        r5 = r4.get(0);
        goto L10
    }

    public static int inferFileTypeFromUri(Uri r6) {
        String r7 = r6.getLastPathSegment();
        if (r7 != null) goto L6;
        return -1;
    L6:
        if (r7.endsWith(EXTENSION_AC3) == false) goto L8;
        return 0;
    L8:
        if (r7.endsWith(EXTENSION_EC3) == false) goto L11;
        return 0;
    L11:
        if (r7.endsWith(EXTENSION_AC4) == false) goto L15;
        return 1;
    L15:
        if (r7.endsWith(EXTENSION_ADTS) == false) goto L17;
        return 2;
    L17:
        if (r7.endsWith(EXTENSION_AAC) == false) goto L20;
        return 2;
    L20:
        if (r7.endsWith(EXTENSION_AMR) == false) goto L24;
        return 3;
    L24:
        if (r7.endsWith(EXTENSION_FLAC) == false) goto L27;
        return 4;
    L27:
        if (r7.endsWith(EXTENSION_FLV) == false) goto L30;
        return 5;
    L30:
        if (r7.endsWith(EXTENSION_MID) == false) goto L32;
        return 15;
    L32:
        if (r7.endsWith(EXTENSION_MIDI) == false) goto L34;
        return 15;
    L34:
        if (r7.endsWith(EXTENSION_SMF) == false) goto L37;
        return 15;
    L37:
        if (r7.startsWith(EXTENSION_PREFIX_MK, r7.length() - 4) == false) goto L39;
        return 6;
    L39:
        if (r7.endsWith(EXTENSION_WEBM) == false) goto L42;
        return 6;
    L42:
        if (r7.endsWith(EXTENSION_MP3) == false) goto L46;
        return 7;
    L46:
        if (r7.endsWith(".mp4") == false) goto L48;
        return 8;
    L48:
        if (r7.startsWith(EXTENSION_PREFIX_M4, r7.length() - 4) == false) goto L50;
        return 8;
    L50:
        if (r7.startsWith(".mp4", r7.length() - 5) == false) goto L52;
        return 8;
    L52:
        if (r7.startsWith(EXTENSION_PREFIX_CMF, r7.length() - 5) == false) goto L55;
        return 8;
    L55:
        if (r7.startsWith(EXTENSION_PREFIX_OG, r7.length() - 4) == false) goto L57;
        return 9;
    L57:
        if (r7.endsWith(EXTENSION_OPUS) == false) goto L60;
        return 9;
    L60:
        if (r7.endsWith(EXTENSION_PS) == false) goto L62;
        return 10;
    L62:
        if (r7.endsWith(EXTENSION_MPEG) == false) goto L64;
        return 10;
    L64:
        if (r7.endsWith(EXTENSION_MPG) == false) goto L66;
        return 10;
    L66:
        if (r7.endsWith(EXTENSION_M2P) == false) goto L69;
        return 10;
    L69:
        if (r7.endsWith(".ts") == false) goto L71;
        return 11;
    L71:
        if (r7.startsWith(".ts", r7.length() - 4) == false) goto L74;
        return 11;
    L74:
        if (r7.endsWith(EXTENSION_WAV) == false) goto L76;
        return 12;
    L76:
        if (r7.endsWith(EXTENSION_WAVE) == false) goto L79;
        return 12;
    L79:
        if (r7.endsWith(EXTENSION_VTT) == false) goto L81;
        return 13;
    L81:
        if (r7.endsWith(EXTENSION_WEBVTT) == false) goto L84;
        return 13;
    L84:
        if (r7.endsWith(EXTENSION_JPG) == false) goto L86;
        return 14;
    L86:
        if (r7.endsWith(EXTENSION_JPEG) == false) goto L89;
        return 14;
    L89:
        if (r7.endsWith(EXTENSION_AVI) == false) goto L93;
        return 16;
    L93:
        if (r7.endsWith(EXTENSION_PNG) == false) goto L97;
        return 17;
    L97:
        if (r7.endsWith(EXTENSION_WEBP) == false) goto L101;
        return 18;
    L101:
        if (r7.endsWith(EXTENSION_BMP) == false) goto L103;
        return 19;
    L103:
        if (r7.endsWith(EXTENSION_DIB) == false) goto L106;
        return 19;
    L106:
        if (r7.endsWith(EXTENSION_HEIC) == false) goto L108;
        return 20;
    L108:
        if (r7.endsWith(EXTENSION_HEIF) == false) goto L111;
        return 20;
    L111:
        if (r7.endsWith(EXTENSION_AVIF) == false) goto L114;
        return 21;
    L114:
        return -1;
    }
}
