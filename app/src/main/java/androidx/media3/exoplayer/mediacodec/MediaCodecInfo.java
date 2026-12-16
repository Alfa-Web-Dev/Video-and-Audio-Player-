package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.mediarouter.media.MediaRouter;
import com.google.common.base.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class MediaCodecInfo {
    public static final int MAX_SUPPORTED_INSTANCES_UNKNOWN = -1;
    public static final String TAG = "MediaCodecInfo";
    public final boolean adaptive;

    @Nullable
    public final android.media.MediaCodecInfo.CodecCapabilities capabilities;
    public final String codecMimeType;
    public final boolean detachedSurfaceSupported;
    public final boolean hardwareAccelerated;
    private final boolean isVideo;
    private float maxFrameRate;
    private int maxFrameRateHeight;
    private int maxFrameRateWidth;
    public final String mimeType;
    public final String name;
    public final boolean secure;
    public final boolean softwareOnly;
    public final boolean tunneling;
    public final boolean vendor;

    @VisibleForTesting
    MediaCodecInfo(String r3, String r4, String r5, @Nullable android.media.MediaCodecInfo.CodecCapabilities r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12, boolean r13) {
        this.name = (String) Preconditions.t(r3);
        this.mimeType = r4;
        this.codecMimeType = r5;
        this.capabilities = r6;
        this.hardwareAccelerated = r7;
        this.softwareOnly = r8;
        this.vendor = r9;
        this.adaptive = r10;
        this.tunneling = r11;
        this.secure = r12;
        this.detachedSurfaceSupported = r13;
        this.isVideo = MimeTypes.isVideo(r4);
        this.maxFrameRate = -3.4028235E38f;
        this.maxFrameRateWidth = -1;
        this.maxFrameRateHeight = -1;
    }

    private static int adjustMaxInputChannelCount(String r3, String r4, int r5) {
        if (r5 <= 1) goto L5;
    L40:
        return r5;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L9;
        if (r5 > 0) goto L40;
    L9:
        if ("audio/mpeg".equals(r4) == true) goto L40;
        if ("audio/3gpp".equals(r4) == true) goto L40;
        if ("audio/amr-wb".equals(r4) == true) goto L40;
        if ("audio/mp4a-latm".equals(r4) == true) goto L40;
        if ("audio/vorbis".equals(r4) == true) goto L40;
        if ("audio/opus".equals(r4) == true) goto L40;
        if ("audio/raw".equals(r4) == true) goto L40;
        if ("audio/flac".equals(r4) == true) goto L40;
        if ("audio/g711-alaw".equals(r4) == true) goto L40;
        if ("audio/g711-mlaw".equals(r4) == true) goto L40;
        if ("audio/gsm".equals(r4) == true) goto L40;
        if ("audio/ac3".equals(r4) == false) goto L35;
        int r6 = 6;
    L38:
        Log.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + r3 + ", [" + r5 + " to " + r6 + "]");
        return r6;
    L35:
        if ("audio/eac3".equals(r4) == false) goto L37;
        r6 = 16;
        goto L38
    L37:
        r6 = 30;
        goto L38
    }

    private static Point alignVideoSize(android.media.MediaCodecInfo.VideoCapabilities r3, int r4, int r5) {
        int r6 = r3.getWidthAlignment();
        int r7 = r3.getHeightAlignment();
        return new Point(Util.ceilDivide(r4, r6) * r6, Util.ceilDivide(r5, r7) * r7);
    }

    private static boolean areSizeAndRateSupported(android.media.MediaCodecInfo.VideoCapabilities r4, int r5, int r6, double r7) {
        Point r8 = alignVideoSize(r4, r5, r6);
        int r9 = r8.x;
        int r10 = r8.y;
        if (r7 == (-1.0d)) goto L18;
        if (r7 < 1.0d) goto L18;
        double r11 = Math.floor(r7);
        if (r4.areSizeAndRateSupported(r9, r10, r11) == true) goto L10;
        return false;
    L10:
        Range<Double> r12 = r4.getAchievableFrameRatesFor(r9, r10);
        if (r12 != null) goto L14;
        return true;
    L14:
        if (r11 > ((Double) r12.getUpper()).doubleValue()) goto L16;
        return true;
    L16:
        return false;
    L18:
        return r4.isSizeSupported(r9, r10);
    }

    private float computeMaxSupportedFrameRate(int r6, int r7) {
        float r3 = 1024.0f;
        if (isVideoSizeAndRateSupportedV21(r6, r7, 1024.0f) == false) goto L5;
        return 1024.0f;
    L5:
        float r4 = 0.0f;
    L6:
        float r5 = r3 - r4;
        if (Math.abs(r5) <= 5.0f) goto L12;
        float r8 = (r5 / 2.0f) + r4;
        if (isVideoSizeAndRateSupportedV21(r6, r7, r8) == true) goto L10;
        r3 = r8;
        goto L6
    L10:
        r4 = r8;
        goto L6
    L12:
        return r4;
    }

    private static android.media.MediaCodecInfo.CodecProfileLevel[] estimateLegacyAc4ProfileLevels(Context r4, @Nullable android.media.MediaCodecInfo.CodecCapabilities r5) {
        if (r5 == null) goto L6;
        android.media.MediaCodecInfo.AudioCapabilities r6 = r5.getAudioCapabilities();
        if (r6 == null) goto L6;
        int r7 = r6.getMaxInputChannelCount();
    L8:
        if (r7 <= 18) goto L10;
        int r8 = 16;
    L12:
        if (Util.isAutomotive(r4) == false) goto L16;
        return new android.media.MediaCodecInfo.CodecProfileLevel[]{MediaCodecUtil.createCodecProfileLevel(AnalyticsListener.EVENT_DRM_KEYS_REMOVED, r8)};
    L16:
        return new android.media.MediaCodecInfo.CodecProfileLevel[]{MediaCodecUtil.createCodecProfileLevel(257, r8), MediaCodecUtil.createCodecProfileLevel(513, r8), MediaCodecUtil.createCodecProfileLevel(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_REMOVED, r8), MediaCodecUtil.createCodecProfileLevel(AnalyticsListener.EVENT_DRM_KEYS_REMOVED, r8), MediaCodecUtil.createCodecProfileLevel(AnalyticsListener.EVENT_PLAYER_RELEASED, r8)};
    L10:
        r8 = 8;
    L6:
        r7 = 2;
        goto L8
    }

    private static android.media.MediaCodecInfo.CodecProfileLevel[] estimateLegacyVp9ProfileLevels(@Nullable android.media.MediaCodecInfo.CodecCapabilities r3) {
        if (r3 == null) goto L6;
        android.media.MediaCodecInfo.VideoCapabilities r4 = r3.getVideoCapabilities();
        if (r4 == null) goto L6;
        int r5 = ((Integer) r4.getBitrateRange().getUpper()).intValue();
    L8:
        if (r5 < 180000000) goto L11;
        int r6 = 1024;
    L39:
        return new android.media.MediaCodecInfo.CodecProfileLevel[]{MediaCodecUtil.createCodecProfileLevel(1, r6)};
    L11:
        if (r5 < 120000000) goto L14;
        r6 = 512;
        goto L39
    L14:
        if (r5 < 60000000) goto L17;
        r6 = 256;
        goto L39
    L17:
        if (r5 < 30000000) goto L20;
        r6 = 128;
        goto L39
    L20:
        if (r5 < 18000000) goto L23;
        r6 = 64;
        goto L39
    L23:
        if (r5 < 12000000) goto L26;
        r6 = 32;
        goto L39
    L26:
        if (r5 < 7200000) goto L29;
        r6 = 16;
        goto L39
    L29:
        if (r5 < 3600000) goto L32;
        r6 = 8;
        goto L39
    L32:
        if (r5 < 1800000) goto L35;
        r6 = 4;
        goto L39
    L35:
        if (r5 < 800000) goto L37;
        r6 = 2;
        goto L39
    L37:
        r6 = 1;
    L6:
        r5 = 0;
        goto L8
    }

    private static boolean isAdaptive(android.media.MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported("adaptive-playback");
    }

    private boolean isCodecProfileAndLevelSupported(Context r10, Format r11, boolean r12) {
        Pair<Integer, Integer> r3 = CodecSpecificDataUtil.getCodecProfileAndLevel(r11);
        String r4 = r11.sampleMimeType;
        if (r4 != null) goto L5;
    L12:
        if (r3 != null) goto L14;
        return true;
    L14:
        int r5 = ((Integer) r3.first).intValue();
        int r6 = ((Integer) r3.second).intValue();
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(r11.sampleMimeType) == false) goto L36;
        String r7 = this.mimeType;
        r7.getClass();
        byte r8 = -1;
        switch(r7.hashCode()) {
            case -1662735862: goto L28;
            case -1662541442: goto L24;
            case 1331836730: goto L20;
            default: goto L31;
        };
    L31:
        switch(r8) {
            case 0: goto L34;
            case 1: goto L34;
            case 2: goto L33;
            default: goto L36;
        };
    L33:
        r5 = 8;
        r6 = 0;
        goto L36
    L34:
        r6 = 0;
        r5 = 2;
        goto L36
    L20:
        if (r7.equals("video/avc") == false) goto L31;
        r8 = 2;
        goto L31
    L24:
        if (r7.equals("video/hevc") == false) goto L31;
        r8 = 1;
        goto L31
    L28:
        if (r7.equals("video/av01") == false) goto L31;
        r8 = 0;
    L36:
        if (this.isVideo == false) goto L38;
    L42:
        android.media.MediaCodecInfo.CodecProfileLevel[] r9 = getProfileLevels();
        if (this.mimeType.equals(MimeTypes.AUDIO_AC4) == true) goto L45;
    L47:
        int r13 = r9.length;
        int r14 = 0;
    L48:
        if (r14 >= r13) goto L58;
        android.media.MediaCodecInfo.CodecProfileLevel r15 = r9[r14];
        if (r15.profile != r5) goto L57;
        if (r15.level >= r6) goto L55;
        if (r12 == true) goto L57;
    L55:
        if (needsProfileExcludedWorkaround(this.mimeType, r5) == true) goto L57;
        return true;
    L57:
        r14 = r14 + 1;
        goto L48
    L58:
        logNoSupport("codec.profileLevel, " + r11.codecs + ", " + this.codecMimeType);
        return false;
    L45:
        if (r9.length != 0) goto L47;
        r9 = estimateLegacyAc4ProfileLevels(r10, this.capabilities);
        goto L47
    L38:
        if (this.mimeType.equals(MimeTypes.AUDIO_AC4) == true) goto L42;
        if (r5 == 42) goto L42;
        return true;
    L5:
        if (r4.equals(MimeTypes.VIDEO_MV_HEVC) == false) goto L12;
        String r16 = MimeTypes.normalizeMimeType(this.codecMimeType);
        if (r16.equals(MimeTypes.VIDEO_MV_HEVC) == false) goto L10;
        return true;
    L10:
        if (r16.equals("video/hevc") == false) goto L12;
        r3 = MediaCodecUtil.getHevcBaseLayerCodecProfileAndLevel(r11);
        goto L12
    }

    private boolean isCompressedAudioBitDepthSupported(Format r3) {
        if (Objects.equals(r3.sampleMimeType, "audio/flac") == true) goto L5;
        return true;
    L5:
        if (r3.pcmEncoding == 22) goto L7;
        return true;
    L7:
        if (Build.VERSION.SDK_INT < 34) goto L9;
        return true;
    L9:
        if (this.name.equals("c2.android.flac.decoder") == false) goto L17;
        return false;
    L17:
        return true;
    }

    private static boolean isDetachedSurfaceSupported(@Nullable android.media.MediaCodecInfo.CodecCapabilities r3) {
        if (Build.VERSION.SDK_INT < 35) goto L11;
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.isFeatureSupported("detached-surface") == true) goto L8;
        return false;
    L8:
        if (needsDetachedSurfaceUnsupportedWorkaround() == true) goto L15;
        return true;
    L15:
        return false;
    L11:
        return false;
    }

    private boolean isSampleMimeTypeSupported(Format r3) {
        if (this.mimeType.equals(r3.sampleMimeType) == false) goto L5;
        return true;
    L5:
        if (this.mimeType.equals(MediaCodecUtil.getAlternativeCodecMimeType(r3)) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private static boolean isSecure(android.media.MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported("secure-playback");
    }

    private static boolean isTunneling(android.media.MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported("tunneled-playback");
    }

    private void logAssumedSupport(String r3) {
        Log.d("MediaCodecInfo", "AssumedSupport [" + r3 + "] [" + this.name + ", " + this.mimeType + "] [" + Util.DEVICE_DEBUG_INFO + "]");
    }

    private void logNoSupport(String r3) {
        Log.d("MediaCodecInfo", "NoSupport [" + r3 + "] [" + this.name + ", " + this.mimeType + "] [" + Util.DEVICE_DEBUG_INFO + "]");
    }

    private static boolean needsAdaptationFlushWorkaround(String r3) {
        return "audio/opus".equals(r3);
    }

    private static boolean needsAdaptationReconfigureWorkaround(String r3) {
        if (Build.MODEL.startsWith("SM-T230") == true) goto L5;
        return false;
    L5:
        if ("OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean needsDetachedSurfaceUnsupportedWorkaround() {
        String r3 = Build.MANUFACTURER;
        if (r3.equals("Xiaomi") == false) goto L5;
        return true;
    L5:
        if (r3.equals("OPPO") == false) goto L7;
        return true;
    L7:
        if (r3.equals("realme") == false) goto L9;
        return true;
    L9:
        if (r3.equals("motorola") == false) goto L11;
        return true;
    L11:
        if (r3.equals("LENOVO") == true) goto L20;
        return false;
    L20:
        return true;
    }

    private static boolean needsProfileExcludedWorkaround(String r3, int r4) {
        if ("video/hevc".equals(r3) == true) goto L5;
        return false;
    L5:
        if (2 != r4) goto L15;
        String r5 = Build.DEVICE;
        if ("sailfish".equals(r5) == false) goto L9;
        return true;
    L9:
        if ("marlin".equals(r5) == false) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    }

    private static boolean needsRotatedVerticalResolutionWorkaround(String r3) {
        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(r3) == true) goto L5;
        return true;
    L5:
        if ("mcv5a".equals(Build.DEVICE) == false) goto L10;
        return false;
    L10:
        return true;
    }

    public static MediaCodecInfo newInstance(String r12, String r13, String r14, @Nullable android.media.MediaCodecInfo.CodecCapabilities r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20) {
        if (r19 == true) goto L8;
        if (r15 == null) goto L8;
        if (isAdaptive(r15) == false) goto L8;
        boolean r8 = true;
    L9:
        if (r15 != null) goto L11;
    L13:
        boolean r9 = false;
    L14:
        if (r20 == true) goto L20;
        if (r15 != null) goto L17;
    L19:
        boolean r10 = false;
    L22:
        return new MediaCodecInfo(r12, r13, r14, r15, r16, r17, r18, r8, r9, r10, isDetachedSurfaceSupported(r15));
    L17:
        if (isSecure(r15) == false) goto L19;
    L20:
        r10 = true;
        goto L22
    L11:
        if (isTunneling(r15) == false) goto L13;
        r9 = true;
    L8:
        r8 = false;
        goto L9
    }

    @Nullable
    public Point alignVideoSizeV21(int r3, int r4) {
        android.media.MediaCodecInfo.CodecCapabilities r5 = this.capabilities;
        if (r5 != null) goto L5;
        return null;
    L5:
        android.media.MediaCodecInfo.VideoCapabilities r6 = r5.getVideoCapabilities();
        if (r6 != null) goto L9;
        return null;
    L9:
        return alignVideoSize(r6, r3, r4);
    }

    public DecoderReuseEvaluation canReuseCodec(Format r9, Format r10) {
        boolean r3 = false;
        if (Objects.equals(r9.sampleMimeType, r10.sampleMimeType) == true) goto L5;
        int r4 = 8;
    L7:
        if (this.isVideo == true) goto L9;
        Format r5 = r9;
        Format r6 = r10;
        if (r5.channelCount == r6.channelCount) goto L65;
        r4 = r4 | 4096;
    L65:
        if (r5.sampleRate == r6.sampleRate) goto L68;
        r4 = r4 | 8192;
    L68:
        if (r5.pcmEncoding == r6.pcmEncoding) goto L70;
        r4 = r4 | 16384;
    L70:
        if (r4 == 0) goto L72;
    L89:
        if (r4 != 0) goto L97;
        if (this.mimeType.equals("audio/eac3-joc") == true) goto L95;
        if (this.mimeType.equals("audio/eac3") == false) goto L97;
    L95:
        return new DecoderReuseEvaluation(this.name, r5, r6, 3, 0);
    L97:
        if (r5.initializationDataEquals(r6) == true) goto L100;
        r4 = r4 | 32;
    L100:
        if (needsAdaptationFlushWorkaround(this.mimeType) == false) goto L102;
        r4 = r4 | 2;
    L102:
        if (r4 == 0) goto L104;
    L106:
        return new DecoderReuseEvaluation(this.name, r5, r6, 0, r4);
    L104:
        return new DecoderReuseEvaluation(this.name, r5, r6, 1, 0);
    L72:
        if (this.mimeType.equals("audio/mp4a-latm") == false) goto L74;
    L75:
        Pair<Integer, Integer> r11 = CodecSpecificDataUtil.getCodecProfileAndLevel(r5);
        Pair<Integer, Integer> r7 = CodecSpecificDataUtil.getCodecProfileAndLevel(r6);
        if (r11 == null) goto L89;
        if (r7 == null) goto L89;
        int r8 = ((Integer) r11.first).intValue();
        int r12 = ((Integer) r7.first).intValue();
        if (r8 != 42) goto L84;
        if (r12 != 42) goto L84;
        return new DecoderReuseEvaluation(this.name, r5, r6, 3, 0);
    L84:
        if (this.mimeType.equals(MimeTypes.AUDIO_AC4) == false) goto L89;
        if (r11.equals(r7) == false) goto L89;
        return new DecoderReuseEvaluation(this.name, r5, r6, 3, 0);
    L74:
        if (this.mimeType.equals(MimeTypes.AUDIO_AC4) == false) goto L89;
    L9:
        if (r9.rotationDegrees == r10.rotationDegrees) goto L12;
        r4 = r4 | 1024;
    L12:
        if (r9.width == r10.width) goto L14;
    L15:
        r3 = true;
    L17:
        if (this.adaptive == true) goto L21;
        if (r3 == false) goto L21;
        r4 = r4 | 512;
    L21:
        if (ColorInfo.isEquivalentToAssumedSdrDefault(r9.colorInfo) == false) goto L25;
        if (ColorInfo.isEquivalentToAssumedSdrDefault(r10.colorInfo) == false) goto L25;
    L28:
        if (needsAdaptationReconfigureWorkaround(this.name) == true) goto L30;
    L32:
        int r13 = r9.decodedWidth;
        if (r13 == (-1)) goto L42;
        int r14 = r9.decodedHeight;
        if (r14 == (-1)) goto L42;
        if (r13 != r10.decodedWidth) goto L42;
        if (r14 != r10.decodedHeight) goto L42;
        if (r3 == false) goto L42;
        r4 = r4 | 2;
    L42:
        if (r4 == 0) goto L44;
    L51:
        if (r4 != 0) goto L59;
        String r15 = this.name;
        if (r9.initializationDataEquals(r10) == false) goto L56;
        int r16 = 3;
    L58:
        return new DecoderReuseEvaluation(r15, r9, r10, r16, 0);
    L56:
        r16 = 2;
        goto L58
    L59:
        r5 = r9;
        r6 = r10;
        goto L106
    L44:
        if (Objects.equals(r10.sampleMimeType, MimeTypes.VIDEO_DOLBY_VISION) == false) goto L51;
        Pair<Integer, Integer> r17 = CodecSpecificDataUtil.getCodecProfileAndLevel(r9);
        Pair<Integer, Integer> r18 = CodecSpecificDataUtil.getCodecProfileAndLevel(r10);
        if (r17 == null) goto L50;
        if (r18 == null) goto L50;
        if (((Integer) r17.first).equals(r18.first) == true) goto L51;
    L50:
        r4 = r4 | 2;
        goto L51
    L30:
        if (r9.initializationDataEquals(r10) == true) goto L32;
        r4 = r4 | 2;
    L25:
        if (Objects.equals(r9.colorInfo, r10.colorInfo) == true) goto L28;
        r4 = r4 | 2048;
        goto L28
    L14:
        if (r9.height == r10.height) goto L17;
    L5:
        r4 = 0;
        goto L7
    }

    public float getMaxSupportedFrameRate(int r3, int r4) {
        if (this.isVideo == true) goto L5;
        return -3.4028235E38f;
    L5:
        float r5 = this.maxFrameRate;
        if (r5 != (-3.4028235E38f)) goto L8;
    L12:
        float r6 = computeMaxSupportedFrameRate(r3, r4);
        this.maxFrameRate = r6;
        this.maxFrameRateWidth = r3;
        this.maxFrameRateHeight = r4;
        return r6;
    L8:
        if (this.maxFrameRateWidth != r3) goto L12;
        if (this.maxFrameRateHeight != r4) goto L12;
        return r5;
    }

    public int getMaxSupportedInstances() {
        android.media.MediaCodecInfo.CodecCapabilities r3 = this.capabilities;
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.getMaxSupportedInstances();
    }

    public android.media.MediaCodecInfo.CodecProfileLevel[] getProfileLevels() {
        android.media.MediaCodecInfo.CodecCapabilities r3 = this.capabilities;
        if (r3 == null) goto L9;
        android.media.MediaCodecInfo.CodecProfileLevel[] r4 = r3.profileLevels;
        if (r4 == null) goto L9;
        return r4;
    L9:
        return new android.media.MediaCodecInfo.CodecProfileLevel[0];
    }

    public boolean isAudioChannelCountSupportedV21(int r5) {
        android.media.MediaCodecInfo.CodecCapabilities r3 = this.capabilities;
        if (r3 != null) goto L6;
        logNoSupport("channelCount.caps");
        return false;
    L6:
        android.media.MediaCodecInfo.AudioCapabilities r4 = r3.getAudioCapabilities();
        if (r4 != null) goto L11;
        logNoSupport("channelCount.aCaps");
        return false;
    L11:
        if (adjustMaxInputChannelCount(this.name, this.mimeType, r4.getMaxInputChannelCount()) >= r5) goto L14;
        logNoSupport("channelCount.support, " + r5);
        return false;
    L14:
        return true;
    }

    public boolean isAudioSampleRateSupportedV21(int r4) {
        android.media.MediaCodecInfo.CodecCapabilities r3 = this.capabilities;
        if (r3 != null) goto L6;
        logNoSupport("sampleRate.caps");
        return false;
    L6:
        android.media.MediaCodecInfo.AudioCapabilities r5 = r3.getAudioCapabilities();
        if (r5 != null) goto L11;
        logNoSupport("sampleRate.aCaps");
        return false;
    L11:
        if (r5.isSampleRateSupported(r4) == true) goto L14;
        logNoSupport("sampleRate.support, " + r4);
        return false;
    L14:
        return true;
    }

    public boolean isFormatFunctionallySupported(Context r3, Format r4) {
        if (isSampleMimeTypeSupported(r4) == true) goto L5;
    L10:
        return false;
    L5:
        if (isCodecProfileAndLevelSupported(r3, r4, false) == false) goto L10;
        if (isCompressedAudioBitDepthSupported(r4) == false) goto L10;
        return true;
    }

    public boolean isFormatSupported(Context r5, Format r6) {
        if (isSampleMimeTypeSupported(r6) == true) goto L6;
        return false;
    L6:
        if (isCodecProfileAndLevelSupported(r5, r6, true) == true) goto L9;
        return false;
    L9:
        if (isCompressedAudioBitDepthSupported(r6) == true) goto L12;
        return false;
    L12:
        if (this.isVideo == false) goto L21;
        int r7 = r6.width;
        if (r7 <= 0) goto L20;
        int r3 = r6.height;
        if (r3 <= 0) goto L20;
        return isVideoSizeAndRateSupportedV21(r7, r3, r6.frameRate);
    L20:
        return true;
    L21:
        int r8 = r6.sampleRate;
        if (r8 != (-1)) goto L24;
    L25:
        int r9 = r6.channelCount;
        if (r9 != (-1)) goto L28;
    L31:
        return true;
    L28:
        if (isAudioChannelCountSupportedV21(r9) == true) goto L31;
    L30:
        return false;
    L24:
        if (isAudioSampleRateSupportedV21(r8) == false) goto L30;
        goto L25
    }

    public boolean isHdr10PlusOutOfBandMetadataSupported() {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
    L13:
        return false;
    L5:
        if ("video/x-vnd.on2.vp9".equals(this.mimeType) == false) goto L13;
        android.media.MediaCodecInfo.CodecProfileLevel[] r3 = getProfileLevels();
        int r4 = r3.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L13;
        if (r3[r5].profile == 16384) goto L10;
        r5 = r5 + 1;
        goto L7
    L10:
        return true;
    }

    public boolean isSeamlessAdaptationSupported(Format r3) {
        if (this.isVideo == true) goto L5;
        Pair<Integer, Integer> r4 = CodecSpecificDataUtil.getCodecProfileAndLevel(r3);
        if (r4 != null) goto L9;
        return false;
    L9:
        if (((Integer) r4.first).intValue() != 42) goto L14;
        return true;
    L14:
        return false;
    L5:
        return this.adaptive;
    }

    public boolean isVideoSizeAndRateSupportedV21(int r8, int r9, double r10) {
        android.media.MediaCodecInfo.CodecCapabilities r3 = this.capabilities;
        if (r3 != null) goto L6;
        logNoSupport("sizeAndRate.caps");
        return false;
    L6:
        android.media.MediaCodecInfo.VideoCapabilities r4 = r3.getVideoCapabilities();
        if (r4 != null) goto L11;
        logNoSupport("sizeAndRate.vCaps");
        return false;
    L11:
        if (Build.VERSION.SDK_INT < 29) goto L19;
        int r5 = MediaCodecPerformancePointCoverageProvider.areResolutionAndFrameRateCovered(r4, r8, r9, r10);
        if (r5 != 2) goto L15;
        return true;
    L15:
        if (r5 != 1) goto L19;
        logNoSupport("sizeAndRate.cover, " + r8 + "x" + r9 + "@" + r10);
        return false;
    L19:
        if (areSizeAndRateSupported(r4, r8, r9, r10) == true) goto L29;
        if (r8 < r9) goto L22;
    L27:
        logNoSupport("sizeAndRate.support, " + r8 + "x" + r9 + "@" + r10);
        return false;
    L22:
        if (needsRotatedVerticalResolutionWorkaround(this.name) == false) goto L27;
        if (areSizeAndRateSupported(r4, r9, r8, r10) == false) goto L27;
        logAssumedSupport("sizeAndRate.rotated, " + r8 + "x" + r9 + "@" + r10);
    L29:
        return true;
    }

    public String toString() {
        return this.name;
    }
}
