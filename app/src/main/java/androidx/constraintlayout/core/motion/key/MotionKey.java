package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class MotionKey implements TypedValues {
    public static final String ALPHA = "alpha";
    public static final String CUSTOM = "CUSTOM";
    public static final String ELEVATION = "elevation";
    public static final String ROTATION = "rotationZ";
    public static final String ROTATION_X = "rotationX";
    public static final String SCALE_X = "scaleX";
    public static final String SCALE_Y = "scaleY";
    public static final String TRANSITION_PATH_ROTATE = "transitionPathRotate";
    public static final String TRANSLATION_X = "translationX";
    public static final String TRANSLATION_Y = "translationY";
    public static int UNSET = -1;
    public static final String VISIBILITY = "visibility";
    public HashMap<String, CustomVariable> mCustom;
    public int mFramePosition;
    int mTargetId;
    String mTargetString;
    public int mType;

    static {
    }

    public MotionKey() {
        int r3 = UNSET;
        this.mFramePosition = r3;
        this.mTargetId = r3;
        this.mTargetString = null;
    }

    public abstract void addValues(HashMap<String, SplineSet> r3);

    public abstract MotionKey clone();

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo39clone() throws CloneNotSupportedException {
        return clone();
    }

    public MotionKey copy(MotionKey r3) {
        this.mFramePosition = r3.mFramePosition;
        this.mTargetId = r3.mTargetId;
        this.mTargetString = r3.mTargetString;
        this.mType = r3.mType;
        return this;
    }

    public abstract void getAttributeNames(HashSet<String> r3);

    public int getFramePosition() {
        return this.mFramePosition;
    }

    boolean matches(String r3) {
        String r4 = this.mTargetString;
        if (r4 == null) goto L8;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.matches(r4);
    L8:
        return false;
    }

    public void setCustomAttribute(String r3, int r4, float r5) {
        this.mCustom.put(r3, new CustomVariable(r3, r4, r5));
    }

    public void setFramePosition(int r3) {
        this.mFramePosition = r3;
    }

    public void setInterpolation(HashMap<String, Integer> r3) {
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, float r4) {
        return false;
    }

    public MotionKey setViewId(int r3) {
        this.mTargetId = r3;
        return this;
    }

    boolean toBoolean(Object r3) {
        if ((r3 instanceof Boolean) == false) goto L7;
        return ((Boolean) r3).booleanValue();
    L7:
        return Boolean.parseBoolean(r3.toString());
    }

    float toFloat(Object r3) {
        if ((r3 instanceof Float) == false) goto L7;
        return ((Float) r3).floatValue();
    L7:
        return Float.parseFloat(r3.toString());
    }

    int toInt(Object r3) {
        if ((r3 instanceof Integer) == false) goto L7;
        return ((Integer) r3).intValue();
    L7:
        return Integer.parseInt(r3.toString());
    }

    public void setCustomAttribute(String r3, int r4, int r5) {
        this.mCustom.put(r3, new CustomVariable(r3, r4, r5));
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, boolean r4) {
        return false;
    }

    public void setCustomAttribute(String r3, int r4, boolean r5) {
        this.mCustom.put(r3, new CustomVariable(r3, r4, r5));
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, int r4) {
        if (r3 == 100) goto L6;
        return false;
    L6:
        this.mFramePosition = r4;
        return true;
    }

    public void setCustomAttribute(String r3, int r4, String r5) {
        this.mCustom.put(r3, new CustomVariable(r3, r4, r5));
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int r3, String r4) {
        if (r3 == 101) goto L6;
        return false;
    L6:
        this.mTargetString = r4;
        return true;
    }
}
