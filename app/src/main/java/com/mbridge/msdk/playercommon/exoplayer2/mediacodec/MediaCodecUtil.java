package com.mbridge.msdk.playercommon.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"InlinedApi"})
@TargetApi(16)
public final class MediaCodecUtil {
    private static final SparseIntArray AVC_LEVEL_NUMBER_TO_CONST = null;
    private static final SparseIntArray AVC_PROFILE_NUMBER_TO_CONST = null;
    private static final String CODEC_ID_AVC1 = "avc1";
    private static final String CODEC_ID_AVC2 = "avc2";
    private static final String CODEC_ID_HEV1 = "hev1";
    private static final String CODEC_ID_HVC1 = "hvc1";
    private static final String GOOGLE_RAW_DECODER_NAME = "OMX.google.raw.decoder";
    private static final Map<String, Integer> HEVC_CODEC_STRING_TO_PROFILE_LEVEL = null;
    private static final String MTK_RAW_DECODER_NAME = "OMX.MTK.AUDIO.DECODER.RAW";
    private static final MediaCodecInfo PASSTHROUGH_DECODER_INFO = null;
    private static final Pattern PROFILE_PATTERN = null;
    private static final String TAG = "MediaCodecUtil";
    private static final HashMap<CodecKey, List<MediaCodecInfo>> decoderInfosCache = null;
    private static int maxH264DecodableFrameSize;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class CodecKey {
        public final String mimeType;
        public final boolean secure;

        public CodecKey(String r3, boolean r4) {
            this.mimeType = r3;
            this.secure = r4;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L15:
            return false;
        L8:
            if (r5.getClass() != CodecKey.class) goto L15;
            CodecKey r6 = (CodecKey) r5;
            if (TextUtils.equals(this.mimeType, r6.mimeType) == false) goto L15;
            if (this.secure != r6.secure) goto L15;
            return true;
        }

        public int hashCode() {
            String r3 = this.mimeType;
            if (r3 != null) goto L5;
            int r4 = 0;
        L6:
            int r5 = (r4 + 31) * 31;
            if (this.secure == false) goto L9;
            int r6 = 1231;
        L11:
            return r5 + r6;
        L9:
            r6 = 1237;
            goto L11
        L5:
            r4 = r3.hashCode();
            goto L6
        }
    }

    public static class DecoderQueryException extends Exception {
        /* synthetic */ DecoderQueryException(Throwable r3, AnonymousClass1 r4) {
            this(r3);
        }

        private DecoderQueryException(Throwable r3) {
            super("Failed to query underlying media codecs", r3);
        }
    }

    private interface MediaCodecListCompat {
        int getCodecCount();

        android.media.MediaCodecInfo getCodecInfoAt(int r3);

        boolean isSecurePlaybackSupported(String r3, android.media.MediaCodecInfo.CodecCapabilities r4);

        boolean secureDecodersExplicit();
    }

