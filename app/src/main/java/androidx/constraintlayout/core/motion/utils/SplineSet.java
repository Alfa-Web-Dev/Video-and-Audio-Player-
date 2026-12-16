package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.state.WidgetFrame;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class SplineSet {
    private static final String TAG = "SplineSet";
    private int mCount;
    protected CurveFit mCurveFit;
    protected int[] mTimePoints;
    private String mType;
    protected float[] mValues;

    private static class CoreSpline extends SplineSet {
        long mStart;
        String mType;

        CoreSpline(String r3, long r4) {
            this.mType = r3;
            this.mStart = r4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setProperty(TypedValues r3, float r4) {
            r3.setValue(r3.getId(this.mType), get(r4));
        }
    }

    public static class CustomSet extends SplineSet {
        String mAttributeName;
        KeyFrameArray.CustomArray mConstraintAttributeList;
        float[] mTempValues;

        public CustomSet(String r3, KeyFrameArray.CustomArray r4) {
            this.mAttributeName = r3.split(",")[1];
            this.mConstraintAttributeList = r4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setPoint(int r3, float r4) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void setProperty(WidgetFrame r4, float r5) {
            this.mCurveFit.getPos(r5, this.mTempValues);
            r4.setCustomValue(this.mConstraintAttributeList.valueAt(0), this.mTempValues);
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setup(int r12) {
            int r3 = this.mConstraintAttributeList.size();
            int r4 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] r5 = new double[r3];
            this.mTempValues = new float[r4];
            double[][] r6 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, r4});
            int r7 = 0;
        L3:
            if (r7 >= r3) goto L9;
            int r8 = this.mConstraintAttributeList.keyAt(r7);
            CustomAttribute r9 = this.mConstraintAttributeList.valueAt(r7);
            r5[r7] = ((double) r8) * 0.01d;
            r9.getValuesToInterpolate(this.mTempValues);
            int r10 = 0;
        L5:
            float[] r11 = this.mTempValues;
            if (r10 >= r11.length) goto L8;
            r6[r7][r10] = r11[r10];
            r10 = r10 + 1;
            goto L5
        L8:
            r7 = r7 + 1;
            goto L3
        L9:
            this.mCurveFit = CurveFit.get(r12, r5, r6);
        }

        public void setPoint(int r3, CustomAttribute r4) {
            this.mConstraintAttributeList.append(r3, r4);
        }
    }

    public static class CustomSpline extends SplineSet {
        String mAttributeName;
        KeyFrameArray.CustomVar mConstraintAttributeList;
        float[] mTempValues;

        public CustomSpline(String r3, KeyFrameArray.CustomVar r4) {
            this.mAttributeName = r3.split(",")[1];
            this.mConstraintAttributeList = r4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setPoint(int r3, float r4) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setProperty(TypedValues r3, float r4) {
            setProperty((MotionWidget) r3, r4);
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setup(int r12) {
            int r3 = this.mConstraintAttributeList.size();
            int r4 = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] r5 = new double[r3];
            this.mTempValues = new float[r4];
            double[][] r6 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, r4});
            int r7 = 0;
        L3:
            if (r7 >= r3) goto L9;
            int r8 = this.mConstraintAttributeList.keyAt(r7);
            CustomVariable r9 = this.mConstraintAttributeList.valueAt(r7);
            r5[r7] = ((double) r8) * 0.01d;
            r9.getValuesToInterpolate(this.mTempValues);
            int r10 = 0;
        L5:
            float[] r11 = this.mTempValues;
            if (r10 >= r11.length) goto L8;
            r6[r7][r10] = r11[r10];
            r10 = r10 + 1;
            goto L5
        L8:
            r7 = r7 + 1;
            goto L3
        L9:
            this.mCurveFit = CurveFit.get(r12, r5, r6);
        }

        public void setPoint(int r3, CustomVariable r4) {
            this.mConstraintAttributeList.append(r3, r4);
        }

        public void setProperty(MotionWidget r4, float r5) {
            this.mCurveFit.getPos(r5, this.mTempValues);
            this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(r4, this.mTempValues);
        }
    }

    private static class Sort {
        private Sort() {
        }

        static void doubleQuickSort(int[] r7, float[] r8, int r9, int r10) {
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

        private static int partition(int[] r3, float[] r4, int r5, int r6) {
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

        private static void swap(int[] r3, float[] r4, int r5, int r6) {
            int r7 = r3[r5];
            r3[r5] = r3[r6];
            r3[r6] = r7;
            float r8 = r4[r5];
            r4[r5] = r4[r6];
            r4[r6] = r8;
        }
    }

    public SplineSet() {
        this.mTimePoints = new int[10];
        this.mValues = new float[10];
    }

    public static SplineSet makeCustomSpline(String r3, KeyFrameArray.CustomArray r4) {
        return new CustomSet(r3, r4);
    }

    public static SplineSet makeCustomSplineSet(String r3, KeyFrameArray.CustomVar r4) {
        return new CustomSpline(r3, r4);
    }

    public static SplineSet makeSpline(String r3, long r4) {
        return new CoreSpline(r3, r4);
    }

    public float get(float r4) {
        return (float) this.mCurveFit.getPos(r4, 0);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public float getSlope(float r4) {
        return (float) this.mCurveFit.getSlope(r4, 0);
    }

    public void setPoint(int r4, float r5) {
        int[] r3 = this.mTimePoints;
        if (r3.length >= (this.mCount + 1)) goto L5;
        this.mTimePoints = Arrays.copyOf(r3, r3.length * 2);
        float[] r6 = this.mValues;
        this.mValues = Arrays.copyOf(r6, r6.length * 2);
    L5:
        int[] r7 = this.mTimePoints;
        int r8 = this.mCount;
        r7[r8] = r4;
        this.mValues[r8] = r5;
        this.mCount = r8 + 1;
    }

    public void setProperty(TypedValues r3, float r4) {
        r3.setValue(TypedValues.AttributesType.getId(this.mType), get(r4));
    }

    public void setType(String r3) {
        this.mType = r3;
    }

    public void setup(int r10) {
        int r3 = this.mCount;
        if (r3 != 0) goto L5;
        return;
    L5:
        Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, r3 - 1);
        int r4 = 1;
        int r5 = 1;
    L7:
        if (r4 >= this.mCount) goto L12;
        int[] r6 = this.mTimePoints;
        if (r6[r4 - 1] == r6[r4]) goto L11;
        r5 = r5 + 1;
    L11:
        r4 = r4 + 1;
        goto L7
    L12:
        double[] r7 = new double[r5];
        double[][] r8 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r5, 1});
        int r9 = 0;
        int r11 = 0;
    L14:
        if (r9 >= this.mCount) goto L21;
        if (r9 <= 0) goto L19;
        int[] r12 = this.mTimePoints;
        if (r12[r9] != r12[r9 - 1]) goto L19;
    L20:
        r9 = r9 + 1;
    L19:
        r7[r11] = ((double) this.mTimePoints[r9]) * 0.01d;
        r8[r11][0] = this.mValues[r9];
        r11 = r11 + 1;
        goto L20
    L21:
        this.mCurveFit = CurveFit.get(r10, r7, r8);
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
