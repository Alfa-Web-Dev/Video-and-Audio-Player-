package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public abstract class TimeCycleSplineSet {
    protected static final int CURVE_OFFSET = 2;
    protected static final int CURVE_PERIOD = 1;
    protected static final int CURVE_VALUE = 0;
    private static final String TAG = "SplineSet";
    protected static float sVal2PI = 6.2831855f;
    protected float[] mCache;
    protected boolean mContinue;
    protected int mCount;
    protected CurveFit mCurveFit;
    protected float mLastCycle;
    protected long mLastTime;
    protected int[] mTimePoints;
    protected String mType;
    protected float[][] mValues;
    protected int mWaveShape;

    public static class CustomSet extends TimeCycleSplineSet {
        String mAttributeName;
        KeyFrameArray.CustomArray mConstraintAttributeList;
        float[] mCustomCache;
        float[] mTempValues;
        KeyFrameArray.FloatArray mWaveProperties;

        public CustomSet(String r3, KeyFrameArray.CustomArray r4) {
            this.mWaveProperties = new KeyFrameArray.FloatArray();
            this.mAttributeName = r3.split(",")[1];
            this.mConstraintAttributeList = r4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setPoint(int r3, float r4, float r5, int r6, float r7) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public boolean setProperty(MotionWidget r17, float r18, long r19, KeyCache r21) {
            this.mCurveFit.getPos(r18, this.mTempValues);
            float[] r4 = this.mTempValues;
            float r5 = r4[r4.length - 2];
            float r6 = r4[r4.length - 1];
            long r8 = r19 - this.mLastTime;
            if (Float.isNaN(this.mLastCycle) == false) goto L7;
            float r7 = r21.getFloatValue(r17, this.mAttributeName, 0);
            this.mLastCycle = r7;
            if (Float.isNaN(r7) == false) goto L7;
            this.mLastCycle = 0.0f;
        L7:
            float r9 = (float) ((((double) this.mLastCycle) + ((r8 * 1.0E-9d) * ((double) r5))) % 1.0d);
            this.mLastCycle = r9;
            this.mLastTime = r19;
            float r3 = calcWave(r9);
            this.mContinue = false;
            int r10 = 0;
        L8:
            float[] r11 = this.mCustomCache;
            if (r10 >= r11.length) goto L15;
            boolean r12 = this.mContinue;
            float r13 = this.mTempValues[r10];
            if (r13 == 0.0d) goto L13;
            boolean r14 = true;
        L14:
            this.mContinue = r12 | r14;
            r11[r10] = (r13 * r3) + r6;
            r10 = r10 + 1;
            goto L8
        L13:
            r14 = false;
            goto L14
        L15:
            r17.setInterpolatedValue(this.mConstraintAttributeList.valueAt(0), this.mCustomCache);
            if (r5 == 0.0f) goto L19;
            this.mContinue = true;
        L19:
            return this.mContinue;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setup(int r15) {
            int r3 = this.mConstraintAttributeList.size();
            int r4 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] r5 = new double[r3];
            int r6 = r4 + 2;
            this.mTempValues = new float[r6];
            this.mCustomCache = new float[r4];
            double[][] r7 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, r6});
            int r8 = 0;
        L3:
            if (r8 >= r3) goto L9;
            int r9 = this.mConstraintAttributeList.keyAt(r8);
            CustomAttribute r10 = this.mConstraintAttributeList.valueAt(r8);
            float[] r11 = this.mWaveProperties.valueAt(r8);
            r5[r8] = ((double) r9) * 0.01d;
            r10.getValuesToInterpolate(this.mTempValues);
            int r12 = 0;
        L5:
            float[] r13 = this.mTempValues;
            if (r12 >= r13.length) goto L8;
            r7[r8][r12] = r13[r12];
            r12 = r12 + 1;
            goto L5
        L8:
            double[] r14 = r7[r8];
            r14[r4] = r11[0];
            r14[r4 + 1] = r11[1];
            r8 = r8 + 1;
            goto L3
        L9:
            this.mCurveFit = CurveFit.get(r15, r5, r7);
        }

        public void setPoint(int r3, CustomAttribute r4, float r5, int r6, float r7) {
            this.mConstraintAttributeList.append(r3, r4);
            this.mWaveProperties.append(r3, new float[]{r5, r7});
            this.mWaveShape = Math.max(this.mWaveShape, r6);
        }
    }

    public static class CustomVarSet extends TimeCycleSplineSet {
        String mAttributeName;
        KeyFrameArray.CustomVar mConstraintAttributeList;
        float[] mCustomCache;
        float[] mTempValues;
        KeyFrameArray.FloatArray mWaveProperties;

        public CustomVarSet(String r3, KeyFrameArray.CustomVar r4) {
            this.mWaveProperties = new KeyFrameArray.FloatArray();
            this.mAttributeName = r3.split(",")[1];
            this.mConstraintAttributeList = r4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setPoint(int r3, float r4, float r5, int r6, float r7) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public boolean setProperty(MotionWidget r17, float r18, long r19, KeyCache r21) {
            this.mCurveFit.getPos(r18, this.mTempValues);
            float[] r4 = this.mTempValues;
            float r5 = r4[r4.length - 2];
            float r6 = r4[r4.length - 1];
            long r8 = r19 - this.mLastTime;
            if (Float.isNaN(this.mLastCycle) == false) goto L7;
            float r7 = r21.getFloatValue(r17, this.mAttributeName, 0);
            this.mLastCycle = r7;
            if (Float.isNaN(r7) == false) goto L7;
            this.mLastCycle = 0.0f;
        L7:
            float r9 = (float) ((((double) this.mLastCycle) + ((r8 * 1.0E-9d) * ((double) r5))) % 1.0d);
            this.mLastCycle = r9;
            this.mLastTime = r19;
            float r3 = calcWave(r9);
            this.mContinue = false;
            int r10 = 0;
        L8:
            float[] r11 = this.mCustomCache;
            if (r10 >= r11.length) goto L15;
            boolean r12 = this.mContinue;
            float r13 = this.mTempValues[r10];
            if (r13 == 0.0d) goto L13;
            boolean r14 = true;
        L14:
            this.mContinue = r12 | r14;
            r11[r10] = (r13 * r3) + r6;
            r10 = r10 + 1;
            goto L8
        L13:
            r14 = false;
            goto L14
        L15:
            this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(r17, this.mCustomCache);
            if (r5 == 0.0f) goto L19;
            this.mContinue = true;
        L19:
            return this.mContinue;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setup(int r15) {
            int r3 = this.mConstraintAttributeList.size();
            int r4 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] r5 = new double[r3];
            int r6 = r4 + 2;
            this.mTempValues = new float[r6];
            this.mCustomCache = new float[r4];
            double[][] r7 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, r6});
            int r8 = 0;
        L3:
            if (r8 >= r3) goto L9;
            int r9 = this.mConstraintAttributeList.keyAt(r8);
            CustomVariable r10 = this.mConstraintAttributeList.valueAt(r8);
            float[] r11 = this.mWaveProperties.valueAt(r8);
            r5[r8] = ((double) r9) * 0.01d;
            r10.getValuesToInterpolate(this.mTempValues);
            int r12 = 0;
        L5:
            float[] r13 = this.mTempValues;
            if (r12 >= r13.length) goto L8;
            r7[r8][r12] = r13[r12];
            r12 = r12 + 1;
            goto L5
        L8:
            double[] r14 = r7[r8];
            r14[r4] = r11[0];
            r14[r4 + 1] = r11[1];
            r8 = r8 + 1;
            goto L3
        L9:
            this.mCurveFit = CurveFit.get(r15, r5, r7);
        }

        public void setPoint(int r3, CustomVariable r4, float r5, int r6, float r7) {
            this.mConstraintAttributeList.append(r3, r4);
            this.mWaveProperties.append(r3, new float[]{r5, r7});
            this.mWaveShape = Math.max(this.mWaveShape, r6);
        }
    }

    protected static class Sort {
        protected Sort() {
        }

        static void doubleQuickSort(int[] r7, float[][] r8, int r9, int r10) {
            int[] r3 = new int[r7.length + 10];
            r3[0] = r10;
            r3[1] = r9;
            int r11 = 2;
        L3:
            if (r11 <= 0) goto L8;
            int r4 = r3[r11 - 1];
            int r5 = r11 - 2;
            int r6 = r3[r5];
            if (r4 < r6) goto L6;
            r11 = r5;
            goto L3
        L6:
            int r12 = partition(r7, r8, r4, r6);
            r3[r5] = r12 - 1;
            r3[r11 - 1] = r4;
            int r13 = r11 + 1;
            r3[r11] = r6;
            r11 = r11 + 2;
            r3[r13] = r12 + 1;
            goto L3
        }

        private static int partition(int[] r3, float[][] r4, int r5, int r6) {
            int r7 = r3[r6];
            int r8 = r5;
        L3:
            if (r5 >= r6) goto L8;
            if (r3[r5] > r7) goto L7;
            swap(r3, r4, r8, r5);
            r8 = r8 + 1;
        L7:
            r5 = r5 + 1;
            goto L3
        L8:
            swap(r3, r4, r8, r6);
            return r8;
        }

        private static void swap(int[] r3, float[][] r4, int r5, int r6) {
            int r7 = r3[r5];
            r3[r5] = r3[r6];
            r3[r6] = r7;
            float[] r8 = r4[r5];
            r4[r5] = r4[r6];
            r4[r6] = r8;
        }
    }

    static {
    }

    public TimeCycleSplineSet() {
        this.mWaveShape = 0;
        this.mTimePoints = new int[10];
        this.mValues = (float[][]) Array.newInstance(Float.TYPE, new int[]{10, 3});
        this.mCache = new float[3];
        this.mContinue = false;
        this.mLastCycle = Float.NaN;
    }

    protected float calcWave(float r4) {
        switch(this.mWaveShape) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        float r5 = 1.0f - Math.abs(((r4 * 4.0f) % 4.0f) - 2.0f);
        float r6 = r5 * r5;
    L8:
        return 1.0f - r6;
    L11:
        r6 = ((r4 * 2.0f) + 1.0f) % 2.0f;
        goto L8
    L14:
        r6 = Math.abs(r4);
        goto L8
    L5:
        return (float) Math.sin(r4 * sVal2PI);
    L10:
        return (float) Math.cos(r4 * sVal2PI);
    L13:
        return (((r4 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
    L16:
        return Math.signum(r4 * sVal2PI);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public void setPoint(int r3, float r4, float r5, int r6, float r7) {
        int[] r8 = this.mTimePoints;
        int r9 = this.mCount;
        r8[r9] = r3;
        float[] r10 = this.mValues[r9];
        r10[0] = r4;
        r10[1] = r5;
        r10[2] = r7;
        this.mWaveShape = Math.max(this.mWaveShape, r6);
        this.mCount++;
    }

    protected void setStartTime(long r3) {
        this.mLastTime = r3;
    }

    public void setType(String r3) {
        this.mType = r3;
    }

    public void setup(int r12) {
        int r3 = this.mCount;
        if (r3 != 0) goto L6;
        System.err.println("Error no points added to " + this.mType);
        return;
    L6:
        Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, r3 - 1);
        int r4 = 1;
        int r5 = 0;
    L7:
        int[] r6 = this.mTimePoints;
        if (r4 >= r6.length) goto L13;
        if (r6[r4] == r6[r4 - 1]) goto L12;
        r5 = r5 + 1;
    L12:
        r4 = r4 + 1;
        goto L7
    L13:
        if (r5 != 0) goto L15;
        r5 = 1;
    L15:
        double[] r7 = new double[r5];
        double[][] r8 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r5, 3});
        int r9 = 0;
        int r10 = 0;
    L17:
        if (r9 >= this.mCount) goto L24;
        if (r9 <= 0) goto L22;
        int[] r11 = this.mTimePoints;
        if (r11[r9] != r11[r9 - 1]) goto L22;
    L23:
        r9 = r9 + 1;
    L22:
        r7[r10] = ((double) this.mTimePoints[r9]) * 0.01d;
        double[] r13 = r8[r10];
        float[] r14 = this.mValues[r9];
        r13[0] = r14[0];
        r13[1] = r14[1];
        r13[2] = r14[2];
        r10 = r10 + 1;
        goto L23
    L24:
        this.mCurveFit = CurveFit.get(r12, r7, r8);
    }

    public String toString() {
        String r3 = this.mType;
        DecimalFormat r4 = new DecimalFormat("##.##");
        int r5 = 0;
    L4:
        if (r5 >= this.mCount) goto L6;
        r3 = r3 + "[" + this.mTimePoints[r5] + " , " + r4.format(this.mValues[r5]) + "] ";
        r5 = r5 + 1;
        goto L4
    L6:
        return r3;
    }
}
