package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ListViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeRefreshLayout extends ViewGroup implements NestedScrollingParent, NestedScrollingChild {
    private static final int ALPHA_ANIMATION_DURATION = 300;
    private static final int ANIMATE_TO_START_DURATION = 200;
    private static final int ANIMATE_TO_TRIGGER_DURATION = 200;
    private static final int CIRCLE_BG_LIGHT = -328966;

    @VisibleForTesting
    static final int CIRCLE_DIAMETER = 40;

    @VisibleForTesting
    static final int CIRCLE_DIAMETER_LARGE = 56;
    private static final float DECELERATE_INTERPOLATION_FACTOR = 2.0f;
    public static final int DEFAULT = 1;
    private static final int DEFAULT_CIRCLE_TARGET = 64;
    public static final int DEFAULT_SLINGSHOT_DISTANCE = -1;
    private static final float DRAG_RATE = 0.5f;
    private static final int INVALID_POINTER = -1;
    public static final int LARGE = 0;
    private static final int[] LAYOUT_ATTRS = null;
    private static final String LOG_TAG = "SwipeRefreshLayout";
    private static final int MAX_ALPHA = 255;
    private static final float MAX_PROGRESS_ANGLE = 0.8f;
    private static final int SCALE_DOWN_DURATION = 150;
    private static final int STARTING_PROGRESS_ALPHA = 76;
    private int mActivePointerId;
    private Animation mAlphaMaxAnimation;
    private Animation mAlphaStartAnimation;
    private final Animation mAnimateToCorrectPosition;
    private final Animation mAnimateToStartPosition;
    private OnChildScrollUpCallback mChildScrollUpCallback;
    private int mCircleDiameter;
    CircleImageView mCircleView;
    private int mCircleViewIndex;
    int mCurrentTargetOffsetTop;
    int mCustomSlingshotDistance;
    private final DecelerateInterpolator mDecelerateInterpolator;
    protected int mFrom;
    private float mInitialDownY;
    private float mInitialMotionY;
    private boolean mIsBeingDragged;
    OnRefreshListener mListener;
    private int mMediumAnimationDuration;
    private boolean mNestedScrollInProgress;
    private final NestedScrollingChildHelper mNestedScrollingChildHelper;
    private final NestedScrollingParentHelper mNestedScrollingParentHelper;
    boolean mNotify;
    protected int mOriginalOffsetTop;
    private final int[] mParentOffsetInWindow;
    private final int[] mParentScrollConsumed;
    CircularProgressDrawable mProgress;
    private Animation.AnimationListener mRefreshListener;
    boolean mRefreshing;
    private boolean mReturningToStart;
    boolean mScale;
    private Animation mScaleAnimation;
    private Animation mScaleDownAnimation;
    private Animation mScaleDownToStartAnimation;
    int mSpinnerOffsetEnd;
    float mStartingScale;
    private View mTarget;
    private float mTotalDragDistance;
    private float mTotalUnconsumed;
    private int mTouchSlop;
    boolean mUsingCustomStart;

    public interface OnChildScrollUpCallback {
        boolean canChildScrollUp(@NonNull SwipeRefreshLayout r3, @Nullable View r4);
    }

    public interface OnRefreshListener {
        void onRefresh();
    }

    static {
        LAYOUT_ATTRS = new int[]{R.attr.enabled};
    }

    public SwipeRefreshLayout(@NonNull Context r3) {
        this(r3, null);
    }

    private void animateOffsetToCorrectPosition(int r3, Animation.AnimationListener r4) {
        this.mFrom = r3;
        this.mAnimateToCorrectPosition.reset();
        this.mAnimateToCorrectPosition.setDuration(200);
        this.mAnimateToCorrectPosition.setInterpolator(this.mDecelerateInterpolator);
        if (r4 == null) goto L5;
        this.mCircleView.setAnimationListener(r4);
    L5:
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mAnimateToCorrectPosition);
    }

    private void animateOffsetToStartPosition(int r3, Animation.AnimationListener r4) {
        if (this.mScale == false) goto L6;
        startScaleDownReturnToStartAnimation(r3, r4);
        return;
    L6:
        this.mFrom = r3;
        this.mAnimateToStartPosition.reset();
        this.mAnimateToStartPosition.setDuration(200);
        this.mAnimateToStartPosition.setInterpolator(this.mDecelerateInterpolator);
        if (r4 == null) goto L9;
        this.mCircleView.setAnimationListener(r4);
    L9:
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mAnimateToStartPosition);
    }

    private void createProgressView() {
        this.mCircleView = new CircleImageView(getContext(), CIRCLE_BG_LIGHT);
        CircularProgressDrawable r3 = new CircularProgressDrawable(getContext());
        this.mProgress = r3;
        r3.setStyle(1);
        this.mCircleView.setImageDrawable(this.mProgress);
        this.mCircleView.setVisibility(8);
        addView(this.mCircleView);
    }

    private void ensureTarget() {
        if (this.mTarget != null) goto L12;
        int r3 = 0;
    L6:
        if (r3 >= getChildCount()) goto L15;
        View r4 = getChildAt(r3);
        if (r4.equals(this.mCircleView) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        this.mTarget = r4;
        return;
    L15:
        return;
    }

    private void finishSpinner(float r3) {
        if (r3 <= this.mTotalDragDistance) goto L6;
        setRefreshing(true, true);
        return;
    L6:
        this.mRefreshing = false;
        this.mProgress.setStartEndTrim(0.0f, 0.0f);
        if (this.mScale == true) goto L9;
        Animation.AnimationListener r4 = new AnonymousClass5(this);
    L10:
        animateOffsetToStartPosition(this.mCurrentTargetOffsetTop, r4);
        this.mProgress.setArrowEnabled(false);
        return;
    L9:
        r4 = null;
        goto L10
    }

    private boolean isAnimationRunning(Animation r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.hasStarted() == true) goto L6;
        return false;
    L6:
        if (r3.hasEnded() == true) goto L12;
        return true;
    L12:
        return false;
    }

    private void moveSpinner(float r12) {
        this.mProgress.setArrowEnabled(true);
        float r3 = Math.min(1.0f, Math.abs(r12 / this.mTotalDragDistance));
        float r4 = (((float) Math.max(((double) r3) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float r5 = Math.abs(r12) - this.mTotalDragDistance;
        int r6 = this.mCustomSlingshotDistance;
        if (r6 <= 0) goto L6;
    L4:
        float r7 = r6;
        double r8 = Math.max(0.0f, Math.min(r5, r7 * 2.0f) / r7) / 4.0f;
        float r9 = ((float) (r8 - Math.pow(r8, 2.0d))) * 2.0f;
        int r10 = this.mOriginalOffsetTop + ((int) ((r7 * r3) + ((r7 * r9) * 2.0f)));
        if (this.mCircleView.getVisibility() == 0) goto L13;
        this.mCircleView.setVisibility(0);
    L13:
        if (this.mScale == true) goto L16;
        this.mCircleView.setScaleX(1.0f);
        this.mCircleView.setScaleY(1.0f);
    L16:
        if (this.mScale == false) goto L19;
        setAnimationProgress(Math.min(1.0f, r12 / this.mTotalDragDistance));
    L19:
        if (r12 >= this.mTotalDragDistance) goto L26;
        if (this.mProgress.getAlpha() > 76) goto L23;
    L30:
        this.mProgress.setStartEndTrim(0.0f, Math.min(MAX_PROGRESS_ANGLE, r4 * MAX_PROGRESS_ANGLE));
        this.mProgress.setArrowScale(Math.min(1.0f, r4));
        this.mProgress.setProgressRotation((((r4 * 0.4f) - 0.25f) + (r9 * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(r10 - this.mCurrentTargetOffsetTop);
        return;
    L23:
        if (isAnimationRunning(this.mAlphaStartAnimation) == true) goto L30;
        startProgressAlphaStartAnimation();
        goto L30
    L26:
        if (this.mProgress.getAlpha() >= 255) goto L30;
        if (isAnimationRunning(this.mAlphaMaxAnimation) == true) goto L30;
        startProgressAlphaMaxAnimation();
        goto L30
    L6:
        if (this.mUsingCustomStart == false) goto L8;
        r6 = this.mSpinnerOffsetEnd - this.mOriginalOffsetTop;
        goto L4
    L8:
        r6 = this.mSpinnerOffsetEnd;
        goto L4
    }

    private void onSecondaryPointerUp(MotionEvent r4) {
        int r3 = r4.getActionIndex();
        if (r4.getPointerId(r3) != this.mActivePointerId) goto L9;
        if (r3 != 0) goto L6;
        int r5 = 1;
    L7:
        this.mActivePointerId = r4.getPointerId(r5);
        return;
    L6:
        r5 = 0;
        goto L7
    }

    private void setColorViewAlpha(int r3) {
        this.mCircleView.getBackground().setAlpha(r3);
        this.mProgress.setAlpha(r3);
    }

    private Animation startAlphaAnimation(final int r3, final int r4) {
        Animation r5 = new AnonymousClass4(this, r3, r4);
        r5.setDuration(300);
        this.mCircleView.setAnimationListener(null);
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(r5);
        return r5;
    }

    private void startDragging(float r4) {
        float r3 = this.mInitialDownY;
        float r5 = r4 - r3;
        int r6 = this.mTouchSlop;
        if (r5 > r6) goto L5;
        return;
    L5:
        if (this.mIsBeingDragged == true) goto L9;
        this.mInitialMotionY = r3 + r6;
        this.mIsBeingDragged = true;
        this.mProgress.setAlpha(76);
        return;
    }

    private void startProgressAlphaMaxAnimation() {
        this.mAlphaMaxAnimation = startAlphaAnimation(this.mProgress.getAlpha(), 255);
    }

    private void startProgressAlphaStartAnimation() {
        this.mAlphaStartAnimation = startAlphaAnimation(this.mProgress.getAlpha(), 76);
    }

    private void startScaleDownReturnToStartAnimation(int r3, Animation.AnimationListener r4) {
        this.mFrom = r3;
        this.mStartingScale = this.mCircleView.getScaleX();
        Animation r5 = new AnonymousClass8(this);
        this.mScaleDownToStartAnimation = r5;
        r5.setDuration(150);
        if (r4 == null) goto L5;
        this.mCircleView.setAnimationListener(r4);
    L5:
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mScaleDownToStartAnimation);
    }

    private void startScaleUpAnimation(Animation.AnimationListener r4) {
        this.mCircleView.setVisibility(0);
        this.mProgress.setAlpha(255);
        Animation r3 = new AnonymousClass2(this);
        this.mScaleAnimation = r3;
        r3.setDuration(this.mMediumAnimationDuration);
        if (r4 == null) goto L5;
        this.mCircleView.setAnimationListener(r4);
    L5:
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mScaleAnimation);
    }

    public boolean canChildScrollUp() {
        OnChildScrollUpCallback r3 = this.mChildScrollUpCallback;
        if (r3 != null) goto L5;
        View r4 = this.mTarget;
        if ((r4 instanceof ListView) == false) goto L11;
        return ListViewCompat.canScrollList((ListView) r4, -1);
    L11:
        return r4.canScrollVertically(-1);
    L5:
        return r3.canChildScrollUp(this, this.mTarget);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float r3, float r4, boolean r5) {
        return this.mNestedScrollingChildHelper.dispatchNestedFling(r3, r4, r5);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float r3, float r4) {
        return this.mNestedScrollingChildHelper.dispatchNestedPreFling(r3, r4);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int r3, int r4, int[] r5, int[] r6) {
        return this.mNestedScrollingChildHelper.dispatchNestedPreScroll(r3, r4, r5, r6);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int r7, int r8, int r9, int r10, int[] r11) {
        return this.mNestedScrollingChildHelper.dispatchNestedScroll(r7, r8, r9, r10, r11);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int r3, int r4) {
        int r5 = this.mCircleViewIndex;
        if (r5 >= 0) goto L6;
        return r4;
    L6:
        if (r4 != (r3 - 1)) goto L8;
        return r5;
    L8:
        if (r4 >= r5) goto L10;
        return r4;
    L10:
        return r4 + 1;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.mNestedScrollingParentHelper.getNestedScrollAxes();
    }

    public int getProgressCircleDiameter() {
        return this.mCircleDiameter;
    }

    public int getProgressViewEndOffset() {
        return this.mSpinnerOffsetEnd;
    }

    public int getProgressViewStartOffset() {
        return this.mOriginalOffsetTop;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.mNestedScrollingChildHelper.hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.mNestedScrollingChildHelper.isNestedScrollingEnabled();
    }

    public boolean isRefreshing() {
        return this.mRefreshing;
    }

    void moveToStart(float r3) {
        int r4 = this.mFrom;
        setTargetOffsetTopAndBottom((r4 + ((int) ((this.mOriginalOffsetTop - r4) * r3))) - this.mCircleView.getTop());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        reset();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r5) {
        ensureTarget();
        int r3 = r5.getActionMasked();
        if (this.mReturningToStart == false) goto L7;
        if (r3 != 0) goto L7;
        this.mReturningToStart = false;
    L7:
        if (isEnabled() == true) goto L9;
    L43:
        return false;
    L9:
        if (this.mReturningToStart == true) goto L43;
        if (canChildScrollUp() == true) goto L43;
        if (this.mRefreshing == true) goto L43;
        if (this.mNestedScrollInProgress == true) goto L43;
        if (r3 != 0) goto L19;
        setTargetOffsetTopAndBottom(this.mOriginalOffsetTop - this.mCircleView.getTop());
        int r4 = r5.getPointerId(0);
        this.mActivePointerId = r4;
        this.mIsBeingDragged = false;
        int r6 = r5.findPointerIndex(r4);
        if (r6 >= 0) goto L40;
        return false;
    L40:
        this.mInitialDownY = r5.getY(r6);
    L42:
        return this.mIsBeingDragged;
    L19:
        if (r3 != 1) goto L21;
    L36:
        this.mIsBeingDragged = false;
        this.mActivePointerId = -1;
        goto L42
    L21:
        if (r3 != 2) goto L23;
        int r7 = this.mActivePointerId;
        if (r7 != (-1)) goto L32;
        Log.e(LOG_TAG, "Got ACTION_MOVE event but don't have an active pointer id.");
        return false;
    L32:
        int r8 = r5.findPointerIndex(r7);
        if (r8 >= 0) goto L35;
        return false;
    L35:
        startDragging(r5.getY(r8));
        goto L42
    L23:
        if (r3 == 3) goto L36;
        if (r3 != 6) goto L42;
        onSecondaryPointerUp(r5);
        goto L42
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        int r8 = getMeasuredWidth();
        int r9 = getMeasuredHeight();
        if (getChildCount() != 0) goto L6;
        return;
    L6:
        if (this.mTarget != null) goto L8;
        ensureTarget();
    L8:
        View r10 = this.mTarget;
        if (r10 != null) goto L11;
        return;
    L11:
        int r11 = getPaddingLeft();
        int r12 = getPaddingTop();
        int r13 = (r8 - getPaddingLeft()) - getPaddingRight();
        r10.layout(r11, r12, r13 + r11, ((r9 - getPaddingTop()) - getPaddingBottom()) + r12);
        int r14 = this.mCircleView.getMeasuredWidth();
        int r15 = this.mCircleView.getMeasuredHeight();
        int r16 = r8 / 2;
        int r17 = r14 / 2;
        int r18 = this.mCurrentTargetOffsetTop;
        this.mCircleView.layout(r16 - r17, r18, r16 + r17, r15 + r18);
    }

    @Override // android.view.View
    public void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);
        if (this.mTarget != null) goto L5;
        ensureTarget();
    L5:
        View r6 = this.mTarget;
        if (r6 == null) goto L16;
        r6.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.mCircleView.measure(View.MeasureSpec.makeMeasureSpec(this.mCircleDiameter, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mCircleDiameter, 1073741824));
        this.mCircleViewIndex = -1;
        int r7 = 0;
    L10:
        if (r7 >= getChildCount()) goto L19;
        if (getChildAt(r7) == this.mCircleView) goto L13;
        r7 = r7 + 1;
        goto L10
    L13:
        this.mCircleViewIndex = r7;
        return;
    L19:
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View r3, float r4, float r5, boolean r6) {
        return dispatchNestedFling(r4, r5, r6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View r3, float r4, float r5) {
        return dispatchNestedPreFling(r4, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View r5, int r6, int r7, int[] r8) {
        if (r7 <= 0) goto L12;
        float r3 = this.mTotalUnconsumed;
        if (r3 <= 0.0f) goto L12;
        float r4 = r7;
        if (r4 <= r3) goto L9;
        r8[1] = r7 - ((int) r3);
        this.mTotalUnconsumed = 0.0f;
    L10:
        moveSpinner(this.mTotalUnconsumed);
        goto L12
    L9:
        this.mTotalUnconsumed = r3 - r4;
        r8[1] = r7;
    L12:
        if (this.mUsingCustomStart == false) goto L19;
        if (r7 <= 0) goto L19;
        if (this.mTotalUnconsumed != 0.0f) goto L19;
        if (Math.abs(r7 - r8[1]) <= 0) goto L19;
        this.mCircleView.setVisibility(8);
    L19:
        int[] r9 = this.mParentScrollConsumed;
        if (dispatchNestedPreScroll(r6 - r8[0], r7 - r8[1], r9, null) == false) goto L23;
        r8[0] = r8[0] + r9[0];
        r8[1] = r8[1] + r9[1];
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View r7, int r8, int r9, int r10, int r11) {
        dispatchNestedScroll(r8, r9, r10, r11, this.mParentOffsetInWindow);
        int r12 = r11 + this.mParentOffsetInWindow[1];
        if (r12 < 0) goto L5;
        return;
    L5:
        if (canChildScrollUp() == true) goto L9;
        float r13 = this.mTotalUnconsumed + Math.abs(r12);
        this.mTotalUnconsumed = r13;
        moveSpinner(r13);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View r3, View r4, int r5) {
        this.mNestedScrollingParentHelper.onNestedScrollAccepted(r3, r4, r5);
        startNestedScroll(r5 & 2);
        this.mTotalUnconsumed = 0.0f;
        this.mNestedScrollInProgress = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View r3, View r4, int r5) {
        if (isEnabled() == true) goto L5;
        return false;
    L5:
        if (this.mReturningToStart == false) goto L7;
        return false;
    L7:
        if (this.mRefreshing == false) goto L9;
        return false;
    L9:
        if ((r5 & 2) == 0) goto L16;
        return true;
    L16:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View r3) {
        this.mNestedScrollingParentHelper.onStopNestedScroll(r3);
        this.mNestedScrollInProgress = false;
        float r4 = this.mTotalUnconsumed;
        if (r4 <= 0.0f) goto L5;
        finishSpinner(r4);
        this.mTotalUnconsumed = 0.0f;
    L5:
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r6) {
        int r3 = r6.getActionMasked();
        if (this.mReturningToStart == false) goto L7;
        if (r3 != 0) goto L7;
        this.mReturningToStart = false;
    L7:
        if (isEnabled() == true) goto L9;
    L58:
        return false;
    L9:
        if (this.mReturningToStart == true) goto L58;
        if (canChildScrollUp() == true) goto L58;
        if (this.mRefreshing == true) goto L58;
        if (this.mNestedScrollInProgress == true) goto L58;
        if (r3 != 0) goto L20;
        this.mActivePointerId = r6.getPointerId(0);
        this.mIsBeingDragged = false;
    L57:
        return true;
    L20:
        if (r3 != 1) goto L22;
        int r4 = r6.findPointerIndex(this.mActivePointerId);
        if (r4 >= 0) goto L52;
        Log.e(LOG_TAG, "Got ACTION_UP event but don't have an active pointer id.");
        return false;
    L52:
        if (this.mIsBeingDragged == false) goto L54;
        float r7 = (r6.getY(r4) - this.mInitialMotionY) * 0.5f;
        this.mIsBeingDragged = false;
        finishSpinner(r7);
    L54:
        this.mActivePointerId = -1;
        return false;
    L22:
        if (r3 != 2) goto L24;
        int r5 = r6.findPointerIndex(this.mActivePointerId);
        if (r5 >= 0) goto L41;
        Log.e(LOG_TAG, "Got ACTION_MOVE event but have an invalid active pointer id.");
        return false;
    L41:
        float r8 = r6.getY(r5);
        startDragging(r8);
        if (this.mIsBeingDragged == false) goto L57;
        float r9 = (r8 - this.mInitialMotionY) * 0.5f;
        if (r9 <= 0.0f) goto L46;
        moveSpinner(r9);
        goto L57
    L46:
        return false;
    L24:
        if (r3 != 3) goto L26;
        return false;
    L26:
        if (r3 != 5) goto L28;
        int r10 = r6.getActionIndex();
        if (r10 >= 0) goto L35;
        Log.e(LOG_TAG, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
        return false;
    L35:
        this.mActivePointerId = r6.getPointerId(r10);
        goto L57
    L28:
        if (r3 != 6) goto L57;
        onSecondaryPointerUp(r6);
        goto L57
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r3) {
        View r4 = this.mTarget;
        if (r4 != null) goto L5;
    L7:
        super.requestDisallowInterceptTouchEvent(r3);
        return;
    L5:
        if (ViewCompat.isNestedScrollingEnabled(r4) == true) goto L7;
    }

    void reset() {
        this.mCircleView.clearAnimation();
        this.mProgress.stop();
        this.mCircleView.setVisibility(8);
        setColorViewAlpha(255);
        if (this.mScale == false) goto L5;
        setAnimationProgress(0.0f);
    L6:
        this.mCurrentTargetOffsetTop = this.mCircleView.getTop();
        return;
    L5:
        setTargetOffsetTopAndBottom(this.mOriginalOffsetTop - this.mCurrentTargetOffsetTop);
        goto L6
    }

    void setAnimationProgress(float r3) {
        this.mCircleView.setScaleX(r3);
        this.mCircleView.setScaleY(r3);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... r3) {
        setColorSchemeResources(r3);
    }

    public void setColorSchemeColors(@ColorInt int... r3) {
        ensureTarget();
        this.mProgress.setColorSchemeColors(r3);
    }

    public void setColorSchemeResources(@ColorRes int... r5) {
        Context r3 = getContext();
        int[] r4 = new int[r5.length];
        int r6 = 0;
    L4:
        if (r6 >= r5.length) goto L6;
        r4[r6] = ContextCompat.getColor(r3, r5[r6]);
        r6 = r6 + 1;
        goto L4
    L6:
        setColorSchemeColors(r4);
    }

    public void setDistanceToTriggerSync(int r3) {
        this.mTotalDragDistance = r3;
    }

    @Override // android.view.View
    public void setEnabled(boolean r3) {
        super.setEnabled(r3);
        if (r3 == true) goto L6;
        reset();
        return;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean r3) {
        this.mNestedScrollingChildHelper.setNestedScrollingEnabled(r3);
    }

    public void setOnChildScrollUpCallback(@Nullable OnChildScrollUpCallback r3) {
        this.mChildScrollUpCallback = r3;
    }

    public void setOnRefreshListener(@Nullable OnRefreshListener r3) {
        this.mListener = r3;
    }

    @Deprecated
    public void setProgressBackgroundColor(int r3) {
        setProgressBackgroundColorSchemeResource(r3);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int r3) {
        this.mCircleView.setBackgroundColor(r3);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int r3) {
        setProgressBackgroundColorSchemeColor(ContextCompat.getColor(getContext(), r3));
    }

    public void setProgressViewEndTarget(boolean r3, int r4) {
        this.mSpinnerOffsetEnd = r4;
        this.mScale = r3;
        this.mCircleView.invalidate();
    }

    public void setProgressViewOffset(boolean r3, int r4, int r5) {
        this.mScale = r3;
        this.mOriginalOffsetTop = r4;
        this.mSpinnerOffsetEnd = r5;
        this.mUsingCustomStart = true;
        reset();
        this.mRefreshing = false;
    }

    public void setRefreshing(boolean r3) {
        if (r3 == true) goto L5;
    L12:
        setRefreshing(r3, false);
        return;
    L5:
        if (this.mRefreshing == r3) goto L12;
        this.mRefreshing = r3;
        if (this.mUsingCustomStart == true) goto L9;
        int r4 = this.mSpinnerOffsetEnd + this.mOriginalOffsetTop;
    L10:
        setTargetOffsetTopAndBottom(r4 - this.mCurrentTargetOffsetTop);
        this.mNotify = false;
        startScaleUpAnimation(this.mRefreshListener);
        return;
    L9:
        r4 = this.mSpinnerOffsetEnd;
        goto L10
    }

    public void setSize(int r3) {
        if (r3 != 0) goto L4;
    L6:
        DisplayMetrics r4 = getResources().getDisplayMetrics();
        if (r3 != 0) goto L9;
        this.mCircleDiameter = (int) (r4.density * 56.0f);
    L10:
        this.mCircleView.setImageDrawable(null);
        this.mProgress.setStyle(r3);
        this.mCircleView.setImageDrawable(this.mProgress);
        return;
    L9:
        this.mCircleDiameter = (int) (r4.density * 40.0f);
        goto L10
    L4:
        if (r3 == 1) goto L6;
    }

    public void setSlingshotDistance(@Px int r3) {
        this.mCustomSlingshotDistance = r3;
    }

    void setTargetOffsetTopAndBottom(int r3) {
        this.mCircleView.bringToFront();
        ViewCompat.offsetTopAndBottom(this.mCircleView, r3);
        this.mCurrentTargetOffsetTop = this.mCircleView.getTop();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int r3) {
        return this.mNestedScrollingChildHelper.startNestedScroll(r3);
    }

    void startScaleDownAnimation(Animation.AnimationListener r4) {
        Animation r3 = new AnonymousClass3(this);
        this.mScaleDownAnimation = r3;
        r3.setDuration(150);
        this.mCircleView.setAnimationListener(r4);
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mScaleDownAnimation);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.mNestedScrollingChildHelper.stopNestedScroll();
    }

    public SwipeRefreshLayout(@NonNull Context r5, @Nullable AttributeSet r6) {
        super(r5, r6);
        this.mRefreshing = false;
        this.mTotalDragDistance = -1.0f;
        this.mParentScrollConsumed = new int[2];
        this.mParentOffsetInWindow = new int[2];
        this.mActivePointerId = -1;
        this.mCircleViewIndex = -1;
        this.mRefreshListener = new AnonymousClass1(this);
        this.mAnimateToCorrectPosition = new AnonymousClass6(this);
        this.mAnimateToStartPosition = new AnonymousClass7(this);
        this.mTouchSlop = ViewConfiguration.get(r5).getScaledTouchSlop();
        this.mMediumAnimationDuration = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.mDecelerateInterpolator = new DecelerateInterpolator(2.0f);
        DisplayMetrics r3 = getResources().getDisplayMetrics();
        this.mCircleDiameter = (int) (r3.density * 40.0f);
        createProgressView();
        setChildrenDrawingOrderEnabled(true);
        int r4 = (int) (r3.density * 64.0f);
        this.mSpinnerOffsetEnd = r4;
        this.mTotalDragDistance = r4;
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
        this.mNestedScrollingChildHelper = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        int r7 = -this.mCircleDiameter;
        this.mCurrentTargetOffsetTop = r7;
        this.mOriginalOffsetTop = r7;
        moveToStart(1.0f);
        TypedArray r8 = r5.obtainStyledAttributes(r6, LAYOUT_ATTRS);
        setEnabled(r8.getBoolean(0, true));
        r8.recycle();
    }

    private void setRefreshing(boolean r3, boolean r4) {
        if (this.mRefreshing == r3) goto L10;
        this.mNotify = r4;
        ensureTarget();
        this.mRefreshing = r3;
        if (r3 == false) goto L8;
        animateOffsetToCorrectPosition(this.mCurrentTargetOffsetTop, this.mRefreshListener);
        return;
    L8:
        startScaleDownAnimation(this.mRefreshListener);
        return;
    }
}
