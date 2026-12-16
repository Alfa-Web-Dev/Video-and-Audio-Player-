package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.motion.widget.Key;
import androidx.dynamicanimation.animation.DynamicAnimation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class DynamicAnimation<T extends DynamicAnimation<T>> implements AnimationHandler.AnimationFrameCallback {
    public static final ViewProperty ALPHA = null;
    public static final float MIN_VISIBLE_CHANGE_ALPHA = 0.00390625f;
    public static final float MIN_VISIBLE_CHANGE_PIXELS = 1.0f;
    public static final float MIN_VISIBLE_CHANGE_ROTATION_DEGREES = 0.1f;
    public static final float MIN_VISIBLE_CHANGE_SCALE = 0.002f;
    public static final ViewProperty ROTATION = null;
    public static final ViewProperty ROTATION_X = null;
    public static final ViewProperty ROTATION_Y = null;
    public static final ViewProperty SCALE_X = null;
    public static final ViewProperty SCALE_Y = null;
    public static final ViewProperty SCROLL_X = null;
    public static final ViewProperty SCROLL_Y = null;
    private static final float THRESHOLD_MULTIPLIER = 0.75f;
    public static final ViewProperty TRANSLATION_X = null;
    public static final ViewProperty TRANSLATION_Y = null;
    public static final ViewProperty TRANSLATION_Z = null;
    private static final float UNSET = Float.MAX_VALUE;
    public static final ViewProperty X = null;
    public static final ViewProperty Y = null;
    public static final ViewProperty Z = null;
    private final ArrayList<OnAnimationEndListener> mEndListeners;
    private long mLastFrameTime;
    float mMaxValue;
    float mMinValue;
    private float mMinVisibleChange;
    final FloatPropertyCompat mProperty;
    boolean mRunning;
    boolean mStartValueIsSet;
    final Object mTarget;
    private final ArrayList<OnAnimationUpdateListener> mUpdateListeners;
    float mValue;
    float mVelocity;

    static class MassState {
        float mValue;
        float mVelocity;

        MassState() {
        }
    }

    public interface OnAnimationEndListener {
        void onAnimationEnd(DynamicAnimation r3, boolean r4, float r5, float r6);
    }

    public interface OnAnimationUpdateListener {
        void onAnimationUpdate(DynamicAnimation r3, float r4, float r5);
    }

    public static abstract class ViewProperty extends FloatPropertyCompat<View> {
        /* synthetic */ ViewProperty(String r3, AnonymousClass1 r4) {
            this(r3);
        }

        private ViewProperty(String r3) {
            super(r3);
        }
    }

    static {
        final String r3 = "translationX";
        TRANSLATION_X = new AnonymousClass1(r3);
        final String r4 = "translationY";
        TRANSLATION_Y = new AnonymousClass2(r4);
        final String r5 = "translationZ";
        TRANSLATION_Z = new AnonymousClass3(r5);
        final String r6 = "scaleX";
        SCALE_X = new AnonymousClass4(r6);
        final String r7 = "scaleY";
        SCALE_Y = new AnonymousClass5(r7);
        final String r8 = Key.ROTATION;
        ROTATION = new AnonymousClass6(r8);
        final String r9 = "rotationX";
        ROTATION_X = new AnonymousClass7(r9);
        final String r10 = "rotationY";
        ROTATION_Y = new AnonymousClass8(r10);
        final String r11 = "x";
        X = new AnonymousClass9(r11);
        final String r12 = "y";
        Y = new AnonymousClass10(r12);
        final String r13 = "z";
        Z = new AnonymousClass11(r13);
        final String r14 = "alpha";
        ALPHA = new AnonymousClass12(r14);
        final String r15 = "scrollX";
        SCROLL_X = new AnonymousClass13(r15);
        final String r16 = "scrollY";
        SCROLL_Y = new AnonymousClass14(r16);
    }

    DynamicAnimation(final FloatValueHolder r3) {
        this.mVelocity = 0.0f;
        this.mValue = Float.MAX_VALUE;
        this.mStartValueIsSet = false;
        this.mRunning = false;
        this.mMaxValue = Float.MAX_VALUE;
        this.mMinValue = -Float.MAX_VALUE;
        this.mLastFrameTime = 0;
        this.mEndListeners = new ArrayList();
        this.mUpdateListeners = new ArrayList();
        this.mTarget = null;
        final String r4 = "FloatValueHolder";
        this.mProperty = new AnonymousClass15(this, r4, r3);
        this.mMinVisibleChange = 1.0f;
    }

    private void endAnimationInternal(boolean r5) {
        int r3 = 0;
        this.mRunning = false;
        AnimationHandler.getInstance().removeCallback(this);
        this.mLastFrameTime = 0;
        this.mStartValueIsSet = false;
    L4:
        if (r3 >= this.mEndListeners.size()) goto L9;
        if (this.mEndListeners.get(r3) == null) goto L8;
        this.mEndListeners.get(r3).onAnimationEnd(this, r5, this.mValue, this.mVelocity);
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        removeNullEntries(this.mEndListeners);
    }

    private float getPropertyValue() {
        return this.mProperty.getValue(this.mTarget);
    }

    private static <T> void removeEntry(ArrayList<T> r3, T r4) {
        int r5 = r3.indexOf(r4);
        if (r5 < 0) goto L6;
        r3.set(r5, null);
        return;
    }

    private static <T> void removeNullEntries(ArrayList<T> r3) {
        int r4 = r3.size() - 1;
    L3:
        if (r4 < 0) goto L8;
        if (r3.get(r4) != null) goto L7;
        r3.remove(r4);
    L7:
        r4 = r4 - 1;
        goto L3
    }

    private void startAnimationInternal() {
        if (this.mRunning == true) goto L15;
        this.mRunning = true;
        if (this.mStartValueIsSet == true) goto L7;
        this.mValue = getPropertyValue();
    L7:
        float r3 = this.mValue;
        if (r3 > this.mMaxValue) goto L14;
        if (r3 < this.mMinValue) goto L14;
        AnimationHandler.getInstance().addAnimationFrameCallback(this, 0);
        return;
    L14:
        throw new IllegalArgumentException("Starting value need to be in between min value and max value");
    }

    public T addEndListener(OnAnimationEndListener r3) {
        if (this.mEndListeners.contains(r3) == true) goto L5;
        this.mEndListeners.add(r3);
    L5:
        return this;
    }

    public T addUpdateListener(OnAnimationUpdateListener r3) {
        if (isRunning() == true) goto L9;
        if (this.mUpdateListeners.contains(r3) == true) goto L7;
        this.mUpdateListeners.add(r3);
    L7:
        return this;
    L9:
        throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
    }

    public void cancel() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L9;
        if (this.mRunning == false) goto L10;
        endAnimationInternal(true);
        return;
    L10:
        return;
    L9:
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallback
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean doAnimationFrame(long r5) {
        long r3 = this.mLastFrameTime;
        if (r3 != 0) goto L6;
        this.mLastFrameTime = r5;
        setPropertyValue(this.mValue);
        return false;
    L6:
        this.mLastFrameTime = r5;
        boolean r6 = updateValueAndVelocity(r5 - r3);
        float r7 = Math.min(this.mValue, this.mMaxValue);
        this.mValue = r7;
        float r8 = Math.max(r7, this.mMinValue);
        this.mValue = r8;
        setPropertyValue(r8);
        if (r6 == false) goto L9;
        endAnimationInternal(false);
    L9:
        return r6;
    }

    abstract float getAcceleration(float r3, float r4);

    public float getMinimumVisibleChange() {
        return this.mMinVisibleChange;
    }

    float getValueThreshold() {
        return this.mMinVisibleChange * 0.75f;
    }

    abstract boolean isAtEquilibrium(float r3, float r4);

    public boolean isRunning() {
        return this.mRunning;
    }

    public void removeEndListener(OnAnimationEndListener r3) {
        removeEntry(this.mEndListeners, r3);
    }

    public void removeUpdateListener(OnAnimationUpdateListener r3) {
        removeEntry(this.mUpdateListeners, r3);
    }

    public T setMaxValue(float r3) {
        this.mMaxValue = r3;
        return this;
    }

    public T setMinValue(float r3) {
        this.mMinValue = r3;
        return this;
    }

    public T setMinimumVisibleChange(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        if (r3 <= 0.0f) goto L7;
        this.mMinVisibleChange = r3;
        setValueThreshold(r3 * 0.75f);
        return this;
    L7:
        throw new IllegalArgumentException("Minimum visible change must be positive.");
    }

    void setPropertyValue(float r4) {
        this.mProperty.setValue(this.mTarget, r4);
        int r5 = 0;
    L4:
        if (r5 >= this.mUpdateListeners.size()) goto L9;
        if (this.mUpdateListeners.get(r5) == null) goto L8;
        this.mUpdateListeners.get(r5).onAnimationUpdate(this, this.mValue, this.mVelocity);
    L8:
        r5 = r5 + 1;
        goto L4
    L9:
        removeNullEntries(this.mUpdateListeners);
    }

    public T setStartValue(float r3) {
        this.mValue = r3;
        this.mStartValueIsSet = true;
        return this;
    }

    public T setStartVelocity(float r3) {
        this.mVelocity = r3;
        return this;
    }

    abstract void setValueThreshold(float r3);

    public void start() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L9;
        if (this.mRunning == true) goto L10;
        startAnimationInternal();
        return;
    L10:
        return;
    L9:
        throw new AndroidRuntimeException("Animations may only be started on the main thread");
    }

    abstract boolean updateValueAndVelocity(long r3);

    <K> DynamicAnimation(K r3, FloatPropertyCompat<K> r4) {
        this.mVelocity = 0.0f;
        this.mValue = Float.MAX_VALUE;
        this.mStartValueIsSet = false;
        this.mRunning = false;
        this.mMaxValue = Float.MAX_VALUE;
        this.mMinValue = -Float.MAX_VALUE;
        this.mLastFrameTime = 0;
        this.mEndListeners = new ArrayList();
        this.mUpdateListeners = new ArrayList();
        this.mTarget = r3;
        this.mProperty = r4;
        if (r4 != ROTATION) goto L5;
    L22:
        this.mMinVisibleChange = 0.1f;
        return;
    L5:
        if (r4 == ROTATION_X) goto L22;
        if (r4 == ROTATION_Y) goto L22;
        if (r4 != ALPHA) goto L14;
        this.mMinVisibleChange = 0.00390625f;
        return;
    L14:
        if (r4 != SCALE_X) goto L16;
    L20:
        this.mMinVisibleChange = 0.00390625f;
        return;
    L16:
        if (r4 == SCALE_Y) goto L20;
        this.mMinVisibleChange = 1.0f;
    }
}
