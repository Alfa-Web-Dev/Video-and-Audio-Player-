package androidx.media3.decoder.ffmpeg;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.LibraryLoader;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import com.google.android.gms.cast.HlsSegmentFormat;
import org.jaudiotagger.audio.ogg.util.VorbisHeader;
import tv.danmaku.ijk.media.player.misc.IjkMediaFormat;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FfmpegLibrary {
    private static final LibraryLoader LOADER = null;
    private static final String TAG = "FfmpegLibrary";
    private static int inputBufferPaddingSize;
    private static String version;

    static {
        MediaLibraryInfo.registerModule("media3.decoder.ffmpeg");
        final String[] r3 = {"ffmpegJNI"};
        LOADER = new AnonymousClass1(r3);
        inputBufferPaddingSize = -1;
    }

    private FfmpegLibrary() {
    }

    private static native int ffmpegGetInputBufferPaddingSize();

    private static native String ffmpegGetVersion();

    private static native boolean ffmpegHasDecoder(String r3);

    @Nullable
    static String getCodecName(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -2123537834: goto L82;
            case -1662541442: goto L78;
            case -1606874997: goto L74;
            case -1095064472: goto L70;
            case -1003765268: goto L66;
            case -432837260: goto L62;
            case -432837259: goto L58;
            case -53558318: goto L54;
            case 187078296: goto L50;
            case 1331836730: goto L46;
            case 1503095341: goto L42;
            case 1504470054: goto L38;
            case 1504578661: goto L34;
            case 1504619009: goto L30;
            case 1504831518: goto L26;
            case 1504891608: goto L22;
            case 1505942594: goto L18;
            case 1556697186: goto L14;
            case 1903231877: goto L10;
            case 1903589369: goto L6;
            default: goto L85;
        };
    L85:
        switch(r4) {
            case 0: goto L118;
            case 1: goto L116;
            case 2: goto L114;
            case 3: goto L112;
            case 4: goto L110;
            case 5: goto L108;
            case 6: goto L108;
            case 7: goto L106;
            case 8: goto L104;
            case 9: goto L102;
            case 10: goto L100;
            case 11: goto L98;
            case 12: goto L118;
            case 13: goto L96;
            case 14: goto L108;
            case 15: goto L94;
            case 16: goto L112;
            case 17: goto L92;
            case 18: goto L90;
            case 19: goto L88;
            default: goto L86;
        };
    L86:
        return null;
    L88:
        return "pcm_mulaw";
    L90:
        return "pcm_alaw";
    L92:
        return "truehd";
    L94:
        return "opus";
    L96:
        return "flac";
    L98:
        return "alac";
    L100:
        return "amrnb";
    L102:
        return IjkMediaFormat.CODEC_NAME_H264;
    L104:
        return HlsSegmentFormat.AC3;
    L106:
        return HlsSegmentFormat.AAC;
    L108:
        return HlsSegmentFormat.MP3;
    L110:
        return VorbisHeader.CAPTURE_PATTERN;
    L112:
        return "dca";
    L114:
        return "amrwb";
    L116:
        return "hevc";
    L118:
        return "eac3";
    L6:
        if (r3.equals("audio/g711-mlaw") == false) goto L85;
        r4 = 19;
        goto L85
    L10:
        if (r3.equals("audio/g711-alaw") == false) goto L85;
        r4 = 18;
        goto L85
    L14:
        if (r3.equals("audio/true-hd") == false) goto L85;
        r4 = 17;
        goto L85
    L18:
        if (r3.equals("audio/vnd.dts.hd") == false) goto L85;
        r4 = 16;
        goto L85
    L22:
        if (r3.equals("audio/opus") == false) goto L85;
        r4 = 15;
        goto L85
    L26:
        if (r3.equals("audio/mpeg") == false) goto L85;
        r4 = 14;
        goto L85
    L30:
        if (r3.equals("audio/flac") == false) goto L85;
        r4 = 13;
        goto L85
    L34:
        if (r3.equals("audio/eac3") == false) goto L85;
        r4 = 12;
        goto L85
    L38:
        if (r3.equals("audio/alac") == false) goto L85;
        r4 = 11;
        goto L85
    L42:
        if (r3.equals("audio/3gpp") == false) goto L85;
        r4 = 10;
        goto L85
    L46:
        if (r3.equals("video/avc") == false) goto L85;
        r4 = 9;
        goto L85
    L50:
        if (r3.equals("audio/ac3") == false) goto L85;
        r4 = 8;
        goto L85
    L54:
        if (r3.equals("audio/mp4a-latm") == false) goto L85;
        r4 = 7;
        goto L85
    L58:
        if (r3.equals("audio/mpeg-L2") == false) goto L85;
        r4 = 6;
        goto L85
    L62:
        if (r3.equals("audio/mpeg-L1") == false) goto L85;
        r4 = 5;
        goto L85
    L66:
        if (r3.equals("audio/vorbis") == false) goto L85;
        r4 = 4;
        goto L85
    L70:
        if (r3.equals("audio/vnd.dts") == false) goto L85;
        r4 = 3;
        goto L85
    L74:
        if (r3.equals("audio/amr-wb") == false) goto L85;
        r4 = 2;
        goto L85
    L78:
        if (r3.equals("video/hevc") == false) goto L85;
        r4 = 1;
        goto L85
    L82:
        if (r3.equals("audio/eac3-joc") == false) goto L85;
        r4 = 0;
        goto L85
    }

    public static int getInputBufferPaddingSize() {
        if (isAvailable() == true) goto L6;
        return -1;
    L6:
        if (inputBufferPaddingSize != (-1)) goto L9;
        inputBufferPaddingSize = ffmpegGetInputBufferPaddingSize();
    L9:
        return inputBufferPaddingSize;
    }

    @Nullable
    public static String getVersion() {
        if (isAvailable() == true) goto L7;
        return null;
    L7:
        if (version != null) goto L10;
        version = ffmpegGetVersion();
    L10:
        return version;
    }

    public static boolean isAvailable() {
        return LOADER.isAvailable();
    }

    public static void setLibraries(String... r3) {
        LOADER.setLibraries(r3);
    }

    public static boolean supportsFormat(String r3) {
        if (isAvailable() == true) goto L5;
        return false;
    L5:
        String r4 = getCodecName(r3);
        if (r4 != null) goto L9;
        return false;
    L9:
        if (ffmpegHasDecoder(r4) == true) goto L12;
        Log.w(TAG, "No " + r4 + " decoder available. Check the FFmpeg build configuration.");
        return false;
    L12:
        return true;
    }
}
