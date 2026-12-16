package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class SpringStopEngine implements StopEngine {
    private static final double UNSET = Double.MAX_VALUE;
    private int mBoundaryMode;
    double mDamping;
    private boolean mInitialized;
    private float mLastTime;
    private double mLastVelocity;
    private float mMass;
    private float mPos;
    private double mStiffness;
    private float mStopThreshold;
    private double mTargetPos;
    private float mV;

    public SpringStopEngine() {
        this.mDamping = 0.5d;
        this.mInitialized = false;
        this.mBoundaryMode = 0;
    }

    private void compute(double r25) {
        if (r25 <= 0.0d) goto L20;
        double r3 = this.mStiffness;
        double r4 = this.mDamping;
        int r5 = (int) ((9.0d / ((Math.sqrt(r3 / ((double) this.mMass)) * r25) * 4.0d)) + 1.0d);
        double r6 = r25 / ((double) r5);
        int r8 = 0;
    L6:
        if (r8 >= r5) goto L26;
        float r9 = this.mPos;
        double r12 = this.mTargetPos;
        double r14 = -r3;
        double r15 = r14 * (((double) r9) - r12);
        float r10 = this.mV;
        double r16 = r3;
        double r17 = r15 - (((double) r10) * r4);
        float r7 = this.mMass;
        double r18 = r4;
        double r19 = r17 / ((double) r7);
        double r11 = ((double) r10) + ((r19 * r6) / 2.0d);
        double r13 = ((((-((((double) r9) + ((r6 * r11) / 2.0d)) - r12)) * r16) - (r11 * r18)) / ((double) r7)) * r6;
        double r20 = ((double) r10) + (r13 / 2.0d);
        float r110 = r10 + ((float) r13);
        this.mV = r110;
        float r21 = r9 + ((float) (r20 * r6));
        this.mPos = r21;
        int r22 = this.mBoundaryMode;
        if (r22 <= 0) goto L19;
        if (r21 < 0.0f) goto L12;
    L14:
        float r23 = this.mPos;
        if (r23 <= 1.0f) goto L19;
        if ((r22 & 2) != 2) goto L19;
        this.mPos = 2.0f - r23;
        this.mV = -this.mV;
        goto L19
    L12:
        if ((r22 & 1) != 1) goto L14;
        this.mPos = -r21;
        this.mV = -r110;
    L19:
        r8 = r8 + 1;
        r3 = r16;
        r4 = r18;
        goto L6
    L26:
        return;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public String debug(String r3, float r4) {
        return null;
    }

    public float getAcceleration() {
        double r3 = this.mStiffness;
        double r4 = this.mDamping;
        double r5 = -r3;
        return ((float) ((r5 * (((double) this.mPos) - this.mTargetPos)) - (r4 * ((double) this.mV)))) / this.mMass;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getInterpolation(float r3) {
        compute(r3 - this.mLastTime);
        this.mLastTime = r3;
        if (isStopped() == false) goto L6;
        this.mPos = (float) this.mTargetPos;
    L6:
        return this.mPos;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity() {
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public boolean isStopped() {
        double r3 = ((double) this.mPos) - this.mTargetPos;
        double r4 = this.mStiffness;
        double r5 = this.mV;
        if (Math.sqrt((((r5 * r5) * ((double) this.mMass)) + ((r4 * r3) * r3)) / r4) > this.mStopThreshold) goto L6;
        return true;
    L6:
        return false;
    }

    void log(String r4) {
        StackTraceElement r3 = new Throwable().getStackTrace()[1];
        String r5 = ".(" + r3.getFileName() + ":" + r3.getLineNumber() + ") " + r3.getMethodName() + "() ";
        System.out.println(r5 + r4);
    }

    public void springConfig(float r3, float r4, float r5, float r6, float r7, float r8, float r9, int r10) {
        this.mTargetPos = r4;
        this.mDamping = r8;
        this.mInitialized = false;
        this.mPos = r3;
        this.mLastVelocity = r5;
        this.mStiffness = r7;
        this.mMass = r6;
        this.mStopThreshold = r9;
        this.mBoundaryMode = r10;
        this.mLastTime = 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity(float r3) {
        return this.mV;
    }
}
