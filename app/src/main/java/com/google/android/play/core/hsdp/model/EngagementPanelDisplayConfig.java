package com.google.android.play.core.hsdp.model;

import androidx.annotation.FloatRange;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class EngagementPanelDisplayConfig {
    public static final float DEFAULT_CALLER_HEIGHT_RATIO = 0.6f;
    public static final float DEFAULT_CALLER_WIDTH_RATIO = 0.6f;
    public static final float DEFAULT_DISMISS_THRESHOLD = 0.2f;
    public static final int MIN_WIDTH_DP = 380;

    @Keep
    public static abstract class Builder {
        Builder() {
        }

        abstract EngagementPanelDisplayConfig autoBuild();

        @NonNull
        public EngagementPanelDisplayConfig build() {
            EngagementPanelDisplayConfig r3 = autoBuild();
            if (Float.isNaN(r3.callerHeightRatio()) == true) goto L26;
            if (r3.callerHeightRatio() <= 0.0f) goto L26;
            if (r3.callerHeightRatio() > 1.0f) goto L26;
            if (Float.isNaN(r3.callerWidthRatio()) == true) goto L24;
            if (r3.callerWidthRatio() <= 0.0f) goto L24;
            if (r3.callerWidthRatio() > 1.0f) goto L24;
            if (Float.isNaN(r3.dismissThreshold()) == true) goto L22;
            if (r3.dismissThreshold() < 0.0f) goto L22;
            if (r3.dismissThreshold() >= r3.callerHeightRatio()) goto L22;
            return r3;
        L22:
            throw new IllegalArgumentException("dismissThreshold must be in [0.0, callerHeightRatio), got dismissThreshold=" + r3.dismissThreshold() + " and callerHeightRatio=" + r3.callerHeightRatio());
        L24:
            throw new IllegalArgumentException("callerWidthRatio must be in (0.0, 1.0], got " + r3.callerWidthRatio());
        L26:
            throw new IllegalArgumentException("callerHeightRatio must be in (0.0, 1.0], got " + r3.callerHeightRatio());
        }

        @NonNull
        public abstract Builder setCallerHeightRatio(@FloatRange(from = 0.0d, fromInclusive = false, to = 1.0d) float r3);

        @NonNull
        public abstract Builder setCallerWidthRatio(@FloatRange(from = 0.0d, fromInclusive = false, to = 1.0d) float r3);

        @NonNull
        public abstract Builder setCornerStyle(@NonNull CornerStyle r3);

        @NonNull
        public abstract Builder setDismissThreshold(@FloatRange(from = 0.0d, to = 1.0d, toInclusive = false) float r3);

        @NonNull
        public abstract Builder setLandscapeAnchoring(@NonNull LayoutGravity r3);
    }

    EngagementPanelDisplayConfig() {
    }

    @NonNull
    public static Builder builder() {
        zzj r3 = new zzj();
        r3.setCallerHeightRatio(0.6f);
        r3.setCallerWidthRatio(0.6f);
        r3.setDismissThreshold(0.2f);
        r3.setLandscapeAnchoring(LayoutGravity.START);
        r3.setCornerStyle(CornerStyle.DEFAULT);
        return r3;
    }

    @FloatRange(from = 0.0d, fromInclusive = false, to = 1.0d)
    public abstract float callerHeightRatio();

    @FloatRange(from = 0.0d, fromInclusive = false, to = 1.0d)
    public abstract float callerWidthRatio();

    @NonNull
    public abstract CornerStyle cornerStyle();

    @FloatRange(from = 0.0d, to = 1.0d, toInclusive = false)
    public abstract float dismissThreshold();

    @NonNull
    public abstract LayoutGravity landscapeAnchoring();

    @NonNull
    public abstract Builder toBuilder();
}
