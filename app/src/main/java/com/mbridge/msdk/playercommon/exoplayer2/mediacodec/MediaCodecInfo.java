package com.mbridge.msdk.playercommon.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.graphics.Point;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public final class MediaCodecInfo {
    public static final int MAX_SUPPORTED_INSTANCES_UNKNOWN = -1;
    public static final String TAG = "MediaCodecInfo";
    public final boolean adaptive;

    @Nullable
    public final android.media.MediaCodecInfo.CodecCapabilities capabilities;

    @Nullable
    public final String mimeType;
    public final String name;
    public final boolean passthrough;
    public final boolean secure;
    public final boolean tunneling;

    private MediaCodecInfo(String r3, @Nullable String r4, @Nullable android.media.MediaCodecInfo.CodecCapabilities r5, boolean r6, boolean r7, boolean r8) {
        this.name = (String) Assertions.checkNotNull(r3);
        this.mimeType = r4;
        this.capabilities = r5;
        this.passthrough = r6;
        boolean r9 = false;
        if (r7 == true) goto L8;
        if (r5 == null) goto L8;
        if (isAdaptive(r5) == false) goto L8;
        boolean r10 = true;
    L9:
        this.adaptive = r10;
        if (r5 != null) goto L12;
    L14:
        boolean r11 = false;
    L15:
        this.tunneling = r11;
        if (r8 == true) goto L20;
        if (r5 != null) goto L19;
    L21:
        this.secure = r9;
        return;
    L19:
        if (isSecure(r5) == false) goto L21;
    L20:
        r9 = true;
        goto L21
    L12:
        if (isTunneling(r5) == false) goto L14;
        r11 = true;
    L8:
        r10 = false;
        goto L9
    }

    private static int adjustMaxInputChannelCount(String r3, String r4, int r5) {
        if (r5 <= 1) goto L5;
    L40:
        return r5;
    L5:
        if (Util.SDK_INT < 26) goto L9;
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

    @TargetApi(21)
    private static boolean areSizeAndRateSupportedV21(android.media.MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
        if (r6 == (-1.0d)) goto L10;
        if (r6 <= 0.0d) goto L10;
        return r3.areSizeAndRateSupported(r4, r5, r6);
    L10:
        return r3.isSizeSupported(r4, r5);
    }

    @TargetApi(23)
    private static int getMaxSupportedInstancesV23(android.media.MediaCodecInfo.CodecCapabilities r3) {
        return r3.getMaxSupportedInstances();
    }

    private static boolean isAdaptive(android.media.MediaCodecInfo.CodecCapabilities r3) {
        if (Util.SDK_INT >= 19) goto L5;
        return false;
    L5:
        if (isAdaptiveV19(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @TargetApi(19)
    private static boolean isAdaptiveV19(android.media.MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported("adaptive-playback");
    }

    private static boolean isSecure(android.media.MediaCodecInfo.CodecCapabilities r3) {
        if (Util.SDK_INT >= 21) goto L5;
        return false;
    L5:
        if (isSecureV21(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @TargetApi(21)
    private static boolean isSecureV21(android.media.MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported("secure-playback");
    }

    private static boolean isTunneling(android.media.MediaCodecInfo.CodecCapabilities r3) {
        if (Util.SDK_INT >= 21) goto L5;
        return false;
    L5:
        if (isTunnelingV21(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @TargetApi(21)
    private static boolean isTunnelingV21(android.media.MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported("tunneled-playback");
    }

    private void logAssumedSupport(String r3) {
        Log.d("MediaCodecInfo", "AssumedSupport [" + r3 + "] [" + this.name + ", " + this.mimeType + "] [" + Util.DEVICE_DEBUG_INFO + "]");
    }

    private void logNoSupport(String r3) {
        Log.d("MediaCodecInfo", "NoSupport [" + r3 + "] [" + this.name + ", " + this.mimeType + "] [" + Util.DEVICE_DEBUG_INFO + "]");
    }

    public static MediaCodecInfo newInstance(String r7, String r8, android.media.MediaCodecInfo.CodecCapabilities r9) {
        return new MediaCodecInfo(r7, r8, r9, false, false, false);
    }

    public static MediaCodecInfo newPassthroughInstance(String r7) {
        return new MediaCodecInfo(r7, null, null, true, false, false);
    }

    @TargetApi(21)
    public Point alignVideoSizeV21(int r4, int r5) {
        android.media.MediaCodecInfo.CodecCapabilities r3 = this.capabilities;
        if (r3 != null) goto L6;
        logNoSupport("align.caps");
        return null;
    L6:
        android.media.MediaCodecInfo.VideoCapabilities r6 = r3.getVideoCapabilities();
        if (r6 != null) goto L10;
        logNoSupport("align.vCaps");
        return null;
    L10:
        int r7 = r6.getWidthAlignment();
        int r8 = r6.getHeightAlignment();
        return new Point(Util.ceilDivide(r4, r7) * r7, Util.ceilDivide(r5, r8) * r8);
    }

    public int getMaxSupportedInstances() {
        if (Util.SDK_INT < 23) goto L9;
        android.media.MediaCodecInfo.CodecCapabilities r3 = this.capabilities;
        if (r3 != null) goto L8;
        return -1;
    L8:
        return getMaxSupportedInstancesV23(r3);
    L9:
        return -1;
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

    @TargetApi(21)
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

    @TargetApi(21)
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

    public boolean isCodecSupported(String r12) {
        if (r12 != null) goto L5;
    L27:
        return true;
    L5:
        if (this.mimeType == null) goto L27;
        String r3 = MimeTypes.getMediaMimeType(r12);
        if (r3 != null) goto L11;
        return true;
    L11:
        if (this.mimeType.equals(r3) == true) goto L14;
        logNoSupport("codec.mime " + r12 + ", " + r3);
        return false;
    L14:
        Pair<Integer, Integer> r4 = MediaCodecUtil.getCodecProfileAndLevel(r12);
        if (r4 != null) goto L17;
        return true;
    L17:
        android.media.MediaCodecInfo.CodecProfileLevel[] r5 = getProfileLevels();
        int r6 = r5.length;
        int r7 = 0;
    L18:
        if (r7 >= r6) goto L25;
        android.media.MediaCodecInfo.CodecProfileLevel r8 = r5[r7];
        if (r8.profile != ((Integer) r4.first).intValue()) goto L24;
        if (r8.level < ((Integer) r4.second).intValue()) goto L24;
        return true;
    L24:
        r7 = r7 + 1;
        goto L18
    L25:
        logNoSupport("codec.profileLevel, " + r12 + ", " + r3);
        return false;
    }

    @TargetApi(21)
    public boolean isVideoSizeAndRateSupportedV21(int r5, int r6, double r7) {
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
        if (areSizeAndRateSupportedV21(r4, r5, r6, r7) == false) goto L13;
        return true;
    L13:
        if (r5 < r6) goto L15;
    L18:
        logNoSupport("sizeAndRate.support, " + r5 + "x" + r6 + "x" + r7);
        return false;
    L15:
        if (areSizeAndRateSupportedV21(r4, r6, r5, r7) == false) goto L18;
        logAssumedSupport("sizeAndRate.rotated, " + r5 + "x" + r6 + "x" + r7);
        return true;
    }

    public static MediaCodecInfo newInstance(String r7, String r8, android.media.MediaCodecInfo.CodecCapabilities r9, boolean r10, boolean r11) {
        return new MediaCodecInfo(r7, r8, r9, false, r10, r11);
    }
}
