package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;

/* JADX INFO: loaded from: classes.dex */
public final class FlingAnimation extends DynamicAnimation<FlingAnimation> {
    private final DragForce mFlingForce;

    static final class DragForce implements Force {
        private static final float DEFAULT_FRICTION = -4.2f;
        private static final float VELOCITY_THRESHOLD_MULTIPLIER = 62.5f;
        private float mFriction;
        private final DynamicAnimation.MassState mMassState;
        private float mVelocityThreshold;

        DragForce() {
            this.mFriction = DEFAULT_FRICTION;
            this.mMassState = new DynamicAnimation.MassState();
        }

        @Override // androidx.dynamicanimation.animation.Force
        public float getAcceleration(float r3, float r4) {
            return r4 * this.mFriction;
        }

        float getFrictionScalar() {
            return this.mFriction / DEFAULT_FRICTION;
        }

        @Override // androidx.dynamicanimation.animation.Force
        public boolean isAtEquilibrium(float r3, float r4) {
            if (Math.abs(r4) >= this.mVelocityThreshold) goto L6;
            return true;
        L6:
            return false;
        }

        void setFrictionScalar(float r3) {
            this.mFriction = r3 * DEFAULT_FRICTION;
        }

        void setValueThreshold(float r3) {
            this.mVelocityThreshold = r3 * VELOCITY_THRESHOLD_MULTIPLIER;
        }

        DynamicAnimation.MassState updateValueAndVelocity(float r6, float r7, long r8) {
            float r9 = r8;
            this.mMassState.mVelocity = (float) (((double) r7) * Math.exp((r9 / 1000.0f) * this.mFriction));
            DynamicAnimation.MassState r3 = this.mMassState;
            float r4 = this.mFriction;
            r3.mValue = (float) (((double) (r6 - (r7 / r4))) + (((double) (r7 / r4)) * Math.exp((r4 * r9) / 1000.0f)));
            DynamicAnimation.MassState r10 = this.mMassState;
            if (isAtEquilibrium(r10.mValue, r10.mVelocity) == false) goto L6;
            this.mMassState.mVelocity = 0.0f;
        L6:
            return this.mMassState;
        }
    }

    public FlingAnimation(FloatValueHolder r3) {
        super(r3);
        DragForce r4 = new DragForce();
        this.mFlingForce = r4;
        r4.setValueThreshold(getValueThreshold());
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    float getAcceleration(float r3, float r4) {
        return this.mFlingForce.getAcceleration(r3, r4);
    }

    public float getFriction() {
        return this.mFlingForce.getFrictionScalar();
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    boolean isAtEquilibrium(float r3, float r4) {
        if (r3 < this.mMaxValue) goto L5;
        return true;
    L5:
        if (r3 > this.mMinValue) goto L7;
        return true;
    L7:
        if (this.mFlingForce.isAtEquilibrium(r3, r4) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public FlingAnimation setFriction(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        if (r3 <= 0.0f) goto L7;
        this.mFlingForce.setFrictionScalar(r3);
        return this;
    L7:
        throw new IllegalArgumentException("Friction must be positive");
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public /* bridge */ /* synthetic */ DynamicAnimation setMaxValue(float r3) {
        return setMaxValue(r3);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public /* bridge */ /* synthetic */ DynamicAnimation setMinValue(float r3) {
        return setMinValue(r3);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public /* bridge */ /* synthetic */ DynamicAnimation setStartVelocity(float r3) {
        return setStartVelocity(r3);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    void setValueThreshold(float r3) {
        this.mFlingForce.setValueThreshold(r3);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    boolean updateValueAndVelocity(long r4) {
        DynamicAnimation.MassState r5 = this.mFlingForce.updateValueAndVelocity(this.mValue, this.mVelocity, r4);
        float r6 = r5.mValue;
        this.mValue = r6;
        float r7 = r5.mVelocity;
        this.mVelocity = r7;
        float r3 = this.mMinValue;
        if (r6 >= r3) goto L6;
        this.mValue = r3;
        return true;
    L6:
        float r8 = this.mMaxValue;
        if (r6 <= r8) goto L11;
        this.mValue = r8;
        return true;
    L11:
        if (isAtEquilibrium(r6, r7) == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setMaxValue(float r3) {
        super.setMaxValue(r3);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setMinValue(float r3) {
        super.setMinValue(r3);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public FlingAnimation setStartVelocity(float r3) {
        super.setStartVelocity(r3);
        return this;
    }

    public <K> FlingAnimation(K r3, FloatPropertyCompat<K> r4) {
        super(r3, r4);
        DragForce r5 = new DragForce();
        this.mFlingForce = r5;
        r5.setValueThreshold(getValueThreshold());
    }
}
