package org.jaudiotagger.audio.mp3;

import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.vungle.ads.internal.protos.Sdk;
import es.dmoral.toasty.BuildConfig;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.logging.AbstractTagDisplayFormatter;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class MPEGFrameHeader {
    private static final int BYTE_1 = 0;
    private static final int BYTE_2 = 1;
    private static final int BYTE_3 = 2;
    private static final int BYTE_4 = 3;
    public static final int EMPHASIS_5015MS = 1;
    public static final int EMPHASIS_CCITT = 3;
    public static final int EMPHASIS_NONE = 0;
    public static final int EMPHASIS_RESERVED = 2;
    public static final int HEADER_SIZE = 4;
    public static final int LAYER_I = 3;
    public static final int LAYER_II = 2;
    public static final int LAYER_III = 1;
    private static final int LAYER_III_FRAME_SIZE_COEFFICIENT = 144;
    public static final int LAYER_III_SLOT_SIZE = 1;
    private static final int LAYER_II_FRAME_SIZE_COEFFICIENT = 144;
    public static final int LAYER_II_SLOT_SIZE = 1;
    private static final int LAYER_I_FRAME_SIZE_COEFFICIENT = 12;
    public static final int LAYER_I_SLOT_SIZE = 4;
    private static final int MASK_MP3_BITRATE = 240;
    private static final int MASK_MP3_COPY = 8;
    private static final int MASK_MP3_EMPHASIS = 3;
    private static final int MASK_MP3_FREQUENCY = 12;
    private static final int MASK_MP3_HOME = 4;
    private static final int MASK_MP3_ID = 8;
    private static final int MASK_MP3_LAYER = 6;
    private static final int MASK_MP3_MODE = 192;
    private static final int MASK_MP3_MODE_EXTENSION = 48;
    private static final int MASK_MP3_PADDING = 2;
    private static final int MASK_MP3_PRIVACY = 1;
    private static final int MASK_MP3_PROTECTION = 1;
    private static final int MASK_MP3_VERSION = 24;
    public static final int MODE_DUAL_CHANNEL = 2;
    private static final int MODE_EXTENSION_NONE = 0;
    private static final int MODE_EXTENSION_OFF_OFF = 0;
    private static final int MODE_EXTENSION_OFF_ON = 2;
    private static final int MODE_EXTENSION_ONE = 1;
    private static final int MODE_EXTENSION_ON_OFF = 1;
    private static final int MODE_EXTENSION_ON_ON = 3;
    private static final int MODE_EXTENSION_THREE = 3;
    private static final int MODE_EXTENSION_TWO = 2;
    public static final int MODE_JOINT_STEREO = 1;
    public static final int MODE_MONO = 3;
    public static final int MODE_STEREO = 0;
    private static final int SCALE_BY_THOUSAND = 1000;
    public static final int SYNC_BIT_ANDSAMPING_BYTE3 = 252;
    public static final int SYNC_BYTE1 = 255;
    public static final int SYNC_BYTE2 = 224;
    public static final int SYNC_SIZE = 2;
    public static final int VERSION_1 = 3;
    public static final int VERSION_2 = 2;
    public static final int VERSION_2_5 = 0;
    private static final Map<Integer, Integer> bitrateMap = null;
    private static final Map<Integer, String> emphasisMap = null;
    private static final byte[] header = null;
    private static final Map<Integer, String> modeExtensionLayerIIIMap = null;
    private static final Map<Integer, String> modeExtensionMap = null;
    public static final Map<Integer, String> modeMap = null;
    public static final Map<Integer, String> mpegLayerMap = null;
    public static final Map<Integer, String> mpegVersionMap = null;
    private static final Map<Integer, Map<Integer, Integer>> samplesPerFrameMap = null;
    private static final Map<Integer, Integer> samplesPerFrameV1Map = null;
    private static final Map<Integer, Integer> samplesPerFrameV25Map = null;
    private static final Map<Integer, Integer> samplesPerFrameV2Map = null;
    private static final Map<Integer, Map<Integer, Integer>> samplingRateMap = null;
    private static final Map<Integer, Integer> samplingV1Map = null;
    private static final Map<Integer, Integer> samplingV25Map = null;
    private static final Map<Integer, Integer> samplingV2Map = null;
    private Integer bitRate;
    private int channelMode;
    private String channelModeAsString;
    private int emphasis;
    private String emphasisAsString;
    private boolean isCopyrighted;
    private boolean isOriginal;
    private boolean isPadding;
    private boolean isPrivate;
    private boolean isProtected;
    private int layer;
    private String layerAsString;
    private String modeExtension;
    private byte[] mpegBytes;
    private Integer samplingRate;
    private int version;
    private String versionAsString;

    static {
        header = new byte[4];
        HashMap r3 = new HashMap();
        mpegVersionMap = r3;
        r3.put(0, "MPEG-2.5");
        r3.put(2, "MPEG-2");
        r3.put(3, "MPEG-1");
        HashMap r4 = new HashMap();
        mpegLayerMap = r4;
        r4.put(3, "Layer 1");
        r4.put(2, "Layer 2");
        r4.put(1, "Layer 3");
        HashMap r5 = new HashMap();
        bitrateMap = r5;
        r5.put(30, 32);
        r5.put(46, 64);
        r5.put(62, 96);
        r5.put(78, 128);
        r5.put(94, 160);
        r5.put(110, 192);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE), 224);
        r5.put(142, 256);
        r5.put(158, 288);
        r5.put(Integer.valueOf(WebmConstants.MkvEbmlElement.TRACK_ENTRY), 320);
        r5.put(Integer.valueOf(FacebookRequestErrorClassification.EC_INVALID_TOKEN), 352);
        Integer r15 = Integer.valueOf(RendererCapabilities.DECODER_SUPPORT_MASK);
        r5.put(206, r15);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE), 416);
        r5.put(Integer.valueOf(WebmConstants.MkvEbmlElement.BLOCK_ADD_ID), 448);
        r5.put(28, 32);
        r5.put(44, 48);
        r5.put(60, 56);
        r5.put(76, 64);
        r5.put(92, 80);
        r5.put(108, 96);
        Integer r6 = Integer.valueOf(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        Integer r14 = Integer.valueOf(Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        r5.put(r6, r14);
        r5.put(140, 128);
        r5.put(156, 160);
        r5.put(Integer.valueOf(TsExtractor.TS_STREAM_TYPE_AC4), 192);
        r5.put(Integer.valueOf(TsExtractor.TS_PACKET_SIZE), 224);
        r5.put(204, 256);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE), 320);
        r5.put(Integer.valueOf(WebmConstants.MkvEbmlElement.VOID), r15);
        r5.put(26, 32);
        r5.put(42, 40);
        r5.put(58, 48);
        r5.put(74, 56);
        r5.put(90, 64);
        r5.put(106, 80);
        r5.put(122, 96);
        r5.put(138, r14);
        r5.put(Integer.valueOf(WebmConstants.MkvEbmlElement.FLAG_INTERLACED), 128);
        r5.put(170, 160);
        r5.put(Integer.valueOf(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT), 192);
        r5.put(202, 224);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE), 256);
        r5.put(234, 320);
        r5.put(22, 32);
        r5.put(38, 48);
        r5.put(54, 56);
        r5.put(70, 64);
        r5.put(86, 80);
        r5.put(102, 96);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), r14);
        r5.put(134, 128);
        r5.put(Integer.valueOf(BuildConfig.VERSION_CODE), Integer.valueOf(IjkMediaMeta.FF_PROFILE_H264_HIGH_444));
        r5.put(Integer.valueOf(WebmConstants.MkvEbmlElement.BLOCK_MORE), 160);
        r5.put(182, Integer.valueOf(WebmConstants.MkvEbmlElement.PIXEL_WIDTH));
        r5.put(198, 192);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE), 224);
        r5.put(230, 256);
        r5.put(20, 8);
        r5.put(36, 16);
        r5.put(52, 24);
        r5.put(68, 32);
        r5.put(84, 40);
        r5.put(100, 48);
        r5.put(116, 56);
        r5.put(132, 64);
        r5.put(148, 80);
        r5.put(164, 96);
        r5.put(180, r14);
        r5.put(196, 128);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE), Integer.valueOf(IjkMediaMeta.FF_PROFILE_H264_HIGH_444));
        r5.put(228, 160);
        r5.put(18, 8);
        r5.put(34, 16);
        r5.put(50, 24);
        r5.put(66, 32);
        r5.put(82, 40);
        r5.put(98, 48);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE), 56);
        r5.put(130, 64);
        r5.put(146, 80);
        r5.put(162, 96);
        r5.put(178, r14);
        r5.put(194, 128);
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE), Integer.valueOf(IjkMediaMeta.FF_PROFILE_H264_HIGH_444));
        r5.put(Integer.valueOf(Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE), 160);
        HashMap r7 = new HashMap();
        modeMap = r7;
        r7.put(0, "Stereo");
        r7.put(1, "Joint Stereo");
        r7.put(2, "Dual");
        r7.put(3, "Mono");
        HashMap r8 = new HashMap();
        emphasisMap = r8;
        r8.put(0, "None");
        r8.put(1, "5015MS");
        r8.put(2, "Reserved");
        r8.put(3, "CCITT");
        HashMap r9 = new HashMap();
        modeExtensionMap = r9;
        HashMap r10 = new HashMap();
        modeExtensionLayerIIIMap = r10;
        r9.put(0, "4-31");
        r9.put(1, "8-31");
        r9.put(2, "12-31");
        r9.put(3, "16-31");
        r10.put(0, "off-off");
        r10.put(1, "on-off");
        r10.put(2, "off-on");
        r10.put(3, "on-on");
        HashMap r11 = new HashMap();
        samplingRateMap = r11;
        HashMap r12 = new HashMap();
        samplingV1Map = r12;
        HashMap r13 = new HashMap();
        samplingV2Map = r13;
        HashMap r16 = new HashMap();
        samplingV25Map = r16;
        r12.put(0, 44100);
        r12.put(1, Integer.valueOf(OpusUtil.SAMPLE_RATE));
        r12.put(2, 32000);
        r13.put(0, 22050);
        r13.put(1, 24000);
        r13.put(2, Integer.valueOf(AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND));
        r16.put(0, 11025);
        r16.put(1, 12000);
        r16.put(2, 8000);
        r11.put(3, r12);
        r11.put(2, r13);
        r11.put(0, r16);
        HashMap r17 = new HashMap();
        samplesPerFrameMap = r17;
        HashMap r18 = new HashMap();
        samplesPerFrameV1Map = r18;
        HashMap r19 = new HashMap();
        samplesPerFrameV2Map = r19;
        HashMap r20 = new HashMap();
        samplesPerFrameV25Map = r20;
        r18.put(3, r15);
        r18.put(2, 1152);
        r18.put(1, 1152);
        r19.put(3, r15);
        r19.put(2, 1152);
        r19.put(1, 1152);
        r20.put(3, r15);
        r20.put(2, 1152);
        r20.put(1, 1152);
        r17.put(3, r18);
        r17.put(2, r19);
        r17.put(0, r20);
    }

    private MPEGFrameHeader() throws InvalidAudioFrameException {
    }

    public static boolean isMPEGFrame(ByteBuffer r3) {
        int r4 = r3.position();
        if ((r3.get(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255) goto L5;
        return false;
    L5:
        if ((r3.get(r4 + 1) & 224) == 224) goto L7;
        return false;
    L7:
        if ((r3.get(r4 + 2) & 252) == 252) goto L13;
        return true;
    L13:
        return false;
    }

    public static MPEGFrameHeader parseMPEGHeader(ByteBuffer r4) throws InvalidAudioFrameException {
        int r3 = r4.position();
        byte[] r5 = header;
        r4.get(r5, 0, 4);
        r4.position(r3);
        return new MPEGFrameHeader(r5);
    }

    private void setBitrate() throws InvalidAudioFrameException {
        byte[] r3 = this.mpegBytes;
        int r4 = r3[2] & 240;
        byte r5 = r3[1];
        int r6 = r4 | (r5 & 8);
        int r7 = (r5 & 6) | r6;
        Integer r8 = bitrateMap.get(Integer.valueOf(r7));
        this.bitRate = r8;
        if (r8 == null) goto L6;
        return;
    L6:
        throw new InvalidAudioFrameException("Invalid bitrate");
    }

    private void setChannelMode() throws InvalidAudioFrameException {
        int r3 = (this.mpegBytes[3] & 192) >>> 6;
        this.channelMode = r3;
        String r4 = modeMap.get(Integer.valueOf(r3));
        this.channelModeAsString = r4;
        if (r4 == null) goto L6;
        return;
    L6:
        throw new InvalidAudioFrameException("Invalid channel mode");
    }

    private void setCopyrighted() {
        if ((this.mpegBytes[3] & 8) == 0) goto L5;
        boolean r3 = true;
    L6:
        this.isCopyrighted = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    private void setEmphasis() throws InvalidAudioFrameException {
        int r3 = this.mpegBytes[3] & 3;
        this.emphasis = r3;
        this.emphasisAsString = emphasisMap.get(Integer.valueOf(r3));
        if (getEmphasisAsString() == null) goto L6;
        return;
    L6:
        throw new InvalidAudioFrameException("Invalid emphasis");
    }

    private void setLayer() throws InvalidAudioFrameException {
        int r3 = (this.mpegBytes[1] & 6) >>> 1;
        this.layer = r3;
        String r4 = mpegLayerMap.get(Integer.valueOf(r3));
        this.layerAsString = r4;
        if (r4 == null) goto L6;
        return;
    L6:
        throw new InvalidAudioFrameException("Invalid Layer");
    }

    private void setModeExtension() throws InvalidAudioFrameException {
        int r3 = (this.mpegBytes[3] & 48) >> 4;
        if (this.layer != 1) goto L9;
        this.modeExtension = modeExtensionLayerIIIMap.get(Integer.valueOf(r3));
        if (getModeExtension() == null) goto L8;
        return;
    L8:
        throw new InvalidAudioFrameException("Invalid Mode Extension");
    L9:
        this.modeExtension = modeExtensionMap.get(Integer.valueOf(r3));
        if (getModeExtension() == null) goto L13;
        return;
    L13:
        throw new InvalidAudioFrameException("Invalid Mode Extension");
    }

    private void setOriginal() {
        if ((this.mpegBytes[3] & 4) == 0) goto L5;
        boolean r3 = true;
    L6:
        this.isOriginal = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    private void setPadding() {
        if ((this.mpegBytes[2] & 2) == 0) goto L5;
        boolean r3 = true;
    L6:
        this.isPadding = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    private void setPrivate() {
        boolean r3 = true;
        if ((this.mpegBytes[2] & 1) != 0) goto L6;
        r3 = false;
    L6:
        this.isPrivate = r3;
    }

    private void setProtected() {
        boolean r3 = true;
        if ((this.mpegBytes[1] & 1) == 0) goto L6;
        r3 = false;
    L6:
        this.isProtected = r3;
    }

    private void setSamplingRate() throws InvalidAudioFrameException {
        int r3 = (this.mpegBytes[2] & 12) >>> 2;
        Map<Integer, Integer> r4 = samplingRateMap.get(Integer.valueOf(this.version));
        if (r4 == null) goto L10;
        Integer r5 = r4.get(Integer.valueOf(r3));
        this.samplingRate = r5;
        if (r5 == null) goto L8;
        return;
    L8:
        throw new InvalidAudioFrameException("Invalid sampling rate");
    L10:
        throw new InvalidAudioFrameException("Invalid version");
    }

    private void setVersion() throws InvalidAudioFrameException {
        byte r3 = (byte) ((this.mpegBytes[1] & 24) >> 3);
        this.version = r3;
        String r4 = mpegVersionMap.get(Integer.valueOf(r3));
        this.versionAsString = r4;
        if (r4 == null) goto L6;
        return;
    L6:
        throw new InvalidAudioFrameException("Invalid mpeg version");
    }

    public Integer getBitRate() {
        return this.bitRate;
    }

    public int getChannelMode() {
        return this.channelMode;
    }

    public String getChannelModeAsString() {
        return this.channelModeAsString;
    }

    public int getEmphasis() {
        return this.emphasis;
    }

    public String getEmphasisAsString() {
        return this.emphasisAsString;
    }

    public int getFrameLength() {
        int r3 = this.version;
        if (r3 == 0) goto L20;
        if (r3 == 2) goto L20;
        if (r3 != 3) goto L19;
        int r4 = this.layer;
        if (r4 == 1) goto L17;
        if (r4 == 2) goto L15;
        if (r4 != 3) goto L13;
        return (((getBitRate().intValue() * 12000) / getSamplingRate().intValue()) + getPaddingLength()) * 4;
    L13:
        throw new RuntimeException("Mp3 Unknown Layer:" + this.layer);
    L15:
        return ((getBitRate().intValue() * 144000) / getSamplingRate().intValue()) + getPaddingLength();
    L17:
        return ((getBitRate().intValue() * 144000) / getSamplingRate().intValue()) + getPaddingLength();
    L19:
        throw new RuntimeException("Mp3 Unknown Version:" + this.version);
    L20:
        int r5 = this.layer;
        if (r5 == 1) goto L31;
        if (r5 == 2) goto L29;
        if (r5 != 3) goto L27;
        return (((getBitRate().intValue() * 12000) / getSamplingRate().intValue()) + getPaddingLength()) * 4;
    L27:
        throw new RuntimeException("Mp3 Unknown Layer:" + this.layer);
    L29:
        return ((getBitRate().intValue() * 144000) / getSamplingRate().intValue()) + getPaddingLength();
    L31:
        if (getChannelMode() != 3) goto L35;
        return ((getBitRate().intValue() * DefaultOggSeeker.MATCH_RANGE) / getSamplingRate().intValue()) + getPaddingLength();
    L35:
        return ((getBitRate().intValue() * 144000) / getSamplingRate().intValue()) + getPaddingLength();
    }

    public int getLayer() {
        return this.layer;
    }

    public String getLayerAsString() {
        return this.layerAsString;
    }

    public String getModeExtension() {
        return this.modeExtension;
    }

    public int getNoOfSamples() {
        return samplesPerFrameMap.get(Integer.valueOf(this.version)).get(Integer.valueOf(this.layer)).intValue();
    }

    public int getNumberOfChannels() {
        int r3 = this.channelMode;
        if (r3 != 0) goto L5;
    L12:
        return 2;
    L5:
        if (r3 == 1) goto L12;
        if (r3 == 2) goto L12;
        if (r3 == 3) goto L11;
        return 0;
    L11:
        return 1;
    }

    public int getPaddingLength() {
        if (isPadding() == false) goto L6;
        return 1;
    L6:
        return 0;
    }

    public Integer getSamplingRate() {
        return this.samplingRate;
    }

    public int getVersion() {
        return this.version;
    }

    public String getVersionAsString() {
        return this.versionAsString;
    }

    public boolean isCopyrighted() {
        return this.isCopyrighted;
    }

    public boolean isOriginal() {
        return this.isOriginal;
    }

    public boolean isPadding() {
        return this.isPadding;
    }

    public boolean isPrivate() {
        return this.isPrivate;
    }

    public boolean isProtected() {
        return this.isProtected;
    }

    public boolean isVariableBitRate() {
        return false;
    }

    public String toString() {
        return " mpeg frameheader: frame length:" + getFrameLength() + " version:" + this.versionAsString + " layer:" + this.layerAsString + " channelMode:" + this.channelModeAsString + " noOfSamples:" + getNoOfSamples() + " samplingRate:" + this.samplingRate + " isPadding:" + this.isPadding + " isProtected:" + this.isProtected + " isPrivate:" + this.isPrivate + " isCopyrighted:" + this.isCopyrighted + " isOriginal:" + this.isCopyrighted + " isVariableBitRate" + isVariableBitRate() + " header as binary:" + AbstractTagDisplayFormatter.displayAsBinary(this.mpegBytes[0]) + " " + AbstractTagDisplayFormatter.displayAsBinary(this.mpegBytes[1]) + " " + AbstractTagDisplayFormatter.displayAsBinary(this.mpegBytes[2]) + " " + AbstractTagDisplayFormatter.displayAsBinary(this.mpegBytes[3]);
    }

    private MPEGFrameHeader(byte[] r3) throws InvalidAudioFrameException {
        this.mpegBytes = r3;
        setBitrate();
        setVersion();
        setLayer();
        setProtected();
        setSamplingRate();
        setPadding();
        setPrivate();
        setChannelMode();
        setModeExtension();
        setCopyrighted();
        setOriginal();
        setEmphasis();
    }
}
