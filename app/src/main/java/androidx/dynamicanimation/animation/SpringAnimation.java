package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;

/* JADX INFO: loaded from: classes.dex */
public final class SpringAnimation extends DynamicAnimation<SpringAnimation> {
    private static final float UNSET = Float.MAX_VALUE;
    private boolean mEndRequested;
    private float mPendingPosition;
    private SpringForce mSpring;

    public SpringAnimation(FloatValueHolder r3) {
        super(r3);
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
    }

    private void sanityCheck() {
        SpringForce r3 = this.mSpring;
        if (r3 == null) goto L14;
        double r4 = r3.getFinalPosition();
        if (r4 > this.mMaxValue) goto L12;
        if (r4 < this.mMinValue) goto L10;
        return;
    L10:
        throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
    L12:
        throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
    L14:
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public void animateToFinalPosition(float r3) {
        if (isRunning() == false) goto L7;
        this.mPendingPosition = r3;
        return;
    L7:
        if (this.mSpring != null) goto L9;
        this.mSpring = new SpringForce(r3);
    L9:
        this.mSpring.setFinalPosition(r3);
        start();
    }

    public boolean canSkipToEnd() {
        if (this.mSpring.mDampingRatio <= 0.0d) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    float getAcceleration(float r3, float r4) {
        return this.mSpring.getAcceleration(r3, r4);
    }

    public SpringForce getSpring() {
        return this.mSpring;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    boolean isAtEquilibrium(float r3, float r4) {
        return this.mSpring.isAtEquilibrium(r3, r4);
    }

    public SpringAnimation setSpring(SpringForce r3) {
        this.mSpring = r3;
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    void setValueThreshold(float r3) {
    }

    public void skipToEnd() {
        if (canSkipToEnd() == false) goto L13;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L11;
        if (this.mRunning == false) goto L14;
        this.mEndRequested = true;
        return;
    L14:
        return;
    L11:
        throw new AndroidRuntimeException("Animations may only be started on the main thread");
    L13:
        throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public void start() {
        sanityCheck();
        this.mSpring.setValueThreshold(getValueThreshold());
        super.start();
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    boolean updateValueAndVelocity(long r21) {
        if (this.mEndRequested == false) goto L10;
        float r3 = this.mPendingPosition;
        if (r3 == Float.MAX_VALUE) goto L7;
        this.mSpring.setFinalPosition(r3);
        this.mPendingPosition = Float.MAX_VALUE;
    L7:
        this.mValue = this.mSpring.getFinalPosition();
        this.mVelocity = 0.0f;
        this.mEndRequested = false;
        return true;
    L10:
        if (this.mPendingPosition == Float.MAX_VALUE) goto L12;
        this.mSpring.getFinalPosition();
        long r18 = r21 / 2;
        DynamicAnimation.MassState r4 = this.mSpring.updateValues(this.mValue, this.mVelocity, r18);
        this.mSpring.setFinalPosition(this.mPendingPosition);
        this.mPendingPosition = Float.MAX_VALUE;
        DynamicAnimation.MassState r5 = this.mSpring.updateValues(r4.mValue, r4.mVelocity, r18);
        this.mValue = r5.mValue;
        this.mVelocity = r5.mVelocity;
    L13:
        float r6 = Math.max(this.mValue, this.mMinValue);
        this.mValue = r6;
        float r7 = Math.min(r6, this.mMaxValue);
        this.mValue = r7;
        if (isAtEquilibrium(r7, this.mVelocity) == false) goto L17;
        this.mValue = this.mSpring.getFinalPosition();
        this.mVelocity = 0.0f;
        return true;
    L17:
        return false;
    L12:
        DynamicAnimation.MassState r8 = this.mSpring.updateValues(this.mValue, this.mVelocity, r21);
        this.mValue = r8.mValue;
        this.mVelocity = r8.mVelocity;
        goto L13
    }

    public <K> SpringAnimation(K r3, FloatPropertyCompat<K> r4) {
        super(r3, r4);
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
    }

    public <K> SpringAnimation(K r3, FloatPropertyCompat<K> r4, float r5) {
        super(r3, r4);
        this.mSpring = null;
        this.mPendingPosition = Float.MAX_VALUE;
        this.mEndRequested = false;
        this.mSpring = new SpringForce(r5);
    }
}
