package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.WidgetFrame;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MotionWidget implements TypedValues {
    public static final int FILL_PARENT = -1;
    public static final int GONE_UNSET = Integer.MIN_VALUE;
    private static final int INTERNAL_MATCH_CONSTRAINT = -3;
    private static final int INTERNAL_MATCH_PARENT = -1;
    private static final int INTERNAL_WRAP_CONTENT = -2;
    private static final int INTERNAL_WRAP_CONTENT_CONSTRAINED = -4;
    public static final int INVISIBLE = 0;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int MATCH_PARENT = -1;
    public static final int PARENT_ID = 0;
    public static final int ROTATE_LEFT_OF_PORTRATE = 4;
    public static final int ROTATE_NONE = 0;
    public static final int ROTATE_PORTRATE_OF_LEFT = 2;
    public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
    public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
    public static final int UNSET = -1;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 4;
    public static final int WRAP_CONTENT = -2;
    Motion mMotion;
    private float mProgress;
    PropertySet mPropertySet;
    float mTransitionPathRotate;
    WidgetFrame mWidgetFrame;

    public static class Motion {
        private static final int INTERPOLATOR_REFERENCE_ID = -2;
        private static final int INTERPOLATOR_UNDEFINED = -3;
        private static final int SPLINE_STRING = -1;
        public int mAnimateCircleAngleTo;
        public String mAnimateRelativeTo;
        public int mDrawPath;
        public float mMotionStagger;
        public int mPathMotionArc;
        public float mPathRotate;
        public int mPolarRelativeTo;
        public int mQuantizeInterpolatorID;
        public String mQuantizeInterpolatorString;
        public int mQuantizeInterpolatorType;
        public float mQuantizeMotionPhase;
        public int mQuantizeMotionSteps;
        public String mTransitionEasing;

        public Motion() {
            this.mAnimateRelativeTo = null;
            this.mAnimateCircleAngleTo = 0;
            this.mTransitionEasing = null;
            this.mPathMotionArc = -1;
            this.mDrawPath = 0;
            this.mMotionStagger = Float.NaN;
            this.mPolarRelativeTo = -1;
            this.mPathRotate = Float.NaN;
            this.mQuantizeMotionPhase = Float.NaN;
            this.mQuantizeMotionSteps = -1;
            this.mQuantizeInterpolatorString = null;
            this.mQuantizeInterpolatorType = -3;
            this.mQuantizeInterpolatorID = -1;
        }
    }

    public static class PropertySet {
        public float alpha;
        public float mProgress;
        public int mVisibilityMode;
        public int visibility;

        public PropertySet() {
            this.visibility = 4;
            this.mVisibilityMode = 0;
            this.alpha = 1.0f;
            this.mProgress = Float.NaN;
        }
    }

    public MotionWidget() {
        this.mWidgetFrame = new WidgetFrame();
        this.mMotion = new Motion();
        this.mPropertySet = new PropertySet();
    }

    public MotionWidget findViewById(int r3) {
        return null;
    }

    public float getAlpha() {
        return this.mWidgetFrame.alpha;
    }

    public int getBottom() {
        return this.mWidgetFrame.bottom;
    }

    public CustomVariable getCustomAttribute(String r3) {
        return this.mWidgetFrame.getCustomAttribute(r3);
    }

    public Set<String> getCustomAttributeNames() {
        return this.mWidgetFrame.getCustomAttributeNames();
    }

    public int getHeight() {
        WidgetFrame r3 = this.mWidgetFrame;
        return r3.bottom - r3.top;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(String r3) {
        int r4 = TypedValues.AttributesType.getId(r3);
        if (r4 == (-1)) goto L6;
        return r4;
    L6:
        return TypedValues.MotionType.getId(r3);
    }

    public int getLeft() {
        return this.mWidgetFrame.left;
    }

    public String getName() {
        return this.mWidgetFrame.getId();
    }

    public MotionWidget getParent() {
        return null;
    }

    public float getPivotX() {
        return this.mWidgetFrame.pivotX;
    }

    public float getPivotY() {
        return this.mWidgetFrame.pivotY;
    }

    public int getRight() {
        return this.mWidgetFrame.right;
    }

    public float getRotationX() {
        return this.mWidgetFrame.rotationX;
    }

    public float getRotationY() {
        return this.mWidgetFrame.rotationY;
    }

    public float getRotationZ() {
        return this.mWidgetFrame.rotationZ;
    }

    public float getScaleX() {
        return this.mWidgetFrame.scaleX;
    }

    public float getScaleY() {
        return this.mWidgetFrame.scaleY;
    }

    public int getTop() {
        return this.mWidgetFrame.top;
    }

    public float getTranslationX() {
        return this.mWidgetFrame.translationX;
    }

    public float getTranslationY() {
        return this.mWidgetFrame.translationY;
    }

    public float getTranslationZ() {
        return this.mWidgetFrame.translationZ;
    }

    public float getValueAttributes(int r3) {
        switch(r3) {
            case 303: goto L30;
            case 304: goto L28;
            case 305: goto L26;
            case 306: goto L24;
            case 307: goto L3;
            case 308: goto L22;
            case 309: goto L20;
            case 310: goto L18;
            case 311: goto L16;
            case 312: goto L14;
            case 313: goto L12;
            case 314: goto L10;
            case 315: goto L8;
            case 316: goto L6;
            default: goto L3;
        };
    L3:
        return Float.NaN;
    L6:
        return this.mTransitionPathRotate;
    L8:
        return this.mProgress;
    L10:
        return this.mWidgetFrame.pivotY;
    L12:
        return this.mWidgetFrame.pivotX;
    L14:
        return this.mWidgetFrame.scaleY;
    L16:
        return this.mWidgetFrame.scaleX;
    L18:
        return this.mWidgetFrame.rotationZ;
    L20:
        return this.mWidgetFrame.rotationY;
    L22:
        return this.mWidgetFrame.rotationX;
    L24:
        return this.mWidgetFrame.translationZ;
    L26:
        return this.mWidgetFrame.translationY;
    L28:
        return this.mWidgetFrame.translationX;
    L30:
        return this.mWidgetFrame.alpha;
    }

    public int getVisibility() {
        return this.mPropertySet.visibility;
    }

    public WidgetFrame getWidgetFrame() {
        return this.mWidgetFrame;
    }

    public int getWidth() {
        WidgetFrame r3 = this.mWidgetFrame;
        return r3.right - r3.left;
    }

    public int getX() {
        return this.mWidgetFrame.left;
    }

    public int getY() {
        return this.mWidgetFrame.top;
    }

    public void layout(int r3, int r4, int r5, int r6) {
        setBounds(r3, r4, r5, r6);
    }

    public void setBounds(int r3, int r4, int r5, int r6) {
        if (this.mWidgetFrame != null) goto L5;
        this.mWidgetFrame = new WidgetFrame(null);
    L5:
        WidgetFrame r7 = this.mWidgetFrame;
        r7.top = r4;
        r7.left = r3;
        r7.right = r5;
        r7.bottom = r6;
    }

    public void setCustomAttribute(String r3, int r4, float r5) {
        this.mWidgetFrame.setCustomAttribute(r3, r4, r5);
    }

    public void setInterpolatedValue(CustomAttribute r3, float[] r4) {
        this.mWidgetFrame.setCustomAttribute(r3.mName, 901, r4[0]);
    }

    public void setPivotX(float r3) {
        this.mWidgetFrame.pivotX = r3;
    }

    public void setPivotY(float r3) {
        this.mWidgetFrame.pivotY = r3;
    }

    public void setRotationX(float r3) {
        this.mWidgetFrame.rotationX = r3;
    }

    public void setRotationY(float r3) {
        this.mWidgetFrame.rotationY = r3;
    }

    public void setRotationZ(float r3) {
        this.mWidgetFrame.rotationZ = r3;
    }

    public void setScaleX(float r3) {
        this.mWidgetFrame.scaleX = r3;
    }

    public void setScaleY(float r3) {
        this.mWidgetFrame.scaleY = r3;
    }

    public void setTranslationX(float r3) {
        this.mWidgetFrame.translationX = r3;
    }

    public void setTranslationY(float r3) {
        this.mWidgetFrame.translationY = r3;
    }

    public void setTranslationZ(float r3) {
        this.mWidgetFrame.translationZ = r3;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, boolean r4) {
        return false;
    }

    public boolean setValueAttributes(int r3, float r4) {
        switch(r3) {
            case 303: goto L17;
            case 304: goto L16;
            case 305: goto L15;
            case 306: goto L14;
            case 307: goto L3;
            case 308: goto L13;
            case 309: goto L12;
            case 310: goto L11;
            case 311: goto L10;
            case 312: goto L9;
            case 313: goto L8;
            case 314: goto L7;
            case 315: goto L6;
            case 316: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        this.mTransitionPathRotate = r4;
        return true;
    L6:
        this.mProgress = r4;
        return true;
    L7:
        this.mWidgetFrame.pivotY = r4;
        return true;
    L8:
        this.mWidgetFrame.pivotX = r4;
        return true;
    L9:
        this.mWidgetFrame.scaleY = r4;
        return true;
    L10:
        this.mWidgetFrame.scaleX = r4;
        return true;
    L11:
        this.mWidgetFrame.rotationZ = r4;
        return true;
    L12:
        this.mWidgetFrame.rotationY = r4;
        return true;
    L13:
        this.mWidgetFrame.rotationX = r4;
        return true;
    L14:
        this.mWidgetFrame.translationZ = r4;
        return true;
    L15:
        this.mWidgetFrame.translationY = r4;
        return true;
    L16:
        this.mWidgetFrame.translationX = r4;
        return true;
    L17:
        this.mWidgetFrame.alpha = r4;
        return true;
    }

    public boolean setValueMotion(int r3, int r4) {
        switch(r3) {
            case 606: goto L11;
            case 607: goto L10;
            case 608: goto L9;
            case 609: goto L8;
            case 610: goto L7;
            case 611: goto L6;
            case 612: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        this.mMotion.mQuantizeInterpolatorID = r4;
        return true;
    L6:
        this.mMotion.mQuantizeInterpolatorType = r4;
        return true;
    L7:
        this.mMotion.mQuantizeMotionSteps = r4;
        return true;
    L8:
        this.mMotion.mPolarRelativeTo = r4;
        return true;
    L9:
        this.mMotion.mDrawPath = r4;
        return true;
    L10:
        this.mMotion.mPathMotionArc = r4;
        return true;
    L11:
        this.mMotion.mAnimateCircleAngleTo = r4;
        return true;
    }

    public void setVisibility(int r3) {
        this.mPropertySet.visibility = r3;
    }

    public String toString() {
        return this.mWidgetFrame.left + ", " + this.mWidgetFrame.top + ", " + this.mWidgetFrame.right + ", " + this.mWidgetFrame.bottom;
    }

    public void updateMotion(TypedValues r3) {
        if (this.mWidgetFrame.getMotionProperties() == null) goto L6;
        this.mWidgetFrame.getMotionProperties().applyDelta(r3);
        return;
    }

    public void setCustomAttribute(String r3, int r4, int r5) {
        this.mWidgetFrame.setCustomAttribute(r3, r4, r5);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, int r4) {
        if (setValueAttributes(r3, r4) == false) goto L7;
        return true;
    L7:
        return setValueMotion(r3, r4);
    }

    public void setCustomAttribute(String r3, int r4, boolean r5) {
        this.mWidgetFrame.setCustomAttribute(r3, r4, r5);
    }

    public void setCustomAttribute(String r3, int r4, String r5) {
        this.mWidgetFrame.setCustomAttribute(r3, r4, r5);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, float r4) {
        if (setValueAttributes(r3, r4) == false) goto L7;
        return true;
    L7:
        return setValueMotion(r3, r4);
    }

    public MotionWidget(WidgetFrame r3) {
        this.mWidgetFrame = new WidgetFrame();
        this.mMotion = new Motion();
        this.mPropertySet = new PropertySet();
        this.mWidgetFrame = r3;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, String r4) {
        if (r3 != 605) goto L7;
        this.mMotion.mAnimateRelativeTo = r4;
        return true;
    L7:
        return setValueMotion(r3, r4);
    }

    public boolean setValueMotion(int r3, String r4) {
        if (r3 != 603) goto L5;
        this.mMotion.mTransitionEasing = r4;
        return true;
    L5:
        if (r3 == 604) goto L8;
        return false;
    L8:
        this.mMotion.mQuantizeInterpolatorString = r4;
        return true;
    }

    public boolean setValueMotion(int r3, float r4) {
        switch(r3) {
            case 600: goto L7;
            case 601: goto L6;
            case 602: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        this.mMotion.mQuantizeMotionPhase = r4;
        return true;
    L6:
        this.mMotion.mPathRotate = r4;
        return true;
    L7:
        this.mMotion.mMotionStagger = r4;
        return true;
    }
}
