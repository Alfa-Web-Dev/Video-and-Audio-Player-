package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public abstract class CurveFit {
    public static final int CONSTANT = 2;
    public static final int LINEAR = 1;
    public static final int SPLINE = 0;

    static class Constant extends CurveFit {
        double mTime;
        double[] mValue;

        Constant(double r3, double[] r4) {
            this.mTime = r3;
            this.mValue = r4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        public void getPos(double r3, double[] r4) {
            double[] r5 = this.mValue;
            System.arraycopy(r5, 0, r4, 0, r5.length);
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        public double getSlope(double r3, int r4) {
            return 0.0d;
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        public double[] getTimePoints() {
            return new double[]{this.mTime};
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        public void getPos(double r3, float[] r5) {
            int r4 = 0;
        L3:
            double[] r6 = this.mValue;
            if (r4 >= r6.length) goto L6;
            r5[r4] = (float) r6[r4];
            r4 = r4 + 1;
            goto L3
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        public void getSlope(double r3, double[] r5) {
            int r4 = 0;
        L4:
            if (r4 >= this.mValue.length) goto L6;
            r5[r4] = 0.0d;
            r4 = r4 + 1;
            goto L4
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        public double getPos(double r3, int r4) {
            return this.mValue[r4];
        }
    }

    public CurveFit() {
    }

    public static CurveFit get(int r3, double[] r4, double[][] r5) {
        if (r4.length != 1) goto L5;
        r3 = 2;
    L5:
        if (r3 == 0) goto L12;
        if (r3 == 2) goto L10;
        return new LinearCurveFit(r4, r5);
    L10:
        return new Constant(r4[0], r5[0]);
    L12:
        return new MonotonicCurveFit(r4, r5);
    }

    public static CurveFit getArc(int[] r3, double[] r4, double[][] r5) {
        return new ArcCurveFit(r3, r4, r5);
    }

    public abstract double getPos(double r3, int r4);

    public abstract void getPos(double r3, double[] r4);

    public abstract void getPos(double r3, float[] r4);

    public abstract double getSlope(double r3, int r4);

    public abstract void getSlope(double r3, double[] r4);

    public abstract double[] getTimePoints();
}
