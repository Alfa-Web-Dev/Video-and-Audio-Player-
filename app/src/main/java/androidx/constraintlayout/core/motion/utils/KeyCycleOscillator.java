package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.MotionWidget;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyCycleOscillator {
    private static final String TAG = "KeyCycleOscillator";
    private CurveFit mCurveFit;
    private CycleOscillator mCycleOscillator;
    private String mType;
    public int mVariesBy;
    ArrayList<WavePoint> mWavePoints;
    private int mWaveShape;
    private String mWaveString;

    private static class CoreSpline extends KeyCycleOscillator {
        String mType;
        int mTypeId;

        CoreSpline(String r3) {
            this.mType = r3;
            this.mTypeId = TypedValues.CycleType.getId(r3);
        }

        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        public void setProperty(MotionWidget r3, float r4) {
            r3.setValue(this.mTypeId, get(r4));
        }
    }

    static class CycleOscillator {
        private static final String TAG = "CycleOscillator";
        static final int UNSET = -1;
        CurveFit mCurveFit;
        float[] mOffsetArr;
        private final int mOffst;
        Oscillator mOscillator;
        float mPathLength;
        float[] mPeriod;
        private final int mPhase;
        float[] mPhaseArr;
        double[] mPosition;
        float[] mScale;
        double[] mSplineSlopeCache;
        double[] mSplineValueCache;
        private final int mValue;
        float[] mValues;
        private final int mVariesBy;
        int mWaveShape;

        CycleOscillator(int r3, String r4, int r5, int r6) {
            Oscillator r7 = new Oscillator();
            this.mOscillator = r7;
            this.mOffst = 0;
            this.mPhase = 1;
            this.mValue = 2;
            this.mWaveShape = r3;
            this.mVariesBy = r5;
            r7.setType(r3, r4);
            this.mValues = new float[r6];
            this.mPosition = new double[r6];
            this.mPeriod = new float[r6];
            this.mOffsetArr = new float[r6];
            this.mPhaseArr = new float[r6];
            this.mScale = new float[r6];
        }

        public double getLastPhase() {
            return this.mSplineValueCache[1];
        }

        public double getSlope(float r14) {
            CurveFit r3 = this.mCurveFit;
            if (r3 == null) goto L5;
            double r4 = r14;
            r3.getSlope(r4, this.mSplineSlopeCache);
            this.mCurveFit.getPos(r4, this.mSplineValueCache);
        L6:
            double r5 = r14;
            double r11 = this.mOscillator.getValue(r5, this.mSplineValueCache[1]);
            double r6 = this.mOscillator.getSlope(r5, this.mSplineValueCache[1], this.mSplineSlopeCache[1]);
            double[] r15 = this.mSplineSlopeCache;
            return (r15[0] + (r11 * r15[2])) + (r6 * this.mSplineValueCache[2]);
        L5:
            double[] r7 = this.mSplineSlopeCache;
            r7[0] = 0.0d;
            r7[1] = 0.0d;
            r7[2] = 0.0d;
            goto L6
        }

        public double getValues(float r10) {
            CurveFit r3 = this.mCurveFit;
            if (r3 == null) goto L5;
            r3.getPos(r10, this.mSplineValueCache);
        L6:
            double[] r4 = this.mSplineValueCache;
            return r4[0] + (this.mOscillator.getValue(r10, r4[1]) * this.mSplineValueCache[2]);
        L5:
            double[] r5 = this.mSplineValueCache;
            r5[0] = this.mOffsetArr[0];
            r5[1] = this.mPhaseArr[0];
            r5[2] = this.mValues[0];
            goto L6
        }

        public void setPoint(int r6, int r7, float r8, float r9, float r10, float r11) {
            this.mPosition[r6] = ((double) r7) / 100.0d;
            this.mPeriod[r6] = r8;
            this.mOffsetArr[r6] = r9;
            this.mPhaseArr[r6] = r10;
            this.mValues[r6] = r11;
        }

        public void setup(float r10) {
            this.mPathLength = r10;
            double[][] r11 = (double[][]) Array.newInstance(Double.TYPE, new int[]{this.mPosition.length, 3});
            float[] r3 = this.mValues;
            this.mSplineValueCache = new double[r3.length + 2];
            this.mSplineSlopeCache = new double[r3.length + 2];
            if (this.mPosition[0] <= 0.0d) goto L5;
            this.mOscillator.addPoint(0.0d, this.mPeriod[0]);
        L5:
            double[] r4 = this.mPosition;
            int r5 = r4.length - 1;
            if (r4[r5] >= 1.0d) goto L8;
            this.mOscillator.addPoint(1.0d, this.mPeriod[r5]);
        L8:
            int r6 = 0;
        L10:
            if (r6 >= r11.length) goto L12;
            double[] r7 = r11[r6];
            r7[0] = this.mOffsetArr[r6];
            r7[1] = this.mPhaseArr[r6];
            r7[2] = this.mValues[r6];
            this.mOscillator.addPoint(this.mPosition[r6], this.mPeriod[r6]);
            r6 = r6 + 1;
            goto L10
        L12:
            this.mOscillator.normalize();
            double[] r8 = this.mPosition;
            if (r8.length <= 1) goto L16;
            this.mCurveFit = CurveFit.get(0, r8, r11);
            return;
        L16:
            this.mCurveFit = null;
        }
    }

    public static class PathRotateSet extends KeyCycleOscillator {
        String mType;
        int mTypeId;

        public PathRotateSet(String r3) {
            this.mType = r3;
            this.mTypeId = TypedValues.CycleType.getId(r3);
        }

        public void setPathRotate(MotionWidget r3, float r4, double r5, double r6) {
            r3.setRotationZ(get(r4) + ((float) Math.toDegrees(Math.atan2(r6, r5))));
        }

        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        public void setProperty(MotionWidget r3, float r4) {
            r3.setValue(this.mTypeId, get(r4));
        }
    }

    static class WavePoint {
        float mOffset;
        float mPeriod;
        float mPhase;
        int mPosition;
        float mValue;

        WavePoint(int r3, float r4, float r5, float r6, float r7) {
            this.mPosition = r3;
            this.mValue = r7;
            this.mOffset = r5;
            this.mPeriod = r4;
            this.mPhase = r6;
        }
    }

    public KeyCycleOscillator() {
        this.mWaveShape = 0;
        this.mWaveString = null;
        this.mVariesBy = 0;
        this.mWavePoints = new ArrayList();
    }

    public static KeyCycleOscillator makeWidgetCycle(String r3) {
        if (r3.equals("pathRotate") == false) goto L7;
        return new PathRotateSet(r3);
    L7:
        return new CoreSpline(r3);
    }

    public float get(float r3) {
        return (float) this.mCycleOscillator.getValues(r3);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public float getSlope(float r3) {
        return (float) this.mCycleOscillator.getSlope(r3);
    }

    protected void setCustom(Object r3) {
    }

    public void setPoint(int r8, int r9, String r10, int r11, float r12, float r13, float r14, float r15, Object r16) {
        this.mWavePoints.add(new WavePoint(r8, r12, r13, r14, r15));
        if (r11 == (-1)) goto L5;
        this.mVariesBy = r11;
    L5:
        this.mWaveShape = r9;
        setCustom(r16);
        this.mWaveString = r10;
    }

    public void setProperty(MotionWidget r3, float r4) {
    }

    public void setType(String r3) {
        this.mType = r3;
    }

    public void setup(float r18) {
        int r3 = this.mWavePoints.size();
        if (r3 != 0) goto L5;
        return;
    L5:
        Collections.sort(this.mWavePoints, new AnonymousClass1(this));
        double[] r4 = new double[r3];
        double[][] r5 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, 3});
        this.mCycleOscillator = new CycleOscillator(this.mWaveShape, this.mWaveString, this.mVariesBy, r3);
        Iterator<WavePoint> r6 = this.mWavePoints.iterator();
        int r8 = 0;
    L7:
        if (r6.hasNext() == false) goto L9;
        WavePoint r7 = r6.next();
        float r10 = r7.mPeriod;
        r4[r8] = ((double) r10) * 0.01d;
        double[] r9 = r5[r8];
        float r13 = r7.mValue;
        r9[0] = r13;
        float r11 = r7.mOffset;
        r9[1] = r11;
        float r12 = r7.mPhase;
        r9[2] = r12;
        this.mCycleOscillator.setPoint(r8, r7.mPosition, r10, r11, r12, r13);
        r8 = r8 + 1;
        goto L7
    L9:
        this.mCycleOscillator.setup(r18);
        this.mCurveFit = CurveFit.get(0, r4, r5);
    }

    public String toString() {
        String r3 = this.mType;
        DecimalFormat r4 = new DecimalFormat("##.##");
        Iterator<WavePoint> r5 = this.mWavePoints.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        WavePoint r6 = r5.next();
        r3 = r3 + "[" + r6.mPosition + " , " + r4.format(r6.mValue) + "] ";
        goto L4
    L6:
        return r3;
    }

    public boolean variesByPath() {
        if (this.mVariesBy != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public void setPoint(int r8, int r9, String r10, int r11, float r12, float r13, float r14, float r15) {
        this.mWavePoints.add(new WavePoint(r8, r12, r13, r14, r15));
        if (r11 == (-1)) goto L5;
        this.mVariesBy = r11;
    L5:
        this.mWaveShape = r9;
        this.mWaveString = r10;
    }
}
