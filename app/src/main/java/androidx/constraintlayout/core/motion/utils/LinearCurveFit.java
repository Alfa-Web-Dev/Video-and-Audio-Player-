package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class LinearCurveFit extends CurveFit {
    private static final String TAG = "LinearCurveFit";
    private boolean mExtrapolate;
    double[] mSlopeTemp;
    private double[] mT;
    private double mTotalLength;
    private double[][] mY;

    public LinearCurveFit(double[] r12, double[][] r13) {
        this.mTotalLength = Double.NaN;
        this.mExtrapolate = true;
        int r3 = r13[0].length;
        this.mSlopeTemp = new double[r3];
        this.mT = r12;
        this.mY = r13;
        if (r3 <= 2) goto L16;
        int r4 = 0;
        double r5 = 0.0d;
    L5:
        double r6 = r5;
        if (r4 >= r12.length) goto L11;
        double r9 = r13[r4][0];
        if (r4 <= 0) goto L10;
        Math.hypot(r9 - r5, r9 - r6);
    L10:
        r4 = r4 + 1;
        r5 = r9;
        goto L5
    L11:
        this.mTotalLength = 0.0d;
        return;
    }

    private double getLength2D(double r23) {
        if (Double.isNaN(this.mTotalLength) == false) goto L5;
        return 0.0d;
    L5:
        double[] r3 = this.mT;
        int r4 = r3.length;
        if (r23 > r3[0]) goto L8;
        return 0.0d;
    L8:
        int r5 = r4 - 1;
        if (r23 >= r3[r5]) goto L11;
        double r7 = 0.0d;
        double r9 = 0.0d;
        double r11 = 0.0d;
        int r6 = 0;
    L13:
        if (r6 >= r5) goto L25;
        double[] r13 = this.mY[r6];
        double r14 = r13[0];
        double r16 = r13[1];
        if (r6 <= 0) goto L17;
        r7 = r7 + Math.hypot(r14 - r9, r16 - r11);
    L17:
        double[] r10 = this.mT;
        double r12 = r10[r6];
        if (r23 == r12) goto L19;
        int r15 = r6 + 1;
        double r18 = r10[r15];
        if (r23 < r18) goto L22;
        r6 = r15;
        r9 = r14;
        r11 = r16;
        goto L13
    L22:
        double r8 = (r23 - r12) / (r18 - r12);
        double[][] r17 = this.mY;
        double[] r19 = r17[r6];
        double r20 = r19[0];
        double[] r21 = r17[r15];
        double r110 = r21[0];
        double r22 = 1.0d - r8;
        return r7 + Math.hypot(r16 - ((r19[1] * r22) + (r21[1] * r8)), r14 - ((r20 * r22) + (r110 * r8)));
    L19:
        return r7;
    L25:
        return 0.0d;
    L11:
        return this.mTotalLength;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r13, double[] r15) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = this.mY[0].length;
        if (this.mExtrapolate == false) goto L15;
        double r7 = r3[0];
        if (r13 > r7) goto L9;
        getSlope(r7, this.mSlopeTemp);
        int r8 = 0;
    L7:
        if (r8 >= r6) goto L37;
        r15[r8] = this.mY[0][r8] + ((r13 - this.mT[0]) * this.mSlopeTemp[r8]);
        r8 = r8 + 1;
        goto L7
    L37:
        return;
    L9:
        int r9 = r4 - 1;
        double r10 = r3[r9];
        if (r13 < r10) goto L23;
        getSlope(r10, this.mSlopeTemp);
    L12:
        if (r5 >= r6) goto L46;
        r15[r5] = this.mY[r9][r5] + ((r13 - this.mT[r9]) * this.mSlopeTemp[r5]);
        r5 = r5 + 1;
        goto L12
    L46:
        return;
    L23:
        int r11 = 0;
    L25:
        if (r11 >= (r4 - 1)) goto L47;
        if (r13 != this.mT[r11]) goto L31;
        int r12 = 0;
    L29:
        if (r12 >= r6) goto L31;
        r15[r12] = this.mY[r11][r12];
        r12 = r12 + 1;
    L31:
        double[] r14 = this.mT;
        int r16 = r11 + 1;
        double r17 = r14[r16];
        if (r13 < r17) goto L33;
        r11 = r16;
        goto L25
    L33:
        double r18 = r14[r11];
        double r19 = (r13 - r18) / (r17 - r18);
    L34:
        if (r5 >= r6) goto L48;
        double[][] r20 = this.mY;
        r15[r5] = (r20[r11][r5] * (1.0d - r19)) + (r20[r16][r5] * r19);
        r5 = r5 + 1;
        goto L34
    L48:
        return;
    L47:
        return;
    L15:
        if (r13 > r3[0]) goto L19;
        int r110 = 0;
    L17:
        if (r110 >= r6) goto L49;
        r15[r110] = this.mY[0][r110];
        r110 = r110 + 1;
        goto L17
    L49:
        return;
    L19:
        int r21 = r4 - 1;
        if (r13 < r3[r21]) goto L23;
    L21:
        if (r5 >= r6) goto L50;
        r15[r5] = this.mY[r21][r5];
        r5 = r5 + 1;
        goto L21
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double r13, double[] r15) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = this.mY[0].length;
        double r7 = r3[0];
        if (r13 > r7) goto L5;
    L4:
        r13 = r7;
    L8:
        int r8 = 0;
    L10:
        if (r8 >= (r4 - 1)) goto L17;
        double[] r9 = this.mT;
        int r10 = r8 + 1;
        double r11 = r9[r10];
        if (r13 <= r11) goto L13;
        r8 = r10;
        goto L10
    L13:
        double r12 = r11 - r9[r8];
    L14:
        if (r5 >= r6) goto L21;
        double[][] r14 = this.mY;
        r15[r5] = (r14[r10][r5] - r14[r8][r5]) / r12;
        r5 = r5 + 1;
        goto L14
    L21:
        return;
    L17:
        return;
    L5:
        r7 = r3[r4 - 1];
        if (r13 < r7) goto L8;
        goto L8
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mT;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double r8, int r10) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        double r6 = r3[0];
        if (r8 >= r6) goto L5;
    L4:
        r8 = r6;
    L9:
        if (r5 >= (r4 - 1)) goto L15;
        double[] r7 = this.mT;
        int r9 = r5 + 1;
        double r11 = r7[r9];
        if (r8 <= r11) goto L12;
        r5 = r9;
        goto L9
    L12:
        double r12 = r11 - r7[r5];
        double[][] r13 = this.mY;
        return (r13[r9][r10] - r13[r5][r10]) / r12;
    L15:
        return 0.0d;
    L5:
        r6 = r3[r4 - 1];
        if (r8 < r6) goto L9;
        goto L4
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r13, float[] r15) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = this.mY[0].length;
        if (this.mExtrapolate == false) goto L15;
        double r7 = r3[0];
        if (r13 > r7) goto L9;
        getSlope(r7, this.mSlopeTemp);
        int r8 = 0;
    L7:
        if (r8 >= r6) goto L37;
        r15[r8] = (float) (this.mY[0][r8] + ((r13 - this.mT[0]) * this.mSlopeTemp[r8]));
        r8 = r8 + 1;
        goto L7
    L37:
        return;
    L9:
        int r9 = r4 - 1;
        double r10 = r3[r9];
        if (r13 < r10) goto L23;
        getSlope(r10, this.mSlopeTemp);
    L12:
        if (r5 >= r6) goto L46;
        r15[r5] = (float) (this.mY[r9][r5] + ((r13 - this.mT[r9]) * this.mSlopeTemp[r5]));
        r5 = r5 + 1;
        goto L12
    L46:
        return;
    L23:
        int r11 = 0;
    L25:
        if (r11 >= (r4 - 1)) goto L47;
        if (r13 != this.mT[r11]) goto L31;
        int r12 = 0;
    L29:
        if (r12 >= r6) goto L31;
        r15[r12] = (float) this.mY[r11][r12];
        r12 = r12 + 1;
    L31:
        double[] r14 = this.mT;
        int r16 = r11 + 1;
        double r17 = r14[r16];
        if (r13 < r17) goto L33;
        r11 = r16;
        goto L25
    L33:
        double r18 = r14[r11];
        double r19 = (r13 - r18) / (r17 - r18);
    L34:
        if (r5 >= r6) goto L48;
        double[][] r20 = this.mY;
        r15[r5] = (float) ((r20[r11][r5] * (1.0d - r19)) + (r20[r16][r5] * r19));
        r5 = r5 + 1;
        goto L34
    L48:
        return;
    L47:
        return;
    L15:
        if (r13 > r3[0]) goto L19;
        int r110 = 0;
    L17:
        if (r110 >= r6) goto L49;
        r15[r110] = (float) this.mY[0][r110];
        r110 = r110 + 1;
        goto L17
    L49:
        return;
    L19:
        int r21 = r4 - 1;
        if (r13 < r3[r21]) goto L23;
    L21:
        if (r5 >= r6) goto L50;
        r15[r5] = (float) this.mY[r21][r5];
        r5 = r5 + 1;
        goto L21
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getPos(double r9, int r11) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        if (this.mExtrapolate == false) goto L13;
        double r6 = r3[0];
        if (r9 > r6) goto L9;
        double r7 = this.mY[0][r11];
        double r10 = r9 - r6;
        double r8 = getSlope(r6, r11);
    L8:
        return r7 + (r10 * r8);
    L9:
        int r12 = r4 - 1;
        double r13 = r3[r12];
        if (r9 < r13) goto L21;
        r7 = this.mY[r12][r11];
        r10 = r9 - r13;
        r8 = getSlope(r13, r11);
    L21:
        if (r5 >= (r4 - 1)) goto L31;
        double[] r14 = this.mT;
        double r15 = r14[r5];
        if (r9 == r15) goto L25;
        int r16 = r5 + 1;
        double r17 = r14[r16];
        if (r9 < r17) goto L28;
        r5 = r16;
        goto L21
    L28:
        double r18 = (r9 - r15) / (r17 - r15);
        double[][] r19 = this.mY;
        return (r19[r5][r11] * (1.0d - r18)) + (r19[r16][r11] * r18);
    L25:
        return this.mY[r5][r11];
    L31:
        return 0.0d;
    L13:
        if (r9 <= r3[0]) goto L15;
        int r20 = r4 - 1;
        if (r9 < r3[r20]) goto L21;
        return this.mY[r20][r11];
    L15:
        return this.mY[0][r11];
    }
}
