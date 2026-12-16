package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.BuildCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.DifferentialMotionFlingController;
import androidx.core.view.DifferentialMotionFlingTarget;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView {
    private static final AccessibilityDelegate ACCESSIBILITY_DELEGATE = null;
    static final int ANIMATED_SCROLL_GAP = 250;
    private static final float DECELERATION_RATE = 0.0f;
    private static final int DEFAULT_SMOOTH_SCROLL_DURATION = 250;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    static final float MAX_SCROLL_FACTOR = 0.5f;
    private static final int[] SCROLLVIEW_STYLEABLE = null;
    private static final float SCROLL_FRICTION = 0.015f;
    private static final String TAG = "NestedScrollView";
    private int mActivePointerId;
    private final NestedScrollingChildHelper mChildHelper;
    private View mChildToScrollTo;

    @VisibleForTesting
    DifferentialMotionFlingController mDifferentialMotionFlingController;

    @VisibleForTesting
    final DifferentialMotionFlingTargetImpl mDifferentialMotionFlingTarget;

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public EdgeEffect mEdgeGlowBottom;

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public EdgeEffect mEdgeGlowTop;
    private boolean mFillViewport;
    private boolean mIsBeingDragged;
    private boolean mIsLaidOut;
    private boolean mIsLayoutDirty;
    private int mLastMotionY;
    private long mLastScroll;
    private int mLastScrollerY;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private int mNestedYOffset;
    private OnScrollChangeListener mOnScrollChangeListener;
    private final NestedScrollingParentHelper mParentHelper;
    private final float mPhysicalCoeff;
    private SavedState mSavedState;
    private final int[] mScrollConsumed;
    private final int[] mScrollOffset;
    private OverScroller mScroller;
    private boolean mSmoothScrollingEnabled;
    private final Rect mTempRect;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private float mVerticalScrollFactor;

    static class AccessibilityDelegate extends AccessibilityDelegateCompat {
        AccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View r3, AccessibilityEvent r4) {
            super.onInitializeAccessibilityEvent(r3, r4);
            NestedScrollView r5 = (NestedScrollView) r3;
            r4.setClassName(ScrollView.class.getName());
            if (r5.getScrollRange() <= 0) goto L5;
            boolean r6 = true;
        L6:
            r4.setScrollable(r6);
            r4.setScrollX(r5.getScrollX());
            r4.setScrollY(r5.getScrollY());
            AccessibilityRecordCompat.setMaxScrollX(r4, r5.getScrollX());
            AccessibilityRecordCompat.setMaxScrollY(r4, r5.getScrollRange());
            return;
        L5:
            r6 = false;
            goto L6
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View r3, AccessibilityNodeInfoCompat r4) {
            super.onInitializeAccessibilityNodeInfo(r3, r4);
            NestedScrollView r5 = (NestedScrollView) r3;
            r4.setClassName(ScrollView.class.getName());
            if (r5.isEnabled() == false) goto L13;
            int r6 = r5.getScrollRange();
            if (r6 <= 0) goto L14;
            r4.setScrollable(true);
            if (r5.getScrollY() <= 0) goto L10;
            r4.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
            r4.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
        L10:
            if (r5.getScrollY() >= r6) goto L15;
            r4.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
            r4.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
            return;
        L15:
            return;
        L14:
            return;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View r5, int r6, Bundle r7) {
            if (super.performAccessibilityAction(r5, r6, r7) == false) goto L5;
            return true;
        L5:
            NestedScrollView r8 = (NestedScrollView) r5;
            if (r8.isEnabled() == true) goto L8;
            return false;
        L8:
            int r9 = r8.getHeight();
            Rect r3 = new Rect();
            if (r8.getMatrix().isIdentity() == false) goto L14;
            if (r8.getGlobalVisibleRect(r3) == false) goto L14;
            r9 = r3.height();
        L14:
            if (r6 != 4096) goto L16;
        L27:
            int r10 = (r9 - r8.getPaddingBottom()) - r8.getPaddingTop();
            int r11 = Math.min(r8.getScrollY() + r10, r8.getScrollRange());
            if (r11 == r8.getScrollY()) goto L31;
            r8.smoothScrollTo(0, r11, true);
            return true;
        L31:
            return false;
        L16:
            if (r6 != 8192) goto L18;
        L22:
            int r12 = (r9 - r8.getPaddingBottom()) - r8.getPaddingTop();
            int r13 = Math.max(r8.getScrollY() - r12, 0);
            if (r13 == r8.getScrollY()) goto L26;
            r8.smoothScrollTo(0, r13, true);
            return true;
        L26:
            return false;
        L18:
            if (r6 == 16908344) goto L22;
            if (r6 == 16908346) goto L27;
            return false;
        }
    }

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static boolean getClipToPadding(ViewGroup r3) {
            return r3.getClipToPadding();
        }
    }

    @RequiresApi(35)
    private static final class Api35Impl {
        private Api35Impl() {
        }

        public static void setFrameContentVelocity(View r3, float r4) {
            r3.setFrameContentVelocity(r4);     // Catch: LinkageError -> L4
            return;
        }
    }

    class DifferentialMotionFlingTargetImpl implements DifferentialMotionFlingTarget {
        final /* synthetic */ NestedScrollView this$0;

        DifferentialMotionFlingTargetImpl(NestedScrollView r3) {
            this.this$0 = r3;
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public float getScaledScrollFactor() {
            return -this.this$0.getVerticalScrollFactorCompat();
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public boolean startDifferentialMotionFling(float r3) {
            if (r3 != 0.0f) goto L6;
            return false;
        L6:
            stopDifferentialMotionFling();
            this.this$0.fling((int) r3);
            return true;
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public void stopDifferentialMotionFling() {
            NestedScrollView.access$000(this.this$0).abortAnimation();
        }
    }

    public interface OnScrollChangeListener {
        void onScrollChange(@NonNull NestedScrollView r3, int r4, int r5, int r6, int r7);
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        public int scrollPosition;

        static {
            CREATOR = new AnonymousClass1();
        }

        SavedState(Parcelable r3) {
            super(r3);
        }

        @NonNull
        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.scrollPosition + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeInt(this.scrollPosition);
        }

        SavedState(Parcel r3) {
            super(r3);
            this.scrollPosition = r3.readInt();
        }
    }

    static {
        DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        ACCESSIBILITY_DELEGATE = new AccessibilityDelegate();
        SCROLLVIEW_STYLEABLE = new int[]{R.attr.fillViewport};
    }

    public NestedScrollView(@NonNull Context r3) {
        this(r3, null);
    }

    private void abortAnimatedScroll() {
        this.mScroller.abortAnimation();
        stopNestedScroll(1);
    }

    static /* synthetic */ OverScroller access$000(NestedScrollView r3) {
        return r3.mScroller;
    }

    private boolean canOverScroll() {
        int r3 = getOverScrollMode();
        if (r3 == 0) goto L10;
        if (r3 == 1) goto L6;
        return false;
    L6:
        if (getScrollRange() > 0) goto L10;
        return false;
    L10:
        return true;
    }

    private boolean canScroll() {
        if (getChildCount() <= 0) goto L8;
        View r3 = getChildAt(0);
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        if (((r3.getHeight() + r4.topMargin) + r4.bottomMargin) <= ((getHeight() - getPaddingTop()) - getPaddingBottom())) goto L8;
        return true;
    L8:
        return false;
    }

    private static int clamp(int r3, int r4, int r5) {
        if (r4 >= r5) goto L10;
        if (r3 >= 0) goto L6;
        return 0;
    L6:
        if ((r4 + r3) > r5) goto L8;
        return r3;
    L8:
        return r5 - r4;
    L10:
        return 0;
    }

    private void doScrollY(int r3) {
        if (r3 != 0) goto L4;
        return;
    L4:
        if (this.mSmoothScrollingEnabled == false) goto L7;
        smoothScrollBy(0, r3);
        return;
    L7:
        scrollBy(0, r3);
    }

    private boolean edgeEffectFling(int r4) {
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) goto L11;
        if (shouldAbsorb(this.mEdgeGlowTop, r4) == false) goto L8;
        this.mEdgeGlowTop.onAbsorb(r4);
        return true;
    L8:
        fling(-r4);
        return true;
    L11:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) goto L18;
        int r5 = -r4;
        if (shouldAbsorb(this.mEdgeGlowBottom, r5) == false) goto L16;
        this.mEdgeGlowBottom.onAbsorb(r5);
        return true;
    L16:
        fling(r5);
        return true;
    L18:
        return false;
    }

    private void endTouchDrag() {
        this.mActivePointerId = -1;
        this.mIsBeingDragged = false;
        recycleVelocityTracker();
        stopNestedScroll(0);
        this.mEdgeGlowTop.onRelease();
        this.mEdgeGlowBottom.onRelease();
    }

    private View findFocusableViewInBounds(boolean r13, int r14, int r15) {
        ArrayList<View> r3 = getFocusables(2);
        int r4 = r3.size();
        View r5 = null;
        int r6 = 0;
        boolean r7 = false;
    L3:
        if (r6 >= r4) goto L31;
        View r8 = r3.get(r6);
        int r9 = r8.getTop();
        int r10 = r8.getBottom();
        if (r14 >= r10) goto L30;
        if (r9 >= r15) goto L30;
        if (r14 >= r9) goto L11;
        if (r10 >= r15) goto L11;
        boolean r11 = true;
    L12:
        if (r5 != null) goto L14;
        r5 = r8;
        r7 = r11;
        goto L30
    L14:
        if (r13 == true) goto L16;
    L17:
        if (r13 == false) goto L19;
    L21:
        boolean r12 = false;
    L22:
        if (r7 == false) goto L26;
        if (r11 == false) goto L30;
        if (r12 == false) goto L30;
    L29:
        r5 = r8;
        goto L30
    L26:
        if (r11 == false) goto L28;
        r5 = r8;
        r7 = true;
        goto L30
    L28:
        if (r12 == false) goto L30;
    L19:
        if (r10 <= r5.getBottom()) goto L21;
    L20:
        r12 = true;
        goto L22
    L16:
        if (r9 < r5.getTop()) goto L20;
    L11:
        r11 = false;
    L30:
        r6 = r6 + 1;
        goto L3
    L31:
        return r5;
    }

    private float getSplineFlingDistance(int r9) {
        double r3 = Math.log((Math.abs(r9) * INFLEXION) / (this.mPhysicalCoeff * SCROLL_FRICTION));
        float r10 = DECELERATION_RATE;
        return (float) (((double) (this.mPhysicalCoeff * SCROLL_FRICTION)) * Math.exp((r10 / (((double) r10) - 1.0d)) * r3));
    }

    private boolean inChild(int r5, int r6) {
        if (getChildCount() <= 0) goto L14;
        int r3 = getScrollY();
        View r4 = getChildAt(0);
        if (r6 < (r4.getTop() - r3)) goto L14;
        if (r6 >= (r4.getBottom() - r3)) goto L14;
        if (r5 < r4.getLeft()) goto L14;
        if (r5 >= r4.getRight()) goto L14;
        return true;
    L14:
        return false;
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker r3 = this.mVelocityTracker;
        if (r3 != null) goto L6;
        this.mVelocityTracker = VelocityTracker.obtain();
        return;
    L6:
        r3.clear();
    }

    private void initScrollView() {
        this.mScroller = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration r3 = ViewConfiguration.get(getContext());
        this.mTouchSlop = r3.getScaledTouchSlop();
        this.mMinimumVelocity = r3.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = r3.getScaledMaximumFlingVelocity();
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker != null) goto L6;
        this.mVelocityTracker = VelocityTracker.obtain();
        return;
    }

    private void initializeTouchDrag(int r3, int r4) {
        this.mLastMotionY = r3;
        this.mActivePointerId = r4;
        startNestedScroll(2, 0);
    }

    private boolean isOffScreen(View r3) {
        return !isWithinDeltaOfScreen(r3, 0, getHeight());
    }

    private static boolean isViewDescendantOf(View r3, View r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        Object r5 = r3.getParent();
        if ((r5 instanceof ViewGroup) == true) goto L8;
        return false;
    L8:
        if (isViewDescendantOf((View) r5, r4) == false) goto L12;
        return true;
    L12:
        return false;
    }

    private boolean isWithinDeltaOfScreen(View r3, int r4, int r5) {
        r3.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(r3, this.mTempRect);
        if ((this.mTempRect.bottom + r4) >= getScrollY()) goto L5;
        return false;
    L5:
        if ((this.mTempRect.top - r4) > (getScrollY() + r5)) goto L10;
        return true;
    L10:
        return false;
    }

    private void onNestedScrollInternal(int r11, int r12, @Nullable int[] r13) {
        int r3 = getScrollY();
        scrollBy(0, r11);
        int r4 = getScrollY() - r3;
        if (r13 == null) goto L5;
        r13[1] = r13[1] + r4;
    L5:
        NestedScrollingChildHelper r5 = this.mChildHelper;
        r5.dispatchNestedScroll(0, r4, 0, r11 - r4, null, r12, r13);
    }

    private void onSecondaryPointerUp(MotionEvent r4) {
        int r3 = r4.getActionIndex();
        if (r4.getPointerId(r3) != this.mActivePointerId) goto L11;
        if (r3 != 0) goto L6;
        int r5 = 1;
    L7:
        this.mLastMotionY = (int) r4.getY(r5);
        this.mActivePointerId = r4.getPointerId(r5);
        VelocityTracker r6 = this.mVelocityTracker;
        if (r6 == null) goto L12;
        r6.clear();
        return;
    L12:
        return;
    L6:
        r5 = 0;
        goto L7
    }

    private void recycleVelocityTracker() {
        VelocityTracker r3 = this.mVelocityTracker;
        if (r3 == null) goto L6;
        r3.recycle();
        this.mVelocityTracker = null;
        return;
    }

    private int releaseVerticalGlow(int r4, float r5) {
        float r6 = r5 / getWidth();
        float r7 = r4 / getHeight();
        float r3 = 0.0f;
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) goto L9;
        float r8 = -EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, -r7, r6);
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) != 0.0f) goto L7;
        this.mEdgeGlowTop.onRelease();
    L7:
        r3 = r8;
    L13:
        int r9 = Math.round(r3 * getHeight());
        if (r9 == 0) goto L16;
        invalidate();
    L16:
        return r9;
    L9:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) goto L13;
        r8 = EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, r7, 1.0f - r6);
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) != 0.0f) goto L7;
        this.mEdgeGlowBottom.onRelease();
        goto L7
    }

    private void runAnimatedScroll(boolean r3) {
        if (r3 == false) goto L5;
        startNestedScroll(2, 1);
    L6:
        this.mLastScrollerY = getScrollY();
        postInvalidateOnAnimation();
        return;
    L5:
        stopNestedScroll(1);
        goto L6
    }

    private boolean scrollAndFocus(int r7, int r8, int r9) {
        int r3 = getHeight();
        int r4 = getScrollY();
        int r5 = r3 + r4;
        boolean r6 = false;
        if (r7 != 33) goto L5;
        boolean r10 = true;
    L6:
        View r11 = findFocusableViewInBounds(r10, r8, r9);
        if (r11 != null) goto L9;
        r11 = this;
    L9:
        if (r8 < r4) goto L12;
        if (r9 > r5) goto L12;
    L17:
        if (r11 == findFocus()) goto L19;
        r11.requestFocus(r7);
    L19:
        return r6;
    L12:
        if (r10 == false) goto L14;
        int r12 = r8 - r4;
    L15:
        scrollBy(r12, 0, 1, true);
        r6 = true;
        goto L17
    L14:
        r12 = r9 - r5;
        goto L15
    L5:
        r10 = false;
        goto L6
    }

    private int scrollBy(int r19, int r20, int r21, boolean r22) {
        if (r21 != 1) goto L5;
        startNestedScroll(2, r21);
    L5:
        boolean r13 = false;
        if (dispatchNestedPreScroll(0, r19, this.mScrollConsumed, this.mScrollOffset, r21) == false) goto L8;
        int r3 = r19 - this.mScrollConsumed[1];
        int r14 = this.mScrollOffset[1];
        int r4 = r3;
    L9:
        int r5 = getScrollY();
        int r6 = getScrollRange();
        if (canOverScroll() == false) goto L13;
        if (r22 == true) goto L13;
        boolean r15 = true;
    L14:
        int r8 = r4;
        if (overScrollByCompat(0, r4, 0, r5, 0, r6, 0, 0, true) == true) goto L17;
    L19:
        boolean r16 = false;
    L20:
        int r7 = getScrollY() - r5;
        int[] r9 = this.mScrollConsumed;
        r9[1] = 0;
        dispatchNestedScroll(0, r7, 0, r8 - r7, this.mScrollOffset, r21, r9);
        int r17 = r14 + this.mScrollOffset[1];
        int r10 = r8 - this.mScrollConsumed[1];
        int r11 = r5 + r10;
        if (r11 >= 0) goto L26;
        if (r15 == false) goto L32;
        EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, (-r10) / getHeight(), r20 / getWidth());
        if (this.mEdgeGlowBottom.isFinished() == true) goto L32;
        this.mEdgeGlowBottom.onRelease();
    L32:
        if (this.mEdgeGlowTop.isFinished() == true) goto L34;
    L37:
        postInvalidateOnAnimation();
    L38:
        if (r13 == false) goto L43;
        if (r21 != 0) goto L43;
        VelocityTracker r12 = this.mVelocityTracker;
        if (r12 == null) goto L43;
        r12.clear();
    L43:
        if (r21 != 1) goto L45;
        stopNestedScroll(r21);
        this.mEdgeGlowTop.onRelease();
        this.mEdgeGlowBottom.onRelease();
    L45:
        return r17;
    L34:
        if (this.mEdgeGlowBottom.isFinished() == false) goto L37;
        r13 = r16;
        goto L38
    L26:
        if (r11 <= r6) goto L32;
        if (r15 == false) goto L32;
        EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, r10 / getHeight(), 1.0f - (r20 / getWidth()));
        if (this.mEdgeGlowTop.isFinished() == true) goto L32;
        this.mEdgeGlowTop.onRelease();
        goto L32
    L17:
        if (hasNestedScrollingParent(r21) == true) goto L19;
        r16 = true;
    L13:
        r15 = false;
        goto L14
    L8:
        r4 = r19;
        r14 = 0;
        goto L9
    }

    private void scrollToChild(View r3) {
        r3.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(r3, this.mTempRect);
        int r4 = computeScrollDeltaToGetChildRectOnScreen(this.mTempRect);
        if (r4 == 0) goto L6;
        scrollBy(0, r4);
        return;
    }

    private boolean scrollToChildRect(Rect r3, boolean r4) {
        int r5 = computeScrollDeltaToGetChildRectOnScreen(r3);
        if (r5 == 0) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L11;
        if (r4 == false) goto L10;
        scrollBy(0, r5);
        return r6;
    L10:
        smoothScrollBy(0, r5);
    L11:
        return r6;
    L5:
        r6 = false;
        goto L6
    }

    private boolean shouldAbsorb(@NonNull EdgeEffect r3, int r4) {
        if (r4 <= 0) goto L6;
        return true;
    L6:
        if (getSplineFlingDistance(-r4) >= (EdgeEffectCompat.getDistance(r3) * getHeight())) goto L8;
        return true;
    L8:
        return false;
    }

    private boolean stopGlowAnimations(MotionEvent r6) {
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) goto L5;
        EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, 0.0f, r6.getX() / getWidth());
        boolean r3 = true;
    L7:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) goto L10;
        EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, 0.0f, 1.0f - (r6.getX() / getWidth()));
        return true;
    L10:
        return r3;
    L5:
        r3 = false;
        goto L7
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View r3) {
        if (getChildCount() > 0) goto L7;
        super.addView(r3);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public boolean arrowScroll(int r9) {
        View r3 = findFocus();
        if (r3 != this) goto L5;
        r3 = null;
    L5:
        View r4 = FocusFinder.getInstance().findNextFocus(this, r3, r9);
        int r5 = getMaxScrollAmount();
        if (r4 == null) goto L11;
        if (isWithinDeltaOfScreen(r4, r5, getHeight()) == false) goto L11;
        r4.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(r4, this.mTempRect);
        scrollBy(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect), 0, 1, true);
        r4.requestFocus(r9);
    L25:
        if (r3 != null) goto L27;
    L31:
        return true;
    L27:
        if (r3.isFocused() == false) goto L31;
        if (isOffScreen(r3) == false) goto L31;
        int r10 = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(r10);
    L11:
        if (r9 == 33) goto L13;
    L15:
        if (r9 == 130) goto L17;
    L19:
        if (r5 != 0) goto L21;
        return false;
    L21:
        if (r9 == 130) goto L24;
        r5 = -r5;
    L24:
        scrollBy(r5, 0, 1, true);
        goto L25
    L17:
        if (getChildCount() <= 0) goto L19;
        View r6 = getChildAt(0);
        FrameLayout.LayoutParams r7 = (FrameLayout.LayoutParams) r6.getLayoutParams();
        r5 = Math.min((r6.getBottom() + r7.bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), r5);
        goto L19
    L13:
        if (getScrollY() >= r5) goto L15;
        r5 = getScrollY();
        goto L19
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.isFinished() == false) goto L5;
        return;
    L5:
        this.mScroller.computeScrollOffset();
        int r3 = this.mScroller.getCurrY();
        int r4 = consumeFlingInVerticalStretch(r3 - this.mLastScrollerY);
        this.mLastScrollerY = r3;
        int[] r5 = this.mScrollConsumed;
        r5[1] = 0;
        dispatchNestedPreScroll(0, r4, r5, null, 1);
        int r6 = r4 - this.mScrollConsumed[1];
        int r7 = getScrollRange();
        if (BuildCompat.isAtLeastV() == false) goto L8;
        Api35Impl.setFrameContentVelocity(this, Math.abs(this.mScroller.getCurrVelocity()));
    L8:
        if (r6 == 0) goto L11;
        int r8 = getScrollY();
        overScrollByCompat(0, r6, getScrollX(), r8, 0, r7, 0, 0, false);
        int r9 = getScrollY() - r8;
        int r10 = r6 - r9;
        int[] r11 = this.mScrollConsumed;
        r11[1] = 0;
        dispatchNestedScroll(0, r9, 0, r10, this.mScrollOffset, 1, r11);
        r6 = r10 - this.mScrollConsumed[1];
    L11:
        if (r6 == 0) goto L25;
        int r12 = getOverScrollMode();
        if (r12 == 0) goto L16;
        if (r12 != 1) goto L23;
        if (r7 > 0) goto L16;
    L23:
        abortAnimatedScroll();
    L16:
        if (r6 >= 0) goto L21;
        if (this.mEdgeGlowTop.isFinished() == false) goto L23;
        this.mEdgeGlowTop.onAbsorb((int) this.mScroller.getCurrVelocity());
        goto L23
    L21:
        if (this.mEdgeGlowBottom.isFinished() == false) goto L23;
        this.mEdgeGlowBottom.onAbsorb((int) this.mScroller.getCurrVelocity());
    L25:
        if (this.mScroller.isFinished() == true) goto L28;
        postInvalidateOnAnimation();
        return;
    L28:
        stopNestedScroll(1);
    }

    protected int computeScrollDeltaToGetChildRectOnScreen(Rect r11) {
        if (getChildCount() != 0) goto L5;
        return 0;
    L5:
        int r3 = getHeight();
        int r4 = getScrollY();
        int r5 = r4 + r3;
        int r6 = getVerticalFadingEdgeLength();
        if (r11.top <= 0) goto L8;
        r4 = r4 + r6;
    L8:
        View r7 = getChildAt(0);
        FrameLayout.LayoutParams r8 = (FrameLayout.LayoutParams) r7.getLayoutParams();
        if (r11.bottom >= ((r7.getHeight() + r8.topMargin) + r8.bottomMargin)) goto L11;
        int r9 = r5 - r6;
    L12:
        int r10 = r11.bottom;
        if (r10 <= r9) goto L23;
        if (r11.top <= r4) goto L23;
        if (r11.height() <= r3) goto L19;
        int r12 = r11.top - r4;
    L21:
        return Math.min(r12, (r7.getBottom() + r8.bottomMargin) - r5);
    L19:
        r12 = r11.bottom - r9;
    L23:
        if (r11.top >= r4) goto L31;
        if (r10 >= r9) goto L31;
        if (r11.height() <= r3) goto L28;
        int r13 = 0 - (r9 - r11.bottom);
    L30:
        return Math.max(r13, -getScrollY());
    L28:
        r13 = 0 - (r4 - r11.top);
    L31:
        return 0;
    L11:
        r9 = r5;
        goto L12
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int computeVerticalScrollRange() {
        int r3 = getChildCount();
        int r4 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (r3 != 0) goto L5;
        return r4;
    L5:
        View r5 = getChildAt(0);
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r5.getLayoutParams();
        int r7 = r5.getBottom() + r6.bottomMargin;
        int r8 = getScrollY();
        int r9 = Math.max(0, r7 - r4);
        if (r8 < 0) goto L8;
        if (r8 > r9) goto L11;
        return r7;
    L11:
        return r7 + (r8 - r9);
    L8:
        return r7 - r8;
    }

    int consumeFlingInVerticalStretch(int r6) {
        int r3 = getHeight();
        if (r6 > 0) goto L5;
    L11:
        if (r6 < 0) goto L13;
        return r6;
    L13:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) goto L20;
        float r4 = r3;
        int r5 = Math.round((r4 / FLING_DESTRETCH_FACTOR) * EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, (r6 * FLING_DESTRETCH_FACTOR) / r4, 0.5f));
        if (r5 == r6) goto L18;
        this.mEdgeGlowBottom.finish();
    L18:
        return r6 - r5;
    L20:
        return r6;
    L5:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) goto L11;
        int r7 = Math.round(((-r3) / FLING_DESTRETCH_FACTOR) * EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, ((-r6) * FLING_DESTRETCH_FACTOR) / r3, 0.5f));
        if (r7 == r6) goto L10;
        this.mEdgeGlowTop.finish();
    L10:
        return r6 - r7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r3) {
        if (super.dispatchKeyEvent(r3) == false) goto L5;
        return true;
    L5:
        if (executeKeyEvent(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float r3, float r4, boolean r5) {
        return this.mChildHelper.dispatchNestedFling(r3, r4, r5);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float r3, float r4) {
        return this.mChildHelper.dispatchNestedPreFling(r3, r4);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int r7, int r8, @Nullable int[] r9, @Nullable int[] r10, int r11) {
        return this.mChildHelper.dispatchNestedPreScroll(r7, r8, r9, r10, r11);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public void dispatchNestedScroll(int r9, int r10, int r11, int r12, @Nullable int[] r13, int r14, @NonNull int[] r15) {
        this.mChildHelper.dispatchNestedScroll(r9, r10, r11, r12, r13, r14, r15);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas r10) {
        super.draw(r10);
        int r3 = getScrollY();
        int r4 = 0;
        if (this.mEdgeGlowTop.isFinished() == true) goto L16;
        int r5 = r10.save();
        int r6 = getWidth();
        int r7 = getHeight();
        int r8 = Math.min(0, r3);
        if (Api21Impl.getClipToPadding(this) == false) goto L7;
        r6 = r6 - (getPaddingLeft() + getPaddingRight());
        int r9 = getPaddingLeft();
    L9:
        if (Api21Impl.getClipToPadding(this) == false) goto L11;
        r7 = r7 - (getPaddingTop() + getPaddingBottom());
        r8 = r8 + getPaddingTop();
    L11:
        r10.translate(r9, r8);
        this.mEdgeGlowTop.setSize(r6, r7);
        if (this.mEdgeGlowTop.draw(r10) == false) goto L14;
        postInvalidateOnAnimation();
    L14:
        r10.restoreToCount(r5);
        goto L16
    L7:
        r9 = 0;
    L16:
        if (this.mEdgeGlowBottom.isFinished() == true) goto L28;
        int r11 = r10.save();
        int r12 = getWidth();
        int r13 = getHeight();
        int r14 = Math.max(getScrollRange(), r3) + r13;
        if (Api21Impl.getClipToPadding(this) == false) goto L21;
        r12 = r12 - (getPaddingLeft() + getPaddingRight());
        r4 = getPaddingLeft();
    L21:
        if (Api21Impl.getClipToPadding(this) == false) goto L23;
        r13 = r13 - (getPaddingTop() + getPaddingBottom());
        r14 = r14 - getPaddingBottom();
    L23:
        r10.translate(r4 - r12, r14);
        r10.rotate(180.0f, r12, 0.0f);
        this.mEdgeGlowBottom.setSize(r12, r13);
        if (this.mEdgeGlowBottom.draw(r10) == false) goto L26;
        postInvalidateOnAnimation();
    L26:
        r10.restoreToCount(r11);
        return;
    }

    public boolean executeKeyEvent(@NonNull KeyEvent r6) {
        this.mTempRect.setEmpty();
        int r3 = 130;
        if (canScroll() == true) goto L20;
        if (isFocused() == true) goto L7;
    L18:
        return false;
    L7:
        if (r6.getKeyCode() == 4) goto L18;
        View r7 = findFocus();
        if (r7 != this) goto L11;
        r7 = null;
    L11:
        View r8 = FocusFinder.getInstance().findNextFocus(this, r7, 130);
        if (r8 == null) goto L18;
        if (r8 == this) goto L18;
        if (r8.requestFocus(130) == false) goto L18;
        return true;
    L20:
        if (r6.getAction() != 0) goto L61;
        int r4 = r6.getKeyCode();
        if (r4 == 19) goto L56;
        if (r4 == 20) goto L50;
        if (r4 == 62) goto L45;
        if (r4 == 92) goto L43;
        if (r4 == 93) goto L41;
        if (r4 != 122) goto L34;
        pageScroll(33);
        return false;
    L34:
        if (r4 != 123) goto L61;
        pageScroll(130);
        return false;
    L41:
        return fullScroll(130);
    L43:
        return fullScroll(33);
    L45:
        if (r6.isShiftPressed() == false) goto L47;
        r3 = 33;
    L47:
        pageScroll(r3);
        return false;
    L50:
        if (r6.isAltPressed() == false) goto L54;
        return fullScroll(130);
    L54:
        return arrowScroll(130);
    L56:
        if (r6.isAltPressed() == false) goto L60;
        return fullScroll(33);
    L60:
        return arrowScroll(33);
    L61:
        return false;
    }

    public void fling(int r13) {
        if (getChildCount() <= 0) goto L8;
        this.mScroller.fling(getScrollX(), getScrollY(), 0, r13, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
        runAnimatedScroll(true);
        if (BuildCompat.isAtLeastV() == false) goto L9;
        Api35Impl.setFrameContentVelocity(this, Math.abs(this.mScroller.getCurrVelocity()));
        return;
    L9:
        return;
    }

    public boolean fullScroll(int r6) {
        if (r6 != 130) goto L5;
        boolean r3 = true;
    L6:
        int r4 = getHeight();
        Rect r5 = this.mTempRect;
        r5.top = 0;
        r5.bottom = r4;
        if (r3 == false) goto L11;
        int r7 = getChildCount();
        if (r7 <= 0) goto L11;
        View r8 = getChildAt(r7 - 1);
        FrameLayout.LayoutParams r9 = (FrameLayout.LayoutParams) r8.getLayoutParams();
        this.mTempRect.bottom = (r8.getBottom() + r9.bottomMargin) + getPaddingBottom();
        Rect r10 = this.mTempRect;
        r10.top = r10.bottom - r4;
    L11:
        Rect r11 = this.mTempRect;
        return scrollAndFocus(r6, r11.top, r11.bottom);
    L5:
        r3 = false;
        goto L6
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() != 0) goto L6;
        return 0.0f;
    L6:
        View r3 = getChildAt(0);
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        int r5 = getVerticalFadingEdgeLength();
        int r6 = ((r3.getBottom() + r4.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (r6 < r5) goto L9;
        return 1.0f;
    L9:
        return r6 / r5;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.mParentHelper.getNestedScrollAxes();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) goto L6;
        View r3 = getChildAt(0);
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        return Math.max(0, ((r3.getHeight() + r4.topMargin) + r4.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    L6:
        return 0;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() != 0) goto L6;
        return 0.0f;
    L6:
        int r3 = getVerticalFadingEdgeLength();
        int r4 = getScrollY();
        if (r4 < r3) goto L9;
        return 1.0f;
    L9:
        return r4 / r3;
    }

    @VisibleForTesting
    float getVerticalScrollFactorCompat() {
        if (this.mVerticalScrollFactor != 0.0f) goto L10;
        TypedValue r3 = new TypedValue();
        Context r4 = getContext();
        if (r4.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r3, true) == false) goto L8;
        this.mVerticalScrollFactor = r3.getDimension(r4.getResources().getDisplayMetrics());
        goto L10
    L8:
        throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
    L10:
        return this.mVerticalScrollFactor;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int r3) {
        return this.mChildHelper.hasNestedScrollingParent(r3);
    }

    public boolean isFillViewport() {
        return this.mFillViewport;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.mChildHelper.isNestedScrollingEnabled();
    }

    public boolean isSmoothScrollingEnabled() {
        return this.mSmoothScrollingEnabled;
    }

    @Override // android.view.ViewGroup
    protected void measureChild(@NonNull View r3, int r4, int r5) {
        ViewGroup.LayoutParams r6 = r3.getLayoutParams();
        r3.measure(ViewGroup.getChildMeasureSpec(r4, getPaddingLeft() + getPaddingRight(), r6.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View r3, int r4, int r5, int r6, int r7) {
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r3.getLayoutParams();
        r3.measure(ViewGroup.getChildMeasureSpec(r4, (((getPaddingLeft() + getPaddingRight()) + r8.leftMargin) + r8.rightMargin) + r5, r8.width), View.MeasureSpec.makeMeasureSpec(r8.topMargin + r8.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsLaidOut = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(@NonNull MotionEvent r8) {
        if (r8.getAction() == 8) goto L5;
    L19:
        return false;
    L5:
        if (this.mIsBeingDragged == true) goto L19;
        if (MotionEventCompat.isFromSource(r8, 2) == false) goto L10;
        int r3 = 9;
        float r4 = r8.getAxisValue(9);
        int r5 = (int) r8.getX();
    L14:
        if (r4 == 0.0f) goto L19;
        scrollBy(-((int) (r4 * getVerticalScrollFactorCompat())), r5, 1, MotionEventCompat.isFromSource(r8, 8194));
        if (r3 == 0) goto L18;
        this.mDifferentialMotionFlingController.onMotionEvent(r8, r3);
    L18:
        return true;
    L10:
        if (MotionEventCompat.isFromSource(r8, 4194304) == false) goto L12;
        float r6 = r8.getAxisValue(26);
        r5 = getWidth() / 2;
        r3 = 26;
        r4 = r6;
        goto L14
    L12:
        r3 = 0;
        r5 = 0;
        r4 = 0.0f;
        goto L14
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NonNull MotionEvent r12) {
        int r3 = r12.getAction();
        boolean r4 = true;
        if (r3 == 2) goto L5;
    L7:
        int r5 = r3 & 255;
        if (r5 != 0) goto L10;
        int r6 = (int) r12.getY();
        if (inChild((int) r12.getX(), r6) == false) goto L38;
        this.mLastMotionY = r6;
        this.mActivePointerId = r12.getPointerId(0);
        initOrResetVelocityTracker();
        this.mVelocityTracker.addMovement(r12);
        this.mScroller.computeScrollOffset();
        if (stopGlowAnimations(r12) == false) goto L47;
    L50:
        this.mIsBeingDragged = r4;
        startNestedScroll(2, 0);
    L52:
        return this.mIsBeingDragged;
    L47:
        if (this.mScroller.isFinished() == false) goto L50;
        r4 = false;
        goto L50
    L38:
        if (stopGlowAnimations(r12) == false) goto L40;
    L43:
        this.mIsBeingDragged = r4;
        recycleVelocityTracker();
        goto L52
    L40:
        if (this.mScroller.isFinished() == false) goto L43;
        r4 = false;
        goto L43
    L10:
        if (r5 == 1) goto L31;
        if (r5 != 2) goto L13;
        int r7 = this.mActivePointerId;
        if (r7 == (-1)) goto L52;
        int r8 = r12.findPointerIndex(r7);
        if (r8 != (-1)) goto L24;
        Log.e(TAG, "Invalid pointerId=" + r7 + " in onInterceptTouchEvent");
        goto L52
    L24:
        int r9 = (int) r12.getY(r8);
        if (Math.abs(r9 - this.mLastMotionY) <= this.mTouchSlop) goto L52;
        if ((2 & getNestedScrollAxes()) != 0) goto L52;
        this.mIsBeingDragged = true;
        this.mLastMotionY = r9;
        initVelocityTrackerIfNotExists();
        this.mVelocityTracker.addMovement(r12);
        this.mNestedYOffset = 0;
        ViewParent r13 = getParent();
        if (r13 == null) goto L52;
        r13.requestDisallowInterceptTouchEvent(true);
        goto L52
    L13:
        if (r5 == 3) goto L31;
        if (r5 != 6) goto L52;
        onSecondaryPointerUp(r12);
    L31:
        this.mIsBeingDragged = false;
        this.mActivePointerId = -1;
        recycleVelocityTracker();
        if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L34;
        postInvalidateOnAnimation();
    L34:
        stopNestedScroll(0);
        goto L52
    L5:
        if (this.mIsBeingDragged == false) goto L7;
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
        int r8 = 0;
        this.mIsLayoutDirty = false;
        View r9 = this.mChildToScrollTo;
        if (r9 != null) goto L5;
    L7:
        this.mChildToScrollTo = null;
        if (this.mIsLaidOut == false) goto L10;
    L18:
        scrollTo(getScrollX(), getScrollY());
        this.mIsLaidOut = true;
        return;
    L10:
        if (this.mSavedState == null) goto L13;
        scrollTo(getScrollX(), this.mSavedState.scrollPosition);
        this.mSavedState = null;
    L13:
        if (getChildCount() <= 0) goto L15;
        View r10 = getChildAt(0);
        FrameLayout.LayoutParams r11 = (FrameLayout.LayoutParams) r10.getLayoutParams();
        r8 = (r10.getMeasuredHeight() + r11.topMargin) + r11.bottomMargin;
    L15:
        int r12 = ((r7 - r5) - getPaddingTop()) - getPaddingBottom();
        int r13 = getScrollY();
        int r14 = clamp(r13, r12, r8);
        if (r14 == r13) goto L18;
        scrollTo(getScrollX(), r14);
        goto L18
    L5:
        if (isViewDescendantOf(r9, this) == false) goto L7;
        scrollToChild(this.mChildToScrollTo);
        goto L7
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        if (this.mFillViewport == true) goto L6;
        return;
    L6:
        if (View.MeasureSpec.getMode(r6) != 0) goto L9;
        return;
    L9:
        if (getChildCount() <= 0) goto L14;
        View r7 = getChildAt(0);
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) r7.getLayoutParams();
        int r4 = r7.getMeasuredHeight();
        int r8 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - r3.topMargin) - r3.bottomMargin;
        if (r4 >= r8) goto L15;
        r7.measure(ViewGroup.getChildMeasureSpec(r5, ((getPaddingLeft() + getPaddingRight()) + r3.leftMargin) + r3.rightMargin, r3.width), View.MeasureSpec.makeMeasureSpec(r8, 1073741824));
        return;
    L15:
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View r3, float r4, float r5, boolean r6) {
        if (r6 == true) goto L5;
        dispatchNestedFling(0.0f, r5, true);
        fling((int) r5);
        return true;
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View r3, float r4, float r5) {
        return dispatchNestedPreFling(r4, r5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull View r7, int r8, int r9, @NonNull int[] r10, int r11) {
        dispatchNestedPreScroll(r8, r9, r10, null, r11);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7, int r8, @NonNull int[] r9) {
        onNestedScrollInternal(r7, r8, r9);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NonNull View r3, @NonNull View r4, int r5, int r6) {
        this.mParentHelper.onNestedScrollAccepted(r3, r4, r5, r6);
        startNestedScroll(2, r6);
    }

    @Override // android.view.View
    protected void onOverScrolled(int r3, int r4, boolean r5, boolean r6) {
        super.scrollTo(r3, r4);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int r4, Rect r5) {
        if (r4 != 2) goto L6;
        r4 = 130;
    L8:
        if (r5 != null) goto L10;
        View r3 = FocusFinder.getInstance().findNextFocus(this, null, r4);
    L12:
        if (r3 != null) goto L15;
        return false;
    L15:
        if (isOffScreen(r3) == false) goto L18;
        return false;
    L18:
        return r3.requestFocus(r4, r5);
    L10:
        r3 = FocusFinder.getInstance().findNextFocusFromRect(this, r5, r4);
        goto L12
    L6:
        if (r4 != 1) goto L8;
        r4 = 33;
        goto L8
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        SavedState r4 = (SavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        this.mSavedState = r4;
        requestLayout();
    }

    @Override // android.view.View
    @NonNull
    protected Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        r3.scrollPosition = getScrollY();
        return r3;
    }

    @Override // android.view.View
    protected void onScrollChanged(int r7, int r8, int r9, int r10) {
        super.onScrollChanged(r7, r8, r9, r10);
        OnScrollChangeListener r3 = this.mOnScrollChangeListener;
        if (r3 == null) goto L6;
        r3.onScrollChange(this, r7, r8, r9, r10);
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        View r7 = findFocus();
        if (r7 == null) goto L10;
        if (this != r7) goto L7;
        return;
    L7:
        if (isWithinDeltaOfScreen(r7, 0, r6) == false) goto L11;
        r7.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(r7, this.mTempRect);
        doScrollY(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect));
        return;
    L11:
        return;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@NonNull View r3, @NonNull View r4, int r5, int r6) {
        if ((r5 & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NonNull View r3, int r4) {
        this.mParentHelper.onStopNestedScroll(r3, r4);
        stopNestedScroll(r4);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent r13) {
        initVelocityTrackerIfNotExists();
        int r3 = r13.getActionMasked();
        if (r3 != 0) goto L5;
        this.mNestedYOffset = 0;
    L5:
        MotionEvent r4 = MotionEvent.obtain(r13);
        r4.offsetLocation(0.0f, this.mNestedYOffset);
        if (r3 == 0) goto L56;
        if (r3 != 1) goto L9;
        VelocityTracker r14 = this.mVelocityTracker;
        r14.computeCurrentVelocity(1000, this.mMaximumVelocity);
        int r15 = (int) r14.getYVelocity(this.mActivePointerId);
        if (Math.abs(r15) < this.mMinimumVelocity) goto L52;
        if (edgeEffectFling(r15) == true) goto L54;
        int r16 = -r15;
        float r5 = r16;
        if (dispatchNestedPreFling(0.0f, r5) == true) goto L54;
        dispatchNestedFling(0.0f, r5, true);
        fling(r16);
    L54:
        endTouchDrag();
    L67:
        VelocityTracker r17 = this.mVelocityTracker;
        if (r17 == null) goto L70;
        r17.addMovement(r4);
    L70:
        r4.recycle();
        return true;
    L52:
        if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L54;
        postInvalidateOnAnimation();
        goto L54
    L9:
        if (r3 != 2) goto L11;
        int r6 = r13.findPointerIndex(this.mActivePointerId);
        if (r6 != (-1)) goto L30;
        Log.e(TAG, "Invalid pointerId=" + this.mActivePointerId + " in onTouchEvent");
        goto L67
    L30:
        int r7 = (int) r13.getY(r6);
        int r8 = this.mLastMotionY - r7;
        int r9 = r8 - releaseVerticalGlow(r8, r13.getX(r6));
        if (this.mIsBeingDragged == true) goto L42;
        if (Math.abs(r9) <= this.mTouchSlop) goto L42;
        ViewParent r10 = getParent();
        if (r10 == null) goto L37;
        r10.requestDisallowInterceptTouchEvent(true);
    L37:
        this.mIsBeingDragged = true;
        if (r9 <= 0) goto L40;
        r9 = r9 - this.mTouchSlop;
        goto L42
    L40:
        r9 = r9 + this.mTouchSlop;
    L42:
        if (this.mIsBeingDragged == false) goto L67;
        int r18 = scrollBy(r9, (int) r13.getX(r6), 0, false);
        this.mLastMotionY = r7 - r18;
        this.mNestedYOffset += r18;
        goto L67
    L11:
        if (r3 == 3) goto L20;
        if (r3 != 5) goto L15;
        int r11 = r13.getActionIndex();
        this.mLastMotionY = (int) r13.getY(r11);
        this.mActivePointerId = r13.getPointerId(r11);
        goto L67
    L15:
        if (r3 != 6) goto L67;
        onSecondaryPointerUp(r13);
        this.mLastMotionY = (int) r13.getY(r13.findPointerIndex(this.mActivePointerId));
        goto L67
    L20:
        if (this.mIsBeingDragged == true) goto L22;
    L26:
        endTouchDrag();
        goto L67
    L22:
        if (getChildCount() <= 0) goto L26;
        if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L26;
        postInvalidateOnAnimation();
        goto L26
    L56:
        if (getChildCount() != 0) goto L59;
        return false;
    L59:
        if (this.mIsBeingDragged == false) goto L64;
        ViewParent r12 = getParent();
        if (r12 == null) goto L64;
        r12.requestDisallowInterceptTouchEvent(true);
    L64:
        if (this.mScroller.isFinished() == true) goto L66;
        abortAnimatedScroll();
    L66:
        initializeTouchDrag((int) r13.getY(), r13.getPointerId(0));
        goto L67
    }

    boolean overScrollByCompat(int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, boolean r20) {
        int r3 = getOverScrollMode();
        if (computeHorizontalScrollRange() <= computeHorizontalScrollExtent()) goto L5;
        boolean r4 = true;
    L7:
        if (computeVerticalScrollRange() <= computeVerticalScrollExtent()) goto L9;
        boolean r5 = true;
    L10:
        if (r3 == 0) goto L15;
        if (r3 != 1) goto L14;
        if (r4 == true) goto L15;
    L14:
        boolean r6 = false;
    L16:
        if (r3 == 0) goto L21;
        if (r3 != 1) goto L20;
        if (r5 == true) goto L21;
    L20:
        boolean r7 = false;
    L22:
        int r8 = r14 + r12;
        if (r6 == true) goto L25;
        int r9 = 0;
    L26:
        int r10 = r15 + r13;
        if (r7 == true) goto L29;
        int r11 = 0;
    L30:
        int r21 = -r9;
        int r22 = r9 + r16;
        int r23 = -r11;
        int r24 = r11 + r17;
        if (r8 <= r22) goto L33;
        r8 = r22;
        boolean r25 = true;
    L36:
        if (r10 <= r24) goto L38;
        r10 = r24;
        boolean r26 = true;
    L41:
        if (r26 == true) goto L43;
    L45:
        int r27 = r8;
    L46:
        onOverScrolled(r27, r10, r25, r26);
        if (r25 == true) goto L51;
        if (r26 == true) goto L51;
        return false;
    L51:
        return true;
    L43:
        if (hasNestedScrollingParent(1) == true) goto L45;
        int r110 = r8;
        this.mScroller.springBack(r110, r10, 0, 0, 0, getScrollRange());
        r27 = r110;
        goto L46
    L38:
        if (r10 >= r23) goto L40;
        r26 = true;
        r10 = r23;
        goto L41
    L40:
        r26 = false;
        goto L41
    L33:
        if (r8 >= r21) goto L35;
        r25 = true;
        r8 = r21;
        goto L36
    L35:
        r25 = false;
        goto L36
    L29:
        r11 = r19;
        goto L30
    L25:
        r9 = r18;
    L21:
        r7 = true;
    L15:
        r6 = true;
        goto L16
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = false;
        goto L7
    }

    public boolean pageScroll(int r5) {
        if (r5 != 130) goto L5;
        boolean r3 = true;
    L6:
        int r4 = getHeight();
        if (r3 == false) goto L13;
        this.mTempRect.top = getScrollY() + r4;
        int r6 = getChildCount();
        if (r6 <= 0) goto L16;
        View r7 = getChildAt(r6 - 1);
        int r8 = (r7.getBottom() + ((FrameLayout.LayoutParams) r7.getLayoutParams()).bottomMargin) + getPaddingBottom();
        Rect r9 = this.mTempRect;
        if ((r9.top + r4) <= r8) goto L16;
        r9.top = r8 - r4;
    L16:
        Rect r10 = this.mTempRect;
        int r11 = r10.top;
        int r12 = r4 + r11;
        r10.bottom = r12;
        return scrollAndFocus(r5, r11, r12);
    L13:
        this.mTempRect.top = getScrollY() - r4;
        Rect r13 = this.mTempRect;
        if (r13.top >= 0) goto L16;
        r13.top = 0;
        goto L16
    L5:
        r3 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View r3, View r4) {
        if (this.mIsLayoutDirty == true) goto L5;
        scrollToChild(r4);
    L6:
        super.requestChildFocus(r3, r4);
        return;
    L5:
        this.mChildToScrollTo = r4;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(@NonNull View r3, Rect r4, boolean r5) {
        r4.offset(r3.getLeft() - r3.getScrollX(), r3.getTop() - r3.getScrollY());
        return scrollToChildRect(r4, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r3) {
        if (r3 == false) goto L4;
        recycleVelocityTracker();
    L4:
        super.requestDisallowInterceptTouchEvent(r3);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mIsLayoutDirty = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int r7, int r8) {
        if (getChildCount() <= 0) goto L10;
        View r3 = getChildAt(0);
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        int r5 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r6 = (r3.getWidth() + r4.leftMargin) + r4.rightMargin;
        int r9 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r10 = (r3.getHeight() + r4.topMargin) + r4.bottomMargin;
        int r11 = clamp(r7, r5, r6);
        int r12 = clamp(r8, r9, r10);
        if (r11 == getScrollX()) goto L7;
    L8:
        super.scrollTo(r11, r12);
        return;
    L7:
        if (r12 != getScrollY()) goto L8;
        return;
    }

    public void setFillViewport(boolean r3) {
        if (r3 == this.mFillViewport) goto L6;
        this.mFillViewport = r3;
        requestLayout();
        return;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean r3) {
        this.mChildHelper.setNestedScrollingEnabled(r3);
    }

    public void setOnScrollChangeListener(@Nullable OnScrollChangeListener r3) {
        this.mOnScrollChangeListener = r3;
    }

    public void setSmoothScrollingEnabled(boolean r3) {
        this.mSmoothScrollingEnabled = r3;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public final void smoothScrollBy(int r3, int r4) {
        smoothScrollBy(r3, r4, 250, false);
    }

    public final void smoothScrollTo(int r3, int r4) {
        smoothScrollTo(r3, r4, 250, false);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int r3, int r4) {
        return this.mChildHelper.startNestedScroll(r3, r4);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int r3) {
        this.mChildHelper.stopNestedScroll(r3);
    }

    public NestedScrollView(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, androidx.core.R.attr.nestedScrollViewStyle);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int r7, int r8, @Nullable int[] r9, @Nullable int[] r10) {
        return dispatchNestedPreScroll(r7, r8, r9, r10, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int r8, int r9, int r10, int r11, @Nullable int[] r12, int r13) {
        return this.mChildHelper.dispatchNestedScroll(r8, r9, r10, r11, r12, r13);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View r7, int r8, int r9, @NonNull int[] r10) {
        onNestedPreScroll(r7, r8, r9, r10, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7, int r8) {
        onNestedScrollInternal(r7, r8, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View r3, @NonNull View r4, int r5) {
        return onStartNestedScroll(r3, r4, r5, 0);
    }

    public final void smoothScrollBy(int r3, int r4, int r5) {
        smoothScrollBy(r3, r4, r5, false);
    }

    public final void smoothScrollTo(int r3, int r4, int r5) {
        smoothScrollTo(r3, r4, r5, false);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int r3) {
        return startNestedScroll(r3, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public NestedScrollView(@NonNull Context r6, @Nullable AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.mTempRect = new Rect();
        this.mIsLayoutDirty = true;
        this.mIsLaidOut = false;
        this.mChildToScrollTo = null;
        this.mIsBeingDragged = false;
        this.mSmoothScrollingEnabled = true;
        this.mActivePointerId = -1;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        DifferentialMotionFlingTargetImpl r3 = new DifferentialMotionFlingTargetImpl(this);
        this.mDifferentialMotionFlingTarget = r3;
        this.mDifferentialMotionFlingController = new DifferentialMotionFlingController(getContext(), r3);
        this.mEdgeGlowTop = EdgeEffectCompat.create(r6, r7);
        this.mEdgeGlowBottom = EdgeEffectCompat.create(r6, r7);
        this.mPhysicalCoeff = ((r6.getResources().getDisplayMetrics().density * 160.0f) * 386.0878f) * 0.84f;
        initScrollView();
        TypedArray r9 = r6.obtainStyledAttributes(r7, SCROLLVIEW_STYLEABLE, r8, 0);
        setFillViewport(r9.getBoolean(0, false));
        r9.recycle();
        this.mParentHelper = new NestedScrollingParentHelper(this);
        this.mChildHelper = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.setAccessibilityDelegate(this, ACCESSIBILITY_DELEGATE);
    }

    private void smoothScrollBy(int r9, int r10, int r11, boolean r12) {
        if (getChildCount() != 0) goto L6;
        return;
    L6:
        if ((AnimationUtils.currentAnimationTimeMillis() - this.mLastScroll) <= 250) goto L9;
        View r3 = getChildAt(0);
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        int r5 = (r3.getHeight() + r4.topMargin) + r4.bottomMargin;
        int r6 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r7 = getScrollY();
        int r13 = r10 + r7;
        int r8 = Math.max(0, Math.min(r13, Math.max(0, r5 - r6))) - r7;
        this.mScroller.startScroll(getScrollX(), r7, 0, r8, r11);
        runAnimatedScroll(r12);
    L12:
        this.mLastScroll = AnimationUtils.currentAnimationTimeMillis();
        return;
    L9:
        if (this.mScroller.isFinished() == true) goto L11;
        abortAnimatedScroll();
    L11:
        scrollBy(r9, r10);
        goto L12
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int r7, int r8, int r9, int r10, @Nullable int[] r11) {
        return this.mChildHelper.dispatchNestedScroll(r7, r8, r9, r10, r11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View r3, int r4, int r5, int r6, int r7) {
        onNestedScrollInternal(r7, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View r3, @NonNull View r4, int r5) {
        onNestedScrollAccepted(r3, r4, r5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View r3) {
        onStopNestedScroll(r3, 0);
    }

    void smoothScrollTo(int r3, int r4, boolean r5) {
        smoothScrollTo(r3, r4, 250, r5);
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4) {
        if (getChildCount() > 0) goto L7;
        super.addView(r3, r4);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    void smoothScrollTo(int r3, int r4, int r5, boolean r6) {
        smoothScrollBy(r3 - getScrollX(), r4 - getScrollY(), r5, r6);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View r3, ViewGroup.LayoutParams r4) {
        if (getChildCount() > 0) goto L7;
        super.addView(r3, r4);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        if (getChildCount() > 0) goto L7;
        super.addView(r3, r4, r5);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
