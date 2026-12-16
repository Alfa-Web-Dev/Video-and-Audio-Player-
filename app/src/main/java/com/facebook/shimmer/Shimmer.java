package com.facebook.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class Shimmer {
    private static final int COMPONENT_COUNT = 4;
    boolean alphaShimmer;
    long animationDuration;
    boolean autoStart;

    @ColorInt
    int baseColor;
    final RectF bounds;
    boolean clipToChildren;
    final int[] colors;
    int direction;
    float dropoff;
    int fixedHeight;
    int fixedWidth;
    float heightRatio;

    @ColorInt
    int highlightColor;
    float intensity;
    final float[] positions;
    int repeatCount;
    long repeatDelay;
    int repeatMode;
    int shape;
    float tilt;
    float widthRatio;

    public static class AlphaHighlightBuilder extends Builder<AlphaHighlightBuilder> {
        public AlphaHighlightBuilder() {
            this.mShimmer.alphaShimmer = true;
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        protected AlphaHighlightBuilder getThis() {
            return this;
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        protected /* bridge */ /* synthetic */ Builder getThis() {
            return getThis();
        }
    }

    public static abstract class Builder<T extends Builder<T>> {
        final Shimmer mShimmer;

        public Builder() {
            this.mShimmer = new Shimmer();
        }

        private static float clamp(float r3, float r4, float r5) {
            return Math.min(r4, Math.max(r3, r5));
        }

        public Shimmer build() {
            this.mShimmer.updateColors();
            this.mShimmer.updatePositions();
            return this.mShimmer;
        }

        public T consumeAttributes(Context r3, AttributeSet r4) {
            return (T) consumeAttributes(r3.obtainStyledAttributes(r4, R.styleable.ShimmerFrameLayout, 0, 0));
        }

        public T copyFrom(Shimmer r3) {
            setDirection(r3.direction);
            setShape(r3.shape);
            setFixedWidth(r3.fixedWidth);
            setFixedHeight(r3.fixedHeight);
            setWidthRatio(r3.widthRatio);
            setHeightRatio(r3.heightRatio);
            setIntensity(r3.intensity);
            setDropoff(r3.dropoff);
            setTilt(r3.tilt);
            setClipToChildren(r3.clipToChildren);
            setAutoStart(r3.autoStart);
            setRepeatCount(r3.repeatCount);
            setRepeatMode(r3.repeatMode);
            setRepeatDelay(r3.repeatDelay);
            setDuration(r3.animationDuration);
            Shimmer r4 = this.mShimmer;
            r4.baseColor = r3.baseColor;
            r4.highlightColor = r3.highlightColor;
            return (T) getThis();
        }

        protected abstract T getThis();

        public T setAutoStart(boolean r3) {
            this.mShimmer.autoStart = r3;
            return (T) getThis();
        }

        public T setBaseAlpha(@FloatRange(from = 0.0d, to = 1.0d) float r4) {
            int r5 = (int) (clamp(0.0f, 1.0f, r4) * 255.0f);
            Shimmer r3 = this.mShimmer;
            r3.baseColor = (r5 << 24) | (r3.baseColor & ViewCompat.MEASURED_SIZE_MASK);
            return (T) getThis();
        }

        public T setClipToChildren(boolean r3) {
            this.mShimmer.clipToChildren = r3;
            return (T) getThis();
        }

        public T setDirection(int r3) {
            this.mShimmer.direction = r3;
            return (T) getThis();
        }

        public T setDropoff(float r4) {
            if (r4 < 0.0f) goto L7;
            this.mShimmer.dropoff = r4;
            return (T) getThis();
        L7:
            throw new IllegalArgumentException("Given invalid dropoff value: " + r4);
        }

        public T setDuration(long r4) {
            if (r4 < 0) goto L7;
            this.mShimmer.animationDuration = r4;
            return (T) getThis();
        L7:
            throw new IllegalArgumentException("Given a negative duration: " + r4);
        }

        public T setFixedHeight(@Px int r4) {
            if (r4 < 0) goto L6;
            this.mShimmer.fixedHeight = r4;
            return (T) getThis();
        L6:
            throw new IllegalArgumentException("Given invalid height: " + r4);
        }

        public T setFixedWidth(@Px int r4) {
            if (r4 < 0) goto L6;
            this.mShimmer.fixedWidth = r4;
            return (T) getThis();
        L6:
            throw new IllegalArgumentException("Given invalid width: " + r4);
        }

        public T setHeightRatio(float r4) {
            if (r4 < 0.0f) goto L7;
            this.mShimmer.heightRatio = r4;
            return (T) getThis();
        L7:
            throw new IllegalArgumentException("Given invalid height ratio: " + r4);
        }

        public T setHighlightAlpha(@FloatRange(from = 0.0d, to = 1.0d) float r4) {
            int r5 = (int) (clamp(0.0f, 1.0f, r4) * 255.0f);
            Shimmer r3 = this.mShimmer;
            r3.highlightColor = (r5 << 24) | (r3.highlightColor & ViewCompat.MEASURED_SIZE_MASK);
            return (T) getThis();
        }

        public T setIntensity(float r4) {
            if (r4 < 0.0f) goto L7;
            this.mShimmer.intensity = r4;
            return (T) getThis();
        L7:
            throw new IllegalArgumentException("Given invalid intensity value: " + r4);
        }

        public T setRepeatCount(int r3) {
            this.mShimmer.repeatCount = r3;
            return (T) getThis();
        }

        public T setRepeatDelay(long r4) {
            if (r4 < 0) goto L7;
            this.mShimmer.repeatDelay = r4;
            return (T) getThis();
        L7:
            throw new IllegalArgumentException("Given a negative repeat delay: " + r4);
        }

        public T setRepeatMode(int r3) {
            this.mShimmer.repeatMode = r3;
            return (T) getThis();
        }

        public T setShape(int r3) {
            this.mShimmer.shape = r3;
            return (T) getThis();
        }

        public T setTilt(float r3) {
            this.mShimmer.tilt = r3;
            return (T) getThis();
        }

        public T setWidthRatio(float r4) {
            if (r4 < 0.0f) goto L7;
            this.mShimmer.widthRatio = r4;
            return (T) getThis();
        L7:
            throw new IllegalArgumentException("Given invalid width ratio: " + r4);
        }

        T consumeAttributes(TypedArray r5) {
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_clip_to_children) == false) goto L6;
            setClipToChildren(r5.getBoolean(R.styleable.ShimmerFrameLayout_shimmer_clip_to_children, this.mShimmer.clipToChildren));
        L6:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_auto_start) == false) goto L9;
            setAutoStart(r5.getBoolean(R.styleable.ShimmerFrameLayout_shimmer_auto_start, this.mShimmer.autoStart));
        L9:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_base_alpha) == false) goto L12;
            setBaseAlpha(r5.getFloat(R.styleable.ShimmerFrameLayout_shimmer_base_alpha, 0.3f));
        L12:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_highlight_alpha) == false) goto L15;
            setHighlightAlpha(r5.getFloat(R.styleable.ShimmerFrameLayout_shimmer_highlight_alpha, 1.0f));
        L15:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_duration) == false) goto L18;
            setDuration(r5.getInt(R.styleable.ShimmerFrameLayout_shimmer_duration, (int) this.mShimmer.animationDuration));
        L18:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_repeat_count) == false) goto L21;
            setRepeatCount(r5.getInt(R.styleable.ShimmerFrameLayout_shimmer_repeat_count, this.mShimmer.repeatCount));
        L21:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_repeat_delay) == false) goto L24;
            setRepeatDelay(r5.getInt(R.styleable.ShimmerFrameLayout_shimmer_repeat_delay, (int) this.mShimmer.repeatDelay));
        L24:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_repeat_mode) == false) goto L27;
            setRepeatMode(r5.getInt(R.styleable.ShimmerFrameLayout_shimmer_repeat_mode, this.mShimmer.repeatMode));
        L27:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_direction) == false) goto L39;
            int r3 = r5.getInt(R.styleable.ShimmerFrameLayout_shimmer_direction, this.mShimmer.direction);
            if (r3 != 1) goto L31;
            setDirection(1);
            goto L39
        L31:
            if (r3 != 2) goto L33;
            setDirection(2);
            goto L39
        L33:
            if (r3 == 3) goto L35;
            setDirection(0);
            goto L39
        L35:
            setDirection(3);
        L39:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_shape) == false) goto L45;
            if (r5.getInt(R.styleable.ShimmerFrameLayout_shimmer_shape, this.mShimmer.shape) == 1) goto L43;
            setShape(0);
            goto L45
        L43:
            setShape(1);
        L45:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_dropoff) == false) goto L48;
            setDropoff(r5.getFloat(R.styleable.ShimmerFrameLayout_shimmer_dropoff, this.mShimmer.dropoff));
        L48:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_fixed_width) == false) goto L51;
            setFixedWidth(r5.getDimensionPixelSize(R.styleable.ShimmerFrameLayout_shimmer_fixed_width, this.mShimmer.fixedWidth));
        L51:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_fixed_height) == false) goto L54;
            setFixedHeight(r5.getDimensionPixelSize(R.styleable.ShimmerFrameLayout_shimmer_fixed_height, this.mShimmer.fixedHeight));
        L54:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_intensity) == false) goto L57;
            setIntensity(r5.getFloat(R.styleable.ShimmerFrameLayout_shimmer_intensity, this.mShimmer.intensity));
        L57:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_width_ratio) == false) goto L60;
            setWidthRatio(r5.getFloat(R.styleable.ShimmerFrameLayout_shimmer_width_ratio, this.mShimmer.widthRatio));
        L60:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_height_ratio) == false) goto L63;
            setHeightRatio(r5.getFloat(R.styleable.ShimmerFrameLayout_shimmer_height_ratio, this.mShimmer.heightRatio));
        L63:
            if (r5.hasValue(R.styleable.ShimmerFrameLayout_shimmer_tilt) == false) goto L66;
            setTilt(r5.getFloat(R.styleable.ShimmerFrameLayout_shimmer_tilt, this.mShimmer.tilt));
        L66:
            return (T) getThis();
        }
    }

    public static class ColorHighlightBuilder extends Builder<ColorHighlightBuilder> {
        public ColorHighlightBuilder() {
            this.mShimmer.alphaShimmer = false;
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        /* bridge */ /* synthetic */ Builder consumeAttributes(TypedArray r3) {
            return consumeAttributes(r3);
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        protected ColorHighlightBuilder getThis() {
            return this;
        }

        public ColorHighlightBuilder setBaseColor(@ColorInt int r4) {
            Shimmer r3 = this.mShimmer;
            int r5 = r3.baseColor & ViewCompat.MEASURED_STATE_MASK;
            r3.baseColor = (r4 & ViewCompat.MEASURED_SIZE_MASK) | r5;
            return getThis();
        }

        public ColorHighlightBuilder setHighlightColor(@ColorInt int r3) {
            this.mShimmer.highlightColor = r3;
            return getThis();
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        ColorHighlightBuilder consumeAttributes(TypedArray r3) {
            super.consumeAttributes(r3);
            if (r3.hasValue(R.styleable.ShimmerFrameLayout_shimmer_base_color) == false) goto L6;
            setBaseColor(r3.getColor(R.styleable.ShimmerFrameLayout_shimmer_base_color, this.mShimmer.baseColor));
        L6:
            if (r3.hasValue(R.styleable.ShimmerFrameLayout_shimmer_highlight_color) == false) goto L9;
            setHighlightColor(r3.getColor(R.styleable.ShimmerFrameLayout_shimmer_highlight_color, this.mShimmer.highlightColor));
        L9:
            return getThis();
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        protected /* bridge */ /* synthetic */ Builder getThis() {
            return getThis();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
        public static final int BOTTOM_TO_TOP = 3;
        public static final int LEFT_TO_RIGHT = 0;
        public static final int RIGHT_TO_LEFT = 2;
        public static final int TOP_TO_BOTTOM = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Shape {
        public static final int LINEAR = 0;
        public static final int RADIAL = 1;
    }

    Shimmer() {
        this.positions = new float[4];
        this.colors = new int[4];
        this.bounds = new RectF();
        this.direction = 0;
        this.highlightColor = -1;
        this.baseColor = 1291845631;
        this.shape = 0;
        this.fixedWidth = 0;
        this.fixedHeight = 0;
        this.widthRatio = 1.0f;
        this.heightRatio = 1.0f;
        this.intensity = 0.0f;
        this.dropoff = 0.5f;
        this.tilt = 20.0f;
        this.clipToChildren = true;
        this.autoStart = true;
        this.alphaShimmer = true;
        this.repeatCount = -1;
        this.repeatMode = 1;
        this.animationDuration = 1000;
    }

    int height(int r3) {
        int r4 = this.fixedHeight;
        if (r4 <= 0) goto L6;
        return r4;
    L6:
        return Math.round(this.heightRatio * r3);
    }

    void updateBounds(int r6, int r7) {
        double r3 = Math.max(r6, r7);
        int r4 = Math.round(((float) ((r3 / Math.sin(1.5707963267948966d - Math.toRadians(this.tilt % 90.0f))) - r3)) / 2.0f) * 3;
        float r5 = -r4;
        this.bounds.set(r5, r5, width(r6) + r4, height(r7) + r4);
    }

    void updateColors() {
        if (this.shape == 1) goto L6;
        int[] r3 = this.colors;
        int r5 = this.baseColor;
        r3[0] = r5;
        int r4 = this.highlightColor;
        r3[1] = r4;
        r3[2] = r4;
        r3[3] = r5;
        return;
    L6:
        int[] r6 = this.colors;
        int r7 = this.highlightColor;
        r6[0] = r7;
        r6[1] = r7;
        int r8 = this.baseColor;
        r6[2] = r8;
        r6[3] = r8;
    }

    void updatePositions() {
        if (this.shape == 1) goto L6;
        this.positions[0] = Math.max(((1.0f - this.intensity) - this.dropoff) / 2.0f, 0.0f);
        this.positions[1] = Math.max(((1.0f - this.intensity) - 0.001f) / 2.0f, 0.0f);
        this.positions[2] = Math.min(((this.intensity + 1.0f) + 0.001f) / 2.0f, 1.0f);
        this.positions[3] = Math.min(((this.intensity + 1.0f) + this.dropoff) / 2.0f, 1.0f);
        return;
    L6:
        float[] r3 = this.positions;
        r3[0] = 0.0f;
        r3[1] = Math.min(this.intensity, 1.0f);
        this.positions[2] = Math.min(this.intensity + this.dropoff, 1.0f);
        this.positions[3] = 1.0f;
    }

    int width(int r3) {
        int r4 = this.fixedWidth;
        if (r4 <= 0) goto L6;
        return r4;
    L6:
        return Math.round(this.widthRatio * r3);
    }
}
