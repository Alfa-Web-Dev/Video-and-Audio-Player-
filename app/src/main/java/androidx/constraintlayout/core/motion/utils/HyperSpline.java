package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public class HyperSpline {
    double[][] mCtl;
    Cubic[][] mCurve;
    double[] mCurveLength;
    int mDimensionality;
    int mPoints;
    double mTotalLength;

    public static class Cubic {
        double mA;
        double mB;
        double mC;
        double mD;

        public Cubic(double r3, double r4, double r5, double r7) {
            this.mA = r3;
            this.mB = r4;
            this.mC = r5;
            this.mD = r7;
        }

        public double eval(double r5) {
            return (((((this.mD * r5) + this.mC) * r5) + this.mB) * r5) + this.mA;
        }

        public double vel(double r7) {
            return ((((this.mD * 3.0d) * r7) + (this.mC * 2.0d)) * r7) + this.mB;
        }
    }

    public HyperSpline(double[][] r3) {
        setup(r3);
    }

    static Cubic[] calcNaturalCubic(int r23, double[] r24) {
        double[] r3 = new double[r23];
        double[] r4 = new double[r23];
        double[] r5 = new double[r23];
        int r6 = r23 - 1;
        int r7 = 0;
        r3[0] = 0.5d;
        int r8 = 1;
        int r9 = 1;
    L4:
        if (r9 >= r6) goto L6;
        r3[r9] = 1.0d / (4.0d - r3[r9 - 1]);
        r9 = r9 + 1;
        goto L4
    L6:
        int r10 = r23 - 2;
        r3[r6] = 1.0d / (2.0d - r3[r10]);
        r4[0] = ((r24[1] - r24[0]) * 3.0d) * r3[0];
    L7:
        if (r8 >= r6) goto L9;
        int r11 = r8 + 1;
        int r14 = r8 - 1;
        r4[r8] = (((r24[r11] - r24[r14]) * 3.0d) - r4[r14]) * r3[r8];
        r8 = r11;
        goto L7
    L9:
        double r12 = (((r24[r6] - r24[r10]) * 3.0d) - r4[r10]) * r3[r6];
        r4[r6] = r12;
        r5[r6] = r12;
    L10:
        if (r10 < 0) goto L12;
        r5[r10] = r4[r10] - (r3[r10] * r5[r10 + 1]);
        r10 = r10 - 1;
        goto L10
    L12:
        Cubic[] r13 = new Cubic[r6];
    L13:
        if (r7 >= r6) goto L15;
        double r15 = r24[r7];
        double r17 = r5[r7];
        int r16 = r7 + 1;
        double r18 = r24[r16];
        double r21 = r5[r16];
        r13[r7] = new Cubic((float) r15, r17, (((r18 - r15) * 3.0d) - (r17 * 2.0d)) - r21, (((r15 - r18) * 2.0d) + r17) + r21);
        r7 = r16;
        goto L13
    L15:
        return r13;
    }

    public double approxLength(Cubic[] r18) {
        int r3 = r18.length;
        double[] r4 = new double[r3];
        double r5 = 0.0d;
        double r6 = 0.0d;
        double r7 = 0.0d;
    L3:
        int r12 = 0;
        if (r6 >= 1.0d) goto L12;
        double r9 = 0.0d;
    L6:
        if (r12 >= r3) goto L9;
        double r13 = r4[r12];
        double r15 = r18[r12].eval(r6);
        r4[r12] = r15;
        double r14 = r13 - r15;
        r9 = r9 + (r14 * r14);
        r12 = r12 + 1;
        goto L6
    L9:
        if (r6 <= 0.0d) goto L11;
        r7 = r7 + Math.sqrt(r9);
    L11:
        r6 = r6 + 0.1d;
    L12:
        if (r12 >= r3) goto L15;
        double r8 = r4[r12];
        double r16 = r18[r12].eval(1.0d);
        r4[r12] = r16;
        double r10 = r8 - r16;
        r5 = r5 + (r10 * r10);
        r12 = r12 + 1;
        goto L12
    L15:
        return r7 + Math.sqrt(r5);
    }

    public void getPos(double r7, double[] r9) {
        double r8 = r7 * this.mTotalLength;
        int r3 = 0;
        int r4 = 0;
    L3:
        double[] r5 = this.mCurveLength;
        if (r4 >= (r5.length - 1)) goto L9;
        double r6 = r5[r4];
        if (r6 >= r8) goto L9;
        r8 = r8 - r6;
        r4 = r4 + 1;
    L9:
        if (r3 >= r9.length) goto L11;
        r9[r3] = this.mCurve[r3][r4].eval(r8 / this.mCurveLength[r4]);
        r3 = r3 + 1;
        goto L9
    }

    public void getVelocity(double r7, double[] r9) {
        double r8 = r7 * this.mTotalLength;
        int r3 = 0;
        int r4 = 0;
    L3:
        double[] r5 = this.mCurveLength;
        if (r4 >= (r5.length - 1)) goto L9;
        double r6 = r5[r4];
        if (r6 >= r8) goto L9;
        r8 = r8 - r6;
        r4 = r4 + 1;
    L9:
        if (r3 >= r9.length) goto L11;
        r9[r3] = this.mCurve[r3][r4].vel(r8 / this.mCurveLength[r4]);
        r3 = r3 + 1;
        goto L9
    }

    public void setup(double[][] r9) {
        int r3 = r9[0].length;
        this.mDimensionality = r3;
        int r4 = r9.length;
        this.mPoints = r4;
        this.mCtl = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, r4});
        this.mCurve = new Cubic[this.mDimensionality][];
        int r5 = 0;
    L4:
        if (r5 >= this.mDimensionality) goto L10;
        int r6 = 0;
    L7:
        if (r6 >= this.mPoints) goto L9;
        this.mCtl[r5][r6] = r9[r6][r5];
        r6 = r6 + 1;
        goto L7
    L9:
        r5 = r5 + 1;
        goto L4
    L10:
        int r10 = 0;
    L11:
        int r7 = this.mDimensionality;
        if (r10 >= r7) goto L14;
        Cubic[][] r8 = this.mCurve;
        double[] r11 = this.mCtl[r10];
        r8[r10] = calcNaturalCubic(r11.length, r11);
        r10 = r10 + 1;
        goto L11
    L14:
        this.mCurveLength = new double[this.mPoints - 1];
        this.mTotalLength = 0.0d;
        Cubic[] r12 = new Cubic[r7];
        int r13 = 0;
    L16:
        if (r13 >= this.mCurveLength.length) goto L22;
        int r14 = 0;
    L19:
        if (r14 >= this.mDimensionality) goto L21;
        r12[r14] = this.mCurve[r14][r13];
        r14 = r14 + 1;
        goto L19
    L21:
        double r15 = this.mTotalLength;
        double[] r16 = this.mCurveLength;
        double r17 = approxLength(r12);
        r16[r13] = r17;
        this.mTotalLength = r15 + r17;
        r13 = r13 + 1;
        goto L16
    }

    public HyperSpline() {
    }

    public void getPos(double r7, float[] r9) {
        double r8 = r7 * this.mTotalLength;
        int r3 = 0;
        int r4 = 0;
    L3:
        double[] r5 = this.mCurveLength;
        if (r4 >= (r5.length - 1)) goto L9;
        double r6 = r5[r4];
        if (r6 >= r8) goto L9;
        r8 = r8 - r6;
        r4 = r4 + 1;
    L9:
        if (r3 >= r9.length) goto L11;
        r9[r3] = (float) this.mCurve[r3][r4].eval(r8 / this.mCurveLength[r4]);
        r3 = r3 + 1;
        goto L9
    }

    public double getPos(double r6, int r8) {
        double r7 = r6 * this.mTotalLength;
        int r3 = 0;
    L3:
        double[] r4 = this.mCurveLength;
        if (r3 >= (r4.length - 1)) goto L9;
        double r5 = r4[r3];
        if (r5 >= r7) goto L9;
        r7 = r7 - r5;
        r3 = r3 + 1;
    L9:
        return this.mCurve[r8][r3].eval(r7 / r4[r3]);
    }
}
