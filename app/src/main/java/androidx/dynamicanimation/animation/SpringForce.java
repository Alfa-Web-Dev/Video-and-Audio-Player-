package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class SpringForce implements Force {
    public static final float DAMPING_RATIO_HIGH_BOUNCY = 0.2f;
    public static final float DAMPING_RATIO_LOW_BOUNCY = 0.75f;
    public static final float DAMPING_RATIO_MEDIUM_BOUNCY = 0.5f;
    public static final float DAMPING_RATIO_NO_BOUNCY = 1.0f;
    public static final float STIFFNESS_HIGH = 10000.0f;
    public static final float STIFFNESS_LOW = 200.0f;
    public static final float STIFFNESS_MEDIUM = 1500.0f;
    public static final float STIFFNESS_VERY_LOW = 50.0f;
    private static final double UNSET = Double.MAX_VALUE;
    private static final double VELOCITY_THRESHOLD_MULTIPLIER = 62.5d;
    private double mDampedFreq;
    double mDampingRatio;
    private double mFinalPosition;
    private double mGammaMinus;
    private double mGammaPlus;
    private boolean mInitialized;
    private final DynamicAnimation.MassState mMassState;
    double mNaturalFreq;
    private double mValueThreshold;
    private double mVelocityThreshold;

    public SpringForce() {
        this.mNaturalFreq = Math.sqrt(1500.0d);
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = UNSET;
        this.mMassState = new DynamicAnimation.MassState();
    }

    private void init() {
        if (this.mInitialized == false) goto L6;
        return;
    L6:
        if (this.mFinalPosition == UNSET) goto L18;
        double r3 = this.mDampingRatio;
        if (r3 <= 1.0d) goto L11;
        double r6 = this.mNaturalFreq;
        this.mGammaPlus = ((-r3) * r6) + (r6 * Math.sqrt((r3 * r3) - 1.0d));
        double r4 = this.mDampingRatio;
        double r7 = this.mNaturalFreq;
        this.mGammaMinus = ((-r4) * r7) - (r7 * Math.sqrt((r4 * r4) - 1.0d));
    L15:
        this.mInitialized = true;
        return;
    L11:
        if (r3 < 0.0d) goto L15;
        if (r3 >= 1.0d) goto L15;
        this.mDampedFreq = this.mNaturalFreq * Math.sqrt(1.0d - (r3 * r3));
        goto L15
    L18:
        throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
    }

    @Override // androidx.dynamicanimation.animation.Force
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public float getAcceleration(float r7, float r8) {
        float r9 = r7 - getFinalPosition();
        double r3 = this.mNaturalFreq;
        double r4 = r3 * r3;
        double r5 = (r3 * 2.0d) * this.mDampingRatio;
        return (float) (((-r4) * ((double) r9)) - (r5 * ((double) r8)));
    }

    public float getDampingRatio() {
        return (float) this.mDampingRatio;
    }

    public float getFinalPosition() {
        return (float) this.mFinalPosition;
    }

    public float getStiffness() {
        double r3 = this.mNaturalFreq;
        return (float) (r3 * r3);
    }

    @Override // androidx.dynamicanimation.animation.Force
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean isAtEquilibrium(float r5, float r6) {
        if (Math.abs(r6) < this.mVelocityThreshold) goto L5;
        return false;
    L5:
        if (Math.abs(r5 - getFinalPosition()) >= this.mValueThreshold) goto L10;
        return true;
    L10:
        return false;
    }

    public SpringForce setDampingRatio(@FloatRange(from = 0.0d) float r3) {
        if (r3 < 0.0f) goto L7;
        this.mDampingRatio = r3;
        this.mInitialized = false;
        return this;
    L7:
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    public SpringForce setFinalPosition(float r3) {
        this.mFinalPosition = r3;
        return this;
    }

    public SpringForce setStiffness(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        if (r3 <= 0.0f) goto L7;
        this.mNaturalFreq = Math.sqrt(r3);
        this.mInitialized = false;
        return this;
    L7:
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    void setValueThreshold(double r3) {
        double r4 = Math.abs(r3);
        this.mValueThreshold = r4;
        this.mVelocityThreshold = r4 * VELOCITY_THRESHOLD_MULTIPLIER;
    }

    DynamicAnimation.MassState updateValues(double r17, double r19, long r21) {
        init();
        double r3 = r21 / 1000.0d;
        double r4 = r17 - this.mFinalPosition;
        double r5 = this.mDampingRatio;
        if (r5 <= 1.0d) goto L6;
        double r6 = this.mGammaMinus;
        double r12 = this.mGammaPlus;
        double r7 = r4 - (((r6 * r4) - r19) / (r6 - r12));
        double r8 = ((r4 * r6) - r19) / (r6 - r12);
        double r9 = (Math.pow(2.718281828459045d, r6 * r3) * r7) + (Math.pow(2.718281828459045d, this.mGammaPlus * r3) * r8);
        double r13 = this.mGammaMinus;
        double r10 = (r7 * r13) * Math.pow(2.718281828459045d, r13 * r3);
        double r14 = this.mGammaPlus;
        double r11 = r10 + ((r8 * r14) * Math.pow(2.718281828459045d, r14 * r3));
    L9:
        DynamicAnimation.MassState r15 = this.mMassState;
        r15.mValue = (float) (r9 + this.mFinalPosition);
        r15.mVelocity = (float) r11;
        return r15;
    L6:
        if (r5 != 1.0d) goto L8;
        double r16 = this.mNaturalFreq;
        double r18 = r19 + (r16 * r4);
        double r20 = r4 + (r18 * r3);
        r9 = Math.pow(2.718281828459045d, (-r16) * r3) * r20;
        double r22 = r20 * Math.pow(2.718281828459045d, (-this.mNaturalFreq) * r3);
        double r110 = this.mNaturalFreq;
        r11 = (r18 * Math.pow(2.718281828459045d, (-r110) * r3)) + (r22 * (-r110));
        goto L9
    L8:
        double r23 = 1.0d / this.mDampedFreq;
        double r111 = this.mNaturalFreq;
        double r24 = r23 * (((r5 * r111) * r4) + r19);
        r9 = Math.pow(2.718281828459045d, ((-r5) * r111) * r3) * ((Math.cos(this.mDampedFreq * r3) * r4) + (Math.sin(this.mDampedFreq * r3) * r24));
        double r112 = this.mNaturalFreq;
        double r113 = this.mDampingRatio;
        double r25 = Math.pow(2.718281828459045d, ((-r113) * r112) * r3);
        double r114 = this.mDampedFreq;
        double r26 = ((-r114) * r4) * Math.sin(r114 * r3);
        double r27 = this.mDampedFreq;
        r11 = (((-r112) * r9) * r113) + (r25 * (r26 + ((r24 * r27) * Math.cos(r27 * r3))));
        goto L9
    }

    public SpringForce(float r3) {
        this.mNaturalFreq = Math.sqrt(1500.0d);
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = UNSET;
        this.mMassState = new DynamicAnimation.MassState();
        this.mFinalPosition = r3;
    }
}
