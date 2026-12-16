package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class KeyAttributes extends Keys {
    protected String TYPE;
    private float[] mAlpha;
    private Fit mCurveFit;
    private int[] mFrames;
    private float[] mPivotX;
    private float[] mPivotY;
    private float[] mRotation;
    private float[] mRotationX;
    private float[] mRotationY;
    private float[] mScaleX;
    private float[] mScaleY;
    private String[] mTarget;
    private String mTransitionEasing;
    private float[] mTransitionPathRotate;
    private float[] mTranslationX;
    private float[] mTranslationY;
    private float[] mTranslationZ;
    private Visibility[] mVisibility;

    public static final enum Fit extends Enum<Fit> {
        private static final /* synthetic */ Fit[] $VALUES = null;
        public static final Fit LINEAR = null;
        public static final Fit SPLINE = null;

        private static /* synthetic */ Fit[] $values() {
            return new Fit[]{SPLINE, LINEAR};
        }

        static {
            SPLINE = new Fit("SPLINE", 0);
            LINEAR = new Fit("LINEAR", 1);
            $VALUES = $values();
        }

        private Fit(String r3, int r4) {
            super(r3, r4);
        }

        public static Fit valueOf(String r3) {
            return (Fit) Enum.valueOf(Fit.class, r3);
        }

        public static Fit[] values() {
            return (Fit[]) $VALUES.clone();
        }
    }

    public static final enum Visibility extends Enum<Visibility> {
        private static final /* synthetic */ Visibility[] $VALUES = null;
        public static final Visibility GONE = null;
        public static final Visibility INVISIBLE = null;
        public static final Visibility VISIBLE = null;

        private static /* synthetic */ Visibility[] $values() {
            return new Visibility[]{VISIBLE, INVISIBLE, GONE};
        }

        static {
            VISIBLE = new Visibility("VISIBLE", 0);
            INVISIBLE = new Visibility("INVISIBLE", 1);
            GONE = new Visibility("GONE", 2);
            $VALUES = $values();
        }

        private Visibility(String r3, int r4) {
            super(r3, r4);
        }

        public static Visibility valueOf(String r3) {
            return (Visibility) Enum.valueOf(Visibility.class, r3);
        }

        public static Visibility[] values() {
            return (Visibility[]) $VALUES.clone();
        }
    }

    KeyAttributes(int r3, String... r4) {
        this.TYPE = TypedValues.AttributesType.NAME;
        this.mCurveFit = null;
        this.mFrames = null;
        this.mVisibility = null;
        this.mAlpha = null;
        this.mRotation = null;
        this.mRotationX = null;
        this.mRotationY = null;
        this.mPivotX = null;
        this.mPivotY = null;
        this.mTransitionPathRotate = null;
        this.mScaleX = null;
        this.mScaleY = null;
        this.mTranslationX = null;
        this.mTranslationY = null;
        this.mTranslationZ = null;
        this.mTarget = r4;
        int[] r5 = new int[r3];
        this.mFrames = r5;
        float r6 = 100.0f / (r5.length + 1);
        int r7 = 0;
    L3:
        int[] r8 = this.mFrames;
        if (r7 >= r8.length) goto L6;
        r8[r7] = (int) ((r7 * r6) + r6);
        r7 = r7 + 1;
        goto L3
    }

    protected void attributesToString(StringBuilder r3) {
        append(r3, TypedValues.AttributesType.S_TARGET, this.mTarget);
        r3.append("frame:");
        r3.append(Arrays.toString(this.mFrames));
        r3.append(",\n");
        append(r3, "easing", this.mTransitionEasing);
        if (this.mCurveFit == null) goto L6;
        r3.append("fit:'");
        r3.append(this.mCurveFit);
        r3.append("',\n");
    L6:
        if (this.mVisibility == null) goto L8;
        r3.append("visibility:'");
        r3.append(Arrays.toString(this.mVisibility));
        r3.append("',\n");
    L8:
        append(r3, "alpha", this.mAlpha);
        append(r3, "rotationX", this.mRotationX);
        append(r3, "rotationY", this.mRotationY);
        append(r3, "rotationZ", this.mRotation);
        append(r3, "pivotX", this.mPivotX);
        append(r3, "pivotY", this.mPivotY);
        append(r3, "pathRotate", this.mTransitionPathRotate);
        append(r3, "scaleX", this.mScaleX);
        append(r3, "scaleY", this.mScaleY);
        append(r3, "translationX", this.mTranslationX);
        append(r3, "translationY", this.mTranslationY);
        append(r3, "translationZ", this.mTranslationZ);
    }

    public float[] getAlpha() {
        return this.mAlpha;
    }

    public Fit getCurveFit() {
        return this.mCurveFit;
    }

    public float[] getPivotX() {
        return this.mPivotX;
    }

    public float[] getPivotY() {
        return this.mPivotY;
    }

    public float[] getRotation() {
        return this.mRotation;
    }

    public float[] getRotationX() {
        return this.mRotationX;
    }

    public float[] getRotationY() {
        return this.mRotationY;
    }

    public float[] getScaleX() {
        return this.mScaleX;
    }

    public float[] getScaleY() {
        return this.mScaleY;
    }

    public String[] getTarget() {
        return this.mTarget;
    }

    public String getTransitionEasing() {
        return this.mTransitionEasing;
    }

    public float[] getTransitionPathRotate() {
        return this.mTransitionPathRotate;
    }

    public float[] getTranslationX() {
        return this.mTranslationX;
    }

    public float[] getTranslationY() {
        return this.mTranslationY;
    }

    public float[] getTranslationZ() {
        return this.mTranslationZ;
    }

    public Visibility[] getVisibility() {
        return this.mVisibility;
    }

    public void setAlpha(float... r3) {
        this.mAlpha = r3;
    }

    public void setCurveFit(Fit r3) {
        this.mCurveFit = r3;
    }

    public void setPivotX(float... r3) {
        this.mPivotX = r3;
    }

    public void setPivotY(float... r3) {
        this.mPivotY = r3;
    }

    public void setRotation(float... r3) {
        this.mRotation = r3;
    }

    public void setRotationX(float... r3) {
        this.mRotationX = r3;
    }

    public void setRotationY(float... r3) {
        this.mRotationY = r3;
    }

    public void setScaleX(float[] r3) {
        this.mScaleX = r3;
    }

    public void setScaleY(float[] r3) {
        this.mScaleY = r3;
    }

    public void setTarget(String[] r3) {
        this.mTarget = r3;
    }

    public void setTransitionEasing(String r3) {
        this.mTransitionEasing = r3;
    }

    public void setTransitionPathRotate(float... r3) {
        this.mTransitionPathRotate = r3;
    }

    public void setTranslationX(float[] r3) {
        this.mTranslationX = r3;
    }

    public void setTranslationY(float[] r3) {
        this.mTranslationY = r3;
    }

    public void setTranslationZ(float[] r3) {
        this.mTranslationZ = r3;
    }

    public void setVisibility(Visibility... r3) {
        this.mVisibility = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.TYPE);
        r3.append(":{\n");
        attributesToString(r3);
        r3.append("},\n");
        return r3.toString();
    }
}
