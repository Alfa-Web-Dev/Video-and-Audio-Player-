package androidx.media3.effect;

import android.util.Pair;
import androidx.annotation.FloatRange;
import androidx.media3.common.OverlaySettings;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class StaticOverlaySettings implements OverlaySettings {
    private final float alphaScale;
    private final Pair<Float, Float> backgroundFrameAnchor;
    private final float hdrLuminanceMultiplier;
    private final Pair<Float, Float> overlayFrameAnchor;
    private final float rotationDegrees;
    private final Pair<Float, Float> scale;

    /* JADX INFO: renamed from: androidx.media3.effect.StaticOverlaySettings$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private float alphaScale;
        private Pair<Float, Float> backgroundFrameAnchor;
        private float hdrLuminanceMultiplier;
        private Pair<Float, Float> overlayFrameAnchor;
        private float rotationDegrees;
        private Pair<Float, Float> scale;

        public Builder() {
            this.alphaScale = 1.0f;
            this.backgroundFrameAnchor = OverlaySettings.DEFAULT_BACKGROUND_FRAME_ANCHOR;
            this.overlayFrameAnchor = OverlaySettings.DEFAULT_OVERLAY_FRAME_ANCHOR;
            this.scale = OverlaySettings.DEFAULT_SCALE;
            this.rotationDegrees = 0.0f;
            this.hdrLuminanceMultiplier = 1.0f;
        }

        public StaticOverlaySettings build() {
            return new StaticOverlaySettings(this.alphaScale, this.backgroundFrameAnchor, this.overlayFrameAnchor, this.scale, this.rotationDegrees, this.hdrLuminanceMultiplier, null);
        }

        @CanIgnoreReturnValue
        public Builder setAlphaScale(@FloatRange(from = 0.0d) float r3) {
            if (0.0f > r3) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.e(r4, "alphaScale needs to be greater than or equal to zero.");
            this.alphaScale = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @CanIgnoreReturnValue
        public Builder setBackgroundFrameAnchor(@FloatRange(from = -1.0d, to = 1.0d) float r6, @FloatRange(from = -1.0d, to = 1.0d) float r7) {
            boolean r3 = false;
            if ((-1.0f) <= r6) goto L5;
        L7:
            boolean r4 = false;
        L8:
            Preconditions.d(r4);
            if ((-1.0f) <= r7) goto L11;
        L13:
            Preconditions.d(r3);
            this.backgroundFrameAnchor = Pair.create(Float.valueOf(r6), Float.valueOf(r7));
            return this;
        L11:
            if (r7 > 1.0f) goto L13;
            r3 = true;
            goto L13
        L5:
            if (r6 > 1.0f) goto L7;
            r4 = true;
            goto L8
        }

        @CanIgnoreReturnValue
        public Builder setHdrLuminanceMultiplier(float r3) {
            this.hdrLuminanceMultiplier = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setOverlayFrameAnchor(@FloatRange(from = -1.0d, to = 1.0d) float r6, @FloatRange(from = -1.0d, to = 1.0d) float r7) {
            boolean r3 = false;
            if ((-1.0f) <= r6) goto L5;
        L7:
            boolean r4 = false;
        L8:
            Preconditions.d(r4);
            if ((-1.0f) <= r7) goto L11;
        L13:
            Preconditions.d(r3);
            this.overlayFrameAnchor = Pair.create(Float.valueOf(r6), Float.valueOf(r7));
            return this;
        L11:
            if (r7 > 1.0f) goto L13;
            r3 = true;
            goto L13
        L5:
            if (r6 > 1.0f) goto L7;
            r4 = true;
            goto L8
        }

        @CanIgnoreReturnValue
        public Builder setRotationDegrees(float r3) {
            this.rotationDegrees = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setScale(float r3, float r4) {
            this.scale = Pair.create(Float.valueOf(r3), Float.valueOf(r4));
            return this;
        }
    }

    /* synthetic */ StaticOverlaySettings(float r3, Pair r4, Pair r5, Pair r6, float r7, float r8, AnonymousClass1 r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    @Override // androidx.media3.common.OverlaySettings
    public float getAlphaScale() {
        return this.alphaScale;
    }

    @Override // androidx.media3.common.OverlaySettings
    public Pair<Float, Float> getBackgroundFrameAnchor() {
        return this.backgroundFrameAnchor;
    }

    @Override // androidx.media3.common.OverlaySettings
    public float getHdrLuminanceMultiplier() {
        return this.hdrLuminanceMultiplier;
    }

    @Override // androidx.media3.common.OverlaySettings
    public Pair<Float, Float> getOverlayFrameAnchor() {
        return this.overlayFrameAnchor;
    }

    @Override // androidx.media3.common.OverlaySettings
    public float getRotationDegrees() {
        return this.rotationDegrees;
    }

    @Override // androidx.media3.common.OverlaySettings
    public Pair<Float, Float> getScale() {
        return this.scale;
    }

    private StaticOverlaySettings(float r3, Pair<Float, Float> r4, Pair<Float, Float> r5, Pair<Float, Float> r6, float r7, float r8) {
        this.alphaScale = r3;
        this.backgroundFrameAnchor = r4;
        this.overlayFrameAnchor = r5;
        this.scale = r6;
        this.rotationDegrees = r7;
        this.hdrLuminanceMultiplier = r8;
    }
}
