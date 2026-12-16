package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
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
    LinkedHashMap<String, ConstraintAttribute> mAttributes;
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
        this.rotationY = 0.0f;
        this.mVisibilityMode = 0;
        this.mAttributes = new LinkedHashMap();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        this.mAlpha = 1.0f;
        this.mApplyElevation = false;
        this.mElevation = 0.0f;
        this.mRotation = 0.0f;
        this.mRotationX = 0.0f;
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

    public void addValues(HashMap<String, ViewSpline> r8, int r9) {
        Iterator<String> r3 = r8.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L148;
        String r4 = r3.next();
        ViewSpline r5 = r8.get(r4);
        if (r5 == null) goto L4;
        r4.getClass();
        byte r6 = -1;
        switch(r4.hashCode()) {
            case -1249320806: goto L64;
            case -1249320805: goto L60;
            case -1225497657: goto L56;
            case -1225497656: goto L52;
            case -1225497655: goto L48;
            case -1001078227: goto L44;
            case -908189618: goto L40;
            case -908189617: goto L36;
            case -760884510: goto L32;
            case -760884509: goto L28;
            case -40300674: goto L24;
            case -4379043: goto L20;
            case 37232917: goto L16;
            case 92909918: goto L12;
            default: goto L67;
        };
    L67:
        float r7 = 1.0f;
        float r10 = 0.0f;
        switch(r6) {
            case 0: goto L144;
            case 1: goto L139;
            case 2: goto L134;
            case 3: goto L129;
            case 4: goto L124;
            case 5: goto L119;
            case 6: goto L114;
            case 7: goto L109;
            case 8: goto L104;
            case 9: goto L99;
            case 10: goto L94;
            case 11: goto L89;
            case 12: goto L84;
            case 13: goto L79;
            default: goto L70;
        };
    L79:
        if (Float.isNaN(this.mAlpha) == true) goto L82;
        r7 = this.mAlpha;
    L82:
        r5.setPoint(r9, r7);
        goto L4
    L84:
        if (Float.isNaN(this.mPathRotate) == true) goto L87;
        r10 = this.mPathRotate;
    L87:
        r5.setPoint(r9, r10);
        goto L4
    L89:
        if (Float.isNaN(this.mElevation) == true) goto L92;
        r10 = this.mElevation;
    L92:
        r5.setPoint(r9, r10);
        goto L4
    L94:
        if (Float.isNaN(this.mRotation) == true) goto L97;
        r10 = this.mRotation;
    L97:
        r5.setPoint(r9, r10);
        goto L4
    L99:
        if (Float.isNaN(this.mPivotY) == true) goto L102;
        r10 = this.mPivotY;
    L102:
        r5.setPoint(r9, r10);
        goto L4
    L104:
        if (Float.isNaN(this.mPivotX) == true) goto L107;
        r10 = this.mPivotX;
    L107:
        r5.setPoint(r9, r10);
        goto L4
    L109:
        if (Float.isNaN(this.mScaleY) == true) goto L112;
        r7 = this.mScaleY;
    L112:
        r5.setPoint(r9, r7);
        goto L4
    L114:
        if (Float.isNaN(this.mScaleX) == true) goto L117;
        r7 = this.mScaleX;
    L117:
        r5.setPoint(r9, r7);
        goto L4
    L119:
        if (Float.isNaN(this.mProgress) == true) goto L122;
        r10 = this.mProgress;
    L122:
        r5.setPoint(r9, r10);
        goto L4
    L124:
        if (Float.isNaN(this.mTranslationZ) == true) goto L127;
        r10 = this.mTranslationZ;
    L127:
        r5.setPoint(r9, r10);
        goto L4
    L129:
        if (Float.isNaN(this.mTranslationY) == true) goto L132;
        r10 = this.mTranslationY;
    L132:
        r5.setPoint(r9, r10);
        goto L4
    L134:
        if (Float.isNaN(this.mTranslationX) == true) goto L137;
        r10 = this.mTranslationX;
    L137:
        r5.setPoint(r9, r10);
        goto L4
    L139:
        if (Float.isNaN(this.rotationY) == true) goto L142;
        r10 = this.rotationY;
    L142:
        r5.setPoint(r9, r10);
        goto L4
    L144:
        if (Float.isNaN(this.mRotationX) == true) goto L147;
        r10 = this.mRotationX;
    L147:
        r5.setPoint(r9, r10);
        goto L4
    L70:
        if (r4.startsWith("CUSTOM") == true) goto L71;
        Log.e("MotionPaths", "UNKNOWN spline " + r4);
        goto L4
    L71:
        String r11 = r4.split(",")[1];
        if (this.mAttributes.containsKey(r11) == false) goto L4;
        ConstraintAttribute r12 = this.mAttributes.get(r11);
        if ((r5 instanceof ViewSpline.CustomSet) == true) goto L75;
        Log.e("MotionPaths", r4 + " ViewSpline not a CustomSet frame = " + r9 + ", value" + r12.getValueToInterpolate() + r5);
        goto L4
    L75:
        ((ViewSpline.CustomSet) r5).setPoint(r9, r12);
        goto L4
    L12:
        if (r4.equals("alpha") == false) goto L67;
        r6 = 13;
        goto L67
    L16:
        if (r4.equals("transitionPathRotate") == false) goto L67;
        r6 = 12;
        goto L67
    L20:
        if (r4.equals("elevation") == false) goto L67;
        r6 = 11;
        goto L67
    L24:
        if (r4.equals(Key.ROTATION) == false) goto L67;
        r6 = 10;
        goto L67
    L28:
        if (r4.equals(Key.PIVOT_Y) == false) goto L67;
        r6 = 9;
        goto L67
    L32:
        if (r4.equals(Key.PIVOT_X) == false) goto L67;
        r6 = 8;
        goto L67
    L36:
        if (r4.equals("scaleY") == false) goto L67;
        r6 = 7;
        goto L67
    L40:
        if (r4.equals("scaleX") == false) goto L67;
        r6 = 6;
        goto L67
    L44:
        if (r4.equals("progress") == false) goto L67;
        r6 = 5;
        goto L67
    L48:
        if (r4.equals("translationZ") == false) goto L67;
        r6 = 4;
        goto L67
    L52:
        if (r4.equals("translationY") == false) goto L67;
        r6 = 3;
        goto L67
    L56:
        if (r4.equals("translationX") == false) goto L67;
        r6 = 2;
        goto L67
    L60:
        if (r4.equals("rotationY") == false) goto L67;
        r6 = 1;
        goto L67
    L64:
        if (r4.equals("rotationX") == false) goto L67;
        r6 = 0;
        goto L67
    }

    public void applyParameters(View r3) {
        this.mVisibility = r3.getVisibility();
        if (r3.getVisibility() == 0) goto L5;
        float r4 = 0.0f;
    L6:
        this.mAlpha = r4;
        this.mApplyElevation = false;
        this.mElevation = r3.getElevation();
        this.mRotation = r3.getRotation();
        this.mRotationX = r3.getRotationX();
        this.rotationY = r3.getRotationY();
        this.mScaleX = r3.getScaleX();
        this.mScaleY = r3.getScaleY();
        this.mPivotX = r3.getPivotX();
        this.mPivotY = r3.getPivotY();
        this.mTranslationX = r3.getTranslationX();
        this.mTranslationY = r3.getTranslationY();
        this.mTranslationZ = r3.getTranslationZ();
        return;
    L5:
        r4 = r3.getAlpha();
        goto L6
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(MotionConstrainedPoint r3) {
        return compareTo2(r3);
    }

    void different(MotionConstrainedPoint r5, HashSet<String> r6) {
        if (diff(this.mAlpha, r5.mAlpha) == false) goto L6;
        r6.add("alpha");
    L6:
        if (diff(this.mElevation, r5.mElevation) == false) goto L8;
        r6.add("elevation");
    L8:
        int r3 = this.mVisibility;
        int r4 = r5.mVisibility;
        if (r3 == r4) goto L16;
        if (this.mVisibilityMode != 0) goto L16;
        if (r3 == 0) goto L14;
        if (r4 != 0) goto L16;
    L14:
        r6.add("alpha");
    L16:
        if (diff(this.mRotation, r5.mRotation) == false) goto L19;
        r6.add(Key.ROTATION);
    L19:
        if (Float.isNaN(this.mPathRotate) == true) goto L21;
    L22:
        r6.add("transitionPathRotate");
    L24:
        if (Float.isNaN(this.mProgress) == true) goto L26;
    L27:
        r6.add("progress");
    L29:
        if (diff(this.mRotationX, r5.mRotationX) == false) goto L32;
        r6.add("rotationX");
    L32:
        if (diff(this.rotationY, r5.rotationY) == false) goto L35;
        r6.add("rotationY");
    L35:
        if (diff(this.mPivotX, r5.mPivotX) == false) goto L38;
        r6.add(Key.PIVOT_X);
    L38:
        if (diff(this.mPivotY, r5.mPivotY) == false) goto L41;
        r6.add(Key.PIVOT_Y);
    L41:
        if (diff(this.mScaleX, r5.mScaleX) == false) goto L44;
        r6.add("scaleX");
    L44:
        if (diff(this.mScaleY, r5.mScaleY) == false) goto L47;
        r6.add("scaleY");
    L47:
        if (diff(this.mTranslationX, r5.mTranslationX) == false) goto L50;
        r6.add("translationX");
    L50:
        if (diff(this.mTranslationY, r5.mTranslationY) == false) goto L53;
        r6.add("translationY");
    L53:
        if (diff(this.mTranslationZ, r5.mTranslationZ) == false) goto L56;
        r6.add("translationZ");
        return;
    L56:
        return;
    L26:
        if (Float.isNaN(r5.mProgress) == true) goto L29;
    L21:
        if (Float.isNaN(r5.mPathRotate) == true) goto L24;
        goto L22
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
        ConstraintAttribute r9 = this.mAttributes.get(r6);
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
        return this.mAttributes.get(r3).numberOfInterpolatedValues();
    }

    boolean hasCustomData(String r3) {
        return this.mAttributes.containsKey(r3);
    }

    void setBounds(float r3, float r4, float r5, float r6) {
        this.mX = r3;
        this.mY = r4;
        this.mWidth = r5;
        this.mHeight = r6;
    }

    public void setState(View r5) {
        setBounds(r5.getX(), r5.getY(), r5.getWidth(), r5.getHeight());
        applyParameters(r5);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(MotionConstrainedPoint r3) {
        return Float.compare(this.mPosition, r3.mPosition);
    }

    public void setState(Rect r4, View r5, int r6, float r7) {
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

    public void setState(Rect r4, ConstraintSet r5, int r6, int r7) {
        setBounds(r4.left, r4.top, r4.width(), r4.height());
        applyParameters(r5.getParameters(r7));
        if (r6 != 1) goto L5;
    L15:
        this.mRotation -= 90.0f;
        return;
    L5:
        if (r6 != 2) goto L7;
    L11:
        float r8 = this.mRotation + 90.0f;
        this.mRotation = r8;
        if (r8 <= 180.0f) goto L17;
        this.mRotation = r8 - 360.0f;
        return;
    L17:
        return;
    L7:
        if (r6 == 3) goto L15;
        if (r6 == 4) goto L11;
    }

    public void applyParameters(ConstraintSet.Constraint r5) {
        ConstraintSet.PropertySet r3 = r5.propertySet;
        int r4 = r3.mVisibilityMode;
        this.mVisibilityMode = r4;
        int r6 = r3.visibility;
        this.mVisibility = r6;
        if (r6 == 0) goto L6;
        if (r4 != 0) goto L6;
        float r7 = 0.0f;
    L7:
        this.mAlpha = r7;
        ConstraintSet.Transform r8 = r5.transform;
        this.mApplyElevation = r8.applyElevation;
        this.mElevation = r8.elevation;
        this.mRotation = r8.rotation;
        this.mRotationX = r8.rotationX;
        this.rotationY = r8.rotationY;
        this.mScaleX = r8.scaleX;
        this.mScaleY = r8.scaleY;
        this.mPivotX = r8.transformPivotX;
        this.mPivotY = r8.transformPivotY;
        this.mTranslationX = r8.translationX;
        this.mTranslationY = r8.translationY;
        this.mTranslationZ = r8.translationZ;
        this.mKeyFrameEasing = Easing.getInterpolator(r5.motion.mTransitionEasing);
        ConstraintSet.Motion r9 = r5.motion;
        this.mPathRotate = r9.mPathRotate;
        this.mDrawPath = r9.mDrawPath;
        this.mAnimateRelativeTo = r9.mAnimateRelativeTo;
        this.mProgress = r5.propertySet.mProgress;
        Iterator<String> r10 = r5.mCustomConstraints.keySet().iterator();
    L9:
        if (r10.hasNext() == false) goto L13;
        String r11 = r10.next();
        ConstraintAttribute r12 = r5.mCustomConstraints.get(r11);
        if (r12.isContinuous() == false) goto L9;
        this.mAttributes.put(r11, r12);
        goto L9
    L13:
        return;
    L6:
        r7 = r3.alpha;
        goto L7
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
