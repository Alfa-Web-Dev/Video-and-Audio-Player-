package androidx.palette.graphics;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class Target {
    public static final Target DARK_MUTED = null;
    public static final Target DARK_VIBRANT = null;
    static final int INDEX_MAX = 2;
    static final int INDEX_MIN = 0;
    static final int INDEX_TARGET = 1;
    static final int INDEX_WEIGHT_LUMA = 1;
    static final int INDEX_WEIGHT_POP = 2;
    static final int INDEX_WEIGHT_SAT = 0;
    public static final Target LIGHT_MUTED = null;
    public static final Target LIGHT_VIBRANT = null;
    private static final float MAX_DARK_LUMA = 0.45f;
    private static final float MAX_MUTED_SATURATION = 0.4f;
    private static final float MAX_NORMAL_LUMA = 0.7f;
    private static final float MIN_LIGHT_LUMA = 0.55f;
    private static final float MIN_NORMAL_LUMA = 0.3f;
    private static final float MIN_VIBRANT_SATURATION = 0.35f;
    public static final Target MUTED = null;
    private static final float TARGET_DARK_LUMA = 0.26f;
    private static final float TARGET_LIGHT_LUMA = 0.74f;
    private static final float TARGET_MUTED_SATURATION = 0.3f;
    private static final float TARGET_NORMAL_LUMA = 0.5f;
    private static final float TARGET_VIBRANT_SATURATION = 1.0f;
    public static final Target VIBRANT = null;
    private static final float WEIGHT_LUMA = 0.52f;
    private static final float WEIGHT_POPULATION = 0.24f;
    private static final float WEIGHT_SATURATION = 0.24f;
    boolean mIsExclusive;
    final float[] mLightnessTargets;
    final float[] mSaturationTargets;
    final float[] mWeights;

    public static final class Builder {
        private final Target mTarget;

        public Builder() {
            this.mTarget = new Target();
        }

        @NonNull
        public Target build() {
            return this.mTarget;
        }

        @NonNull
        public Builder setExclusive(boolean r3) {
            this.mTarget.mIsExclusive = r3;
            return this;
        }

        @NonNull
        public Builder setLightnessWeight(@FloatRange(from = 0.0d) float r3) {
            this.mTarget.mWeights[1] = r3;
            return this;
        }

        @NonNull
        public Builder setMaximumLightness(@FloatRange(from = 0.0d, to = 1.0d) float r3) {
            this.mTarget.mLightnessTargets[2] = r3;
            return this;
        }

        @NonNull
        public Builder setMaximumSaturation(@FloatRange(from = 0.0d, to = 1.0d) float r3) {
            this.mTarget.mSaturationTargets[2] = r3;
            return this;
        }

        @NonNull
        public Builder setMinimumLightness(@FloatRange(from = 0.0d, to = 1.0d) float r3) {
            this.mTarget.mLightnessTargets[0] = r3;
            return this;
        }

        @NonNull
        public Builder setMinimumSaturation(@FloatRange(from = 0.0d, to = 1.0d) float r3) {
            this.mTarget.mSaturationTargets[0] = r3;
            return this;
        }

        @NonNull
        public Builder setPopulationWeight(@FloatRange(from = 0.0d) float r3) {
            this.mTarget.mWeights[2] = r3;
            return this;
        }

        @NonNull
        public Builder setSaturationWeight(@FloatRange(from = 0.0d) float r3) {
            this.mTarget.mWeights[0] = r3;
            return this;
        }

        @NonNull
        public Builder setTargetLightness(@FloatRange(from = 0.0d, to = 1.0d) float r3) {
            this.mTarget.mLightnessTargets[1] = r3;
            return this;
        }

        @NonNull
        public Builder setTargetSaturation(@FloatRange(from = 0.0d, to = 1.0d) float r3) {
            this.mTarget.mSaturationTargets[1] = r3;
            return this;
        }

        public Builder(@NonNull Target r3) {
            this.mTarget = new Target(r3);
        }
    }

    static {
        Target r3 = new Target();
        LIGHT_VIBRANT = r3;
        setDefaultLightLightnessValues(r3);
        setDefaultVibrantSaturationValues(r3);
        Target r4 = new Target();
        VIBRANT = r4;
        setDefaultNormalLightnessValues(r4);
        setDefaultVibrantSaturationValues(r4);
        Target r5 = new Target();
        DARK_VIBRANT = r5;
        setDefaultDarkLightnessValues(r5);
        setDefaultVibrantSaturationValues(r5);
        Target r6 = new Target();
        LIGHT_MUTED = r6;
        setDefaultLightLightnessValues(r6);
        setDefaultMutedSaturationValues(r6);
        Target r7 = new Target();
        MUTED = r7;
        setDefaultNormalLightnessValues(r7);
        setDefaultMutedSaturationValues(r7);
        Target r8 = new Target();
        DARK_MUTED = r8;
        setDefaultDarkLightnessValues(r8);
        setDefaultMutedSaturationValues(r8);
    }

    Target() {
        float[] r3 = new float[3];
        this.mSaturationTargets = r3;
        float[] r4 = new float[3];
        this.mLightnessTargets = r4;
        this.mWeights = new float[3];
        this.mIsExclusive = true;
        setTargetDefaultValues(r3);
        setTargetDefaultValues(r4);
        setDefaultWeights();
    }

    private static void setDefaultDarkLightnessValues(Target r3) {
        float[] r4 = r3.mLightnessTargets;
        r4[1] = 0.26f;
        r4[2] = 0.45f;
    }

    private static void setDefaultLightLightnessValues(Target r3) {
        float[] r4 = r3.mLightnessTargets;
        r4[0] = 0.55f;
        r4[1] = 0.74f;
    }

    private static void setDefaultMutedSaturationValues(Target r3) {
        float[] r4 = r3.mSaturationTargets;
        r4[1] = 0.3f;
        r4[2] = 0.4f;
    }

    private static void setDefaultNormalLightnessValues(Target r3) {
        float[] r4 = r3.mLightnessTargets;
        r4[0] = 0.3f;
        r4[1] = 0.5f;
        r4[2] = 0.7f;
    }

    private static void setDefaultVibrantSaturationValues(Target r3) {
        float[] r4 = r3.mSaturationTargets;
        r4[0] = 0.35f;
        r4[1] = 1.0f;
    }

    private void setDefaultWeights() {
        float[] r3 = this.mWeights;
        r3[0] = 0.24f;
        r3[1] = 0.52f;
        r3[2] = 0.24f;
    }

    private static void setTargetDefaultValues(float[] r3) {
        r3[0] = 0.0f;
        r3[1] = 0.5f;
        r3[2] = 1.0f;
    }

    public float getLightnessWeight() {
        return this.mWeights[1];
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getMaximumLightness() {
        return this.mLightnessTargets[2];
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getMaximumSaturation() {
        return this.mSaturationTargets[2];
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getMinimumLightness() {
        return this.mLightnessTargets[0];
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getMinimumSaturation() {
        return this.mSaturationTargets[0];
    }

    public float getPopulationWeight() {
        return this.mWeights[2];
    }

    public float getSaturationWeight() {
        return this.mWeights[0];
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getTargetLightness() {
        return this.mLightnessTargets[1];
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getTargetSaturation() {
        return this.mSaturationTargets[1];
    }

    public boolean isExclusive() {
        return this.mIsExclusive;
    }

    void normalizeWeights() {
        int r3 = this.mWeights.length;
        int r4 = 0;
        float r5 = 0.0f;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        float r7 = this.mWeights[r6];
        if (r7 <= 0.0f) goto L7;
        r5 = r5 + r7;
    L7:
        r6 = r6 + 1;
        goto L3
    L9:
        if (r5 == 0.0f) goto L16;
        int r8 = this.mWeights.length;
    L11:
        if (r4 >= r8) goto L23;
        float[] r9 = this.mWeights;
        float r10 = r9[r4];
        if (r10 <= 0.0f) goto L15;
        r9[r4] = r10 / r5;
    L15:
        r4 = r4 + 1;
        goto L11
    L23:
        return;
    }

    Target(@NonNull Target r7) {
        float[] r3 = new float[3];
        this.mSaturationTargets = r3;
        float[] r4 = new float[3];
        this.mLightnessTargets = r4;
        float[] r5 = new float[3];
        this.mWeights = r5;
        this.mIsExclusive = true;
        System.arraycopy(r7.mSaturationTargets, 0, r3, 0, r3.length);
        System.arraycopy(r7.mLightnessTargets, 0, r4, 0, r4.length);
        System.arraycopy(r7.mWeights, 0, r5, 0, r5.length);
    }
}
