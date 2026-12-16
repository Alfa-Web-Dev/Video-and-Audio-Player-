package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {
    private static final int DEFAULT_ACTIVATION_DELAY = 0;
    private static final int DEFAULT_EDGE_TYPE = 1;
    private static final float DEFAULT_MAXIMUM_EDGE = Float.MAX_VALUE;
    private static final int DEFAULT_MAXIMUM_VELOCITY_DIPS = 1575;
    private static final int DEFAULT_MINIMUM_VELOCITY_DIPS = 315;
    private static final int DEFAULT_RAMP_DOWN_DURATION = 500;
    private static final int DEFAULT_RAMP_UP_DURATION = 500;
    private static final float DEFAULT_RELATIVE_EDGE = 0.2f;
    private static final float DEFAULT_RELATIVE_VELOCITY = 1.0f;
    public static final int EDGE_TYPE_INSIDE = 0;
    public static final int EDGE_TYPE_INSIDE_EXTEND = 1;
    public static final int EDGE_TYPE_OUTSIDE = 2;
    private static final int HORIZONTAL = 0;
    public static final float NO_MAX = Float.MAX_VALUE;
    public static final float NO_MIN = 0.0f;
    public static final float RELATIVE_UNSPECIFIED = 0.0f;
    private static final int VERTICAL = 1;
    private int mActivationDelay;
    private boolean mAlreadyDelayed;
    boolean mAnimating;
    private final Interpolator mEdgeInterpolator;
    private int mEdgeType;
    private boolean mEnabled;
    private boolean mExclusive;
    private float[] mMaximumEdges;
    private float[] mMaximumVelocity;
    private float[] mMinimumVelocity;
    boolean mNeedsCancel;
    boolean mNeedsReset;
    private float[] mRelativeEdges;
    private float[] mRelativeVelocity;
    private Runnable mRunnable;
    final ClampedScroller mScroller;
    final View mTarget;

    private static class ClampedScroller {
        private long mDeltaTime;
        private int mDeltaX;
        private int mDeltaY;
        private int mEffectiveRampDown;
        private int mRampDownDuration;
        private int mRampUpDuration;
        private long mStartTime;
        private long mStopTime;
        private float mStopValue;
        private float mTargetVelocityX;
        private float mTargetVelocityY;

        ClampedScroller() {
            this.mStartTime = Long.MIN_VALUE;
            this.mStopTime = -1;
            this.mDeltaTime = 0;
            this.mDeltaX = 0;
            this.mDeltaY = 0;
        }

        private float getValueAt(long r9) {
            long r3 = this.mStartTime;
            if (r9 >= r3) goto L5;
            return 0.0f;
        L5:
            long r4 = this.mStopTime;
            if (r4 < 0) goto L13;
            if (r9 < r4) goto L13;
            float r5 = this.mStopValue;
            return (1.0f - r5) + (r5 * AutoScrollHelper.constrain((r9 - r4) / this.mEffectiveRampDown, 0.0f, 1.0f));
        L13:
            return AutoScrollHelper.constrain((r9 - r3) / this.mRampUpDuration, 0.0f, 1.0f) * 0.5f;
        }

        private float interpolateValue(float r3) {
            return (((-4.0f) * r3) * r3) + (r3 * 4.0f);
        }

        public void computeScrollDelta() {
            if (this.mDeltaTime == 0) goto L7;
            long r3 = AnimationUtils.currentAnimationTimeMillis();
            float r4 = interpolateValue(getValueAt(r3));
            long r5 = r3 - this.mDeltaTime;
            this.mDeltaTime = r3;
            float r6 = r5 * r4;
            this.mDeltaX = (int) (this.mTargetVelocityX * r6);
            this.mDeltaY = (int) (r6 * this.mTargetVelocityY);
            return;
        L7:
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public int getDeltaX() {
            return this.mDeltaX;
        }

        public int getDeltaY() {
            return this.mDeltaY;
        }

        public int getHorizontalDirection() {
            float r3 = this.mTargetVelocityX;
            return (int) (r3 / Math.abs(r3));
        }

        public int getVerticalDirection() {
            float r3 = this.mTargetVelocityY;
            return (int) (r3 / Math.abs(r3));
        }

        public boolean isFinished() {
            if (this.mStopTime > 0) goto L5;
            return false;
        L5:
            if (AnimationUtils.currentAnimationTimeMillis() <= (this.mStopTime + ((long) this.mEffectiveRampDown))) goto L10;
            return true;
        L10:
            return false;
        }

        public void requestStop() {
            long r3 = AnimationUtils.currentAnimationTimeMillis();
            this.mEffectiveRampDown = AutoScrollHelper.constrain((int) (r3 - this.mStartTime), 0, this.mRampDownDuration);
            this.mStopValue = getValueAt(r3);
            this.mStopTime = r3;
        }

        public void setRampDownDuration(int r3) {
            this.mRampDownDuration = r3;
        }

        public void setRampUpDuration(int r3) {
            this.mRampUpDuration = r3;
        }

        public void setTargetVelocity(float r3, float r4) {
            this.mTargetVelocityX = r3;
            this.mTargetVelocityY = r4;
        }

        public void start() {
            long r3 = AnimationUtils.currentAnimationTimeMillis();
            this.mStartTime = r3;
            this.mStopTime = -1;
            this.mDeltaTime = r3;
            this.mStopValue = 0.5f;
            this.mDeltaX = 0;
            this.mDeltaY = 0;
        }
    }

    private class ScrollAnimationRunnable implements Runnable {
        final /* synthetic */ AutoScrollHelper this$0;

        ScrollAnimationRunnable(AutoScrollHelper r3) {
            this.this$0 = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoScrollHelper r3 = this.this$0;
            if (r3.mAnimating == true) goto L6;
            return;
        L6:
            if (r3.mNeedsReset == false) goto L8;
            r3.mNeedsReset = false;
            r3.mScroller.start();
        L8:
            ClampedScroller r4 = this.this$0.mScroller;
            if (r4.isFinished() == false) goto L11;
        L18:
            this.this$0.mAnimating = false;
            return;
        L11:
            if (this.this$0.shouldAnimate() == false) goto L18;
            AutoScrollHelper r5 = this.this$0;
            if (r5.mNeedsCancel == false) goto L16;
            r5.mNeedsCancel = false;
            r5.cancelTargetTouch();
        L16:
            r4.computeScrollDelta();
            int r6 = r4.getDeltaX();
            int r7 = r4.getDeltaY();
            this.this$0.scrollTargetBy(r6, r7);
            ViewCompat.postOnAnimation(this.this$0.mTarget, this);
        }
    }

    static {
        DEFAULT_ACTIVATION_DELAY = ViewConfiguration.getTapTimeout();
    }

    public AutoScrollHelper(@NonNull View r4) {
        this.mScroller = new ClampedScroller();
        this.mEdgeInterpolator = new AccelerateInterpolator();
        this.mRelativeEdges = new float[]{0.0f, 0.0f};
        this.mMaximumEdges = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.mRelativeVelocity = new float[]{0.0f, 0.0f};
        this.mMinimumVelocity = new float[]{0.0f, 0.0f};
        this.mMaximumVelocity = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.mTarget = r4;
        float r5 = Resources.getSystem().getDisplayMetrics().density;
        float r3 = (int) ((1575.0f * r5) + 0.5f);
        setMaximumVelocity(r3, r3);
        float r6 = (int) ((r5 * 315.0f) + 0.5f);
        setMinimumVelocity(r6, r6);
        setEdgeType(1);
        setMaximumEdges(Float.MAX_VALUE, Float.MAX_VALUE);
        setRelativeEdges(0.2f, 0.2f);
        setRelativeVelocity(1.0f, 1.0f);
        setActivationDelay(DEFAULT_ACTIVATION_DELAY);
        setRampUpDuration(500);
        setRampDownDuration(500);
    }

    private float computeTargetVelocity(int r4, float r5, float r6, float r7) {
        float r8 = getEdgeValue(this.mRelativeEdges[r4], r6, this.mMaximumEdges[r4], r5);
        if (r8 != 0.0f) goto L5;
        return 0.0f;
    L5:
        float r9 = this.mRelativeVelocity[r4];
        float r3 = this.mMinimumVelocity[r4];
        float r10 = this.mMaximumVelocity[r4];
        float r11 = r9 * r7;
        if (r8 <= 0.0f) goto L10;
        return constrain(r8 * r11, r3, r10);
    L10:
        return -constrain((-r8) * r11, r3, r10);
    }

    static float constrain(float r3, float r4, float r5) {
        if (r3 <= r5) goto L6;
        return r5;
    L6:
        if (r3 >= r4) goto L8;
        return r4;
    L8:
        return r3;
    }

    private float constrainEdgeValue(float r6, float r7) {
        if (r7 != 0.0f) goto L5;
        return 0.0f;
    L5:
        int r3 = this.mEdgeType;
        if (r3 == 0) goto L16;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L12;
    L25:
        return 0.0f;
    L12:
        if (r6 >= 0.0f) goto L25;
        return r6 / (-r7);
    L16:
        if (r6 >= r7) goto L25;
        if (r6 < 0.0f) goto L22;
        return 1.0f - (r6 / r7);
    L22:
        if (this.mAnimating == false) goto L25;
        if (r3 != 1) goto L25;
        return 1.0f;
    }

    private float getEdgeValue(float r3, float r4, float r5, float r6) {
        float r7 = constrain(r3 * r4, 0.0f, r5);
        float r8 = constrainEdgeValue(r6, r7);
        float r9 = constrainEdgeValue(r4 - r6, r7) - r8;
        if (r9 >= 0.0f) goto L6;
        float r10 = -this.mEdgeInterpolator.getInterpolation(-r9);
    L9:
        return constrain(r10, -1.0f, 1.0f);
    L6:
        if (r9 <= 0.0f) goto L10;
        r10 = this.mEdgeInterpolator.getInterpolation(r9);
        goto L9
    L10:
        return 0.0f;
    }

    private void requestStop() {
        if (this.mNeedsReset == false) goto L6;
        this.mAnimating = false;
        return;
    L6:
        this.mScroller.requestStop();
    }

    private void startAnimating() {
        if (this.mRunnable != null) goto L5;
        this.mRunnable = new ScrollAnimationRunnable(this);
    L5:
        this.mAnimating = true;
        this.mNeedsReset = true;
        if (this.mAlreadyDelayed == true) goto L10;
        int r3 = this.mActivationDelay;
        if (r3 <= 0) goto L10;
        ViewCompat.postOnAnimationDelayed(this.mTarget, this.mRunnable, r3);
    L11:
        this.mAlreadyDelayed = true;
        return;
    L10:
        this.mRunnable.run();
        goto L11
    }

    public abstract boolean canTargetScrollHorizontally(int r3);

    public abstract boolean canTargetScrollVertically(int r3);

    void cancelTargetTouch() {
        long r3 = SystemClock.uptimeMillis();
        MotionEvent r4 = MotionEvent.obtain(r3, r3, 3, 0.0f, 0.0f, 0);
        this.mTarget.onTouchEvent(r4);
        r4.recycle();
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public boolean isExclusive() {
        return this.mExclusive;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r6, MotionEvent r7) {
        if (this.mEnabled == true) goto L5;
        return false;
    L5:
        int r3 = r7.getActionMasked();
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L9;
    L13:
        requestStop();
    L21:
        if (this.mExclusive == true) goto L23;
    L25:
        return false;
    L23:
        if (this.mAnimating == false) goto L25;
        return true;
    L9:
        if (r3 != 2) goto L11;
    L15:
        this.mScroller.setTargetVelocity(computeTargetVelocity(0, r7.getX(), r6.getWidth(), this.mTarget.getWidth()), computeTargetVelocity(1, r7.getY(), r6.getHeight(), this.mTarget.getHeight()));
        if (this.mAnimating == true) goto L21;
        if (shouldAnimate() == false) goto L21;
        startAnimating();
        goto L21
    L11:
        if (r3 == 3) goto L13;
    L14:
        this.mNeedsCancel = true;
        this.mAlreadyDelayed = false;
        goto L15
    }

    public abstract void scrollTargetBy(int r3, int r4);

    @NonNull
    public AutoScrollHelper setActivationDelay(int r3) {
        this.mActivationDelay = r3;
        return this;
    }

    @NonNull
    public AutoScrollHelper setEdgeType(int r3) {
        this.mEdgeType = r3;
        return this;
    }

    public AutoScrollHelper setEnabled(boolean r3) {
        if (this.mEnabled == false) goto L6;
        if (r3 == true) goto L6;
        requestStop();
    L6:
        this.mEnabled = r3;
        return this;
    }

    public AutoScrollHelper setExclusive(boolean r3) {
        this.mExclusive = r3;
        return this;
    }

    @NonNull
    public AutoScrollHelper setMaximumEdges(float r3, float r4) {
        float[] r5 = this.mMaximumEdges;
        r5[0] = r3;
        r5[1] = r4;
        return this;
    }

    @NonNull
    public AutoScrollHelper setMaximumVelocity(float r4, float r5) {
        float[] r3 = this.mMaximumVelocity;
        r3[0] = r4 / 1000.0f;
        r3[1] = r5 / 1000.0f;
        return this;
    }

    @NonNull
    public AutoScrollHelper setMinimumVelocity(float r4, float r5) {
        float[] r3 = this.mMinimumVelocity;
        r3[0] = r4 / 1000.0f;
        r3[1] = r5 / 1000.0f;
        return this;
    }

    @NonNull
    public AutoScrollHelper setRampDownDuration(int r3) {
        this.mScroller.setRampDownDuration(r3);
        return this;
    }

    @NonNull
    public AutoScrollHelper setRampUpDuration(int r3) {
        this.mScroller.setRampUpDuration(r3);
        return this;
    }

    @NonNull
    public AutoScrollHelper setRelativeEdges(float r3, float r4) {
        float[] r5 = this.mRelativeEdges;
        r5[0] = r3;
        r5[1] = r4;
        return this;
    }

    @NonNull
    public AutoScrollHelper setRelativeVelocity(float r4, float r5) {
        float[] r3 = this.mRelativeVelocity;
        r3[0] = r4 / 1000.0f;
        r3[1] = r5 / 1000.0f;
        return this;
    }

    boolean shouldAnimate() {
        ClampedScroller r3 = this.mScroller;
        int r4 = r3.getVerticalDirection();
        int r5 = r3.getHorizontalDirection();
        if (r4 != 0) goto L5;
    L6:
        if (r5 != 0) goto L8;
        return false;
    L8:
        if (canTargetScrollHorizontally(r5) == false) goto L14;
        return true;
    L14:
        return false;
    L5:
        if (canTargetScrollVertically(r4) == false) goto L6;
        return true;
    }

    static int constrain(int r3, int r4, int r5) {
        if (r3 <= r5) goto L4;
        return r5;
    L4:
        if (r3 >= r4) goto L6;
        return r4;
    L6:
        return r3;
    }
}
