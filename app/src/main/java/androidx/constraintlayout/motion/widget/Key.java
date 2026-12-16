package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class Key {
    public static final String ALPHA = "alpha";
    public static final String CURVEFIT = "curveFit";
    public static final String CUSTOM = "CUSTOM";
    public static final String ELEVATION = "elevation";
    public static final String MOTIONPROGRESS = "motionProgress";
    public static final String PIVOT_X = "transformPivotX";
    public static final String PIVOT_Y = "transformPivotY";
    public static final String PROGRESS = "progress";
    public static final String ROTATION = "rotation";
    public static final String ROTATION_X = "rotationX";
    public static final String ROTATION_Y = "rotationY";
    public static final String SCALE_X = "scaleX";
    public static final String SCALE_Y = "scaleY";
    public static final String TRANSITIONEASING = "transitionEasing";
    public static final String TRANSITION_PATH_ROTATE = "transitionPathRotate";
    public static final String TRANSLATION_X = "translationX";
    public static final String TRANSLATION_Y = "translationY";
    public static final String TRANSLATION_Z = "translationZ";
    public static int UNSET = -1;
    public static final String VISIBILITY = "visibility";
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_PHASE = "wavePhase";
    public static final String WAVE_VARIES_BY = "waveVariesBy";
    HashMap<String, ConstraintAttribute> mCustomConstraints;
    int mFramePosition;
    int mTargetId;
    String mTargetString;
    protected int mType;

    static {
    }

    public Key() {
        int r3 = UNSET;
        this.mFramePosition = r3;
        this.mTargetId = r3;
        this.mTargetString = null;
    }

    public abstract void addValues(HashMap<String, ViewSpline> r3);

    public abstract Key clone();

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object mo41clone() throws CloneNotSupportedException {
        return clone();
    }

    public Key copy(Key r3) {
        this.mFramePosition = r3.mFramePosition;
        this.mTargetId = r3.mTargetId;
        this.mTargetString = r3.mTargetString;
        this.mType = r3.mType;
        this.mCustomConstraints = r3.mCustomConstraints;
        return this;
    }

    abstract void getAttributeNames(HashSet<String> r3);

    public int getFramePosition() {
        return this.mFramePosition;
    }

    abstract void load(Context r3, AttributeSet r4);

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

    public void setFramePosition(int r3) {
        this.mFramePosition = r3;
    }

    public void setInterpolation(HashMap<String, Integer> r3) {
    }

    public abstract void setValue(String r3, Object r4);

    public Key setViewId(int r3) {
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
}
