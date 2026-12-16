package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.motion.widget.Key;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewSpline extends SplineSet {
    private static final String TAG = "ViewSpline";

    static class AlphaSet extends ViewSpline {
        AlphaSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setAlpha(get(r4));
        }
    }

    public static class CustomSet extends ViewSpline {
        String mAttributeName;
        SparseArray<ConstraintAttribute> mConstraintAttributeList;
        float[] mTempValues;

        public CustomSet(String r3, SparseArray<ConstraintAttribute> r4) {
            this.mAttributeName = r3.split(",")[1];
            this.mConstraintAttributeList = r4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setPoint(int r3, float r4) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r4, float r5) {
            this.mCurveFit.getPos(r5, this.mTempValues);
            CustomSupport.setInterpolatedValue(this.mConstraintAttributeList.valueAt(0), r4, this.mTempValues);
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
            ConstraintAttribute r9 = this.mConstraintAttributeList.valueAt(r7);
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

        public void setPoint(int r3, ConstraintAttribute r4) {
            this.mConstraintAttributeList.append(r3, r4);
        }
    }

    static class ElevationSet extends ViewSpline {
        ElevationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setElevation(get(r4));
        }
    }

    public static class PathRotate extends ViewSpline {
        public PathRotate() {
        }

        public void setPathRotate(View r3, float r4, double r5, double r6) {
            r3.setRotation(get(r4) + ((float) Math.toDegrees(Math.atan2(r6, r5))));
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
        }
    }

    static class PivotXset extends ViewSpline {
        PivotXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setPivotX(get(r4));
        }
    }

    static class PivotYset extends ViewSpline {
        PivotYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setPivotY(get(r4));
        }
    }

    static class ProgressSet extends ViewSpline {
        boolean mNoMethod;

        ProgressSet() {
            this.mNoMethod = false;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r6, float r7) {
            if ((r6 instanceof MotionLayout) == false) goto L7;
            ((MotionLayout) r6).setProgress(get(r7));
            return;
        L7:
            if (this.mNoMethod == true) goto L28;
            Method r3 = r6.getClass().getMethod("setProgress", new Class[]{Float.TYPE});     // Catch: NoSuchMethodException -> L11
        L12:
            if (r3 == null) goto L26;
            r3.invoke(r6, new Object[]{Float.valueOf(get(r7))});     // Catch: InvocationTargetException -> L15 IllegalAccessException -> L17
        L29:
            return;
        L17:
            e = move-exception;
            Log.e(ViewSpline.TAG, "unable to setProgress", e);
            return;
        L15:
            e = move-exception;
            Log.e(ViewSpline.TAG, "unable to setProgress", e);
            return;
        L26:
            return;
        L11:
            this.mNoMethod = true;
            r3 = null;
            goto L12
        }
    }

    static class RotationSet extends ViewSpline {
        RotationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setRotation(get(r4));
        }
    }

    static class RotationXset extends ViewSpline {
        RotationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setRotationX(get(r4));
        }
    }

    static class RotationYset extends ViewSpline {
        RotationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setRotationY(get(r4));
        }
    }

    static class ScaleXset extends ViewSpline {
        ScaleXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setScaleX(get(r4));
        }
    }

    static class ScaleYset extends ViewSpline {
        ScaleYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setScaleY(get(r4));
        }
    }

    static class TranslationXset extends ViewSpline {
        TranslationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setTranslationX(get(r4));
        }
    }

    static class TranslationYset extends ViewSpline {
        TranslationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setTranslationY(get(r4));
        }
    }

    static class TranslationZset extends ViewSpline {
        TranslationZset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        public void setProperty(View r3, float r4) {
            r3.setTranslationZ(get(r4));
        }
    }

    public ViewSpline() {
    }

    public static ViewSpline makeCustomSpline(String r3, SparseArray<ConstraintAttribute> r4) {
        return new CustomSet(r3, r4);
    }

    public static ViewSpline makeSpline(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1249320806: goto L66;
            case -1249320805: goto L62;
            case -1225497657: goto L58;
            case -1225497656: goto L54;
            case -1225497655: goto L50;
            case -1001078227: goto L46;
            case -908189618: goto L42;
            case -908189617: goto L38;
            case -797520672: goto L34;
            case -760884510: goto L30;
            case -760884509: goto L26;
            case -40300674: goto L22;
            case -4379043: goto L18;
            case 37232917: goto L14;
            case 92909918: goto L10;
            case 156108012: goto L6;
            default: goto L69;
        };
    L69:
        switch(r4) {
            case 0: goto L103;
            case 1: goto L101;
            case 2: goto L99;
            case 3: goto L97;
            case 4: goto L95;
            case 5: goto L93;
            case 6: goto L91;
            case 7: goto L89;
            case 8: goto L87;
            case 9: goto L85;
            case 10: goto L83;
            case 11: goto L81;
            case 12: goto L79;
            case 13: goto L77;
            case 14: goto L75;
            case 15: goto L73;
            default: goto L70;
        };
    L70:
        return null;
    L73:
        return new AlphaSet();
    L75:
        return new AlphaSet();
    L77:
        return new PathRotate();
    L79:
        return new ElevationSet();
    L81:
        return new RotationSet();
    L83:
        return new PivotYset();
    L85:
        return new PivotXset();
    L87:
        return new AlphaSet();
    L89:
        return new ScaleYset();
    L91:
        return new ScaleXset();
    L93:
        return new ProgressSet();
    L95:
        return new TranslationZset();
    L97:
        return new TranslationYset();
    L99:
        return new TranslationXset();
    L101:
        return new RotationYset();
    L103:
        return new RotationXset();
    L6:
        if (r3.equals("waveOffset") == false) goto L69;
        r4 = 15;
        goto L69
    L10:
        if (r3.equals("alpha") == false) goto L69;
        r4 = 14;
        goto L69
    L14:
        if (r3.equals("transitionPathRotate") == false) goto L69;
        r4 = 13;
        goto L69
    L18:
        if (r3.equals("elevation") == false) goto L69;
        r4 = 12;
        goto L69
    L22:
        if (r3.equals(Key.ROTATION) == false) goto L69;
        r4 = 11;
        goto L69
    L26:
        if (r3.equals(Key.PIVOT_Y) == false) goto L69;
        r4 = 10;
        goto L69
    L30:
        if (r3.equals(Key.PIVOT_X) == false) goto L69;
        r4 = 9;
        goto L69
    L34:
        if (r3.equals(Key.WAVE_VARIES_BY) == false) goto L69;
        r4 = 8;
        goto L69
    L38:
        if (r3.equals("scaleY") == false) goto L69;
        r4 = 7;
        goto L69
    L42:
        if (r3.equals("scaleX") == false) goto L69;
        r4 = 6;
        goto L69
    L46:
        if (r3.equals("progress") == false) goto L69;
        r4 = 5;
        goto L69
    L50:
        if (r3.equals("translationZ") == false) goto L69;
        r4 = 4;
        goto L69
    L54:
        if (r3.equals("translationY") == false) goto L69;
        r4 = 3;
        goto L69
    L58:
        if (r3.equals("translationX") == false) goto L69;
        r4 = 2;
        goto L69
    L62:
        if (r3.equals("rotationY") == false) goto L69;
        r4 = 1;
        goto L69
    L66:
        if (r3.equals("rotationX") == false) goto L69;
        r4 = 0;
        goto L69
    }

    public abstract void setProperty(View r3, float r4);
}
