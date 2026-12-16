package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class MonotonicCurveFit extends CurveFit {
    private static final String TAG = "MonotonicCurveFit";
    private boolean mExtrapolate;
    double[] mSlopeTemp;
    private double[] mT;
    private double[][] mTangent;
    private double[][] mY;

    public MonotonicCurveFit(double[] r22, double[][] r23) {
        this.mExtrapolate = true;
        int r4 = r22.length;
        int r6 = r23[0].length;
        this.mSlopeTemp = new double[r6];
        int r7 = r4 - 1;
        Class r10 = Double.TYPE;
        double[][] r9 = (double[][]) Array.newInstance(r10, new int[]{r7, r6});
        double[][] r3 = (double[][]) Array.newInstance(r10, new int[]{r4, r6});
        int r11 = 0;
    L3:
        if (r11 >= r6) goto L12;
        int r12 = 0;
    L5:
        if (r12 >= r7) goto L11;
        int r13 = r12 + 1;
        double r14 = r22[r13] - r22[r12];
        double[] r15 = r9[r12];
        double r17 = (r23[r13][r11] - r23[r12][r11]) / r14;
        r15[r11] = r17;
        if (r12 != 0) goto L9;
        r3[r12][r11] = r17;
    L10:
        r12 = r13;
        goto L5
    L9:
        r3[r12][r11] = (r9[r12 - 1][r11] + r17) * 0.5d;
        goto L10
    L11:
        r3[r7][r11] = r9[r4 - 2][r11];
        r11 = r11 + 1;
        goto L3
    L12:
        int r5 = 0;
    L13:
        if (r5 >= r7) goto L24;
        int r8 = 0;
    L15:
        if (r8 >= r6) goto L23;
        double r16 = r9[r5][r8];
        if (r16 != 0.0d) goto L19;
        r3[r5][r8] = 0.0d;
        r3[r5 + 1][r8] = 0.0d;
    L22:
        r8 = r8 + 1;
        goto L15
    L19:
        double r18 = r3[r5][r8] / r16;
        int r19 = r5 + 1;
        double r110 = r3[r19][r8] / r16;
        double r111 = Math.hypot(r18, r110);
        if (r111 <= 9.0d) goto L22;
        double r112 = 3.0d / r111;
        double[] r113 = r3[r5];
        double[] r114 = r9[r5];
        r113[r8] = (r18 * r112) * r114[r8];
        r3[r19][r8] = (r112 * r110) * r114[r8];
        goto L22
    L23:
        r5 = r5 + 1;
        goto L13
    L24:
        this.mT = r22;
        this.mY = r23;
        this.mTangent = r3;
    }

    public static MonotonicCurveFit buildWave(String r8) {
        double[] r3 = new double[r8.length() / 2];
        int r4 = r8.indexOf(40) + 1;
        int r5 = r8.indexOf(44, r4);
        int r6 = 0;
    L4:
        if (r5 == (-1)) goto L6;
        r3[r6] = Double.parseDouble(r8.substring(r4, r5).trim());
        r4 = r5 + 1;
        r5 = r8.indexOf(44, r4);
        r6 = r6 + 1;
        goto L4
    L6:
        String r9 = r8.substring(r4, r8.indexOf(41, r4)).trim();
        r3[r6] = Double.parseDouble(r9);
        return buildWave(Arrays.copyOf(r3, r6 + 1));
    }

    private static double diff(double r10, double r12, double r14, double r16, double r18, double r20) {
        double r3 = r12 * r12;
        double r6 = r12 * 6.0d;
        double r4 = (((((-6.0d) * r3) * r16) + (r6 * r16)) + ((6.0d * r3) * r14)) - (r6 * r14);
        double r15 = 3.0d * r10;
        return ((((r4 + ((r15 * r20) * r3)) + ((r15 * r18) * r3)) - (((2.0d * r10) * r20) * r12)) - (((4.0d * r10) * r18) * r12)) + (r10 * r18);
    }

    private static double interpolate(double r12, double r14, double r16, double r18, double r20, double r22) {
        double r3 = r14 * r14;
        double r4 = r3 * r14;
        double r6 = 3.0d * r3;
        double r5 = ((((((-2.0d) * r4) * r18) + (r6 * r18)) + ((r4 * 2.0d) * r16)) - (r6 * r16)) + r16;
        double r7 = r12 * r22;
        double r8 = r5 + (r7 * r4);
        double r10 = r12 * r20;
        return (((r8 + (r4 * r10)) - (r7 * r3)) - (((r12 * 2.0d) * r20) * r3)) + (r10 * r14);
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r24, double[] r26) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = this.mY[0].length;
        if (this.mExtrapolate == false) goto L15;
        double r7 = r3[0];
        if (r24 > r7) goto L9;
        getSlope(r7, this.mSlopeTemp);
        int r8 = 0;
    L7:
        if (r8 >= r6) goto L37;
        r26[r8] = this.mY[0][r8] + ((r24 - this.mT[0]) * this.mSlopeTemp[r8]);
        r8 = r8 + 1;
        goto L7
    L37:
        return;
    L9:
        int r9 = r4 - 1;
        double r10 = r3[r9];
        if (r24 < r10) goto L23;
        getSlope(r10, this.mSlopeTemp);
    L12:
        if (r5 >= r6) goto L46;
        r26[r5] = this.mY[r9][r5] + ((r24 - this.mT[r9]) * this.mSlopeTemp[r5]);
        r5 = r5 + 1;
        goto L12
    L46:
        return;
    L23:
        int r11 = 0;
    L25:
        if (r11 >= (r4 - 1)) goto L47;
        if (r24 != this.mT[r11]) goto L31;
        int r12 = 0;
    L29:
        if (r12 >= r6) goto L31;
        r26[r12] = this.mY[r11][r12];
        r12 = r12 + 1;
    L31:
        double[] r13 = this.mT;
        int r14 = r11 + 1;
        double r15 = r13[r14];
        if (r24 < r15) goto L33;
        r11 = r14;
        goto L25
    L33:
        double r16 = r13[r11];
        double r17 = r15 - r16;
        double r18 = (r24 - r16) / r17;
    L34:
        if (r5 >= r6) goto L48;
        double[][] r19 = this.mY;
        double r110 = r19[r11][r5];
        double r111 = r19[r14][r5];
        double[][] r20 = this.mTangent;
        r26[r5] = interpolate(r17, r18, r110, r111, r20[r11][r5], r20[r14][r5]);
        r5 = r5 + 1;
        goto L34
    L48:
        return;
    L47:
        return;
    L15:
        if (r24 > r3[0]) goto L19;
        int r21 = 0;
    L17:
        if (r21 >= r6) goto L49;
        r26[r21] = this.mY[0][r21];
        r21 = r21 + 1;
        goto L17
    L49:
        return;
    L19:
        int r22 = r4 - 1;
        if (r24 < r3[r22]) goto L23;
    L21:
        if (r5 >= r6) goto L50;
        r26[r5] = this.mY[r22][r5];
        r5 = r5 + 1;
        goto L21
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double r26, double[] r28) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = this.mY[0].length;
        double r7 = r3[0];
        if (r26 <= r7) goto L9;
        r7 = r3[r4 - 1];
        if (r26 >= r7) goto L9;
        r7 = r26;
    L9:
        int r8 = 0;
    L11:
        if (r8 >= (r4 - 1)) goto L18;
        double[] r9 = this.mT;
        int r10 = r8 + 1;
        double r11 = r9[r10];
        if (r7 <= r11) goto L14;
        r8 = r10;
        goto L11
    L14:
        double r12 = r9[r8];
        double r13 = r11 - r12;
        double r15 = (r7 - r12) / r13;
    L15:
        if (r5 >= r6) goto L22;
        double[][] r14 = this.mY;
        double r17 = r14[r8][r5];
        double r19 = r14[r10][r5];
        double[][] r16 = this.mTangent;
        r28[r5] = diff(r13, r15, r17, r19, r16[r8][r5], r16[r10][r5]) / r13;
        r5 = r5 + 1;
        goto L15
    L22:
        return;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mT;
    }

    private static MonotonicCurveFit buildWave(double[] r18) {
        int r3 = (r18.length * 3) - 2;
        int r4 = r18.length - 1;
        double r5 = 1.0d / ((double) r4);
        double[][] r6 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, 1});
        double[] r7 = new double[r3];
        int r9 = 0;
    L4:
        if (r9 >= r18.length) goto L10;
        double r10 = r18[r9];
        int r12 = r9 + r4;
        r6[r12][0] = r10;
        double r13 = ((double) r9) * r5;
        r7[r12] = r13;
        if (r9 <= 0) goto L8;
        int r14 = (r4 * 2) + r9;
        r6[r14][0] = r10 + 1.0d;
        r7[r14] = r13 + 1.0d;
        int r15 = r9 - 1;
        r6[r15][0] = (r10 - 1.0d) - r5;
        r7[r15] = (r13 - 1.0d) - r5;
    L8:
        r9 = r9 + 1;
        goto L4
    L10:
        return new MonotonicCurveFit(r7, r6);
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double r24, int r26) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        double r6 = r3[0];
        if (r24 < r6) goto L10;
        r6 = r3[r4 - 1];
        if (r24 >= r6) goto L10;
        r6 = r24;
    L10:
        if (r5 >= (r4 - 1)) goto L16;
        double[] r7 = this.mT;
        int r8 = r5 + 1;
        double r9 = r7[r8];
        if (r6 <= r9) goto L13;
        r5 = r8;
        goto L10
    L13:
        double r10 = r7[r5];
        double r11 = r9 - r10;
        double[][] r12 = this.mY;
        double r15 = r12[r5][r26];
        double r17 = r12[r8][r26];
        double[][] r13 = this.mTangent;
        return diff(r11, (r6 - r10) / r11, r15, r17, r13[r5][r26], r13[r8][r26]) / r11;
    L16:
        return 0.0d;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double r24, float[] r26) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        int r6 = this.mY[0].length;
        if (this.mExtrapolate == false) goto L15;
        double r7 = r3[0];
        if (r24 > r7) goto L9;
        getSlope(r7, this.mSlopeTemp);
        int r8 = 0;
    L7:
        if (r8 >= r6) goto L37;
        r26[r8] = (float) (this.mY[0][r8] + ((r24 - this.mT[0]) * this.mSlopeTemp[r8]));
        r8 = r8 + 1;
        goto L7
    L37:
        return;
    L9:
        int r9 = r4 - 1;
        double r10 = r3[r9];
        if (r24 < r10) goto L23;
        getSlope(r10, this.mSlopeTemp);
    L12:
        if (r5 >= r6) goto L46;
        r26[r5] = (float) (this.mY[r9][r5] + ((r24 - this.mT[r9]) * this.mSlopeTemp[r5]));
        r5 = r5 + 1;
        goto L12
    L46:
        return;
    L23:
        int r11 = 0;
    L25:
        if (r11 >= (r4 - 1)) goto L47;
        if (r24 != this.mT[r11]) goto L31;
        int r12 = 0;
    L29:
        if (r12 >= r6) goto L31;
        r26[r12] = (float) this.mY[r11][r12];
        r12 = r12 + 1;
    L31:
        double[] r13 = this.mT;
        int r14 = r11 + 1;
        double r15 = r13[r14];
        if (r24 < r15) goto L33;
        r11 = r14;
        goto L25
    L33:
        double r16 = r13[r11];
        double r17 = r15 - r16;
        double r18 = (r24 - r16) / r17;
    L34:
        if (r5 >= r6) goto L48;
        double[][] r19 = this.mY;
        double r110 = r19[r11][r5];
        double r111 = r19[r14][r5];
        double[][] r20 = this.mTangent;
        r26[r5] = (float) interpolate(r17, r18, r110, r111, r20[r11][r5], r20[r14][r5]);
        r5 = r5 + 1;
        goto L34
    L48:
        return;
    L47:
        return;
    L15:
        if (r24 > r3[0]) goto L19;
        int r21 = 0;
    L17:
        if (r21 >= r6) goto L49;
        r26[r21] = (float) this.mY[0][r21];
        r21 = r21 + 1;
        goto L17
    L49:
        return;
    L19:
        int r22 = r4 - 1;
        if (r24 < r3[r22]) goto L23;
    L21:
        if (r5 >= r6) goto L50;
        r26[r5] = (float) this.mY[r22][r5];
        r5 = r5 + 1;
        goto L21
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getPos(double r23, int r25) {
        double[] r3 = this.mT;
        int r4 = r3.length;
        int r5 = 0;
        if (this.mExtrapolate == false) goto L13;
        double r6 = r3[0];
        if (r23 > r6) goto L9;
        double r7 = this.mY[0][r25];
        double r8 = r23 - r6;
        double r9 = getSlope(r6, r25);
    L8:
        return r7 + (r8 * r9);
    L9:
        int r10 = r4 - 1;
        double r11 = r3[r10];
        if (r23 < r11) goto L21;
        r7 = this.mY[r10][r25];
        r8 = r23 - r11;
        r9 = getSlope(r11, r25);
    L21:
        if (r5 >= (r4 - 1)) goto L31;
        double[] r12 = this.mT;
        double r13 = r12[r5];
        if (r23 == r13) goto L25;
        int r14 = r5 + 1;
        double r15 = r12[r14];
        if (r23 < r15) goto L28;
        r5 = r14;
        goto L21
    L28:
        double r16 = r15 - r13;
        double r17 = (r23 - r13) / r16;
        double[][] r18 = this.mY;
        double r19 = r18[r5][r25];
        double r110 = r18[r14][r25];
        double[][] r20 = this.mTangent;
        return interpolate(r16, r17, r19, r110, r20[r5][r25], r20[r14][r25]);
    L25:
        return this.mY[r5][r25];
    L31:
        return 0.0d;
    L13:
        if (r23 <= r3[0]) goto L15;
        int r21 = r4 - 1;
        if (r23 < r3[r21]) goto L21;
        return this.mY[r21][r25];
    L15:
        return this.mY[0][r25];
    }
}
