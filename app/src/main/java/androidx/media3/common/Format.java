package androidx.media3.common;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.math.DoubleMath;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class Format {

    @UnstableApi
    public static final int CUE_REPLACEMENT_BEHAVIOR_MERGE = 1;

    @UnstableApi
    public static final int CUE_REPLACEMENT_BEHAVIOR_REPLACE = 2;
    private static final Format DEFAULT = null;
    private static final String FIELD_ACCESSIBILITY_CHANNEL = null;
    private static final String FIELD_AUXILIARY_TRACK_TYPE = null;
    private static final String FIELD_AVERAGE_BITRATE = null;
    private static final String FIELD_CHANNEL_COUNT = null;
    private static final String FIELD_CODECS = null;
    private static final String FIELD_COLOR_INFO = null;
    private static final String FIELD_CONTAINER_MIME_TYPE = null;
    private static final String FIELD_CRYPTO_TYPE = null;
    private static final String FIELD_DECODED_HEIGHT = null;
    private static final String FIELD_DECODED_WIDTH = null;
    private static final String FIELD_DRM_INIT_DATA = null;
    private static final String FIELD_ENCODER_DELAY = null;
    private static final String FIELD_ENCODER_PADDING = null;
    private static final String FIELD_FRAME_RATE = null;
    private static final String FIELD_HEIGHT = null;
    private static final String FIELD_ID = null;
    private static final String FIELD_INITIALIZATION_DATA = null;
    private static final String FIELD_LABEL = null;
    private static final String FIELD_LABELS = null;
    private static final String FIELD_LANGUAGE = null;
    private static final String FIELD_MAX_INPUT_SIZE = null;
    private static final String FIELD_MAX_SUB_LAYERS = null;
    private static final String FIELD_PCM_ENCODING = null;
    private static final String FIELD_PEAK_BITRATE = null;
    private static final String FIELD_PIXEL_WIDTH_HEIGHT_RATIO = null;
    private static final String FIELD_PROJECTION_DATA = null;
    private static final String FIELD_ROLE_FLAGS = null;
    private static final String FIELD_ROTATION_DEGREES = null;
    private static final String FIELD_SAMPLE_MIME_TYPE = null;
    private static final String FIELD_SAMPLE_RATE = null;
    private static final String FIELD_SELECTION_FLAGS = null;
    private static final String FIELD_STEREO_MODE = null;
    private static final String FIELD_SUBSAMPLE_OFFSET_US = null;
    private static final String FIELD_TILE_COUNT_HORIZONTAL = null;
    private static final String FIELD_TILE_COUNT_VERTICAL = null;
    private static final String FIELD_WIDTH = null;
    public static final int NO_VALUE = -1;

    @UnstableApi
    public static final long OFFSET_SAMPLE_RELATIVE = Long.MAX_VALUE;
    private static final String UNUSED_FIELD_METADATA = null;

    @UnstableApi
    public final int accessibilityChannel;

    @UnstableApi
    public final int auxiliaryTrackType;

    @UnstableApi
    public final int averageBitrate;

    @UnstableApi
    public final int bitrate;
    public final int channelCount;

    @Nullable
    public final String codecs;

    @Nullable
    @UnstableApi
    public final ColorInfo colorInfo;

    @Nullable
    public final String containerMimeType;

    @UnstableApi
    public final int cryptoType;

    @UnstableApi
    public final int cueReplacementBehavior;

    @Nullable
    @UnstableApi
    public final Object customData;

    @UnstableApi
    public final int decodedHeight;

    @UnstableApi
    public final int decodedWidth;

    @Nullable
    @UnstableApi
    public final DrmInitData drmInitData;

    @UnstableApi
    public final int encoderDelay;

    @UnstableApi
    public final int encoderPadding;
    public final float frameRate;

    @UnstableApi
    public final boolean hasPrerollSamples;
    private int hashCode;
    public final int height;

    @Nullable
    public final String id;

    @UnstableApi
    public final List<byte[]> initializationData;

    @Nullable
    public final String label;

    @UnstableApi
    public final List<Label> labels;

    @Nullable
    public final String language;

    @UnstableApi
    public final int maxInputSize;

    @UnstableApi
    public final int maxNumReorderSamples;

    @UnstableApi
    public final int maxSubLayers;

    @Nullable
    @UnstableApi
    public final Metadata metadata;

    @UnstableApi
    public final int pcmEncoding;

    @UnstableApi
    public final int peakBitrate;
    public final float pixelWidthHeightRatio;

    @Nullable
    @UnstableApi
    public final byte[] projectionData;
    public final int roleFlags;

    @UnstableApi
    public final int rotationDegrees;

    @Nullable
    public final String sampleMimeType;
    public final int sampleRate;
    public final int selectionFlags;

    @UnstableApi
    public final int stereoMode;

    @UnstableApi
    public final long subsampleOffsetUs;

    @UnstableApi
    public final int tileCountHorizontal;

    @UnstableApi
    public final int tileCountVertical;
    public final int width;

    /* JADX INFO: renamed from: androidx.media3.common.Format$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @UnstableApi
    public static final class Builder {
        private int accessibilityChannel;
        private int auxiliaryTrackType;
        private int averageBitrate;
        private int channelCount;

        @Nullable
        private String codecs;

        @Nullable
        private ColorInfo colorInfo;

        @Nullable
        private String containerMimeType;
        private int cryptoType;

        @UnstableApi
        private int cueReplacementBehavior;

        @Nullable
        private Object customData;
        private int decodedHeight;
        private int decodedWidth;

        @Nullable
        private DrmInitData drmInitData;
        private int encoderDelay;
        private int encoderPadding;
        private float frameRate;
        private boolean hasPrerollSamples;
        private int height;

        @Nullable
        private String id;

        @Nullable
        private List<byte[]> initializationData;

        @Nullable
        private String label;
        private List<Label> labels;

        @Nullable
        private String language;
        private int maxInputSize;
        private int maxNumReorderSamples;
        private int maxSubLayers;

        @Nullable
        private Metadata metadata;
        private int pcmEncoding;
        private int peakBitrate;
        private float pixelWidthHeightRatio;

        @Nullable
        private byte[] projectionData;
        private int roleFlags;
        private int rotationDegrees;

        @Nullable
        private String sampleMimeType;
        private int sampleRate;
        private int selectionFlags;
        private int stereoMode;
        private long subsampleOffsetUs;
        private int tileCountHorizontal;
        private int tileCountVertical;
        private int width;

        /* synthetic */ Builder(Format r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ List access$100(Builder r3) {
            return r3.labels;
        }

        static /* synthetic */ String access$1000(Builder r3) {
            return r3.codecs;
        }

        static /* synthetic */ Metadata access$1100(Builder r3) {
            return r3.metadata;
        }

        static /* synthetic */ Object access$1200(Builder r3) {
            return r3.customData;
        }

        static /* synthetic */ String access$1300(Builder r3) {
            return r3.containerMimeType;
        }

        static /* synthetic */ String access$1400(Builder r3) {
            return r3.sampleMimeType;
        }

        static /* synthetic */ int access$1500(Builder r3) {
            return r3.maxInputSize;
        }

        static /* synthetic */ int access$1600(Builder r3) {
            return r3.maxNumReorderSamples;
        }

        static /* synthetic */ List access$1700(Builder r3) {
            return r3.initializationData;
        }

        static /* synthetic */ DrmInitData access$1800(Builder r3) {
            return r3.drmInitData;
        }

        static /* synthetic */ long access$1900(Builder r3) {
            return r3.subsampleOffsetUs;
        }

        static /* synthetic */ String access$200(Builder r3) {
            return r3.label;
        }

        static /* synthetic */ boolean access$2000(Builder r3) {
            return r3.hasPrerollSamples;
        }

        static /* synthetic */ int access$2100(Builder r3) {
            return r3.width;
        }

        static /* synthetic */ int access$2200(Builder r3) {
            return r3.height;
        }

        static /* synthetic */ int access$2300(Builder r3) {
            return r3.decodedWidth;
        }

        static /* synthetic */ int access$2400(Builder r3) {
            return r3.decodedHeight;
        }

        static /* synthetic */ float access$2500(Builder r3) {
            return r3.frameRate;
        }

        static /* synthetic */ int access$2600(Builder r3) {
            return r3.rotationDegrees;
        }

        static /* synthetic */ float access$2700(Builder r3) {
            return r3.pixelWidthHeightRatio;
        }

        static /* synthetic */ byte[] access$2800(Builder r3) {
            return r3.projectionData;
        }

        static /* synthetic */ int access$2900(Builder r3) {
            return r3.stereoMode;
        }

        static /* synthetic */ String access$300(Builder r3) {
            return r3.id;
        }

        static /* synthetic */ ColorInfo access$3000(Builder r3) {
            return r3.colorInfo;
        }

        static /* synthetic */ int access$3100(Builder r3) {
            return r3.maxSubLayers;
        }

        static /* synthetic */ int access$3200(Builder r3) {
            return r3.channelCount;
        }

        static /* synthetic */ int access$3300(Builder r3) {
            return r3.sampleRate;
        }

        static /* synthetic */ int access$3400(Builder r3) {
            return r3.pcmEncoding;
        }

        static /* synthetic */ int access$3500(Builder r3) {
            return r3.encoderDelay;
        }

        static /* synthetic */ int access$3600(Builder r3) {
            return r3.encoderPadding;
        }

        static /* synthetic */ int access$3700(Builder r3) {
            return r3.accessibilityChannel;
        }

        static /* synthetic */ int access$3800(Builder r3) {
            return r3.cueReplacementBehavior;
        }

        static /* synthetic */ int access$3900(Builder r3) {
            return r3.tileCountHorizontal;
        }

        static /* synthetic */ String access$400(Builder r3) {
            return r3.language;
        }

        static /* synthetic */ int access$4000(Builder r3) {
            return r3.tileCountVertical;
        }

        static /* synthetic */ int access$4100(Builder r3) {
            return r3.cryptoType;
        }

        static /* synthetic */ int access$500(Builder r3) {
            return r3.selectionFlags;
        }

        static /* synthetic */ int access$600(Builder r3) {
            return r3.auxiliaryTrackType;
        }

        static /* synthetic */ int access$700(Builder r3) {
            return r3.roleFlags;
        }

        static /* synthetic */ int access$800(Builder r3) {
            return r3.averageBitrate;
        }

        static /* synthetic */ int access$900(Builder r3) {
            return r3.peakBitrate;
        }

        public Format build() {
            return new Format(this, null);
        }

        @CanIgnoreReturnValue
        public Builder setAccessibilityChannel(int r3) {
            this.accessibilityChannel = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setAuxiliaryTrackType(int r3) {
            this.auxiliaryTrackType = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setAverageBitrate(int r3) {
            this.averageBitrate = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setChannelCount(int r3) {
            this.channelCount = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setCodecs(@Nullable String r3) {
            this.codecs = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setColorInfo(@Nullable ColorInfo r3) {
            this.colorInfo = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setContainerMimeType(@Nullable String r3) {
            this.containerMimeType = MimeTypes.normalizeMimeType(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setCryptoType(int r3) {
            this.cryptoType = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setCueReplacementBehavior(int r3) {
            this.cueReplacementBehavior = r3;
            return this;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Builder setCustomData(@Nullable Object r3) {
            this.customData = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDecodedHeight(int r3) {
            this.decodedHeight = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDecodedWidth(int r3) {
            this.decodedWidth = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDrmInitData(@Nullable DrmInitData r3) {
            this.drmInitData = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setEncoderDelay(int r3) {
            this.encoderDelay = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setEncoderPadding(int r3) {
            this.encoderPadding = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setFrameRate(float r3) {
            this.frameRate = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHasPrerollSamples(boolean r3) {
            this.hasPrerollSamples = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHeight(int r3) {
            this.height = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setId(@Nullable String r3) {
            this.id = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setInitializationData(@Nullable List<byte[]> r3) {
            this.initializationData = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setLabel(@Nullable String r3) {
            this.label = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setLabels(List<Label> r3) {
            this.labels = ImmutableList.y(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setLanguage(@Nullable String r3) {
            this.language = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMaxInputSize(int r3) {
            this.maxInputSize = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMaxNumReorderSamples(int r3) {
            this.maxNumReorderSamples = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMaxSubLayers(int r3) {
            this.maxSubLayers = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMetadata(@Nullable Metadata r3) {
            this.metadata = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPcmEncoding(int r3) {
            this.pcmEncoding = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPeakBitrate(int r3) {
            this.peakBitrate = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPixelWidthHeightRatio(float r3) {
            this.pixelWidthHeightRatio = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setProjectionData(@Nullable byte[] r3) {
            this.projectionData = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRoleFlags(int r3) {
            this.roleFlags = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRotationDegrees(int r3) {
            this.rotationDegrees = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setSampleMimeType(@Nullable String r3) {
            this.sampleMimeType = MimeTypes.normalizeMimeType(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setSampleRate(int r3) {
            this.sampleRate = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setSelectionFlags(int r3) {
            this.selectionFlags = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setStereoMode(int r3) {
            this.stereoMode = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setSubsampleOffsetUs(long r3) {
            this.subsampleOffsetUs = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTileCountHorizontal(int r3) {
            this.tileCountHorizontal = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTileCountVertical(int r3) {
            this.tileCountVertical = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setWidth(int r3) {
            this.width = r3;
            return this;
        }

        public Builder() {
            this.labels = ImmutableList.F();
            this.averageBitrate = -1;
            this.peakBitrate = -1;
            this.maxInputSize = -1;
            this.maxNumReorderSamples = -1;
            this.subsampleOffsetUs = Long.MAX_VALUE;
            this.width = -1;
            this.height = -1;
            this.decodedWidth = -1;
            this.decodedHeight = -1;
            this.frameRate = -1.0f;
            this.pixelWidthHeightRatio = 1.0f;
            this.stereoMode = -1;
            this.maxSubLayers = -1;
            this.channelCount = -1;
            this.sampleRate = -1;
            this.pcmEncoding = -1;
            this.accessibilityChannel = -1;
            this.cueReplacementBehavior = 1;
            this.tileCountHorizontal = -1;
            this.tileCountVertical = -1;
            this.cryptoType = 0;
            this.auxiliaryTrackType = 0;
        }

        @CanIgnoreReturnValue
        public Builder setId(int r3) {
            this.id = Integer.toString(r3);
            return this;
        }

        private Builder(Format r3) {
            this.id = r3.id;
            this.label = r3.label;
            this.labels = r3.labels;
            this.language = r3.language;
            this.selectionFlags = r3.selectionFlags;
            this.roleFlags = r3.roleFlags;
            this.averageBitrate = r3.averageBitrate;
            this.peakBitrate = r3.peakBitrate;
            this.codecs = r3.codecs;
            this.metadata = r3.metadata;
            this.customData = r3.customData;
            this.containerMimeType = r3.containerMimeType;
            this.sampleMimeType = r3.sampleMimeType;
            this.maxInputSize = r3.maxInputSize;
            this.maxNumReorderSamples = r3.maxNumReorderSamples;
            this.initializationData = r3.initializationData;
            this.drmInitData = r3.drmInitData;
            this.subsampleOffsetUs = r3.subsampleOffsetUs;
            this.hasPrerollSamples = r3.hasPrerollSamples;
            this.width = r3.width;
            this.height = r3.height;
            this.decodedWidth = r3.decodedWidth;
            this.decodedHeight = r3.decodedHeight;
            this.frameRate = r3.frameRate;
            this.rotationDegrees = r3.rotationDegrees;
            this.pixelWidthHeightRatio = r3.pixelWidthHeightRatio;
            this.projectionData = r3.projectionData;
            this.stereoMode = r3.stereoMode;
            this.colorInfo = r3.colorInfo;
            this.maxSubLayers = r3.maxSubLayers;
            this.channelCount = r3.channelCount;
            this.sampleRate = r3.sampleRate;
            this.pcmEncoding = r3.pcmEncoding;
            this.encoderDelay = r3.encoderDelay;
            this.encoderPadding = r3.encoderPadding;
            this.accessibilityChannel = r3.accessibilityChannel;
            this.cueReplacementBehavior = r3.cueReplacementBehavior;
            this.tileCountHorizontal = r3.tileCountHorizontal;
            this.tileCountVertical = r3.tileCountVertical;
            this.cryptoType = r3.cryptoType;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    @UnstableApi
    public @interface CueReplacementBehavior {
    }

    static {
        DEFAULT = new Builder().build();
        FIELD_ID = Util.intToStringMaxRadix(0);
        FIELD_LABEL = Util.intToStringMaxRadix(1);
        FIELD_LANGUAGE = Util.intToStringMaxRadix(2);
        FIELD_SELECTION_FLAGS = Util.intToStringMaxRadix(3);
        FIELD_ROLE_FLAGS = Util.intToStringMaxRadix(4);
        FIELD_AVERAGE_BITRATE = Util.intToStringMaxRadix(5);
        FIELD_PEAK_BITRATE = Util.intToStringMaxRadix(6);
        FIELD_CODECS = Util.intToStringMaxRadix(7);
        UNUSED_FIELD_METADATA = Util.intToStringMaxRadix(8);
        FIELD_CONTAINER_MIME_TYPE = Util.intToStringMaxRadix(9);
        FIELD_SAMPLE_MIME_TYPE = Util.intToStringMaxRadix(10);
        FIELD_MAX_INPUT_SIZE = Util.intToStringMaxRadix(11);
        FIELD_INITIALIZATION_DATA = Util.intToStringMaxRadix(12);
        FIELD_DRM_INIT_DATA = Util.intToStringMaxRadix(13);
        FIELD_SUBSAMPLE_OFFSET_US = Util.intToStringMaxRadix(14);
        FIELD_WIDTH = Util.intToStringMaxRadix(15);
        FIELD_HEIGHT = Util.intToStringMaxRadix(16);
        FIELD_FRAME_RATE = Util.intToStringMaxRadix(17);
        FIELD_ROTATION_DEGREES = Util.intToStringMaxRadix(18);
        FIELD_PIXEL_WIDTH_HEIGHT_RATIO = Util.intToStringMaxRadix(19);
        FIELD_PROJECTION_DATA = Util.intToStringMaxRadix(20);
        FIELD_STEREO_MODE = Util.intToStringMaxRadix(21);
        FIELD_COLOR_INFO = Util.intToStringMaxRadix(22);
        FIELD_CHANNEL_COUNT = Util.intToStringMaxRadix(23);
        FIELD_SAMPLE_RATE = Util.intToStringMaxRadix(24);
        FIELD_PCM_ENCODING = Util.intToStringMaxRadix(25);
        FIELD_ENCODER_DELAY = Util.intToStringMaxRadix(26);
        FIELD_ENCODER_PADDING = Util.intToStringMaxRadix(27);
        FIELD_ACCESSIBILITY_CHANNEL = Util.intToStringMaxRadix(28);
        FIELD_CRYPTO_TYPE = Util.intToStringMaxRadix(29);
        FIELD_TILE_COUNT_HORIZONTAL = Util.intToStringMaxRadix(30);
        FIELD_TILE_COUNT_VERTICAL = Util.intToStringMaxRadix(31);
        FIELD_LABELS = Util.intToStringMaxRadix(32);
        FIELD_AUXILIARY_TRACK_TYPE = Util.intToStringMaxRadix(33);
        FIELD_MAX_SUB_LAYERS = Util.intToStringMaxRadix(34);
        FIELD_DECODED_WIDTH = Util.intToStringMaxRadix(35);
        FIELD_DECODED_HEIGHT = Util.intToStringMaxRadix(36);
    }

    /* synthetic */ Format(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    public static /* synthetic */ String a(Label r3) {
        return r3.language + ": " + r3.value;
    }

    @Nullable
    private static <T> T defaultIfNull(@Nullable T r3, @Nullable T r4) {
        if (r3 == null) goto L4;
        return r3;
    L4:
        return r4;
    }

    @UnstableApi
    public static Format fromBundle(Bundle r6) {
        Builder r3 = new Builder();
        BundleCollectionUtil.ensureClassLoader(r6);
        String r4 = r6.getString(FIELD_ID);
        Format r5 = DEFAULT;
        r3.setId((String) defaultIfNull(r4, r5.id)).setLabel((String) defaultIfNull(r6.getString(FIELD_LABEL), r5.label));
        ArrayList r7 = r6.getParcelableArrayList(FIELD_LABELS);
        if (r7 != null) goto L5;
        ImmutableList r8 = ImmutableList.F();
    L6:
        r3.setLabels(r8).setLanguage((String) defaultIfNull(r6.getString(FIELD_LANGUAGE), r5.language)).setSelectionFlags(r6.getInt(FIELD_SELECTION_FLAGS, r5.selectionFlags)).setRoleFlags(r6.getInt(FIELD_ROLE_FLAGS, r5.roleFlags)).setAuxiliaryTrackType(r6.getInt(FIELD_AUXILIARY_TRACK_TYPE, r5.auxiliaryTrackType)).setAverageBitrate(r6.getInt(FIELD_AVERAGE_BITRATE, r5.averageBitrate)).setPeakBitrate(r6.getInt(FIELD_PEAK_BITRATE, r5.peakBitrate)).setCodecs((String) defaultIfNull(r6.getString(FIELD_CODECS), r5.codecs)).setContainerMimeType((String) defaultIfNull(r6.getString(FIELD_CONTAINER_MIME_TYPE), r5.containerMimeType)).setSampleMimeType((String) defaultIfNull(r6.getString(FIELD_SAMPLE_MIME_TYPE), r5.sampleMimeType)).setMaxInputSize(r6.getInt(FIELD_MAX_INPUT_SIZE, r5.maxInputSize));
        ArrayList r9 = new ArrayList();
        int r10 = 0;
    L7:
        byte[] r11 = r6.getByteArray(keyForInitializationData(r10));
        if (r11 == null) goto L9;
        r9.add(r11);
        r10 = r10 + 1;
        goto L7
    L9:
        Builder r12 = r3.setInitializationData(r9).setDrmInitData((DrmInitData) r6.getParcelable(FIELD_DRM_INIT_DATA));
        String r13 = FIELD_SUBSAMPLE_OFFSET_US;
        Format r14 = DEFAULT;
        r12.setSubsampleOffsetUs(r6.getLong(r13, r14.subsampleOffsetUs)).setWidth(r6.getInt(FIELD_WIDTH, r14.width)).setHeight(r6.getInt(FIELD_HEIGHT, r14.height)).setDecodedWidth(r6.getInt(FIELD_DECODED_WIDTH, r14.decodedWidth)).setDecodedHeight(r6.getInt(FIELD_DECODED_HEIGHT, r14.decodedHeight)).setFrameRate(r6.getFloat(FIELD_FRAME_RATE, r14.frameRate)).setRotationDegrees(r6.getInt(FIELD_ROTATION_DEGREES, r14.rotationDegrees)).setPixelWidthHeightRatio(r6.getFloat(FIELD_PIXEL_WIDTH_HEIGHT_RATIO, r14.pixelWidthHeightRatio)).setProjectionData(r6.getByteArray(FIELD_PROJECTION_DATA)).setStereoMode(r6.getInt(FIELD_STEREO_MODE, r14.stereoMode)).setMaxSubLayers(r6.getInt(FIELD_MAX_SUB_LAYERS, r14.maxSubLayers));
        Bundle r15 = r6.getBundle(FIELD_COLOR_INFO);
        if (r15 == null) goto L12;
        r3.setColorInfo(ColorInfo.fromBundle(r15));
    L12:
        r3.setChannelCount(r6.getInt(FIELD_CHANNEL_COUNT, r14.channelCount)).setSampleRate(r6.getInt(FIELD_SAMPLE_RATE, r14.sampleRate)).setPcmEncoding(r6.getInt(FIELD_PCM_ENCODING, r14.pcmEncoding)).setEncoderDelay(r6.getInt(FIELD_ENCODER_DELAY, r14.encoderDelay)).setEncoderPadding(r6.getInt(FIELD_ENCODER_PADDING, r14.encoderPadding)).setAccessibilityChannel(r6.getInt(FIELD_ACCESSIBILITY_CHANNEL, r14.accessibilityChannel)).setTileCountHorizontal(r6.getInt(FIELD_TILE_COUNT_HORIZONTAL, r14.tileCountHorizontal)).setTileCountVertical(r6.getInt(FIELD_TILE_COUNT_VERTICAL, r14.tileCountVertical)).setCryptoType(r6.getInt(FIELD_CRYPTO_TYPE, r14.cryptoType));
        return r3.build();
    L5:
        r8 = BundleCollectionUtil.fromBundleList(new m(), r7);
        goto L6
    }

    private static String getDefaultLabel(List<Label> r3, @Nullable String r4) {
        Iterator<Label> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        Label r6 = r5.next();
        if (TextUtils.equals(r6.language, r4) == false) goto L4;
        return r6.value;
    L10:
        return r3.get(0).value;
    }

    private static boolean isLabelPartOfLabels(Builder r5) {
        if (Builder.access$100(r5).isEmpty() == true) goto L5;
    L7:
        int r3 = 0;
    L9:
        if (r3 >= Builder.access$100(r5).size()) goto L14;
        if (((Label) Builder.access$100(r5).get(r3)).value.equals(Builder.access$200(r5)) == true) goto L12;
        r3 = r3 + 1;
        goto L9
    L12:
        return true;
    L14:
        return false;
    L5:
        if (Builder.access$200(r5) != null) goto L7;
        return true;
    }

    private static String keyForInitializationData(int r3) {
        return FIELD_INITIALIZATION_DATA + "_" + Integer.toString(r3, 36);
    }

    @UnstableApi
    public static String toLogString(@Nullable Format r10) {
        if (r10 != null) goto L5;
        return "null";
    L5:
        Joiner r3 = Joiner.f(',');
        StringBuilder r4 = new StringBuilder();
        r4.append("id=");
        r4.append(r10.id);
        r4.append(", mimeType=");
        r4.append(r10.sampleMimeType);
        if (r10.containerMimeType == null) goto L9;
        r4.append(", container=");
        r4.append(r10.containerMimeType);
    L9:
        if (r10.bitrate == (-1)) goto L12;
        r4.append(", bitrate=");
        r4.append(r10.bitrate);
    L12:
        if (r10.codecs == null) goto L15;
        r4.append(", codecs=");
        r4.append(r10.codecs);
    L15:
        if (r10.drmInitData == null) goto L38;
        LinkedHashSet r5 = new LinkedHashSet();
        int r6 = 0;
    L17:
        DrmInitData r7 = r10.drmInitData;
        if (r6 >= r7.schemeDataCount) goto L36;
        UUID r8 = r7.get(r6).uuid;
        if (r8.equals(C.COMMON_PSSH_UUID) == false) goto L23;
        r5.add("cenc");
    L35:
        r6 = r6 + 1;
        goto L17
    L23:
        if (r8.equals(C.CLEARKEY_UUID) == false) goto L26;
        r5.add("clearkey");
        goto L35
    L26:
        if (r8.equals(C.PLAYREADY_UUID) == false) goto L29;
        r5.add("playready");
        goto L35
    L29:
        if (r8.equals(C.WIDEVINE_UUID) == false) goto L32;
        r5.add("widevine");
        goto L35
    L32:
        if (r8.equals(C.UUID_NIL) == false) goto L34;
        r5.add("universal");
        goto L35
    L34:
        r5.add("unknown (" + r8 + ")");
        goto L35
    L36:
        r4.append(", drm=[");
        r3.c(r4, r5);
        r4.append(']');
    L38:
        if (r10.width == (-1)) goto L43;
        if (r10.height == (-1)) goto L43;
        r4.append(", res=");
        r4.append(r10.width);
        r4.append("x");
        r4.append(r10.height);
    L43:
        if (r10.decodedWidth == (-1)) goto L48;
        if (r10.decodedHeight == (-1)) goto L48;
        r4.append(", decRes=");
        r4.append(r10.decodedWidth);
        r4.append("x");
        r4.append(r10.decodedHeight);
    L48:
        if (DoubleMath.a(r10.pixelWidthHeightRatio, 1.0d, 0.001d) == true) goto L50;
        r4.append(", par=");
        r4.append(Util.formatInvariant("%.3f", new Object[]{Float.valueOf(r10.pixelWidthHeightRatio)}));
    L50:
        ColorInfo r9 = r10.colorInfo;
        if (r9 == null) goto L56;
        if (r9.isValid() == false) goto L56;
        r4.append(", color=");
        r4.append(r10.colorInfo.toLogString());
    L56:
        if (r10.frameRate == (-1.0f)) goto L59;
        r4.append(", fps=");
        r4.append(r10.frameRate);
    L59:
        if (r10.maxSubLayers == (-1)) goto L62;
        r4.append(", maxSubLayers=");
        r4.append(r10.maxSubLayers);
    L62:
        if (r10.channelCount == (-1)) goto L65;
        r4.append(", channels=");
        r4.append(r10.channelCount);
    L65:
        if (r10.sampleRate == (-1)) goto L68;
        r4.append(", sample_rate=");
        r4.append(r10.sampleRate);
    L68:
        if (r10.language == null) goto L71;
        r4.append(", language=");
        r4.append(r10.language);
    L71:
        if (r10.labels.isEmpty() == true) goto L74;
        r4.append(", labels=[");
        r3.c(r4, Lists.o(r10.labels, new n()));
        r4.append("]");
    L74:
        if (r10.selectionFlags == 0) goto L77;
        r4.append(", selectionFlags=[");
        r3.c(r4, Util.getSelectionFlagStrings(r10.selectionFlags));
        r4.append("]");
    L77:
        if (r10.roleFlags == 0) goto L80;
        r4.append(", roleFlags=[");
        r3.c(r4, Util.getRoleFlagStrings(r10.roleFlags));
        r4.append("]");
    L80:
        if (r10.customData == null) goto L83;
        r4.append(", customData=");
        r4.append(r10.customData);
    L83:
        if ((r10.roleFlags & 32768) == 0) goto L86;
        r4.append(", auxiliaryTrackType=");
        r4.append(Util.getAuxiliaryTrackTypeString(r10.auxiliaryTrackType));
    L86:
        return r4.toString();
    }

    @UnstableApi
    public Builder buildUpon() {
        return new Builder(this, null);
    }

    @UnstableApi
    public Format copyWithCryptoType(int r3) {
        return buildUpon().setCryptoType(r3).build();
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L93:
        return false;
    L8:
        if (Format.class != r7.getClass()) goto L93;
        Format r8 = (Format) r7;
        int r3 = this.hashCode;
        if (r3 == 0) goto L17;
        int r4 = r8.hashCode;
        if (r4 == 0) goto L17;
        if (r3 == r4) goto L17;
        return false;
    L17:
        if (this.selectionFlags != r8.selectionFlags) goto L93;
        if (this.roleFlags != r8.roleFlags) goto L93;
        if (this.auxiliaryTrackType != r8.auxiliaryTrackType) goto L93;
        if (this.averageBitrate != r8.averageBitrate) goto L93;
        if (this.peakBitrate != r8.peakBitrate) goto L93;
        if (this.maxInputSize != r8.maxInputSize) goto L93;
        if (this.subsampleOffsetUs != r8.subsampleOffsetUs) goto L93;
        if (this.width != r8.width) goto L93;
        if (this.height != r8.height) goto L93;
        if (this.decodedWidth != r8.decodedWidth) goto L93;
        if (this.decodedHeight != r8.decodedHeight) goto L93;
        if (this.rotationDegrees != r8.rotationDegrees) goto L93;
        if (this.stereoMode != r8.stereoMode) goto L93;
        if (this.maxSubLayers != r8.maxSubLayers) goto L93;
        if (this.channelCount != r8.channelCount) goto L93;
        if (this.sampleRate != r8.sampleRate) goto L93;
        if (this.pcmEncoding != r8.pcmEncoding) goto L93;
        if (this.encoderDelay != r8.encoderDelay) goto L93;
        if (this.encoderPadding != r8.encoderPadding) goto L93;
        if (this.accessibilityChannel != r8.accessibilityChannel) goto L93;
        if (this.tileCountHorizontal != r8.tileCountHorizontal) goto L93;
        if (this.tileCountVertical != r8.tileCountVertical) goto L93;
        if (this.cryptoType != r8.cryptoType) goto L93;
        if (Float.compare(this.frameRate, r8.frameRate) != 0) goto L93;
        if (Float.compare(this.pixelWidthHeightRatio, r8.pixelWidthHeightRatio) != 0) goto L93;
        if (Objects.equals(this.id, r8.id) == false) goto L93;
        if (Objects.equals(this.label, r8.label) == false) goto L93;
        if (this.labels.equals(r8.labels) == false) goto L93;
        if (Objects.equals(this.codecs, r8.codecs) == false) goto L93;
        if (Objects.equals(this.containerMimeType, r8.containerMimeType) == false) goto L93;
        if (Objects.equals(this.sampleMimeType, r8.sampleMimeType) == false) goto L93;
        if (Objects.equals(this.language, r8.language) == false) goto L93;
        if (Arrays.equals(this.projectionData, r8.projectionData) == false) goto L93;
        if (Objects.equals(this.metadata, r8.metadata) == false) goto L93;
        if (Objects.equals(this.colorInfo, r8.colorInfo) == false) goto L93;
        if (Objects.equals(this.drmInitData, r8.drmInitData) == false) goto L93;
        if (initializationDataEquals(r8) == false) goto L93;
        if (Objects.equals(this.customData, r8.customData) == false) goto L93;
        return true;
    }

    @UnstableApi
    public int getPixelCount() {
        int r3 = this.width;
        if (r3 == (-1)) goto L9;
        int r4 = this.height;
        if (r4 == (-1)) goto L9;
        return r3 * r4;
    L9:
        return -1;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L38;
        String r3 = this.id;
        int r4 = 0;
        if (r3 != null) goto L7;
        int r5 = 0;
    L8:
        int r6 = (527 + r5) * 31;
        String r7 = this.label;
        if (r7 != null) goto L11;
        int r8 = 0;
    L12:
        int r9 = (((r6 + r8) * 31) + this.labels.hashCode()) * 31;
        String r10 = this.language;
        if (r10 != null) goto L15;
        int r11 = 0;
    L16:
        int r12 = (((((((((((r9 + r11) * 31) + this.selectionFlags) * 31) + this.roleFlags) * 31) + this.auxiliaryTrackType) * 31) + this.averageBitrate) * 31) + this.peakBitrate) * 31;
        String r13 = this.codecs;
        if (r13 != null) goto L19;
        int r14 = 0;
    L20:
        int r15 = (r12 + r14) * 31;
        Metadata r16 = this.metadata;
        if (r16 != null) goto L23;
        int r17 = 0;
    L24:
        int r18 = (r15 + r17) * 31;
        Object r19 = this.customData;
        if (r19 != null) goto L27;
        int r20 = 0;
    L28:
        int r21 = (r18 + r20) * 31;
        String r22 = this.containerMimeType;
        if (r22 != null) goto L31;
        int r23 = 0;
    L32:
        int r24 = (r21 + r23) * 31;
        String r25 = this.sampleMimeType;
        if (r25 == null) goto L36;
        r4 = r25.hashCode();
    L36:
        this.hashCode = ((((((((((((((((((((((((((((((((((((((((r24 + r4) * 31) + this.maxInputSize) * 31) + ((int) this.subsampleOffsetUs)) * 31) + this.width) * 31) + this.height) * 31) + this.decodedWidth) * 31) + this.decodedHeight) * 31) + Float.floatToIntBits(this.frameRate)) * 31) + this.rotationDegrees) * 31) + Float.floatToIntBits(this.pixelWidthHeightRatio)) * 31) + this.stereoMode) * 31) + this.maxSubLayers) * 31) + this.channelCount) * 31) + this.sampleRate) * 31) + this.pcmEncoding) * 31) + this.encoderDelay) * 31) + this.encoderPadding) * 31) + this.accessibilityChannel) * 31) + this.tileCountHorizontal) * 31) + this.tileCountVertical) * 31) + this.cryptoType;
        goto L38
    L31:
        r23 = r22.hashCode();
        goto L32
    L27:
        r20 = r19.hashCode();
        goto L28
    L23:
        r17 = r16.hashCode();
        goto L24
    L19:
        r14 = r13.hashCode();
        goto L20
    L15:
        r11 = r10.hashCode();
        goto L16
    L11:
        r8 = r7.hashCode();
        goto L12
    L7:
        r5 = r3.hashCode();
    L38:
        return this.hashCode;
    }

    @UnstableApi
    public boolean initializationDataEquals(Format r5) {
        if (this.initializationData.size() == r5.initializationData.size()) goto L5;
        return false;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= this.initializationData.size()) goto L12;
        if (Arrays.equals(this.initializationData.get(r3), r5.initializationData.get(r3)) == false) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putString(FIELD_ID, this.id);
        r3.putString(FIELD_LABEL, this.label);
        r3.putParcelableArrayList(FIELD_LABELS, BundleCollectionUtil.toBundleArrayList(this.labels, new l()));
        r3.putString(FIELD_LANGUAGE, this.language);
        r3.putInt(FIELD_SELECTION_FLAGS, this.selectionFlags);
        r3.putInt(FIELD_ROLE_FLAGS, this.roleFlags);
        int r4 = this.auxiliaryTrackType;
        if (r4 == DEFAULT.auxiliaryTrackType) goto L5;
        r3.putInt(FIELD_AUXILIARY_TRACK_TYPE, r4);
    L5:
        r3.putInt(FIELD_AVERAGE_BITRATE, this.averageBitrate);
        r3.putInt(FIELD_PEAK_BITRATE, this.peakBitrate);
        r3.putString(FIELD_CODECS, this.codecs);
        r3.putString(FIELD_CONTAINER_MIME_TYPE, this.containerMimeType);
        r3.putString(FIELD_SAMPLE_MIME_TYPE, this.sampleMimeType);
        r3.putInt(FIELD_MAX_INPUT_SIZE, this.maxInputSize);
        int r5 = 0;
    L7:
        if (r5 >= this.initializationData.size()) goto L9;
        r3.putByteArray(keyForInitializationData(r5), this.initializationData.get(r5));
        r5 = r5 + 1;
        goto L7
    L9:
        r3.putParcelable(FIELD_DRM_INIT_DATA, this.drmInitData);
        r3.putLong(FIELD_SUBSAMPLE_OFFSET_US, this.subsampleOffsetUs);
        r3.putInt(FIELD_WIDTH, this.width);
        r3.putInt(FIELD_HEIGHT, this.height);
        r3.putInt(FIELD_DECODED_WIDTH, this.decodedWidth);
        r3.putInt(FIELD_DECODED_HEIGHT, this.decodedHeight);
        r3.putFloat(FIELD_FRAME_RATE, this.frameRate);
        r3.putInt(FIELD_ROTATION_DEGREES, this.rotationDegrees);
        r3.putFloat(FIELD_PIXEL_WIDTH_HEIGHT_RATIO, this.pixelWidthHeightRatio);
        r3.putByteArray(FIELD_PROJECTION_DATA, this.projectionData);
        r3.putInt(FIELD_STEREO_MODE, this.stereoMode);
        ColorInfo r6 = this.colorInfo;
        if (r6 == null) goto L12;
        r3.putBundle(FIELD_COLOR_INFO, r6.toBundle());
    L12:
        r3.putInt(FIELD_MAX_SUB_LAYERS, this.maxSubLayers);
        r3.putInt(FIELD_CHANNEL_COUNT, this.channelCount);
        r3.putInt(FIELD_SAMPLE_RATE, this.sampleRate);
        r3.putInt(FIELD_PCM_ENCODING, this.pcmEncoding);
        r3.putInt(FIELD_ENCODER_DELAY, this.encoderDelay);
        r3.putInt(FIELD_ENCODER_PADDING, this.encoderPadding);
        r3.putInt(FIELD_ACCESSIBILITY_CHANNEL, this.accessibilityChannel);
        r3.putInt(FIELD_TILE_COUNT_HORIZONTAL, this.tileCountHorizontal);
        r3.putInt(FIELD_TILE_COUNT_VERTICAL, this.tileCountVertical);
        r3.putInt(FIELD_CRYPTO_TYPE, this.cryptoType);
        return r3;
    }

    public String toString() {
        return "Format(" + this.id + ", " + this.label + ", " + this.containerMimeType + ", " + this.sampleMimeType + ", " + this.codecs + ", " + this.bitrate + ", " + this.language + ", [" + this.width + ", " + this.height + ", " + this.frameRate + ", " + this.colorInfo + "], [" + this.channelCount + ", " + this.sampleRate + "])";
    }

    @UnstableApi
    public Format withManifestFormatInfo(Format r15) {
        if (this != r15) goto L4;
        return this;
    L4:
        int r3 = MimeTypes.getTrackType(this.sampleMimeType);
        String r4 = r15.id;
        int r5 = r15.tileCountHorizontal;
        int r6 = r15.tileCountVertical;
        String r7 = r15.label;
        if (r7 != null) goto L9;
        r7 = this.label;
    L9:
        if (r15.labels.isEmpty() == true) goto L11;
        List<Label> r8 = r15.labels;
    L12:
        String r9 = this.language;
        if (r3 == 3) goto L15;
        if (r3 == 1) goto L15;
    L18:
        int r10 = this.averageBitrate;
        if (r10 != (-1)) goto L21;
        r10 = r15.averageBitrate;
    L21:
        int r11 = this.peakBitrate;
        if (r11 != (-1)) goto L24;
        r11 = r15.peakBitrate;
    L24:
        String r12 = this.codecs;
        if (r12 != null) goto L29;
        String r13 = Util.getCodecsOfType(r15.codecs, r3);
        if (Util.splitCodecs(r13).length != 1) goto L29;
        r12 = r13;
    L29:
        Metadata r14 = this.metadata;
        if (r14 != null) goto L32;
        Metadata r16 = r15.metadata;
    L33:
        float r17 = this.frameRate;
        if (r17 == (-1.0f)) goto L36;
    L38:
        int r18 = this.selectionFlags | r15.selectionFlags;
        int r19 = this.roleFlags | r15.roleFlags;
        DrmInitData r110 = DrmInitData.createSessionCreationData(r15.drmInitData, this.drmInitData);
        return buildUpon().setId(r4).setLabel(r7).setLabels(r8).setLanguage(r9).setSelectionFlags(r18).setRoleFlags(r19).setAverageBitrate(r10).setPeakBitrate(r11).setCodecs(r12).setMetadata(r16).setDrmInitData(r110).setFrameRate(r17).setTileCountHorizontal(r5).setTileCountVertical(r6).build();
    L36:
        if (r3 != 2) goto L38;
        r17 = r15.frameRate;
        goto L38
    L32:
        r16 = r14.copyWithAppendedEntriesFrom(r15.metadata);
    L15:
        String r20 = r15.language;
        if (r20 == null) goto L18;
        r9 = r20;
        goto L18
    L11:
        r8 = this.labels;
        goto L12
    }

    private Format(Builder r8) {
        this.id = Builder.access$300(r8);
        String r3 = Util.normalizeLanguageCode(Builder.access$400(r8));
        this.language = r3;
        if (Builder.access$100(r8).isEmpty() == false) goto L8;
        if (Builder.access$200(r8) == null) goto L8;
        this.labels = ImmutableList.G(new Label(r3, Builder.access$200(r8)));
        this.label = Builder.access$200(r8);
    L13:
        this.selectionFlags = Builder.access$500(r8);
        int r4 = 0;
        if (Builder.access$600(r8) != 0) goto L16;
    L19:
        boolean r5 = true;
    L20:
        Preconditions.A(r5, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.roleFlags = Builder.access$700(r8);
        this.auxiliaryTrackType = Builder.access$600(r8);
        int r6 = Builder.access$800(r8);
        this.averageBitrate = r6;
        int r7 = Builder.access$900(r8);
        this.peakBitrate = r7;
        if (r7 == (-1)) goto L23;
        r6 = r7;
    L23:
        this.bitrate = r6;
        this.codecs = Builder.access$1000(r8);
        this.metadata = Builder.access$1100(r8);
        this.customData = Builder.access$1200(r8);
        this.containerMimeType = Builder.access$1300(r8);
        this.sampleMimeType = Builder.access$1400(r8);
        this.maxInputSize = Builder.access$1500(r8);
        this.maxNumReorderSamples = Builder.access$1600(r8);
        if (Builder.access$1700(r8) != null) goto L26;
        List<byte[]> r9 = Collections.EMPTY_LIST;
    L27:
        this.initializationData = r9;
        DrmInitData r10 = Builder.access$1800(r8);
        this.drmInitData = r10;
        this.subsampleOffsetUs = Builder.access$1900(r8);
        this.hasPrerollSamples = Builder.access$2000(r8);
        this.width = Builder.access$2100(r8);
        this.height = Builder.access$2200(r8);
        this.decodedWidth = Builder.access$2300(r8);
        this.decodedHeight = Builder.access$2400(r8);
        this.frameRate = Builder.access$2500(r8);
        if (Builder.access$2600(r8) != (-1)) goto L30;
        int r11 = 0;
    L31:
        this.rotationDegrees = r11;
        if (Builder.access$2700(r8) != (-1.0f)) goto L34;
        float r12 = 1.0f;
    L35:
        this.pixelWidthHeightRatio = r12;
        this.projectionData = Builder.access$2800(r8);
        this.stereoMode = Builder.access$2900(r8);
        this.colorInfo = Builder.access$3000(r8);
        this.maxSubLayers = Builder.access$3100(r8);
        this.channelCount = Builder.access$3200(r8);
        this.sampleRate = Builder.access$3300(r8);
        this.pcmEncoding = Builder.access$3400(r8);
        if (Builder.access$3500(r8) != (-1)) goto L38;
        int r13 = 0;
    L39:
        this.encoderDelay = r13;
        if (Builder.access$3600(r8) == (-1)) goto L43;
        r4 = Builder.access$3600(r8);
    L43:
        this.encoderPadding = r4;
        this.accessibilityChannel = Builder.access$3700(r8);
        this.cueReplacementBehavior = Builder.access$3800(r8);
        this.tileCountHorizontal = Builder.access$3900(r8);
        this.tileCountVertical = Builder.access$4000(r8);
        if (Builder.access$4100(r8) != 0) goto L48;
        if (r10 == null) goto L48;
        this.cryptoType = 1;
        return;
    L48:
        this.cryptoType = Builder.access$4100(r8);
        return;
    L38:
        r13 = Builder.access$3500(r8);
        goto L39
    L34:
        r12 = Builder.access$2700(r8);
        goto L35
    L30:
        r11 = Builder.access$2600(r8);
        goto L31
    L26:
        r9 = Builder.access$1700(r8);
        goto L27
    L16:
        if ((Builder.access$700(r8) & 32768) != 0) goto L19;
        r5 = false;
    L8:
        if (Builder.access$100(r8).isEmpty() == false) goto L10;
    L12:
        Preconditions.z(isLabelPartOfLabels(r8));
        this.labels = Builder.access$100(r8);
        this.label = Builder.access$200(r8);
        goto L13
    L10:
        if (Builder.access$200(r8) != null) goto L12;
        this.labels = Builder.access$100(r8);
        this.label = getDefaultLabel(Builder.access$100(r8), r3);
        goto L13
    }
}
