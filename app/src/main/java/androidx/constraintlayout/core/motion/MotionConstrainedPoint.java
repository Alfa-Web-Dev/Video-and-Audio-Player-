package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.Rect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.Utils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {
    static final int CARTESIAN = 2;
    public static final boolean DEBUG = false;
    static final int PERPENDICULAR = 1;
    public static final String TAG = "MotionPaths";
    static String[] sNames;
    private float mAlpha;
    private int mAnimateRelativeTo;
    private boolean mApplyElevation;
    LinkedHashMap<String, CustomVariable> mCustomVariable;
    private int mDrawPath;
    private float mElevation;
    private float mHeight;
    private Easing mKeyFrameEasing;
    int mMode;
    private float mPathRotate;
    private float mPivotX;
    private float mPivotY;
    private float mPosition;
    private float mProgress;
    private float mRotation;
    private float mRotationX;
    private float mScaleX;
    private float mScaleY;
    double[] mTempDelta;
    double[] mTempValue;
    private float mTranslationX;
    private float mTranslationY;
    private float mTranslationZ;
    int mVisibility;
    int mVisibilityMode;
    private float mWidth;
    private float mX;
    private float mY;
    public float rotationY;

    static {
        sNames = new String[]{"position", "x", "y", "width", "height", "pathRotate"};
    }

    MotionConstrainedPoint() {
        this.mAlpha = 1.0f;
        this.mVisibilityMode = 0;
        this.mApplyElevation = false;
        this.mElevation = 0.0f;
        this.mRotation = 0.0f;
        this.mRotationX = 0.0f;
        this.rotationY = 0.0f;
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.mPivotX = Float.NaN;
        this.mPivotY = Float.NaN;
        this.mTranslationX = 0.0f;
        this.mTranslationY = 0.0f;
        this.mTranslationZ = 0.0f;
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mAnimateRelativeTo = -1;
        this.mCustomVariable = new LinkedHashMap();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    private boolean diff(float r4, float r5) {
        if (Float.isNaN(r4) == true) goto L12;
        if (Float.isNaN(r5) == true) goto L12;
        if (Math.abs(r4 - r5) <= 1.0E-6f) goto L10;
        return true;
    L10:
        return false;
    L12:
        if (Float.isNaN(r4) == Float.isNaN(r5)) goto L14;
        return true;
    L14:
        return false;
    }

    public void addValues(HashMap<String, SplineSet> r8, int r9) {
        Iterator<String> r3 = r8.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L136;
        String r4 = r3.next();
        SplineSet r5 = r8.get(r4);
        r4.getClass();
        byte r6 = -1;
        switch(r4.hashCode()) {
            case -1249320806: goto L57;
            case -1249320805: goto L53;
            case -1249320804: goto L49;
            case -1225497657: goto L45;
            case -1225497656: goto L41;
            case -1225497655: goto L37;
            case -1001078227: goto L33;
            case -987906986: goto L29;
            case -987906985: goto L25;
            case -908189618: goto L21;
            case -908189617: goto L17;
            case 92909918: goto L13;
            case 803192288: goto L9;
            default: goto L60;
        };
    L60:
        float r7 = 1.0f;
        float r10 = 0.0f;
        switch(r6) {
            case 0: goto L132;
            case 1: goto L127;
            case 2: goto L122;
            case 3: goto L117;
            case 4: goto L112;
            case 5: goto L107;
            case 6: goto L102;
            case 7: goto L97;
            case 8: goto L92;
            case 9: goto L87;
            case 10: goto L82;
            case 11: goto L77;
            case 12: goto L72;
            default: goto L63;
        };
    L72:
        if (Float.isNaN(this.mPathRotate) == true) goto L75;
        r10 = this.mPathRotate;
    L75:
        r5.setPoint(r9, r10);
        goto L4
    L77:
        if (Float.isNaN(this.mAlpha) == true) goto L80;
        r7 = this.mAlpha;
    L80:
        r5.setPoint(r9, r7);
        goto L4
    L82:
        if (Float.isNaN(this.mScaleY) == true) goto L85;
        r7 = this.mScaleY;
    L85:
        r5.setPoint(r9, r7);
        goto L4
    L87:
        if (Float.isNaN(this.mScaleX) == true) goto L90;
        r7 = this.mScaleX;
    L90:
        r5.setPoint(r9, r7);
        goto L4
    L92:
        if (Float.isNaN(this.mPivotY) == true) goto L95;
        r10 = this.mPivotY;
    L95:
        r5.setPoint(r9, r10);
        goto L4
    L97:
        if (Float.isNaN(this.mPivotX) == true) goto L100;
        r10 = this.mPivotX;
    L100:
        r5.setPoint(r9, r10);
        goto L4
    L102:
        if (Float.isNaN(this.mProgress) == true) goto L105;
        r10 = this.mProgress;
    L105:
        r5.setPoint(r9, r10);
        goto L4
    L107:
        if (Float.isNaN(this.mTranslationZ) == true) goto L110;
        r10 = this.mTranslationZ;
    L110:
        r5.setPoint(r9, r10);
        goto L4
    L112:
        if (Float.isNaN(this.mTranslationY) == true) goto L115;
        r10 = this.mTranslationY;
    L115:
        r5.setPoint(r9, r10);
        goto L4
    L117:
        if (Float.isNaN(this.mTranslationX) == true) goto L120;
        r10 = this.mTranslationX;
    L120:
        r5.setPoint(r9, r10);
        goto L4
    L122:
        if (Float.isNaN(this.mRotation) == true) goto L125;
        r10 = this.mRotation;
    L125:
        r5.setPoint(r9, r10);
        goto L4
    L127:
        if (Float.isNaN(this.rotationY) == true) goto L130;
        r10 = this.rotationY;
    L130:
        r5.setPoint(r9, r10);
        goto L4
    L132:
        if (Float.isNaN(this.mRotationX) == true) goto L135;
        r10 = this.mRotationX;
    L135:
        r5.setPoint(r9, r10);
        goto L4
    L63:
        if (r4.startsWith("CUSTOM") == true) goto L64;
        Utils.loge("MotionPaths", "UNKNOWN spline " + r4);
        goto L4
    L64:
        String r11 = r4.split(",")[1];
        if (this.mCustomVariable.containsKey(r11) == false) goto L4;
        CustomVariable r12 = this.mCustomVariable.get(r11);
        if ((r5 instanceof SplineSet.CustomSpline) == true) goto L68;
        Utils.loge("MotionPaths", r4 + " ViewSpline not a CustomSet frame = " + r9 + ", value" + r12.getValueToInterpolate() + r5);
        goto L4
    L68:
        ((SplineSet.CustomSpline) r5).setPoint(r9, r12);
        goto L4
    L9:
        if (r4.equals("pathRotate") == false) goto L60;
        r6 = 12;
        goto L60
    L13:
        if (r4.equals("alpha") == false) goto L60;
        r6 = 11;
        goto L60
    L17:
        if (r4.equals("scaleY") == false) goto L60;
        r6 = 10;
        goto L60
    L21:
        if (r4.equals("scaleX") == false) goto L60;
        r6 = 9;
        goto L60
    L25:
        if (r4.equals("pivotY") == false) goto L60;
        r6 = 8;
        goto L60
    L29:
        if (r4.equals("pivotX") == false) goto L60;
        r6 = 7;
        goto L60
    L33:
        if (r4.equals("progress") == false) goto L60;
        r6 = 6;
        goto L60
    L37:
        if (r4.equals("translationZ") == false) goto L60;
        r6 = 5;
        goto L60
    L41:
        if (r4.equals("translationY") == false) goto L60;
        r6 = 4;
        goto L60
    L45:
        if (r4.equals("translationX") == false) goto L60;
        r6 = 3;
        goto L60
    L49:
        if (r4.equals("rotationZ") == false) goto L60;
        r6 = 2;
        goto L60
    L53:
        if (r4.equals("rotationY") == false) goto L60;
        r6 = 1;
        goto L60
    L57:
        if (r4.equals("rotationX") == false) goto L60;
        r6 = 0;
        goto L60
    }

    public void applyParameters(MotionWidget r5) {
        this.mVisibility = r5.getVisibility();
        if (r5.getVisibility() == 4) goto L5;
        float r3 = 0.0f;
    L6:
        this.mAlpha = r3;
        this.mApplyElevation = false;
        this.mRotation = r5.getRotationZ();
        this.mRotationX = r5.getRotationX();
        this.rotationY = r5.getRotationY();
        this.mScaleX = r5.getScaleX();
        this.mScaleY = r5.getScaleY();
        this.mPivotX = r5.getPivotX();
        this.mPivotY = r5.getPivotY();
        this.mTranslationX = r5.getTranslationX();
        this.mTranslationY = r5.getTranslationY();
        this.mTranslationZ = r5.getTranslationZ();
        Iterator<String> r4 = r5.getCustomAttributeNames().iterator();
    L8:
        if (r4.hasNext() == false) goto L14;
        String r6 = r4.next();
        CustomVariable r7 = r5.getCustomAttribute(r6);
        if (r7 == null) goto L8;
        if (r7.isContinuous() == false) goto L8;
        this.mCustomVariable.put(r6, r7);
        goto L8
    L14:
        return;
    L5:
        r3 = r5.getAlpha();
        goto L6
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MotionConstrainedPoint r3) {
        return compareTo2(r3);
    }

    void different(MotionConstrainedPoint r6, HashSet<String> r7) {
        if (diff(this.mAlpha, r6.mAlpha) == false) goto L6;
        r7.add("alpha");
    L6:
        if (diff(this.mElevation, r6.mElevation) == false) goto L8;
        r7.add("translationZ");
    L8:
        int r3 = this.mVisibility;
        int r4 = r6.mVisibility;
        if (r3 == r4) goto L17;
        if (this.mVisibilityMode != 0) goto L17;
        if (r3 == 4) goto L15;
        if (r4 != 4) goto L17;
    L15:
        r7.add("alpha");
    L17:
        if (diff(this.mRotation, r6.mRotation) == false) goto L20;
        r7.add("rotationZ");
    L20:
        if (Float.isNaN(this.mPathRotate) == true) goto L22;
    L23:
        r7.add("pathRotate");
    L25:
        if (Float.isNaN(this.mProgress) == true) goto L27;
    L28:
        r7.add("progress");
    L30:
        if (diff(this.mRotationX, r6.mRotationX) == false) goto L33;
        r7.add("rotationX");
    L33:
        if (diff(this.rotationY, r6.rotationY) == false) goto L36;
        r7.add("rotationY");
    L36:
        if (diff(this.mPivotX, r6.mPivotX) == false) goto L39;
        r7.add("pivotX");
    L39:
        if (diff(this.mPivotY, r6.mPivotY) == false) goto L42;
        r7.add("pivotY");
    L42:
        if (diff(this.mScaleX, r6.mScaleX) == false) goto L45;
        r7.add("scaleX");
    L45:
        if (diff(this.mScaleY, r6.mScaleY) == false) goto L48;
        r7.add("scaleY");
    L48:
        if (diff(this.mTranslationX, r6.mTranslationX) == false) goto L51;
        r7.add("translationX");
    L51:
        if (diff(this.mTranslationY, r6.mTranslationY) == false) goto L54;
        r7.add("translationY");
    L54:
        if (diff(this.mTranslationZ, r6.mTranslationZ) == false) goto L57;
        r7.add("translationZ");
    L57:
        if (diff(this.mElevation, r6.mElevation) == false) goto L60;
        r7.add("elevation");
        return;
    L60:
        return;
    L27:
        if (Float.isNaN(r6.mProgress) == true) goto L30;
    L22:
        if (Float.isNaN(r6.mPathRotate) == true) goto L25;
        goto L23
    }

    void fillStandard(double[] r23, int[] r24) {
        int r21 = 0;
        float[] r3 = {this.mPosition, this.mX, this.mY, this.mWidth, this.mHeight, this.mAlpha, this.mElevation, this.mRotation, this.mRotationX, this.rotationY, this.mScaleX, this.mScaleY, this.mPivotX, this.mPivotY, this.mTranslationX, this.mTranslationY, this.mTranslationZ, this.mPathRotate};
        int r4 = 0;
    L4:
        if (r4 >= r24.length) goto L9;
        int r5 = r24[r4];
        if (r5 >= 18) goto L8;
        r23[r21] = r3[r5];
        r21 = r21 + 1;
    L8:
        r4 = r4 + 1;
        goto L4
    }

    int getCustomData(String r6, double[] r7, int r8) {
        CustomVariable r9 = this.mCustomVariable.get(r6);
        if (r9.numberOfInterpolatedValues() != 1) goto L6;
        r7[r8] = r9.getValueToInterpolate();
        return 1;
    L6:
        int r3 = r9.numberOfInterpolatedValues();
        float[] r4 = new float[r3];
        r9.getValuesToInterpolate(r4);
        int r10 = 0;
    L7:
        if (r10 >= r3) goto L9;
        r7[r8] = r4[r10];
        r10 = r10 + 1;
        r8 = r8 + 1;
        goto L7
    L9:
        return r3;
    }

    int getCustomDataCount(String r3) {
        return this.mCustomVariable.get(r3).numberOfInterpolatedValues();
    }

    boolean hasCustomData(String r3) {
        return this.mCustomVariable.containsKey(r3);
    }

    void setBounds(float r3, float r4, float r5, float r6) {
        this.mX = r3;
        this.mY = r4;
        this.mWidth = r5;
        this.mHeight = r6;
    }

    public void setState(MotionWidget r5) {
        setBounds(r5.getX(), r5.getY(), r5.getWidth(), r5.getHeight());
        applyParameters(r5);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MotionConstrainedPoint r3) {
        return Float.compare(this.mPosition, r3.mPosition);
    }

    public void setState(Rect r4, MotionWidget r5, int r6, float r7) {
        setBounds(r4.left, r4.top, r4.width(), r4.height());
        applyParameters(r5);
        this.mPivotX = Float.NaN;
        this.mPivotY = Float.NaN;
        if (r6 != 1) goto L5;
        this.mRotation = r7 - 90.0f;
        return;
    L5:
        if (r6 == 2) goto L7;
        return;
    L7:
        this.mRotation = r7 + 90.0f;
    }

    void different(MotionConstrainedPoint r4, boolean[] r5, String[] r6) {
        r5[0] = r5[0] | diff(this.mPosition, r4.mPosition);
        r5[1] = r5[1] | diff(this.mX, r4.mX);
        r5[2] = r5[2] | diff(this.mY, r4.mY);
        r5[3] = r5[3] | diff(this.mWidth, r4.mWidth);
        boolean r3 = r5[4];
        r5[4] = diff(this.mHeight, r4.mHeight) | r3;
    }
}
