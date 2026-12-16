package androidx.media3.transformer;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class VideoEncoderSettings {
    public static final VideoEncoderSettings DEFAULT = null;
    public static final float DEFAULT_I_FRAME_INTERVAL_SECONDS = 1.0f;
    public static final int NO_VALUE = -1;
    public static final int RATE_UNSET = -2;
    public final int bitrate;
    public final int bitrateMode;
    public final float iFrameIntervalSeconds;
    public final int level;
    public final int maxBFrames;
    public final int numBidirectionalTemporalLayers;
    public final int numNonBidirectionalTemporalLayers;
    public final int operatingRate;
    public final int priority;
    public final int profile;
    public final long repeatPreviousFrameIntervalUs;

    /* JADX INFO: renamed from: androidx.media3.transformer.VideoEncoderSettings$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Target({ElementType.TYPE_USE})
    @SuppressLint({"InlinedApi"})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface BitrateMode {
    }

    public static final class Builder {
        private int bitrate;
        private int bitrateMode;
        private float iFrameIntervalSeconds;
        private int level;
        private int maxBFrames;
        private int numBidirectionalTemporalLayers;
        private int numNonBidirectionalTemporalLayers;
        private int operatingRate;
        private int priority;
        private int profile;
        private long repeatPreviousFrameIntervalUs;

        /* synthetic */ Builder(VideoEncoderSettings r3, AnonymousClass1 r4) {
            this(r3);
        }

        public VideoEncoderSettings build() {
            return new VideoEncoderSettings(this.bitrate, this.bitrateMode, this.profile, this.level, this.iFrameIntervalSeconds, this.operatingRate, this.priority, this.repeatPreviousFrameIntervalUs, this.maxBFrames, this.numNonBidirectionalTemporalLayers, this.numBidirectionalTemporalLayers, null);
        }

        @CanIgnoreReturnValue
        public Builder setBitrate(int r3) {
            this.bitrate = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setBitrateMode(int r3) {
            boolean r4 = true;
            if (r3 != 1) goto L5;
        L8:
            Preconditions.d(r4);
            this.bitrateMode = r3;
            return this;
        L5:
            if (r3 == 2) goto L8;
            r4 = false;
            goto L8
        }

        @CanIgnoreReturnValue
        public Builder setEncoderPerformanceParameters(int r3, int r4) {
            this.operatingRate = r3;
            this.priority = r4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setEncodingProfileLevel(int r3, int r4) {
            this.profile = r3;
            this.level = r4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMaxBFrames(int r3) {
            this.maxBFrames = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setRepeatPreviousFrameIntervalUs(long r3) {
            this.repeatPreviousFrameIntervalUs = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTemporalLayers(int r3, int r4) {
            this.numNonBidirectionalTemporalLayers = r3;
            this.numBidirectionalTemporalLayers = r4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setiFrameIntervalSeconds(float r3) {
            this.iFrameIntervalSeconds = r3;
            return this;
        }

        public Builder() {
            this.bitrate = -1;
            this.bitrateMode = 1;
            this.profile = -1;
            this.level = -1;
            this.iFrameIntervalSeconds = 1.0f;
            this.operatingRate = -1;
            this.priority = -1;
            this.repeatPreviousFrameIntervalUs = -1;
            this.maxBFrames = -1;
            this.numNonBidirectionalTemporalLayers = -1;
            this.numBidirectionalTemporalLayers = -1;
        }

        private Builder(VideoEncoderSettings r3) {
            this.bitrate = r3.bitrate;
            this.bitrateMode = r3.bitrateMode;
            this.profile = r3.profile;
            this.level = r3.level;
            this.iFrameIntervalSeconds = r3.iFrameIntervalSeconds;
            this.operatingRate = r3.operatingRate;
            this.priority = r3.priority;
            this.repeatPreviousFrameIntervalUs = r3.repeatPreviousFrameIntervalUs;
            this.maxBFrames = r3.maxBFrames;
            this.numNonBidirectionalTemporalLayers = r3.numNonBidirectionalTemporalLayers;
            this.numBidirectionalTemporalLayers = r3.numBidirectionalTemporalLayers;
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    /* synthetic */ VideoEncoderSettings(int r3, int r4, int r5, int r6, float r7, int r8, int r9, long r10, int r11, int r12, int r13, AnonymousClass1 r14) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof VideoEncoderSettings) == true) goto L8;
        return false;
    L8:
        VideoEncoderSettings r9 = (VideoEncoderSettings) r8;
        if (this.bitrate == r9.bitrate) goto L11;
    L31:
        return false;
    L11:
        if (this.bitrateMode != r9.bitrateMode) goto L31;
        if (this.profile != r9.profile) goto L31;
        if (this.level != r9.level) goto L31;
        if (this.iFrameIntervalSeconds != r9.iFrameIntervalSeconds) goto L31;
        if (this.operatingRate != r9.operatingRate) goto L31;
        if (this.priority != r9.priority) goto L31;
        if (this.repeatPreviousFrameIntervalUs != r9.repeatPreviousFrameIntervalUs) goto L31;
        if (this.maxBFrames != r9.maxBFrames) goto L31;
        if (this.numNonBidirectionalTemporalLayers != r9.numNonBidirectionalTemporalLayers) goto L31;
        if (this.numBidirectionalTemporalLayers != r9.numBidirectionalTemporalLayers) goto L31;
        return true;
    }

    public int hashCode() {
        int r3 = (((((((((((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.bitrate) * 31) + this.bitrateMode) * 31) + this.profile) * 31) + this.level) * 31) + Float.floatToIntBits(this.iFrameIntervalSeconds)) * 31) + this.operatingRate) * 31) + this.priority) * 31;
        long r4 = this.repeatPreviousFrameIntervalUs;
        return ((((((r3 + ((int) (r4 ^ (r4 >>> 32)))) * 31) + this.maxBFrames) * 31) + this.numNonBidirectionalTemporalLayers) * 31) + this.numBidirectionalTemporalLayers;
    }

    public String toString() {
        return "VideoEncoderSettings{bitrate=" + this.bitrate + ", bitrateMode=" + this.bitrateMode + ", profile=" + this.profile + ", level=" + this.level + ", iFrameIntervalSeconds=" + this.iFrameIntervalSeconds + ", operatingRate=" + this.operatingRate + ", priority=" + this.priority + ", repeatPreviousFrameIntervalUs=" + this.repeatPreviousFrameIntervalUs + ", maxBFrames=" + this.maxBFrames + ", numNonBidirectionalTemporalLayers=" + this.numNonBidirectionalTemporalLayers + ", numBidirectionalTemporalLayers=" + this.numBidirectionalTemporalLayers + '}';
    }

    private VideoEncoderSettings(int r3, int r4, int r5, int r6, float r7, int r8, int r9, long r10, int r11, int r12, int r13) {
        this.bitrate = r3;
        this.bitrateMode = r4;
        this.profile = r5;
        this.level = r6;
        this.iFrameIntervalSeconds = r7;
        this.operatingRate = r8;
        this.priority = r9;
        this.repeatPreviousFrameIntervalUs = r10;
        this.maxBFrames = r11;
        this.numNonBidirectionalTemporalLayers = r12;
        this.numBidirectionalTemporalLayers = r13;
    }
}