    private static final class MediaCodecListCompatV16 implements MediaCodecListCompat {
        private MediaCodecListCompatV16() {
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public int getCodecCount() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public android.media.MediaCodecInfo getCodecInfoAt(int r3) {
            return MediaCodecList.getCodecInfoAt(r3);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean isSecurePlaybackSupported(String r3, android.media.MediaCodecInfo.CodecCapabilities r4) {
            return "video/avc".equals(r3);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean secureDecodersExplicit() {
            return false;
        }

        /* synthetic */ MediaCodecListCompatV16(AnonymousClass1 r3) {
            this();
        }
    }

    @TargetApi(21)
    private static final class MediaCodecListCompatV21 implements MediaCodecListCompat {
        private final int codecKind;
        private android.media.MediaCodecInfo[] mediaCodecInfos;

        public MediaCodecListCompatV21(boolean r3) {
            this.codecKind = r3 ? 1 : 0;
        }

        private void ensureMediaCodecInfosInitialized() {
            if (this.mediaCodecInfos != null) goto L6;
            this.mediaCodecInfos = new MediaCodecList(this.codecKind).getCodecInfos();
            return;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public int getCodecCount() {
            ensureMediaCodecInfosInitialized();
            return this.mediaCodecInfos.length;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public android.media.MediaCodecInfo getCodecInfoAt(int r3) {
            ensureMediaCodecInfosInitialized();
            return this.mediaCodecInfos[r3];
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean isSecurePlaybackSupported(String r3, android.media.MediaCodecInfo.CodecCapabilities r4) {
            return r4.isFeatureSupported("secure-playback");
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean secureDecodersExplicit() {
            return true;
        }
    }

    static {
        PASSTHROUGH_DECODER_INFO = MediaCodecInfo.newPassthroughInstance(GOOGLE_RAW_DECODER_NAME);
        PROFILE_PATTERN = Pattern.compile("^\\D?(\\d+)$");
        decoderInfosCache = new HashMap();
        maxH264DecodableFrameSize = -1;
        SparseIntArray r3 = new SparseIntArray();
        AVC_PROFILE_NUMBER_TO_CONST = r3;
        r3.put(66, 1);
        r3.put(77, 2);
        r3.put(88, 4);
        r3.put(100, 8);
        SparseIntArray r4 = new SparseIntArray();
        AVC_LEVEL_NUMBER_TO_CONST = r4;
        r4.put(10, 1);
        r4.put(11, 4);
        r4.put(12, 8);
        r4.put(13, 16);
        r4.put(20, 32);
        r4.put(21, 64);
        r4.put(22, 128);
        r4.put(30, 256);
        r4.put(31, 512);
        r4.put(32, 1024);
        r4.put(40, 2048);
        r4.put(41, 4096);
        r4.put(42, 8192);
        r4.put(50, 16384);
        r4.put(51, 32768);
        r4.put(52, 65536);
        HashMap r5 = new HashMap();
        HEVC_CODEC_STRING_TO_PROFILE_LEVEL = r5;
        r5.put("L30", 1);
        r5.put("L60", 4);
        r5.put("L63", 16);
        r5.put("L90", 64);
        r5.put("L93", 256);
        r5.put("L120", 1024);
        r5.put("L123", 4096);
        r5.put("L150", 16384);
        r5.put("L153", 65536);
        r5.put("L156", 262144);
        r5.put("L180", 1048576);
        r5.put("L183", 4194304);
        r5.put("L186", 16777216);
        r5.put("H30", 2);
        r5.put("H60", 8);
        r5.put("H63", 32);
        r5.put("H90", 128);
        r5.put("H93", 512);
        r5.put("H120", 2048);
        r5.put("H123", 8192);
        r5.put("H150", 32768);
        r5.put("H153", 131072);
        r5.put("H156", 524288);
        r5.put("H180", 2097152);
        r5.put("H183", 8388608);
        r5.put("H186", 33554432);
    }

    private MediaCodecUtil() {
    }

    private static void applyWorkarounds(List<MediaCodecInfo> r5) {
        if (Util.SDK_INT >= 26) goto L15;
        int r3 = 1;
        if (r5.size() > 1) goto L7;
        return;
    L7:
        if (MTK_RAW_DECODER_NAME.equals(r5.get(0).name) == true) goto L9;
        return;
    L9:
        if (r3 >= r5.size()) goto L20;
        MediaCodecInfo r4 = r5.get(r3);
        if (GOOGLE_RAW_DECODER_NAME.equals(r4.name) == true) goto L12;
        r3 = r3 + 1;
        goto L9
    L12:
        r5.remove(r3);
        r5.add(0, r4);
        return;
    L20:
        return;
    }

    private static int avcLevelToMaxFrameSize(int r4) {
        if (r4 != 1) goto L5;
    L24:
        return 25344;
    L5:
        if (r4 == 2) goto L24;
        switch(r4) {
            case 8: goto L23;
            case 16: goto L23;
            case 32: goto L23;
            case 64: goto L21;
            case 128: goto L20;
            case 256: goto L20;
            case 512: goto L18;
            case 1024: goto L16;
            case 2048: goto L15;
            case 4096: goto L15;
            case 8192: goto L13;
            case 16384: goto L11;
            case 32768: goto L10;
            case 65536: goto L10;
            default: goto L8;
        };
    L8:
        return -1;
    L10:
        return 9437184;
    L11:
        return 5652480;
    L13:
        return 2228224;
    L15:
        return 2097152;
    L16:
        return 1310720;
    L18:
        return 921600;
    L20:
        return 414720;
    L21:
        return 202752;
    L23:
        return 101376;
    }

    private static boolean codecNeedsDisableAdaptationWorkaround(String r3) {
        if (Util.SDK_INT > 22) goto L14;
        String r4 = Util.MODEL;
        if ("ODROID-XU3".equals(r4) == true) goto L9;
        if ("Nexus 10".equals(r4) == true) goto L9;
        return false;
    L9:
        if ("OMX.Exynos.AVC.Decoder".equals(r3) == false) goto L11;
        return true;
    L11:
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r3) == false) goto L18;
        return true;
    L18:
        return false;
    L14:
        return false;
    }

    private static Pair<Integer, Integer> getAvcProfileAndLevel(String r7, String[] r8) {
        if (r8.length >= 2) goto L28;
        Log.w(TAG, "Ignoring malformed AVC codec string: " + r7);
        return null;
    L28:
    L26:
        Log.w(TAG, "Ignoring malformed AVC codec string: " + r7);
        return null;
    L8:
        if (r8[1].length() != 6) goto L11;
        Integer r4 = Integer.valueOf(Integer.parseInt(r8[1].substring(0, 2), 16));     // Catch: NumberFormatException -> L26
        Integer r9 = Integer.valueOf(Integer.parseInt(r8[1].substring(4), 16));     // Catch: NumberFormatException -> L26
    L14:
        int r10 = AVC_PROFILE_NUMBER_TO_CONST.get(r4.intValue(), -1);
        if (r10 != (-1)) goto L18;
        Log.w(TAG, "Unknown AVC profile: " + r4);
        return null;
    L18:
        int r3 = AVC_LEVEL_NUMBER_TO_CONST.get(r9.intValue(), -1);
        if (r3 != (-1)) goto L23;
        Log.w(TAG, "Unknown AVC level: " + r9);
        return null;
    L23:
        return new Pair(Integer.valueOf(r10), Integer.valueOf(r3));
    L11:
        if (r8.length < 3) goto L24;
        Integer r5 = Integer.valueOf(Integer.parseInt(r8[1]));     // Catch: NumberFormatException -> L26
        r9 = Integer.valueOf(Integer.parseInt(r8[2]));     // Catch: NumberFormatException -> L26
        r4 = r5;
        goto L14
    L24:
        Log.w(TAG, "Ignoring malformed AVC codec string: " + r7);     // Catch: NumberFormatException -> L26
        return null;
    }

    public static Pair<Integer, Integer> getCodecProfileAndLevel(String r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        String[] r3 = r6.split("\\.");
        byte r4 = 0;
        String r5 = r3[0];
        r5.getClass();
        switch(r5.hashCode()) {
            case 3006243: goto L21;
            case 3006244: goto L17;
            case 3199032: goto L13;
            case 3214780: goto L9;
            default: goto L7;
        };
    L7:
        r4 = -1;
    L23:
        switch(r4) {
            case 0: goto L28;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L26;
            default: goto L24;
        };
    L24:
        return null;
    L26:
        return getHevcProfileAndLevel(r6, r3);
    L28:
        return getAvcProfileAndLevel(r6, r3);
    L9:
        if (r5.equals(CODEC_ID_HVC1) == false) goto L29;
        r4 = 3;
        goto L23
    L29:
        r4 = -1;
        goto L23
    L13:
        if (r5.equals(CODEC_ID_HEV1) == false) goto L30;
        r4 = 2;
        goto L23
    L30:
        r4 = -1;
        goto L23
    L17:
        if (r5.equals(CODEC_ID_AVC2) == false) goto L31;
        r4 = 1;
        goto L23
    L31:
        r4 = -1;
        goto L23
    L21:
        if (r5.equals(CODEC_ID_AVC1) == true) goto L23;
        r4 = -1;
        goto L23
    }

    @Nullable
    public static MediaCodecInfo getDecoderInfo(String r3, boolean r4) throws DecoderQueryException {
        List<MediaCodecInfo> r5 = getDecoderInfos(r3, r4);
        if (r5.isEmpty() == false) goto L7;
        return null;
    L7:
        return r5.get(0);
    }

    public static synchronized List<MediaCodecInfo> getDecoderInfos(String r8, boolean r9) throws DecoderQueryException {
        monitor-enter(MediaCodecUtil.class);
        CodecKey r3 = new CodecKey(r8, r9);     // Catch: Throwable -> L11
        HashMap<CodecKey, List<MediaCodecInfo>> r4 = decoderInfosCache;     // Catch: Throwable -> L11
        List<MediaCodecInfo> r5 = r4.get(r3);     // Catch: Throwable -> L11
        if (r5 == null) goto L8;
        monitor-exit(MediaCodecUtil.class);
        return r5;
    L8:
        int r6 = Util.SDK_INT;     // Catch: Throwable -> L11
        AnonymousClass1 r7 = null;
        if (r6 < 21) goto L13;
        MediaCodecListCompat r10 = new MediaCodecListCompatV21(r9);     // Catch: Throwable -> L11
    L14:
        ArrayList<MediaCodecInfo> r11 = getDecoderInfosInternal(r3, r10, r8);     // Catch: Throwable -> L11
        if (r9 == false) goto L25;
        if (r11.isEmpty() == false) goto L25;
        if (21 > r6) goto L25;
        if (r6 > 23) goto L25;
        r10 = new MediaCodecListCompatV16(r7);     // Catch: Throwable -> L11
        r11 = getDecoderInfosInternal(r3, r10, r8);     // Catch: Throwable -> L11
        if (r11.isEmpty() == true) goto L25;
        Log.w(TAG, "MediaCodecList API didn't list secure decoder for: " + r8 + ". Assuming: " + r11.get(0).name);     // Catch: Throwable -> L11
    L25:
        if ("audio/eac3-joc".equals(r8) == false) goto L27;
        r11.addAll(getDecoderInfosInternal(new CodecKey("audio/eac3", r3.secure), r10, r8));     // Catch: Throwable -> L11
    L27:
        applyWorkarounds(r11);     // Catch: Throwable -> L11
        List<MediaCodecInfo> r12 = Collections.unmodifiableList(r11);     // Catch: Throwable -> L11
        r4.put(r3, r12);     // Catch: Throwable -> L11
        monitor-exit(MediaCodecUtil.class);
        return r12;
    L13:
        r10 = new MediaCodecListCompatV16(r7);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private static ArrayList<MediaCodecInfo> getDecoderInfosInternal(CodecKey r17, MediaCodecListCompat r18, String r19) throws DecoderQueryException {
        MediaCodecListCompat r3 = r18;
        ArrayList<MediaCodecInfo> r4 = new ArrayList();     // Catch: Exception -> L47
        String r5 = r17.mimeType;     // Catch: Exception -> L47
        int r6 = r3.getCodecCount();     // Catch: Exception -> L47
        boolean r7 = r3.secureDecodersExplicit();     // Catch: Exception -> L47
        int r8 = 0;
    L4:
        if (r8 >= r6) goto L46;
        android.media.MediaCodecInfo r9 = r3.getCodecInfoAt(r8);     // Catch: Exception -> L47
        String r10 = r9.getName();     // Catch: Exception -> L47
        if (isCodecUsableDecoder(r9, r10, r7, r19) == false) goto L45;
        String[] r12 = r9.getSupportedTypes();     // Catch: Exception -> L47
        int r13 = r12.length;     // Catch: Exception -> L47
        int r14 = 0;
    L8:
        if (r14 >= r13) goto L45;
        String r15 = r12[r14];     // Catch: Exception -> L47
        if (r15.equalsIgnoreCase(r5) == true) goto L54;
        int r16 = r6;
    L44:
        r14 = r14 + 1;
        r3 = r18;
        r6 = r16;
        goto L8
    L54:
        android.media.MediaCodecInfo.CodecCapabilities r11 = r9.getCapabilitiesForType(r15);     // Catch: Exception -> L33
        boolean r20 = r3.isSecurePlaybackSupported(r5, r11);     // Catch: Exception -> L33
        boolean r21 = codecNeedsDisableAdaptationWorkaround(r10);     // Catch: Exception -> L33
        if (r7 == false) goto L20;
        r16 = r6;
    L18:
        e = e;
    L37:
        if (Util.SDK_INT > 23) goto L41;
        if (r4.isEmpty() == true) goto L41;
        Log.e(TAG, "Skipping codec " + r10 + " (failed to query capabilities)");     // Catch: Exception -> L47
    L41:
        Log.e(TAG, "Failed to query codec " + r10 + " (" + r15 + ")");     // Catch: Exception -> L47
        throw e;     // Catch: Exception -> L47
    L15:
        if (r17.secure == r20) goto L25;
    L21:
        if (r7 == true) goto L29;
        if (r17.secure == true) goto L29;
    L27:
        e = e;
    L29:
        if (r7 == true) goto L44;
        if (r20 == false) goto L44;
        r4.add(MediaCodecInfo.newInstance(r10 + ".secure", r5, r11, r21, true));     // Catch: Exception -> L18
    L25:
        r4.add(MediaCodecInfo.newInstance(r10, r5, r11, r21, false));     // Catch: Exception -> L18
        goto L44
    L20:
        r16 = r6;
    L33:
        e = e;
        r16 = r6;
    L45:
        r8 = r8 + 1;
        r3 = r18;
        r6 = r6;
    L46:
        return r4;
    L47:
        e = move-exception;
        throw new DecoderQueryException(e, null);
    }

    private static Pair<Integer, Integer> getHevcProfileAndLevel(String r6, String[] r7) {
        if (r7.length >= 4) goto L6;
        Log.w(TAG, "Ignoring malformed HEVC codec string: " + r6);
        return null;
    L6:
        Matcher r3 = PROFILE_PATTERN.matcher(r7[1]);
        if (r3.matches() == true) goto L10;
        Log.w(TAG, "Ignoring malformed HEVC codec string: " + r6);
        return null;
    L10:
        String r8 = r3.group(1);
        if ("1".equals(r8) == false) goto L14;
        int r9 = 1;
    L16:
        Integer r10 = HEVC_CODEC_STRING_TO_PROFILE_LEVEL.get(r7[3]);
        if (r10 != null) goto L21;
        Log.w(TAG, "Unknown HEVC level string: " + r3.group(1));
        return null;
    L21:
        return new Pair(Integer.valueOf(r9), r10);
    L14:
        if ("2".equals(r8) == false) goto L22;
        r9 = 2;
        goto L16
    L22:
        Log.w(TAG, "Unknown HEVC profile string: " + r8);
        return null;
    }

    public static MediaCodecInfo getPassthroughDecoderInfo() {
        return PASSTHROUGH_DECODER_INFO;
    }

    private static boolean isCodecUsableDecoder(android.media.MediaCodecInfo r4, String r5, boolean r6, String r7) {
        if (r4.isEncoder() == true) goto L134;
        if (r6 == false) goto L6;
    L8:
        int r8 = Util.SDK_INT;
        if (r8 >= 21) goto L24;
        if ("CIPAACDecoder".equals(r5) == false) goto L13;
    L22:
        return false;
    L13:
        if ("CIPMP3Decoder".equals(r5) == true) goto L22;
        if ("CIPVorbisDecoder".equals(r5) == true) goto L22;
        if ("CIPAMRNBDecoder".equals(r5) == true) goto L22;
        if ("AACDecoder".equals(r5) == true) goto L22;
        if ("MP3Decoder".equals(r5) == true) goto L22;
    L24:
        if (r8 < 18) goto L26;
    L28:
        if (r8 >= 18) goto L39;
        if ("OMX.MTK.AUDIO.DECODER.AAC".equals(r5) == false) goto L39;
        String r9 = Util.DEVICE;
        if ("a70".equals(r9) == false) goto L34;
    L37:
        return false;
    L34:
        if ("Xiaomi".equals(Util.MANUFACTURER) == false) goto L39;
        if (r9.startsWith("HM") == true) goto L37;
    L39:
        if (r8 == 16) goto L41;
    L67:
        if (r8 != 16) goto L80;
        if ("OMX.qcom.audio.decoder.aac".equals(r5) == false) goto L80;
        String r10 = Util.DEVICE;
        if ("C1504".equals(r10) == false) goto L73;
    L78:
        return false;
    L73:
        if ("C1505".equals(r10) == true) goto L78;
        if ("C1604".equals(r10) == true) goto L78;
        if ("C1605".equals(r10) == true) goto L78;
    L80:
        if (r8 >= 24) goto L105;
        if ("OMX.SEC.aac.dec".equals(r5) == true) goto L86;
        if ("OMX.Exynos.AAC.Decoder".equals(r5) == false) goto L105;
    L86:
        if ("samsung".equals(Util.MANUFACTURER) == false) goto L105;
        String r11 = Util.DEVICE;
        if (r11.startsWith("zeroflte") == false) goto L90;
    L103:
        return false;
    L90:
        if (r11.startsWith("zerolte") == true) goto L103;
        if (r11.startsWith("zenlte") == true) goto L103;
        if ("SC-05G".equals(r11) == true) goto L103;
        if ("marinelteatt".equals(r11) == true) goto L103;
        if ("404SC".equals(r11) == true) goto L103;
        if ("SC-04G".equals(r11) == true) goto L103;
        if ("SCV31".equals(r11) == true) goto L103;
    L105:
        if (r8 <= 19) goto L107;
    L121:
        if (r8 > 19) goto L128;
        if (Util.DEVICE.startsWith("jflte") == false) goto L128;
        if ("OMX.qcom.video.decoder.vp8".equals(r5) == false) goto L128;
        return false;
    L128:
        if ("audio/eac3-joc".equals(r7) == true) goto L130;
        return true;
    L130:
        if ("OMX.MTK.AUDIO.DECODER.DSPAC3".equals(r5) == false) goto L135;
        return false;
    L135:
        return true;
    L107:
        if ("OMX.SEC.vp8.dec".equals(r5) == false) goto L121;
        if ("samsung".equals(Util.MANUFACTURER) == false) goto L121;
        String r3 = Util.DEVICE;
        if (r3.startsWith("d2") == false) goto L113;
    L120:
        return false;
    L113:
        if (r3.startsWith("serrano") == true) goto L120;
        if (r3.startsWith("jflte") == true) goto L120;
        if (r3.startsWith("santos") == true) goto L120;
        if (r3.startsWith("t0") == false) goto L121;
    L41:
        if ("OMX.qcom.audio.decoder.mp3".equals(r5) == false) goto L67;
        String r12 = Util.DEVICE;
        if ("dlxu".equals(r12) == false) goto L45;
    L66:
        return false;
    L45:
        if ("protou".equals(r12) == true) goto L66;
        if ("ville".equals(r12) == true) goto L66;
        if ("villeplus".equals(r12) == true) goto L66;
        if ("villec2".equals(r12) == true) goto L66;
        if (r12.startsWith("gee") == true) goto L66;
        if ("C6602".equals(r12) == true) goto L66;
        if ("C6603".equals(r12) == true) goto L66;
        if ("C6606".equals(r12) == true) goto L66;
        if ("C6616".equals(r12) == true) goto L66;
        if ("L36h".equals(r12) == true) goto L66;
        if ("SO-02E".equals(r12) == false) goto L67;
    L26:
        if ("OMX.SEC.MP3.Decoder".equals(r5) == false) goto L28;
        return false;
    L6:
        if (r5.endsWith(".secure") == false) goto L8;
    L134:
        return false;
    }

    public static int maxH264DecodableFrameSize() throws DecoderQueryException {
        if (maxH264DecodableFrameSize != (-1)) goto L16;
        int r3 = 0;
        MediaCodecInfo r4 = getDecoderInfo("video/avc", false);
        if (r4 == null) goto L14;
        android.media.MediaCodecInfo.CodecProfileLevel[] r5 = r4.getProfileLevels();
        int r6 = r5.length;
        int r7 = 0;
    L7:
        if (r3 >= r6) goto L10;
        r7 = Math.max(avcLevelToMaxFrameSize(r5[r3].level), r7);
        r3 = r3 + 1;
        goto L7
    L10:
        if (Util.SDK_INT < 21) goto L12;
        int r8 = 345600;
    L13:
        r3 = Math.max(r7, r8);
        goto L14
    L12:
        r8 = AdConfig.DEFAULT_PING_V2_EXPIRY_HIGH;
    L14:
        maxH264DecodableFrameSize = r3;
    L16:
        return maxH264DecodableFrameSize;
    }

    public static void warmDecoderInfoCache(String r3, boolean r4) {
        getDecoderInfos(r3, r4);     // Catch: DecoderQueryException -> L4
        return;
    L4:
        e = move-exception;
        Log.e(TAG, "Codec warming failed", e);
    }
}
