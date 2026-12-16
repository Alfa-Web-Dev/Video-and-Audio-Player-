package androidx.media3.exoplayer;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ScrubbingModeParameters {
    public static final ScrubbingModeParameters DEFAULT = null;
    public final boolean allowSkippingKeyFrameReset;
    public final boolean allowSkippingMediaCodecFlush;
    public final ImmutableSet<Integer> disabledTrackTypes;

    @Nullable
    @FloatRange(from = 0.0d, to = 1.0d)
    public final Double fractionalSeekToleranceAfter;

    @Nullable
    @FloatRange(from = 0.0d, to = 1.0d)
    public final Double fractionalSeekToleranceBefore;

    @Deprecated
    public final boolean isMediaCodecFlushEnabled;
    public final boolean shouldEnableDynamicScheduling;
    public final boolean shouldIncreaseCodecOperatingRate;
    public final boolean useDecodeOnlyFlag;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.ScrubbingModeParameters$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean allowSkippingKeyFrameReset;
        private boolean allowSkippingMediaCodecFlush;
        private ImmutableSet<Integer> disabledTrackTypes;

        @Nullable
        private Double fractionalSeekToleranceAfter;

        @Nullable
        private Double fractionalSeekToleranceBefore;
        private boolean shouldEnableDynamicScheduling;
        private boolean shouldIncreaseCodecOperatingRate;
        private boolean useDecodeOnlyFlag;

        /* synthetic */ Builder(ScrubbingModeParameters r3, AnonymousClass1 r4) {
            this(r3);
        }

        static /* synthetic */ ImmutableSet access$100(Builder r3) {
            return r3.disabledTrackTypes;
        }

        static /* synthetic */ Double access$200(Builder r3) {
            return r3.fractionalSeekToleranceBefore;
        }

        static /* synthetic */ Double access$300(Builder r3) {
            return r3.fractionalSeekToleranceAfter;
        }

        static /* synthetic */ boolean access$400(Builder r3) {
            return r3.shouldIncreaseCodecOperatingRate;
        }

        static /* synthetic */ boolean access$500(Builder r3) {
            return r3.allowSkippingMediaCodecFlush;
        }

        static /* synthetic */ boolean access$600(Builder r3) {
            return r3.allowSkippingKeyFrameReset;
        }

        static /* synthetic */ boolean access$700(Builder r3) {
            return r3.shouldEnableDynamicScheduling;
        }

        static /* synthetic */ boolean access$800(Builder r3) {
            return r3.useDecodeOnlyFlag;
        }

        public ScrubbingModeParameters build() {
            return new ScrubbingModeParameters(this, null);
        }

        @CanIgnoreReturnValue
        public Builder setAllowSkippingKeyFrameReset(boolean r3) {
            this.allowSkippingKeyFrameReset = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setAllowSkippingMediaCodecFlush(boolean r3) {
            this.allowSkippingMediaCodecFlush = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setDisabledTrackTypes(Set<Integer> r3) {
            this.disabledTrackTypes = ImmutableSet.y(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setFractionalSeekTolerance(@Nullable @FloatRange(from = 0.0d, to = 1.0d) Double r9, @Nullable @FloatRange(from = 0.0d, to = 1.0d) Double r10) {
            boolean r3 = false;
            if (r9 != null) goto L5;
            boolean r4 = true;
        L6:
            if (r10 != null) goto L8;
            boolean r5 = true;
        L9:
            if (r4 != r5) goto L11;
            boolean r6 = true;
        L12:
            Preconditions.d(r6);
            if (r9 != null) goto L15;
        L20:
            boolean r7 = true;
        L21:
            Preconditions.d(r7);
            if (r10 != null) goto L24;
        L27:
            r3 = true;
        L28:
            Preconditions.d(r3);
            this.fractionalSeekToleranceBefore = r9;
            this.fractionalSeekToleranceAfter = r10;
            return this;
        L24:
            if (r10.doubleValue() < 0.0d) goto L28;
            if (r10.doubleValue() > 1.0d) goto L28;
        L15:
            if (r9.doubleValue() >= 0.0d) goto L17;
        L19:
            r7 = false;
            goto L21
        L17:
            if (r9.doubleValue() > 1.0d) goto L19;
        L11:
            r6 = false;
            goto L12
        L8:
            r5 = false;
            goto L9
        L5:
            r4 = false;
            goto L6
        }

        @CanIgnoreReturnValue
        @Deprecated
        public Builder setIsMediaCodecFlushEnabled(boolean r3) {
            this.allowSkippingMediaCodecFlush = !r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setShouldEnableDynamicScheduling(boolean r3) {
            this.shouldEnableDynamicScheduling = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setShouldIncreaseCodecOperatingRate(boolean r3) {
            this.shouldIncreaseCodecOperatingRate = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setUseDecodeOnlyFlag(boolean r3) {
            this.useDecodeOnlyFlag = r3;
            return this;
        }

        public Builder() {
            this.disabledTrackTypes = ImmutableSet.H(1, 5);
            this.shouldIncreaseCodecOperatingRate = true;
            this.allowSkippingMediaCodecFlush = true;
            this.allowSkippingKeyFrameReset = true;
            this.shouldEnableDynamicScheduling = true;
            this.useDecodeOnlyFlag = true;
        }

        private Builder(ScrubbingModeParameters r3) {
            this.disabledTrackTypes = r3.disabledTrackTypes;
            this.fractionalSeekToleranceBefore = r3.fractionalSeekToleranceBefore;
            this.fractionalSeekToleranceAfter = r3.fractionalSeekToleranceAfter;
            this.shouldIncreaseCodecOperatingRate = r3.shouldIncreaseCodecOperatingRate;
            this.allowSkippingMediaCodecFlush = r3.allowSkippingMediaCodecFlush;
            this.allowSkippingKeyFrameReset = r3.allowSkippingKeyFrameReset;
            this.shouldEnableDynamicScheduling = r3.shouldEnableDynamicScheduling;
            this.useDecodeOnlyFlag = r3.useDecodeOnlyFlag;
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    /* synthetic */ ScrubbingModeParameters(Builder r3, AnonymousClass1 r4) {
        this(r3);
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof ScrubbingModeParameters) == true) goto L5;
        return false;
    L5:
        ScrubbingModeParameters r5 = (ScrubbingModeParameters) r4;
        if (this.disabledTrackTypes.equals(r5.disabledTrackTypes) == true) goto L8;
    L23:
        return false;
    L8:
        if (this.allowSkippingMediaCodecFlush != r5.allowSkippingMediaCodecFlush) goto L23;
        if (this.allowSkippingKeyFrameReset != r5.allowSkippingKeyFrameReset) goto L23;
        if (Objects.equals(this.fractionalSeekToleranceBefore, r5.fractionalSeekToleranceBefore) == false) goto L23;
        if (Objects.equals(this.fractionalSeekToleranceAfter, r5.fractionalSeekToleranceAfter) == false) goto L23;
        if (this.shouldIncreaseCodecOperatingRate != r5.shouldIncreaseCodecOperatingRate) goto L23;
        if (this.shouldEnableDynamicScheduling != r5.shouldEnableDynamicScheduling) goto L23;
        if (this.useDecodeOnlyFlag != r5.useDecodeOnlyFlag) goto L23;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.disabledTrackTypes, this.fractionalSeekToleranceBefore, this.fractionalSeekToleranceAfter, Boolean.valueOf(this.shouldIncreaseCodecOperatingRate), Boolean.valueOf(this.allowSkippingMediaCodecFlush), Boolean.valueOf(this.allowSkippingKeyFrameReset), Boolean.valueOf(this.shouldEnableDynamicScheduling), Boolean.valueOf(this.useDecodeOnlyFlag)});
    }

    private ScrubbingModeParameters(Builder r3) {
        this.disabledTrackTypes = Builder.access$100(r3);
        this.fractionalSeekToleranceBefore = Builder.access$200(r3);
        this.fractionalSeekToleranceAfter = Builder.access$300(r3);
        this.shouldIncreaseCodecOperatingRate = Builder.access$400(r3);
        this.isMediaCodecFlushEnabled = !Builder.access$500(r3);
        this.allowSkippingMediaCodecFlush = Builder.access$500(r3);
        this.allowSkippingKeyFrameReset = Builder.access$600(r3);
        this.shouldEnableDynamicScheduling = Builder.access$700(r3);
        this.useDecodeOnlyFlag = Builder.access$800(r3);
    }
}
