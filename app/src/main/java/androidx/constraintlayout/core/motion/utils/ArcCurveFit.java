package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ArcCurveFit extends CurveFit {
    public static final int ARC_ABOVE = 5;
    public static final int ARC_BELOW = 4;
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int DOWN_ARC = 4;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    private static final int UP_ARC = 5;
    Arc[] mArcs;
    private boolean mExtrapolate;
    private final double[] mTime;

    private static class Arc {
        private static final double EPSILON = 0.001d;
        private static final String TAG = "Arc";
        private static double[] sOurPercent;
        double mArcDistance;
        double mArcVelocity;
        double mEllipseA;
        double mEllipseB;
        double mEllipseCenterX;
        double mEllipseCenterY;
        boolean mLinear;
        double[] mLut;
        double mOneOverDeltaTime;
        double mTime1;
        double mTime2;
        double mTmpCosAngle;
        double mTmpSinAngle;
        boolean mVertical;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

        static {
            sOurPercent = new double[91];
        }

        Arc(int r16, double r17, double r19, double r21, double r23, double r25, double r27) {
            boolean r5 = false;
            this.mLinear = false;
            double r6 = r25 - r21;
            double r8 = r27 - r23;
            int r10 = 1;
            if (r16 != 1) goto L5;
            this.mVertical = true;
        L18:
            this.mTime1 = r17;
            this.mTime2 = r19;
            this.mOneOverDeltaTime = 1.0d / (r19 - r17);
            if (3 != r16) goto L22;
            this.mLinear = true;
        L22:
            if (this.mLinear == true) goto L46;
            if (Math.abs(r6) < EPSILON) goto L46;
            if (Math.abs(r8) < EPSILON) goto L46;
            this.mLut = new double[101];
            boolean r3 = this.mVertical;
            if (r3 == false) goto L31;
            int r4 = -1;
        L32:
            this.mEllipseA = r6 * ((double) r4);
            if (r3 == true) goto L36;
            r10 = -1;
        L36:
            this.mEllipseB = r8 * ((double) r10);
            if (r3 == false) goto L39;
            double r7 = r25;
        L40:
            this.mEllipseCenterX = r7;
            if (r3 == false) goto L43;
            double r9 = r23;
        L44:
            this.mEllipseCenterY = r9;
            buildTable(r21, r23, r25, r27);
            this.mArcVelocity = this.mArcDistance * this.mOneOverDeltaTime;
            return;
        L43:
            r9 = r27;
            goto L44
        L39:
            r7 = r21;
            goto L40
        L31:
            r4 = 1;
        L46:
            this.mLinear = true;
            this.mX1 = r21;
            this.mX2 = r25;
            this.mY1 = r23;
            this.mY2 = r27;
            double r11 = Math.hypot(r8, r6);
            this.mArcDistance = r11;
            this.mArcVelocity = r11 * this.mOneOverDeltaTime;
            double r12 = this.mTime2;
            double r13 = this.mTime1;
            this.mEllipseCenterX = r6 / (r12 - r13);
            this.mEllipseCenterY = r8 / (r12 - r13);
            return;
        L5:
            if (r16 == 4) goto L14;
            if (r16 == 5) goto L10;
            this.mVertical = false;
            goto L18
        L10:
            if (r8 >= 0.0d) goto L12;
            r5 = true;
        L12:
            this.mVertical = r5;
            goto L18
        L14:
            if (r8 <= 0.0d) goto L16;
            r5 = true;
        L16:
            this.mVertical = r5;
            goto L18
        }

        private void buildTable(double r17, double r19, double r21, double r23) {
            double r3 = r21 - r17;
            double r4 = r19 - r23;
            int r8 = 0;
            double r9 = 0.0d;
            double r11 = 0.0d;
            double r13 = 0.0d;
        L3:
            double[] r15 = sOurPercent;
            if (r8 >= r15.length) goto L9;
            int r20 = r8;
            double r5 = Math.toRadians((((double) r8) * 90.0d) / ((double) (r15.length - 1)));
            double r7 = Math.sin(r5) * r3;
            double r6 = Math.cos(r5) * r4;
            if (r20 <= 0) goto L8;
            r9 = r9 + Math.hypot(r7 - r11, r6 - r13);
            sOurPercent[r20] = r9;
        L8:
            r8 = r20 + 1;
            r11 = r7;
            r13 = r6;
            goto L3
        L9:
            this.mArcDistance = r9;
            int r10 = 0;
        L10:
            double[] r12 = sOurPercent;
            if (r10 >= r12.length) goto L13;
            r12[r10] = r12[r10] / r9;
            r10 = r10 + 1;
            goto L10
        L13:
            int r14 = 0;
        L14:
            double[] r16 = this.mLut;
            if (r14 >= r16.length) goto L24;
            double r18 = ((double) r14) / ((double) (r16.length - 1));
            int r22 = Arrays.binarySearch(sOurPercent, r18);
            if (r22 < 0) goto L20;
            this.mLut[r14] = ((double) r22) / ((double) (sOurPercent.length - 1));
        L23:
            r14 = r14 + 1;
            goto L14
        L20:
            if (r22 != (-1)) goto L22;
            this.mLut[r14] = 0.0d;
            goto L23
        L22:
            int r24 = -r22;
            int r25 = r24 - 2;
            double[] r26 = sOurPercent;
            double r27 = r26[r25];
            this.mLut[r14] = (((double) r25) + ((r18 - r27) / (r26[r24 - 1] - r27))) / ((double) (r26.length - 1));
            goto L23
        }

        double getDX() {
            double r3 = this.mEllipseA * this.mTmpCosAngle;
            double r4 = (-this.mEllipseB) * this.mTmpSinAngle;
            double r5 = this.mArcVelocity / Math.hypot(r3, r4);
            if (this.mVertical == false) goto L7;
            return (-r3) * r5;
        L7:
            return r3 * r5;
        }

        double getDY() {
            double r3 = this.mEllipseA * this.mTmpCosAngle;
            double r4 = (-this.mEllipseB) * this.mTmpSinAngle;
            double r5 = this.mArcVelocity / Math.hypot(r3, r4);
            if (this.mVertical == false) goto L7;
            return (-r4) * r5;
        L7:
            return r4 * r5;
        }

        public double getLinearDX(double r3) {
            return this.mEllipseCenterX;
        }

        public double getLinearDY(double r3) {
            return this.mEllipseCenterY;
        }

        public double getLinearX(double r5) {
            double r6 = (r5 - this.mTime1) * this.mOneOverDeltaTime;
            double r3 = this.mX1;
            return r3 + (r6 * (this.mX2 - r3));
        }

        public double getLinearY(double r5) {
            double r6 = (r5 - this.mTime1) * this.mOneOverDeltaTime;
            double r3 = this.mY1;
            return r3 + (r6 * (this.mY2 - r3));
        }

        double getX() {
            return this.mEllipseCenterX + (this.mEllipseA * this.mTmpSinAngle);
        }

        double getY() {
            return this.mEllipseCenterY + (this.mEllipseB * this.mTmpCosAngle);
        }

        double lookup(double r7) {
            if (r7 > 0.0d) goto L6;
            return 0.0d;
        L6:
            if (r7 < 1.0d) goto L8;
            return 1.0d;
        L8:
            double[] r3 = this.mLut;
            double r8 = r7 * ((double) (r3.length - 1));
            int r4 = (int) r8;
            double r9 = r8 - ((double) r4);
            double r5 = r3[r4];
            return r5 + (r9 * (r3[r4 + 1] - r5));
        }

        void setPoint(double r3) {
            if (this.mVertical == false) goto L5;
            double r4 = this.mTime2 - r3;
        L6:
            double r5 = lookup(r4 * this.mOneOverDeltaTime) * 1.5707963267948966d;
            this.mTmpSinAngle = Math.sin(r5);
            this.mTmpCosAngle = Math.cos(r5);
            return;
        L5:
            r4 = r3 - this.mTime1;
            goto L6
        }
    }

    public ArcCurveFit(int[] r24, double[] r25, double[][] r26) {
        this.mExtrapolate = true;
        this.mTime = r25;
        this.mArcs = new Arc[r25.length - 1];
        int r5 = 1;
        int r6 = 1;
        int r4 = 0;
    L3:
        Arc[] r7 = this.mArcs;
        if (r4 >= r7.length) goto L22;
        int r8 = r24[r4];
        int r9 = 3;
        if (r8 == 0) goto L21;
        if (r8 != 1) goto L9;
    L20:
        r5 = 1;
    L18:
        r9 = r5;
        goto L21
    L9:
        if (r8 == 2) goto L19;
        if (r8 == 3) goto L16;
        r9 = 4;
        if (r8 == 4) goto L21;
        r9 = 5;
        if (r8 == 5) goto L21;
        r9 = r6;
        goto L21
    L16:
        if (r5 != 1) goto L20;
    L19:
        r5 = 2;
    L21:
        double r10 = r25[r4];
        int r11 = r4 + 1;
        double r12 = r25[r11];
        double[] r14 = r26[r4];
        double r15 = r14[0];
        double r17 = r14[1];
        double[] r16 = r26[r11];
        r7[r4] = new Arc(r9, r10, r12, r15, r17, r16[0], r16[1]);
        r4 = r11;
        r6 = r9;
        goto L3
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r11, double[] r13) {
        if (this.mExtrapolate == false) goto L20;
        Arc[] r3 = this.mArcs;
        Arc r4 = r3[0];
        double r5 = r4.mTime1;
        if (r11 >= r5) goto L13;
        double r12 = r11 - r5;
        if (r4.mLinear == false) goto L10;
        r13[0] = r4.getLinearX(r5) + (this.mArcs[0].getLinearDX(r5) * r12);
        r13[1] = this.mArcs[0].getLinearY(r5) + (r12 * this.mArcs[0].getLinearDY(r5));
        return;
    L10:
        r4.setPoint(r5);
        r13[0] = this.mArcs[0].getX() + (this.mArcs[0].getDX() * r12);
        r13[1] = this.mArcs[0].getY() + (r12 * this.mArcs[0].getDY());
        return;
    L13:
        if (r11 <= r3[r3.length - 1].mTime2) goto L26;
        double r6 = r3[r3.length - 1].mTime2;
        double r7 = r11 - r6;
        int r8 = r3.length - 1;
        Arc r9 = r3[r8];
        if (r9.mLinear == false) goto L18;
        r13[0] = r9.getLinearX(r6) + (this.mArcs[r8].getLinearDX(r6) * r7);
        r13[1] = this.mArcs[r8].getLinearY(r6) + (r7 * this.mArcs[r8].getLinearDY(r6));
        return;
    L18:
        r9.setPoint(r11);
        r13[0] = this.mArcs[r8].getX() + (this.mArcs[r8].getDX() * r7);
        r13[1] = this.mArcs[r8].getY() + (r7 * this.mArcs[r8].getDY());
        return;
    L26:
        int r10 = 0;
    L27:
        Arc[] r14 = this.mArcs;
        if (r10 >= r14.length) goto L38;
        Arc r15 = r14[r10];
        if (r11 <= r15.mTime2) goto L32;
        r10 = r10 + 1;
        goto L27
    L32:
        if (r15.mLinear == false) goto L35;
        r13[0] = r15.getLinearX(r11);
        r13[1] = this.mArcs[r10].getLinearY(r11);
        return;
    L35:
        r15.setPoint(r11);
        r13[0] = this.mArcs[r10].getX();
        r13[1] = this.mArcs[r10].getY();
        return;
    L38:
        return;
    L20:
        Arc[] r16 = this.mArcs;
        double r17 = r16[0].mTime1;
        if (r11 >= r17) goto L24;
        r11 = r17;
    L24:
        if (r11 <= r16[r16.length - 1].mTime2) goto L26;
        r11 = r16[r16.length - 1].mTime2;
        goto L26
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double r7, double[] r9) {
        Arc[] r3 = this.mArcs;
        double r4 = r3[0].mTime1;
        if (r7 >= r4) goto L6;
        r7 = r4;
    L8:
        int r5 = 0;
    L9:
        Arc[] r6 = this.mArcs;
        if (r5 >= r6.length) goto L20;
        Arc r8 = r6[r5];
        if (r7 <= r8.mTime2) goto L14;
        r5 = r5 + 1;
        goto L9
    L14:
        if (r8.mLinear == false) goto L17;
        r9[0] = r8.getLinearDX(r7);
        r9[1] = this.mArcs[r5].getLinearDY(r7);
        return;
    L17:
        r8.setPoint(r7);
        r9[0] = this.mArcs[r5].getDX();
        r9[1] = this.mArcs[r5].getDY();
        return;
    L20:
        return;
    L6:
        if (r7 <= r3[r3.length - 1].mTime2) goto L8;
        r7 = r3[r3.length - 1].mTime2;
        goto L8
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mTime;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double r6, int r8) {
        Arc[] r3 = this.mArcs;
        int r4 = 0;
        double r5 = r3[0].mTime1;
        if (r6 >= r5) goto L6;
        r6 = r5;
    L6:
        if (r6 <= r3[r3.length - 1].mTime2) goto L8;
        r6 = r3[r3.length - 1].mTime2;
    L8:
        Arc[] r7 = this.mArcs;
        if (r4 >= r7.length) goto L26;
        Arc r9 = r7[r4];
        if (r6 <= r9.mTime2) goto L13;
        r4 = r4 + 1;
        goto L8
    L13:
        if (r9.mLinear == false) goto L19;
        if (r8 != 0) goto L18;
        return r9.getLinearDX(r6);
    L18:
        return r9.getLinearDY(r6);
    L19:
        r9.setPoint(r6);
        if (r8 != 0) goto L24;
        return this.mArcs[r4].getDX();
    L24:
        return this.mArcs[r4].getDY();
    L26:
        return Double.NaN;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r11, float[] r13) {
        if (this.mExtrapolate == false) goto L20;
        Arc[] r3 = this.mArcs;
        Arc r4 = r3[0];
        double r5 = r4.mTime1;
        if (r11 >= r5) goto L13;
        double r12 = r11 - r5;
        if (r4.mLinear == false) goto L10;
        r13[0] = (float) (r4.getLinearX(r5) + (this.mArcs[0].getLinearDX(r5) * r12));
        r13[1] = (float) (this.mArcs[0].getLinearY(r5) + (r12 * this.mArcs[0].getLinearDY(r5)));
        return;
    L10:
        r4.setPoint(r5);
        r13[0] = (float) (this.mArcs[0].getX() + (this.mArcs[0].getDX() * r12));
        r13[1] = (float) (this.mArcs[0].getY() + (r12 * this.mArcs[0].getDY()));
        return;
    L13:
        if (r11 <= r3[r3.length - 1].mTime2) goto L26;
        double r6 = r3[r3.length - 1].mTime2;
        double r7 = r11 - r6;
        int r8 = r3.length - 1;
        Arc r9 = r3[r8];
        if (r9.mLinear == false) goto L18;
        r13[0] = (float) (r9.getLinearX(r6) + (this.mArcs[r8].getLinearDX(r6) * r7));
        r13[1] = (float) (this.mArcs[r8].getLinearY(r6) + (r7 * this.mArcs[r8].getLinearDY(r6)));
        return;
    L18:
        r9.setPoint(r11);
        r13[0] = (float) this.mArcs[r8].getX();
        r13[1] = (float) this.mArcs[r8].getY();
        return;
    L26:
        int r10 = 0;
    L27:
        Arc[] r14 = this.mArcs;
        if (r10 >= r14.length) goto L38;
        Arc r15 = r14[r10];
        if (r11 <= r15.mTime2) goto L32;
        r10 = r10 + 1;
        goto L27
    L32:
        if (r15.mLinear == false) goto L35;
        r13[0] = (float) r15.getLinearX(r11);
        r13[1] = (float) this.mArcs[r10].getLinearY(r11);
        return;
    L35:
        r15.setPoint(r11);
        r13[0] = (float) this.mArcs[r10].getX();
        r13[1] = (float) this.mArcs[r10].getY();
        return;
    L38:
        return;
    L20:
        Arc[] r16 = this.mArcs;
        double r17 = r16[0].mTime1;
        if (r11 >= r17) goto L24;
        r11 = r17;
        goto L26
    L24:
        if (r11 <= r16[r16.length - 1].mTime2) goto L26;
        r11 = r16[r16.length - 1].mTime2;
        goto L26
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getPos(double r8, int r10) {
        int r3 = 0;
        if (this.mExtrapolate == false) goto L27;
        Arc[] r4 = this.mArcs;
        Arc r5 = r4[0];
        double r6 = r5.mTime1;
        if (r8 >= r6) goto L20;
        double r9 = r8 - r6;
        if (r5.mLinear == false) goto L13;
        if (r10 != 0) goto L12;
        double r7 = r5.getLinearX(r6);
        double r11 = this.mArcs[0].getLinearDX(r6);
    L11:
        return r7 + (r9 * r11);
    L12:
        r7 = r5.getLinearY(r6);
        r11 = this.mArcs[0].getLinearDY(r6);
        goto L11
    L13:
        r5.setPoint(r6);
        if (r10 != 0) goto L18;
        double r12 = this.mArcs[0].getX();
        double r13 = this.mArcs[0].getDX();
    L17:
        return r12 + (r9 * r13);
    L18:
        r12 = this.mArcs[0].getY();
        r13 = this.mArcs[0].getDY();
        goto L17
    L20:
        if (r8 <= r4[r4.length - 1].mTime2) goto L33;
        double r14 = r4[r4.length - 1].mTime2;
        double r15 = r8 - r14;
        int r16 = r4.length - 1;
        if (r10 != 0) goto L26;
        double r17 = r4[r16].getLinearX(r14);
        double r18 = this.mArcs[r16].getLinearDX(r14);
    L25:
        return r17 + (r15 * r18);
    L26:
        r17 = r4[r16].getLinearY(r14);
        r18 = this.mArcs[r16].getLinearDY(r14);
    L33:
        Arc[] r19 = this.mArcs;
        if (r3 >= r19.length) goto L51;
        Arc r20 = r19[r3];
        if (r8 <= r20.mTime2) goto L38;
        r3 = r3 + 1;
        goto L33
    L38:
        if (r20.mLinear == false) goto L44;
        if (r10 != 0) goto L43;
        return r20.getLinearX(r8);
    L43:
        return r20.getLinearY(r8);
    L44:
        r20.setPoint(r8);
        if (r10 != 0) goto L49;
        return this.mArcs[r3].getX();
    L49:
        return this.mArcs[r3].getY();
    L51:
        return Double.NaN;
    L27:
        Arc[] r21 = this.mArcs;
        double r22 = r21[0].mTime1;
        if (r8 >= r22) goto L31;
        r8 = r22;
        goto L33
    L31:
        if (r8 <= r21[r21.length - 1].mTime2) goto L33;
        r8 = r21[r21.length - 1].mTime2;
        goto L33
    }
}
