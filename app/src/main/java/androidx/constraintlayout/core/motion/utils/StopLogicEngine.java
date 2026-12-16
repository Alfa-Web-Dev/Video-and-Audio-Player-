package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class StopLogicEngine implements StopEngine {
    private static final float EPSILON = 1.0E-5f;
    private boolean mBackwards;
    private boolean mDone;
    private float mLastPosition;
    private float mLastTime;
    private int mNumberOfStages;
    private float mStage1Duration;
    private float mStage1EndPosition;
    private float mStage1Velocity;
    private float mStage2Duration;
    private float mStage2EndPosition;
    private float mStage2Velocity;
    private float mStage3Duration;
    private float mStage3EndPosition;
    private float mStage3Velocity;
    private float mStartPosition;
    private String mType;

    public static class Decelerate implements StopEngine {
        private float mAcceleration;
        private float mDestination;
        private boolean mDone;
        private float mDuration;
        private float mInitialPos;
        private float mInitialVelocity;
        private float mLastVelocity;

        public Decelerate() {
            this.mDone = false;
        }

        public void config(float r3, float r4, float r5) {
            this.mDone = false;
            this.mDestination = r4;
            this.mInitialVelocity = r5;
            this.mInitialPos = r3;
            float r6 = (r4 - r3) / (r5 / 2.0f);
            this.mDuration = r6;
            this.mAcceleration = (-r5) / r6;
        }

        @Override // androidx.constraintlayout.core.motion.utils.StopEngine
        public String debug(String r3, float r4) {
            return this.mDuration + " " + this.mLastVelocity;
        }

        @Override // androidx.constraintlayout.core.motion.utils.StopEngine
        public float getInterpolation(float r5) {
            if (r5 <= this.mDuration) goto L6;
            this.mDone = true;
            return this.mDestination;
        L6:
            getVelocity(r5);
            return this.mInitialPos + ((this.mInitialVelocity + ((this.mAcceleration * r5) / 2.0f)) * r5);
        }

        @Override // androidx.constraintlayout.core.motion.utils.StopEngine
        public float getVelocity(float r3) {
            if (r3 <= this.mDuration) goto L6;
            return 0.0f;
        L6:
            float r4 = this.mInitialVelocity + (this.mAcceleration * r3);
            this.mLastVelocity = r4;
            return r4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.StopEngine
        public boolean isStopped() {
            return this.mDone;
        }

        @Override // androidx.constraintlayout.core.motion.utils.StopEngine
        public float getVelocity() {
            return this.mLastVelocity;
        }
    }

    public StopLogicEngine() {
        this.mBackwards = false;
        this.mDone = false;
    }

    private float calcY(float r6) {
        this.mDone = false;
        float r3 = this.mStage1Duration;
        if (r6 > r3) goto L6;
        float r4 = this.mStage1Velocity;
        return (r4 * r6) + ((((this.mStage2Velocity - r4) * r6) * r6) / (r3 * 2.0f));
    L6:
        int r5 = this.mNumberOfStages;
        if (r5 == 1) goto L9;
        float r7 = r6 - r3;
        float r8 = this.mStage2Duration;
        if (r7 >= r8) goto L15;
        float r9 = this.mStage1EndPosition;
        float r10 = this.mStage2Velocity;
        return (r9 + (r10 * r7)) + ((((this.mStage3Velocity - r10) * r7) * r7) / (r8 * 2.0f));
    L15:
        if (r5 == 2) goto L17;
        float r11 = r7 - r8;
        float r12 = this.mStage3Duration;
        if (r11 > r12) goto L22;
        float r13 = this.mStage2EndPosition;
        float r14 = this.mStage3Velocity;
        return (r13 + (r14 * r11)) - (((r14 * r11) * r11) / (r12 * 2.0f));
    L22:
        this.mDone = true;
        return this.mStage3EndPosition;
    L17:
        return this.mStage2EndPosition;
    L9:
        return this.mStage1EndPosition;
    }

    private void setup(float r9, float r10, float r11, float r12, float r13) {
        this.mDone = false;
        this.mStage3EndPosition = r10;
        if (r9 != 0.0f) goto L5;
        r9 = 1.0E-4f;
    L5:
        float r3 = r9 / r11;
        float r4 = (r3 * r9) / 2.0f;
        if (r9 >= 0.0f) goto L14;
        float r14 = (float) Math.sqrt((r10 - ((((-r9) / r11) * r9) / 2.0f)) * r11);
        if (r14 >= r12) goto L11;
        this.mType = "backward accelerate, decelerate";
        this.mNumberOfStages = 2;
        this.mStage1Velocity = r9;
        this.mStage2Velocity = r14;
        this.mStage3Velocity = 0.0f;
        float r15 = (r14 - r9) / r11;
        this.mStage1Duration = r15;
        this.mStage2Duration = r14 / r11;
        this.mStage1EndPosition = ((r9 + r14) * r15) / 2.0f;
        this.mStage2EndPosition = r10;
        this.mStage3EndPosition = r10;
        return;
    L11:
        this.mType = "backward accelerate cruse decelerate";
        this.mNumberOfStages = 3;
        this.mStage1Velocity = r9;
        this.mStage2Velocity = r12;
        this.mStage3Velocity = r12;
        float r16 = (r12 - r9) / r11;
        this.mStage1Duration = r16;
        float r17 = r12 / r11;
        this.mStage3Duration = r17;
        float r18 = ((r9 + r12) * r16) / 2.0f;
        float r19 = (r17 * r12) / 2.0f;
        this.mStage2Duration = ((r10 - r18) - r19) / r12;
        this.mStage1EndPosition = r18;
        this.mStage2EndPosition = r10 - r19;
        this.mStage3EndPosition = r10;
        return;
    L14:
        if (r4 < r10) goto L17;
        this.mType = "hard stop";
        this.mNumberOfStages = 1;
        this.mStage1Velocity = r9;
        this.mStage2Velocity = 0.0f;
        this.mStage1EndPosition = r10;
        this.mStage1Duration = (2.0f * r10) / r9;
        return;
    L17:
        float r5 = r10 - r4;
        float r6 = r5 / r9;
        if ((r6 + r3) >= r13) goto L21;
        this.mType = "cruse decelerate";
        this.mNumberOfStages = 2;
        this.mStage1Velocity = r9;
        this.mStage2Velocity = r9;
        this.mStage3Velocity = 0.0f;
        this.mStage1EndPosition = r5;
        this.mStage2EndPosition = r10;
        this.mStage1Duration = r6;
        this.mStage2Duration = r3;
        return;
    L21:
        float r110 = (float) Math.sqrt((r11 * r10) + ((r9 * r9) / 2.0f));
        float r7 = (r110 - r9) / r11;
        this.mStage1Duration = r7;
        float r8 = r110 / r11;
        this.mStage2Duration = r8;
        if (r110 >= r12) goto L25;
        this.mType = "accelerate decelerate";
        this.mNumberOfStages = 2;
        this.mStage1Velocity = r9;
        this.mStage2Velocity = r110;
        this.mStage3Velocity = 0.0f;
        this.mStage1Duration = r7;
        this.mStage2Duration = r8;
        this.mStage1EndPosition = ((r9 + r110) * r7) / 2.0f;
        this.mStage2EndPosition = r10;
        return;
    L25:
        this.mType = "accelerate cruse decelerate";
        this.mNumberOfStages = 3;
        this.mStage1Velocity = r9;
        this.mStage2Velocity = r12;
        this.mStage3Velocity = r12;
        float r111 = (r12 - r9) / r11;
        this.mStage1Duration = r111;
        float r112 = r12 / r11;
        this.mStage3Duration = r112;
        float r20 = ((r9 + r12) * r111) / 2.0f;
        float r113 = (r112 * r12) / 2.0f;
        this.mStage2Duration = ((r10 - r20) - r113) / r12;
        this.mStage1EndPosition = r20;
        this.mStage2EndPosition = r10 - r113;
        this.mStage3EndPosition = r10;
    }

    public void config(float r7, float r8, float r9, float r10, float r11, float r12) {
        boolean r3 = false;
        this.mDone = false;
        this.mStartPosition = r7;
        if (r7 <= r8) goto L5;
        r3 = true;
    L5:
        this.mBackwards = r3;
        if (r3 == false) goto L9;
        setup(-r9, r7 - r8, r11, r12, r10);
        return;
    L9:
        setup(r9, r8 - r7, r11, r12, r10);
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public String debug(String r9, float r10) {
        String r3 = r9 + " ===== " + this.mType + "\n";
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        r4.append(r9);
        if (this.mBackwards == false) goto L5;
        String r5 = "backwards";
    L6:
        r4.append(r5);
        r4.append(" time = ");
        r4.append(r10);
        r4.append("  stages ");
        r4.append(this.mNumberOfStages);
        r4.append("\n");
        String r6 = r4.toString() + r9 + " dur " + this.mStage1Duration + " vel " + this.mStage1Velocity + " pos " + this.mStage1EndPosition + "\n";
        if (this.mNumberOfStages <= 1) goto L10;
        r6 = r6 + r9 + " dur " + this.mStage2Duration + " vel " + this.mStage2Velocity + " pos " + this.mStage2EndPosition + "\n";
    L10:
        if (this.mNumberOfStages <= 2) goto L12;
        r6 = r6 + r9 + " dur " + this.mStage3Duration + " vel " + this.mStage3Velocity + " pos " + this.mStage3EndPosition + "\n";
    L12:
        float r7 = this.mStage1Duration;
        if (r10 <= r7) goto L15;
        int r8 = this.mNumberOfStages;
        if (r8 == 1) goto L19;
        float r11 = r10 - r7;
        float r12 = this.mStage2Duration;
        if (r11 < r12) goto L23;
        if (r8 != 2) goto L28;
        return r6 + r9 + "end stage 1\n";
    L28:
        if ((r11 - r12) >= this.mStage3Duration) goto L32;
        return r6 + r9 + " stage 2\n";
    L32:
        return r6 + r9 + " end stage 2\n";
    L23:
        return r6 + r9 + " stage 1\n";
    L19:
        return r6 + r9 + "end stage 0\n";
    L15:
        return r6 + r9 + "stage 0\n";
    L5:
        r5 = "forward ";
        goto L6
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getInterpolation(float r3) {
        float r4 = calcY(r3);
        this.mLastPosition = r4;
        this.mLastTime = r3;
        if (this.mBackwards == false) goto L7;
        return this.mStartPosition - r4;
    L7:
        return this.mStartPosition + r4;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity(float r5) {
        float r3 = this.mStage1Duration;
        if (r5 > r3) goto L6;
        float r4 = this.mStage1Velocity;
        return r4 + (((this.mStage2Velocity - r4) * r5) / r3);
    L6:
        int r6 = this.mNumberOfStages;
        if (r6 != 1) goto L9;
        return 0.0f;
    L9:
        float r7 = r5 - r3;
        float r8 = this.mStage2Duration;
        if (r7 >= r8) goto L14;
        float r9 = this.mStage2Velocity;
        return r9 + (((this.mStage3Velocity - r9) * r7) / r8);
    L14:
        if (r6 != 2) goto L16;
        return 0.0f;
    L16:
        float r10 = r7 - r8;
        float r11 = this.mStage3Duration;
        if (r10 >= r11) goto L20;
        float r12 = this.mStage3Velocity;
        return r12 - ((r10 * r12) / r11);
    L20:
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public boolean isStopped() {
        if (getVelocity() < EPSILON) goto L5;
        return false;
    L5:
        if (Math.abs(this.mStage3EndPosition - this.mLastPosition) >= EPSILON) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity() {
        if (this.mBackwards == false) goto L7;
        return -getVelocity(this.mLastTime);
    L7:
        return getVelocity(this.mLastTime);
    }
}
