package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.utils.FloatRect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class MotionKeyPosition extends MotionKey {
    static final int KEY_TYPE = 2;
    static final String NAME = "KeyPosition";
    protected static final float SELECTION_SLOPE = 20.0f;
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    public float mAltPercentX;
    public float mAltPercentY;
    private float mCalculatedPositionX;
    private float mCalculatedPositionY;
    public int mCurveFit;
    public int mDrawPath;
    public int mPathMotionArc;
    public float mPercentHeight;
    public float mPercentWidth;
    public float mPercentX;
    public float mPercentY;
    public int mPositionType;
    public String mTransitionEasing;

    public MotionKeyPosition() {
        int r3 = MotionKey.UNSET;
        this.mCurveFit = r3;
        this.mTransitionEasing = null;
        this.mPathMotionArc = r3;
        this.mDrawPath = 0;
        this.mPercentWidth = Float.NaN;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = Float.NaN;
        this.mPercentY = Float.NaN;
        this.mAltPercentX = Float.NaN;
        this.mAltPercentY = Float.NaN;
        this.mPositionType = 0;
        this.mCalculatedPositionX = Float.NaN;
        this.mCalculatedPositionY = Float.NaN;
        this.mType = 2;
    }

    private void calcCartesianPosition(float r6, float r7, float r8, float r9) {
        float r10 = r8 - r6;
        float r11 = r9 - r7;
        float r3 = 0.0f;
        if (Float.isNaN(this.mPercentX) == false) goto L5;
        float r4 = 0.0f;
    L7:
        if (Float.isNaN(this.mAltPercentY) == false) goto L9;
        float r5 = 0.0f;
    L11:
        if (Float.isNaN(this.mPercentY) == false) goto L13;
        float r12 = 0.0f;
    L15:
        if (Float.isNaN(this.mAltPercentX) == true) goto L18;
        r3 = this.mAltPercentX;
    L18:
        this.mCalculatedPositionX = (int) ((r6 + (r4 * r10)) + (r3 * r11));
        this.mCalculatedPositionY = (int) ((r7 + (r10 * r5)) + (r11 * r12));
        return;
    L13:
        r12 = this.mPercentY;
        goto L15
    L9:
        r5 = this.mAltPercentY;
        goto L11
    L5:
        r4 = this.mPercentX;
        goto L7
    }

    private void calcPathPosition(float r4, float r5, float r6, float r7) {
        float r8 = r6 - r4;
        float r9 = r7 - r5;
        float r3 = this.mPercentX;
        float r10 = r4 + (r8 * r3);
        float r11 = this.mPercentY;
        this.mCalculatedPositionX = r10 + ((-r9) * r11);
        this.mCalculatedPositionY = (r5 + (r9 * r3)) + (r8 * r11);
    }

    private void calcScreenPosition(int r3, int r4) {
        float r5 = this.mPercentX;
        float r6 = 0;
        this.mCalculatedPositionX = (r3 * r5) + r6;
        this.mCalculatedPositionY = (r4 * r5) + r6;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public void addValues(HashMap<String, SplineSet> r3) {
    }

    void calcPosition(int r3, int r4, float r5, float r6, float r7, float r8) {
        int r9 = this.mPositionType;
        if (r9 != 1) goto L5;
        calcPathPosition(r5, r6, r7, r8);
        return;
    L5:
        if (r9 == 2) goto L8;
        calcCartesianPosition(r5, r6, r7, r8);
        return;
    L8:
        calcScreenPosition(r3, r4);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo39clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public MotionKey copy(MotionKey r3) {
        super.copy(r3);
        MotionKeyPosition r4 = (MotionKeyPosition) r3;
        this.mTransitionEasing = r4.mTransitionEasing;
        this.mPathMotionArc = r4.mPathMotionArc;
        this.mDrawPath = r4.mDrawPath;
        this.mPercentWidth = r4.mPercentWidth;
        this.mPercentHeight = Float.NaN;
        this.mPercentX = r4.mPercentX;
        this.mPercentY = r4.mPercentY;
        this.mAltPercentX = r4.mAltPercentX;
        this.mAltPercentY = r4.mAltPercentY;
        this.mCalculatedPositionX = r4.mCalculatedPositionX;
        this.mCalculatedPositionY = r4.mCalculatedPositionY;
        return this;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public void getAttributeNames(HashSet<String> r3) {
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(String r3) {
        return TypedValues.PositionType.getId(r3);
    }

    float getPositionX() {
        return this.mCalculatedPositionX;
    }

    float getPositionY() {
        return this.mCalculatedPositionY;
    }

    public boolean intersects(int r8, int r9, FloatRect r10, FloatRect r11, float r12, float r13) {
        calcPosition(r8, r9, r10.centerX(), r10.centerY(), r11.centerX(), r11.centerY());
        if (Math.abs(r12 - this.mCalculatedPositionX) < SELECTION_SLOPE) goto L5;
        return false;
    L5:
        if (Math.abs(r13 - this.mCalculatedPositionY) >= SELECTION_SLOPE) goto L10;
        return true;
    L10:
        return false;
    }

    public void positionAttributes(MotionWidget r8, FloatRect r9, FloatRect r10, float r11, float r12, String[] r13, float[] r14) {
        int r3 = this.mPositionType;
        if (r3 != 1) goto L5;
        positionPathAttributes(r9, r10, r11, r12, r13, r14);
        return;
    L5:
        if (r3 == 2) goto L8;
        positionCartAttributes(r9, r10, r11, r12, r13, r14);
        return;
    L8:
        positionScreenAttributes(r8, r9, r10, r11, r12, r13, r14);
    }

    void positionCartAttributes(FloatRect r7, FloatRect r8, float r9, float r10, String[] r11, float[] r12) {
        float r3 = r7.centerX();
        float r13 = r7.centerY();
        float r4 = r8.centerX();
        float r5 = r4 - r3;
        float r14 = r8.centerY() - r13;
        String r6 = r11[0];
        if (r6 != null) goto L5;
        r11[0] = "percentX";
        r12[0] = (r9 - r3) / r5;
        r11[1] = "percentY";
        r12[1] = (r10 - r13) / r14;
        return;
    L5:
        if ("percentX".equals(r6) == false) goto L8;
        r12[0] = (r9 - r3) / r5;
        r12[1] = (r10 - r13) / r14;
        return;
    L8:
        r12[1] = (r9 - r3) / r5;
        r12[0] = (r10 - r13) / r14;
    }

    void positionPathAttributes(FloatRect r8, FloatRect r9, float r10, float r11, String[] r12, float[] r13) {
        float r3 = r8.centerX();
        float r14 = r8.centerY();
        float r4 = r9.centerX() - r3;
        float r15 = r9.centerY() - r14;
        float r5 = (float) Math.hypot(r4, r15);
        if (r5 >= 1.0E-4d) goto L6;
        System.out.println("distance ~ 0");
        r13[0] = 0.0f;
        r13[1] = 0.0f;
        return;
    L6:
        float r6 = r4 / r5;
        float r16 = r15 / r5;
        float r17 = r11 - r14;
        float r18 = r10 - r3;
        float r19 = ((r6 * r17) - (r18 * r16)) / r5;
        float r7 = ((r6 * r18) + (r16 * r17)) / r5;
        String r20 = r12[0];
        if (r20 != null) goto L9;
        r12[0] = "percentX";
        r12[1] = "percentY";
        r13[0] = r7;
        r13[1] = r19;
        return;
    L9:
        if ("percentX".equals(r20) == false) goto L14;
        r13[0] = r7;
        r13[1] = r19;
        return;
    }

    void positionScreenAttributes(MotionWidget r4, FloatRect r5, FloatRect r6, float r7, float r8, String[] r9, float[] r10) {
        r5.centerX();
        r5.centerY();
        r6.centerX();
        r6.centerY();
        MotionWidget r11 = r4.getParent();
        int r12 = r11.getWidth();
        int r13 = r11.getHeight();
        String r3 = r9[0];
        if (r3 != null) goto L5;
        r9[0] = "percentX";
        r10[0] = r7 / r12;
        r9[1] = "percentY";
        r10[1] = r8 / r13;
        return;
    L5:
        if ("percentX".equals(r3) == false) goto L8;
        r10[0] = r7 / r12;
        r10[1] = r8 / r13;
        return;
    L8:
        r10[1] = r7 / r12;
        r10[0] = r8 / r13;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, int r4) {
        if (r3 != 100) goto L5;
        this.mFramePosition = r4;
        return true;
    L5:
        if (r3 != 508) goto L7;
        this.mCurveFit = r4;
        return true;
    L7:
        if (r3 != 510) goto L9;
        this.mPositionType = r4;
        return true;
    L9:
        return super.setValue(r3, r4);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public MotionKey clone() {
        return new MotionKeyPosition().copy(this);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, float r4) {
        switch(r3) {
            case 503: goto L9;
            case 504: goto L8;
            case 505: goto L7;
            case 506: goto L6;
            case 507: goto L5;
            default: goto L4;
        };
    L5:
        this.mPercentY = r4;
        return true;
    L6:
        this.mPercentX = r4;
        return true;
    L7:
        this.mPercentWidth = r4;
        this.mPercentHeight = r4;
        return true;
    L8:
        this.mPercentHeight = r4;
        return true;
    L9:
        this.mPercentWidth = r4;
        return true;
    L4:
        return super.setValue(r3, r4);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, String r4) {
        if (r3 != 501) goto L5;
        this.mTransitionEasing = r4.toString();
        return true;
    L5:
        return super.setValue(r3, r4);
    }
}
