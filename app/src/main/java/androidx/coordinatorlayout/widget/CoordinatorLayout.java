package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.R;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Pools;
import androidx.core.view.GravityCompat;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2, NestedScrollingParent3 {
    static final Class<?>[] CONSTRUCTOR_PARAMS = null;
    static final int EVENT_NESTED_SCROLL = 1;
    static final int EVENT_PRE_DRAW = 0;
    static final int EVENT_VIEW_REMOVED = 2;
    static final String TAG = "CoordinatorLayout";
    static final Comparator<View> TOP_SORTED_CHILDREN_COMPARATOR = null;
    private static final int TYPE_ON_INTERCEPT = 0;
    private static final int TYPE_ON_TOUCH = 1;
    static final String WIDGET_PACKAGE_NAME = null;
    static final ThreadLocal<Map<String, Constructor<Behavior>>> sConstructors = null;
    private static final Pools.Pool<Rect> sRectPool = null;
    private OnApplyWindowInsetsListener mApplyWindowInsetsListener;
    private final int[] mBehaviorConsumed;
    private View mBehaviorTouchView;
    private final DirectedAcyclicGraph<View> mChildDag;
    private final List<View> mDependencySortedChildren;
    private boolean mDisallowInterceptReset;
    private boolean mDrawStatusBarBackground;
    private boolean mIsAttachedToWindow;
    private int[] mKeylines;
    private WindowInsetsCompat mLastInsets;
    private boolean mNeedsPreDrawListener;
    private final NestedScrollingParentHelper mNestedScrollingParentHelper;
    private View mNestedScrollingTarget;
    private final int[] mNestedScrollingV2ConsumedCompat;
    ViewGroup.OnHierarchyChangeListener mOnHierarchyChangeListener;
    private OnPreDrawListener mOnPreDrawListener;
    private Paint mScrimPaint;
    private Drawable mStatusBarBackground;
    private final List<View> mTempDependenciesList;
    private final List<View> mTempList1;

    public interface AttachedBehavior {
        @NonNull
        Behavior getBehavior();
    }

    public static abstract class Behavior<V extends View> {
        public Behavior() {
        }

        @Nullable
        public static Object getTag(@NonNull View r3) {
            return ((LayoutParams) r3.getLayoutParams()).mBehaviorTag;
        }

        public static void setTag(@NonNull View r3, @Nullable Object r4) {
            ((LayoutParams) r3.getLayoutParams()).mBehaviorTag = r4;
        }

        public boolean blocksInteractionBelow(@NonNull CoordinatorLayout r3, @NonNull V r4) {
            if (getScrimOpacity(r3, r4) <= 0.0f) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean getInsetDodgeRect(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull Rect r5) {
            return false;
        }

        @ColorInt
        public int getScrimColor(@NonNull CoordinatorLayout r3, @NonNull V r4) {
            return ViewCompat.MEASURED_STATE_MASK;
        }

        @FloatRange(from = 0.0d, to = 1.0d)
        public float getScrimOpacity(@NonNull CoordinatorLayout r3, @NonNull V r4) {
            return 0.0f;
        }

        public boolean layoutDependsOn(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5) {
            return false;
        }

        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull WindowInsetsCompat r5) {
            return r5;
        }

        public void onAttachedToLayoutParams(@NonNull LayoutParams r3) {
        }

        public boolean onDependentViewChanged(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5) {
            return false;
        }

        public void onDependentViewRemoved(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5) {
        }

        public void onDetachedFromLayoutParams() {
        }

        public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull MotionEvent r5) {
            return false;
        }

        public boolean onLayoutChild(@NonNull CoordinatorLayout r3, @NonNull V r4, int r5) {
            return false;
        }

        public boolean onMeasureChild(@NonNull CoordinatorLayout r3, @NonNull V r4, int r5, int r6, int r7, int r8) {
            return false;
        }

        public boolean onNestedFling(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, float r6, float r7, boolean r8) {
            return false;
        }

        public boolean onNestedPreFling(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, float r6, float r7) {
            return false;
        }

        @Deprecated
        public void onNestedPreScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, int r6, int r7, @NonNull int[] r8) {
        }

        @Deprecated
        public void onNestedScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, int r6, int r7, int r8, int r9) {
        }

        @Deprecated
        public void onNestedScrollAccepted(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, @NonNull View r6, int r7) {
        }

        public boolean onRequestChildRectangleOnScreen(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull Rect r5, boolean r6) {
            return false;
        }

        public void onRestoreInstanceState(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull Parcelable r5) {
        }

        @Nullable
        public Parcelable onSaveInstanceState(@NonNull CoordinatorLayout r3, @NonNull V r4) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean onStartNestedScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, @NonNull View r6, int r7) {
            return false;
        }

        @Deprecated
        public void onStopNestedScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5) {
        }

        public boolean onTouchEvent(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull MotionEvent r5) {
            return false;
        }

        public Behavior(Context r3, AttributeSet r4) {
        }

        public void onNestedPreScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, int r6, int r7, @NonNull int[] r8, int r9) {
            if (r9 != 0) goto L5;
            onNestedPreScroll(r3, r4, r5, r6, r7, r8);
            return;
        }

        @Deprecated
        public void onNestedScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, int r6, int r7, int r8, int r9, int r10) {
            if (r10 != 0) goto L5;
            onNestedScroll(r3, r4, r5, r6, r7, r8, r9);
            return;
        }

        public void onNestedScrollAccepted(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, @NonNull View r6, int r7, int r8) {
            if (r8 != 0) goto L5;
            onNestedScrollAccepted(r3, r4, r5, r6, r7);
            return;
        }

        public boolean onStartNestedScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, @NonNull View r6, int r7, int r8) {
            if (r8 == 0) goto L4;
            return false;
        L4:
            return onStartNestedScroll(r3, r4, r5, r6, r7);
        }

        public void onStopNestedScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, int r6) {
            if (r6 != 0) goto L5;
            onStopNestedScroll(r3, r4, r5);
            return;
        }

        public void onNestedScroll(@NonNull CoordinatorLayout r3, @NonNull V r4, @NonNull View r5, int r6, int r7, int r8, int r9, int r10, @NonNull int[] r11) {
            r11[0] = r11[0] + r8;
            r11[1] = r11[1] + r9;
            onNestedScroll(r3, r4, r5, r6, r7, r8, r9, r10);
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface DefaultBehavior {
        Class<? extends Behavior> value();
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface DispatchChangeEvent {
    }

    private class HierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        final /* synthetic */ CoordinatorLayout this$0;

        HierarchyChangeListener(CoordinatorLayout r3) {
            this.this$0 = r3;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View r3, View r4) {
            ViewGroup.OnHierarchyChangeListener r5 = this.this$0.mOnHierarchyChangeListener;
            if (r5 == null) goto L6;
            r5.onChildViewAdded(r3, r4);
            return;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View r3, View r4) {
            this.this$0.onChildViewsChanged(2);
            ViewGroup.OnHierarchyChangeListener r5 = this.this$0.mOnHierarchyChangeListener;
            if (r5 == null) goto L6;
            r5.onChildViewRemoved(r3, r4);
            return;
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int anchorGravity;
        public int dodgeInsetEdges;
        public int gravity;
        public int insetEdge;
        public int keyline;
        View mAnchorDirectChild;
        int mAnchorId;
        View mAnchorView;
        Behavior mBehavior;
        boolean mBehaviorResolved;
        Object mBehaviorTag;
        private boolean mDidAcceptNestedScrollNonTouch;
        private boolean mDidAcceptNestedScrollTouch;
        private boolean mDidBlockInteraction;
        private boolean mDidChangeAfterNestedScroll;
        int mInsetOffsetX;
        int mInsetOffsetY;
        final Rect mLastChildRect;

        public LayoutParams(int r3, int r4) {
            super(r3, r4);
            this.mBehaviorResolved = false;
            this.gravity = 0;
            this.anchorGravity = 0;
            this.keyline = -1;
            this.mAnchorId = -1;
            this.insetEdge = 0;
            this.dodgeInsetEdges = 0;
            this.mLastChildRect = new Rect();
        }

        private void resolveAnchorView(View r5, CoordinatorLayout r6) {
            View r3 = r6.findViewById(this.mAnchorId);
            this.mAnchorView = r3;
            if (r3 == null) goto L28;
            if (r3 == r6) goto L6;
            ViewParent r4 = r3.getParent();
        L12:
            if (r4 == r6) goto L25;
            if (r4 == null) goto L25;
            if (r4 == r5) goto L16;
            if ((r4 instanceof View) == false) goto L24;
            r3 = r4;
        L24:
            r4 = r4.getParent();
            goto L12
        L16:
            if (r6.isInEditMode() == false) goto L20;
            this.mAnchorDirectChild = null;
            this.mAnchorView = null;
            return;
        L20:
            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
        L25:
            this.mAnchorDirectChild = r3;
            return;
        L6:
            if (r6.isInEditMode() == false) goto L10;
            this.mAnchorDirectChild = null;
            this.mAnchorView = null;
            return;
        L10:
            throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
        L28:
            if (r6.isInEditMode() == false) goto L32;
            this.mAnchorDirectChild = null;
            this.mAnchorView = null;
            return;
        L32:
            throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + r6.getResources().getResourceName(this.mAnchorId) + " to anchor view " + r5);
        }

        private boolean shouldDodge(View r3, int r4) {
            int r5 = GravityCompat.getAbsoluteGravity(((LayoutParams) r3.getLayoutParams()).insetEdge, r4);
            if (r5 != 0) goto L5;
            return false;
        L5:
            if ((GravityCompat.getAbsoluteGravity(this.dodgeInsetEdges, r4) & r5) != r5) goto L10;
            return true;
        L10:
            return false;
        }

        private boolean verifyAnchorView(View r5, CoordinatorLayout r6) {
            if (this.mAnchorView.getId() == this.mAnchorId) goto L5;
            return false;
        L5:
            View r3 = this.mAnchorView;
            ViewParent r4 = r3.getParent();
        L6:
            if (r4 == r6) goto L16;
            if (r4 == null) goto L14;
            if (r4 == r5) goto L14;
            if ((r4 instanceof View) == false) goto L13;
            r3 = r4;
        L13:
            r4 = r4.getParent();
        L14:
            this.mAnchorDirectChild = null;
            this.mAnchorView = null;
            return false;
        L16:
            this.mAnchorDirectChild = r3;
            return true;
        }

        boolean checkAnchorChanged() {
            if (this.mAnchorView == null) goto L5;
            return false;
        L5:
            if (this.mAnchorId == (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        boolean dependsOn(CoordinatorLayout r3, View r4, View r5) {
            if (r5 != this.mAnchorDirectChild) goto L5;
            return true;
        L5:
            if (shouldDodge(r5, ViewCompat.getLayoutDirection(r3)) == true) goto L16;
            Behavior r6 = this.mBehavior;
            if (r6 != null) goto L9;
            return false;
        L9:
            if (r6.layoutDependsOn(r3, r4, r5) == true) goto L17;
            return false;
        L17:
            return true;
        L16:
            return true;
        }

        boolean didBlockInteraction() {
            if (this.mBehavior != null) goto L6;
            this.mDidBlockInteraction = false;
        L6:
            return this.mDidBlockInteraction;
        }

        View findAnchorView(CoordinatorLayout r3, View r4) {
            if (this.mAnchorId != (-1)) goto L7;
            this.mAnchorDirectChild = null;
            this.mAnchorView = null;
            return null;
        L7:
            if (this.mAnchorView != null) goto L9;
        L10:
            resolveAnchorView(r4, r3);
        L12:
            return this.mAnchorView;
        L9:
            if (verifyAnchorView(r4, r3) == true) goto L12;
            goto L10
        }

        @IdRes
        public int getAnchorId() {
            return this.mAnchorId;
        }

        @Nullable
        public Behavior getBehavior() {
            return this.mBehavior;
        }

        boolean getChangedAfterNestedScroll() {
            return this.mDidChangeAfterNestedScroll;
        }

        Rect getLastChildRect() {
            return this.mLastChildRect;
        }

        void invalidateAnchor() {
            this.mAnchorDirectChild = null;
            this.mAnchorView = null;
        }

        boolean isBlockingInteractionBelow(CoordinatorLayout r3, View r4) {
            boolean r5 = this.mDidBlockInteraction;
            if (r5 == false) goto L6;
            return true;
        L6:
            Behavior r6 = this.mBehavior;
            if (r6 == null) goto L9;
            boolean r7 = r6.blocksInteractionBelow(r3, r4);
        L10:
            boolean r8 = r7 | r5;
            this.mDidBlockInteraction = r8;
            return r8;
        L9:
            r7 = false;
            goto L10
        }

        boolean isNestedScrollAccepted(int r3) {
            if (r3 == 0) goto L10;
            if (r3 == 1) goto L8;
            return false;
        L8:
            return this.mDidAcceptNestedScrollNonTouch;
        L10:
            return this.mDidAcceptNestedScrollTouch;
        }

        void resetChangedAfterNestedScroll() {
            this.mDidChangeAfterNestedScroll = false;
        }

        void resetNestedScroll(int r3) {
            setNestedScrollAccepted(r3, false);
        }

        void resetTouchBehaviorTracking() {
            this.mDidBlockInteraction = false;
        }

        public void setAnchorId(@IdRes int r3) {
            invalidateAnchor();
            this.mAnchorId = r3;
        }

        public void setBehavior(@Nullable Behavior r3) {
            Behavior r4 = this.mBehavior;
            if (r4 == r3) goto L10;
            if (r4 == null) goto L6;
            r4.onDetachedFromLayoutParams();
        L6:
            this.mBehavior = r3;
            this.mBehaviorTag = null;
            this.mBehaviorResolved = true;
            if (r3 == null) goto L11;
            r3.onAttachedToLayoutParams(this);
            return;
        L11:
            return;
        }

        void setChangedAfterNestedScroll(boolean r3) {
            this.mDidChangeAfterNestedScroll = r3;
        }

        void setLastChildRect(Rect r3) {
            this.mLastChildRect.set(r3);
        }

        void setNestedScrollAccepted(int r3, boolean r4) {
            if (r3 != 0) goto L4;
            this.mDidAcceptNestedScrollTouch = r4;
            return;
        L4:
            if (r3 == 1) goto L6;
            return;
        L6:
            this.mDidAcceptNestedScrollNonTouch = r4;
        }

        LayoutParams(@NonNull Context r5, @Nullable AttributeSet r6) {
            super(r5, r6);
            this.mBehaviorResolved = false;
            this.gravity = 0;
            this.anchorGravity = 0;
            this.keyline = -1;
            this.mAnchorId = -1;
            this.insetEdge = 0;
            this.dodgeInsetEdges = 0;
            this.mLastChildRect = new Rect();
            TypedArray r3 = r5.obtainStyledAttributes(r6, R.styleable.CoordinatorLayout_Layout);
            this.gravity = r3.getInteger(R.styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.mAnchorId = r3.getResourceId(R.styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.anchorGravity = r3.getInteger(R.styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.keyline = r3.getInteger(R.styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.insetEdge = r3.getInt(R.styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.dodgeInsetEdges = r3.getInt(R.styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            boolean r4 = r3.hasValue(R.styleable.CoordinatorLayout_Layout_layout_behavior);
            this.mBehaviorResolved = r4;
            if (r4 == false) goto L5;
            this.mBehavior = CoordinatorLayout.parseBehavior(r5, r6, r3.getString(R.styleable.CoordinatorLayout_Layout_layout_behavior));
        L5:
            r3.recycle();
            Behavior r7 = this.mBehavior;
            if (r7 == null) goto L9;
            r7.onAttachedToLayoutParams(this);
            return;
        }

        public LayoutParams(LayoutParams r3) {
            super(r3);
            this.mBehaviorResolved = false;
            this.gravity = 0;
            this.anchorGravity = 0;
            this.keyline = -1;
            this.mAnchorId = -1;
            this.insetEdge = 0;
            this.dodgeInsetEdges = 0;
            this.mLastChildRect = new Rect();
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r3) {
            super(r3);
            this.mBehaviorResolved = false;
            this.gravity = 0;
            this.anchorGravity = 0;
            this.keyline = -1;
            this.mAnchorId = -1;
            this.insetEdge = 0;
            this.dodgeInsetEdges = 0;
            this.mLastChildRect = new Rect();
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
            this.mBehaviorResolved = false;
            this.gravity = 0;
            this.anchorGravity = 0;
            this.keyline = -1;
            this.mAnchorId = -1;
            this.insetEdge = 0;
            this.dodgeInsetEdges = 0;
            this.mLastChildRect = new Rect();
        }
    }

    class OnPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ CoordinatorLayout this$0;

        OnPreDrawListener(CoordinatorLayout r3) {
            this.this$0 = r3;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.this$0.onChildViewsChanged(0);
            return true;
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        SparseArray<Parcelable> behaviorStates;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SavedState(Parcel r6, ClassLoader r7) {
            super(r6, r7);
            int r3 = r6.readInt();
            int[] r4 = new int[r3];
            r6.readIntArray(r4);
            Parcelable[] r8 = r6.readParcelableArray(r7);
            this.behaviorStates = new SparseArray(r3);
            int r9 = 0;
        L3:
            if (r9 >= r3) goto L5;
            this.behaviorStates.append(r4[r9], r8[r9]);
            r9 = r9 + 1;
            goto L3
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r6, int r7) {
            super.writeToParcel(r6, r7);
            SparseArray<Parcelable> r3 = this.behaviorStates;
            int r4 = 0;
            if (r3 == null) goto L5;
            int r5 = r3.size();
        L6:
            r6.writeInt(r5);
            int[] r8 = new int[r5];
            Parcelable[] r9 = new Parcelable[r5];
        L7:
            if (r4 >= r5) goto L9;
            r8[r4] = this.behaviorStates.keyAt(r4);
            r9[r4] = this.behaviorStates.valueAt(r4);
            r4 = r4 + 1;
            goto L7
        L9:
            r6.writeIntArray(r8);
            r6.writeParcelableArray(r9, r7);
            return;
        L5:
            r5 = 0;
            goto L6
        }

        public SavedState(Parcelable r3) {
            super(r3);
        }
    }

    static class ViewElevationComparator implements Comparator<View> {
        ViewElevationComparator() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(View r3, View r4) {
            return compare2(r3, r4);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(View r3, View r4) {
            float r5 = ViewCompat.getZ(r3);
            float r6 = ViewCompat.getZ(r4);
            if (r5 <= r6) goto L7;
            return -1;
        L7:
            if (r5 >= r6) goto L10;
            return 1;
        L10:
            return 0;
        }
    }

    static {
        Package r3 = CoordinatorLayout.class.getPackage();
        if (r3 == null) goto L5;
        String r4 = r3.getName();
    L6:
        WIDGET_PACKAGE_NAME = r4;
        TOP_SORTED_CHILDREN_COMPARATOR = new ViewElevationComparator();
        CONSTRUCTOR_PARAMS = new Class[]{Context.class, AttributeSet.class};
        sConstructors = new ThreadLocal();
        sRectPool = new Pools.SynchronizedPool(12);
        return;
    L5:
        r4 = null;
        goto L6
    }

    public CoordinatorLayout(@NonNull Context r3) {
        this(r3, null);
    }

    @NonNull
    private static Rect acquireTempRect() {
        Rect r3 = sRectPool.acquire();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return new Rect();
    }

    private static int clamp(int r3, int r4, int r5) {
        if (r3 >= r4) goto L4;
        return r4;
    L4:
        if (r3 <= r5) goto L6;
        return r5;
    L6:
        return r3;
    }

    private void constrainChildRect(LayoutParams r6, Rect r7, int r8, int r9) {
        int r3 = getWidth();
        int r4 = getHeight();
        int r5 = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r6).leftMargin, Math.min(r7.left, ((r3 - getPaddingRight()) - r8) - ((ViewGroup.MarginLayoutParams) r6).rightMargin));
        int r10 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) r6).topMargin, Math.min(r7.top, ((r4 - getPaddingBottom()) - r9) - ((ViewGroup.MarginLayoutParams) r6).bottomMargin));
        r7.set(r5, r10, r8 + r5, r9 + r10);
    }

    private WindowInsetsCompat dispatchApplyWindowInsetsToBehaviors(WindowInsetsCompat r5) {
        if (r5.isConsumed() == false) goto L5;
        return r5;
    L5:
        int r3 = getChildCount();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L15;
        View r6 = getChildAt(r4);
        if (ViewCompat.getFitsSystemWindows(r6) == false) goto L14;
        Behavior r7 = ((LayoutParams) r6.getLayoutParams()).getBehavior();
        if (r7 == null) goto L14;
        r5 = r7.onApplyWindowInsets(this, r6, r5);
        if (r5.isConsumed() == false) goto L14;
        return r5;
    L14:
        r4 = r4 + 1;
        goto L6
    L15:
        return r5;
    }

    private void getDesiredAnchoredChildRectWithoutConstraints(View r6, int r7, Rect r8, Rect r9, LayoutParams r10, int r11, int r12) {
        int r13 = GravityCompat.getAbsoluteGravity(resolveAnchoredChildGravity(r10.gravity), r7);
        int r14 = GravityCompat.getAbsoluteGravity(resolveGravity(r10.anchorGravity), r7);
        int r15 = r13 & 7;
        int r16 = r13 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        int r3 = r14 & 7;
        int r17 = r14 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        if (r3 == 1) goto L7;
        if (r3 == 5) goto L6;
        int r4 = r8.left;
    L9:
        if (r17 == 16) goto L13;
        if (r17 == 80) goto L12;
        int r18 = r8.top;
    L14:
        if (r15 == 1) goto L17;
        if (r15 == 5) goto L18;
        r4 = r4 - r11;
    L18:
        if (r16 == 16) goto L21;
        if (r16 == 80) goto L22;
        r18 = r18 - r12;
    L22:
        r9.set(r4, r18, r11 + r4, r12 + r18);
        return;
    L21:
        r18 = r18 - (r12 / 2);
        goto L22
    L17:
        r4 = r4 - (r11 / 2);
        goto L18
    L12:
        r18 = r8.bottom;
        goto L14
    L13:
        r18 = r8.top + (r8.height() / 2);
        goto L14
    L6:
        r4 = r8.right;
        goto L9
    L7:
        r4 = r8.left + (r8.width() / 2);
        goto L9
    }

    private int getKeyline(int r5) {
        int[] r3 = this.mKeylines;
        if (r3 != null) goto L6;
        Log.e(TAG, "No keylines defined for " + this + " - attempted index lookup " + r5);
        return 0;
    L6:
        if (r5 >= 0) goto L8;
    L12:
        Log.e(TAG, "Keyline index " + r5 + " out of range for " + this);
        return 0;
    L8:
        if (r5 >= r3.length) goto L12;
        return r3[r5];
    }

    private void getTopSortedChildren(List<View> r5) {
        r5.clear();
        boolean r3 = isChildrenDrawingOrderEnabled();
        int r4 = getChildCount();
        int r6 = r4 - 1;
    L3:
        if (r6 < 0) goto L8;
        if (r3 == false) goto L6;
        int r7 = getChildDrawingOrder(r4, r6);
    L7:
        r5.add(getChildAt(r7));
        r6 = r6 - 1;
        goto L3
    L6:
        r7 = r6;
        goto L7
    L8:
        Comparator<View> r8 = TOP_SORTED_CHILDREN_COMPARATOR;
        if (r8 == null) goto L15;
        Collections.sort(r5, r8);
        return;
    }

    private boolean hasDependencies(View r3) {
        return this.mChildDag.hasOutgoingEdges(r3);
    }

    private void layoutChild(View r8, int r9) {
        LayoutParams r3 = (LayoutParams) r8.getLayoutParams();
        Rect r4 = acquireTempRect();
        r4.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) r3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) r3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) r3).bottomMargin);
        if (this.mLastInsets != null) goto L5;
    L9:
        Rect r5 = acquireTempRect();
        GravityCompat.apply(resolveGravity(r3.gravity), r8.getMeasuredWidth(), r8.getMeasuredHeight(), r4, r5, r9);
        r8.layout(r5.left, r5.top, r5.right, r5.bottom);
        releaseTempRect(r4);
        releaseTempRect(r5);
        return;
    L5:
        if (ViewCompat.getFitsSystemWindows(this) == false) goto L9;
        if (ViewCompat.getFitsSystemWindows(r8) == true) goto L9;
        r4.left += this.mLastInsets.getSystemWindowInsetLeft();
        r4.top += this.mLastInsets.getSystemWindowInsetTop();
        r4.right -= this.mLastInsets.getSystemWindowInsetRight();
        r4.bottom -= this.mLastInsets.getSystemWindowInsetBottom();
        goto L9
    }

    private void layoutChildWithAnchor(View r5, View r6, int r7) {
        Rect r3 = acquireTempRect();
        Rect r4 = acquireTempRect();
        getDescendantRect(r6, r3);     // Catch: Throwable -> L6
        getDesiredAnchoredChildRect(r5, r7, r3, r4);     // Catch: Throwable -> L6
        r5.layout(r4.left, r4.top, r4.right, r4.bottom);     // Catch: Throwable -> L6
        releaseTempRect(r3);
        releaseTempRect(r4);
        return;
    L6:
        th = move-exception;
        releaseTempRect(r3);
        releaseTempRect(r4);
        throw th;
    }

    private void layoutChildWithKeyline(View r9, int r10, int r11) {
        LayoutParams r3 = (LayoutParams) r9.getLayoutParams();
        int r4 = GravityCompat.getAbsoluteGravity(resolveKeylineGravity(r3.gravity), r11);
        int r5 = r4 & 7;
        int r6 = r4 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        int r7 = getWidth();
        int r8 = getHeight();
        int r12 = r9.getMeasuredWidth();
        int r13 = r9.getMeasuredHeight();
        if (r11 != 1) goto L5;
        r10 = r7 - r10;
    L5:
        int r14 = getKeyline(r10) - r12;
        if (r5 != 1) goto L8;
        r14 = r14 + (r12 / 2);
    L13:
        if (r6 != 16) goto L15;
        int r15 = r13 / 2;
    L19:
        int r16 = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r3).leftMargin, Math.min(r14, ((r7 - getPaddingRight()) - r12) - ((ViewGroup.MarginLayoutParams) r3).rightMargin));
        int r17 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) r3).topMargin, Math.min(r15, ((r8 - getPaddingBottom()) - r13) - ((ViewGroup.MarginLayoutParams) r3).bottomMargin));
        r9.layout(r16, r17, r12 + r16, r13 + r17);
        return;
    L15:
        if (r6 == 80) goto L17;
        r15 = 0;
        goto L19
    L17:
        r15 = r13;
        goto L19
    L8:
        if (r5 != 5) goto L13;
        r14 = r14 + r12;
        goto L13
    }

    private void offsetChildByInset(View r9, Rect r10, int r11) {
        if (ViewCompat.isLaidOut(r9) == true) goto L6;
        return;
    L6:
        if (r9.getWidth() > 0) goto L8;
        return;
    L8:
        if (r9.getHeight() <= 0) goto L55;
        LayoutParams r3 = (LayoutParams) r9.getLayoutParams();
        Behavior r4 = r3.getBehavior();
        Rect r5 = acquireTempRect();
        Rect r6 = acquireTempRect();
        r6.set(r9.getLeft(), r9.getTop(), r9.getRight(), r9.getBottom());
        if (r4 != null) goto L13;
    L19:
        r5.set(r6);
    L20:
        releaseTempRect(r6);
        if (r5.isEmpty() == false) goto L24;
        releaseTempRect(r5);
        return;
    L24:
        int r12 = GravityCompat.getAbsoluteGravity(r3.dodgeInsetEdges, r11);
        boolean r7 = true;
        if ((r12 & 48) != 48) goto L29;
        int r8 = (r5.top - ((ViewGroup.MarginLayoutParams) r3).topMargin) - r3.mInsetOffsetY;
        int r13 = r10.top;
        if (r8 >= r13) goto L29;
        setInsetOffsetY(r9, r13 - r8);
        boolean r14 = true;
    L31:
        if ((r12 & 80) != 80) goto L35;
        int r15 = ((getHeight() - r5.bottom) - ((ViewGroup.MarginLayoutParams) r3).bottomMargin) + r3.mInsetOffsetY;
        int r16 = r10.bottom;
        if (r15 >= r16) goto L35;
        setInsetOffsetY(r9, r15 - r16);
        r14 = true;
    L35:
        if (r14 == true) goto L38;
        setInsetOffsetY(r9, 0);
    L38:
        if ((r12 & 3) != 3) goto L42;
        int r17 = (r5.left - ((ViewGroup.MarginLayoutParams) r3).leftMargin) - r3.mInsetOffsetX;
        int r18 = r10.left;
        if (r17 >= r18) goto L42;
        setInsetOffsetX(r9, r18 - r17);
        boolean r19 = true;
    L44:
        if ((r12 & 5) != 5) goto L48;
        int r110 = ((getWidth() - r5.right) - ((ViewGroup.MarginLayoutParams) r3).rightMargin) + r3.mInsetOffsetX;
        int r111 = r10.right;
        if (r110 >= r111) goto L48;
        setInsetOffsetX(r9, r110 - r111);
    L49:
        if (r7 == true) goto L51;
        setInsetOffsetX(r9, 0);
    L51:
        releaseTempRect(r5);
        return;
    L48:
        r7 = r19;
    L42:
        r19 = false;
    L29:
        r14 = false;
        goto L31
    L13:
        if (r4.getInsetDodgeRect(this, r9, r5) == false) goto L19;
        if (r6.contains(r5) == true) goto L20;
        throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + r5.toShortString() + " | Bounds:" + r6.toShortString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Behavior parseBehavior(Context r3, AttributeSet r4, String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L7;
        return null;
    L7:
        if (r5.startsWith(".") == false) goto L10;
        r5 = r3.getPackageName() + r5;
    L27:
        ThreadLocal<Map<String, Constructor<Behavior>>> r6 = sConstructors;     // Catch: Exception -> L18
        Map<String, Constructor<Behavior>> r7 = r6.get();     // Catch: Exception -> L18
        if (r7 != null) goto L20;
        r7 = new HashMap();     // Catch: Exception -> L18
        r6.set(r7);     // Catch: Exception -> L18
    L20:
        Constructor<Behavior> r8 = r7.get(r5);     // Catch: Exception -> L18
        if (r8 != null) goto L23;
        r8 = Class.forName(r5, false, r3.getClassLoader()).getConstructor(CONSTRUCTOR_PARAMS);     // Catch: Exception -> L18
        r8.setAccessible(true);     // Catch: Exception -> L18
        r7.put(r5, r8);     // Catch: Exception -> L18
    L23:
        return r8.newInstance(new Object[]{r3, r4});
    L18:
        e = move-exception;
        throw new RuntimeException("Could not inflate Behavior subclass " + r5, e);
    L10:
        if (r5.indexOf(46) >= 0) goto L27;
        String r9 = WIDGET_PACKAGE_NAME;
        if (TextUtils.isEmpty(r9) == true) goto L27;
        r5 = r9 + '.' + r5;
        goto L27
    }

    private boolean performIntercept(MotionEvent r24, int r25) {
        int r3 = r24.getActionMasked();
        List<View> r4 = this.mTempList1;
        getTopSortedChildren(r4);
        int r5 = r4.size();
        MotionEvent r7 = null;
        int r8 = 0;
        boolean r9 = false;
        boolean r10 = false;
    L3:
        if (r8 >= r5) goto L34;
        View r11 = r4.get(r8);
        LayoutParams r12 = (LayoutParams) r11.getLayoutParams();
        Behavior r13 = r12.getBehavior();
        if (r9 == true) goto L7;
        if (r10 == true) goto L7;
    L16:
        if (r9 == true) goto L25;
        if (r13 == null) goto L25;
        if (r25 == 0) goto L22;
        if (r25 != 1) goto L23;
        r9 = r13.onTouchEvent(this, r11, r24);
    L23:
        if (r9 == false) goto L25;
        this.mBehaviorTouchView = r11;
        goto L25
    L22:
        r9 = r13.onInterceptTouchEvent(this, r11, r24);
    L25:
        boolean r14 = r12.didBlockInteraction();
        boolean r15 = r12.isBlockingInteractionBelow(this, r11);
        if (r15 == false) goto L29;
        if (r14 == true) goto L29;
        r10 = true;
    L30:
        if (r15 == false) goto L33;
        if (r10 == false) goto L34;
    L33:
        r8 = r8 + 1;
    L29:
        r10 = false;
    L7:
        if (r3 == 0) goto L16;
        if (r13 == null) goto L33;
        if (r7 != null) goto L11;
        long r16 = SystemClock.uptimeMillis();
        r7 = MotionEvent.obtain(r16, r16, 3, 0.0f, 0.0f, 0);
    L11:
        if (r25 == 0) goto L15;
        if (r25 != 1) goto L33;
        r13.onTouchEvent(this, r11, r7);
        goto L33
    L15:
        r13.onInterceptTouchEvent(this, r11, r7);
    L34:
        r4.clear();
        return r9;
    }

    private void prepareChildren() {
        this.mDependencySortedChildren.clear();
        this.mChildDag.clear();
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L16;
        View r5 = getChildAt(r4);
        LayoutParams r6 = getResolvedLayoutParams(r5);
        r6.findAnchorView(this, r5);
        this.mChildDag.addNode(r5);
        int r7 = 0;
    L5:
        if (r7 >= r3) goto L15;
        if (r7 == r4) goto L14;
        View r8 = getChildAt(r7);
        if (r6.dependsOn(this, r5, r8) == false) goto L14;
        if (this.mChildDag.contains(r8) == true) goto L13;
        this.mChildDag.addNode(r8);
    L13:
        this.mChildDag.addEdge(r8, r5);
    L14:
        r7 = r7 + 1;
        goto L5
    L15:
        r4 = r4 + 1;
        goto L3
    L16:
        this.mDependencySortedChildren.addAll(this.mChildDag.getSortedList());
        Collections.reverse(this.mDependencySortedChildren);
    }

    private static void releaseTempRect(@NonNull Rect r3) {
        r3.setEmpty();
        sRectPool.release(r3);
    }

    private void resetTouchBehaviors(boolean r14) {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        View r5 = getChildAt(r4);
        Behavior r6 = ((LayoutParams) r5.getLayoutParams()).getBehavior();
        if (r6 == null) goto L11;
        long r7 = SystemClock.uptimeMillis();
        MotionEvent r8 = MotionEvent.obtain(r7, r7, 3, 0.0f, 0.0f, 0);
        if (r14 == false) goto L9;
        r6.onInterceptTouchEvent(this, r5, r8);
    L10:
        r8.recycle();
        goto L11
    L9:
        r6.onTouchEvent(this, r5, r8);
    L11:
        r4 = r4 + 1;
        goto L3
    L12:
        int r15 = 0;
    L13:
        if (r15 >= r3) goto L15;
        ((LayoutParams) getChildAt(r15).getLayoutParams()).resetTouchBehaviorTracking();
        r15 = r15 + 1;
        goto L13
    L15:
        this.mBehaviorTouchView = null;
        this.mDisallowInterceptReset = false;
    }

    private static int resolveAnchoredChildGravity(int r3) {
        if (r3 != 0) goto L5;
        return 17;
    L5:
        return r3;
    }

    private static int resolveGravity(int r3) {
        if ((r3 & 7) != 0) goto L6;
        r3 = r3 | 8388611;
    L6:
        if ((r3 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE) == 0) goto L8;
        return r3;
    L8:
        return r3 | 48;
    }

    private static int resolveKeylineGravity(int r3) {
        if (r3 != 0) goto L5;
        return 8388661;
    L5:
        return r3;
    }

    private void setInsetOffsetX(View r3, int r4) {
        LayoutParams r5 = (LayoutParams) r3.getLayoutParams();
        int r6 = r5.mInsetOffsetX;
        if (r6 == r4) goto L6;
        ViewCompat.offsetLeftAndRight(r3, r4 - r6);
        r5.mInsetOffsetX = r4;
        return;
    }

    private void setInsetOffsetY(View r3, int r4) {
        LayoutParams r5 = (LayoutParams) r3.getLayoutParams();
        int r6 = r5.mInsetOffsetY;
        if (r6 == r4) goto L6;
        ViewCompat.offsetTopAndBottom(r3, r4 - r6);
        r5.mInsetOffsetY = r4;
        return;
    }

    private void setupForInsets() {
        if (ViewCompat.getFitsSystemWindows(this) == true) goto L5;
        ViewCompat.setOnApplyWindowInsetsListener(this, null);
        return;
    L5:
        if (this.mApplyWindowInsetsListener != null) goto L7;
        this.mApplyWindowInsetsListener = new AnonymousClass1(this);
    L7:
        ViewCompat.setOnApplyWindowInsetsListener(this, this.mApplyWindowInsetsListener);
        setSystemUiVisibility(1280);
    }

    void addPreDrawListener() {
        if (this.mIsAttachedToWindow == true) goto L5;
    L8:
        this.mNeedsPreDrawListener = true;
        return;
    L5:
        if (this.mOnPreDrawListener != null) goto L7;
        this.mOnPreDrawListener = new OnPreDrawListener(this);
    L7:
        getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        goto L8
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof LayoutParams) == true) goto L5;
        return false;
    L5:
        if (super.checkLayoutParams(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void dispatchDependentViewsChanged(@NonNull View r5) {
        List r3 = this.mChildDag.getIncomingEdges(r5);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isEmpty() == true) goto L17;
        int r4 = 0;
    L8:
        if (r4 >= r3.size()) goto L18;
        View r6 = (View) r3.get(r4);
        Behavior r7 = ((LayoutParams) r6.getLayoutParams()).getBehavior();
        if (r7 == null) goto L12;
        r7.onDependentViewChanged(this, r6, r5);
    L12:
        r4 = r4 + 1;
        goto L8
    L18:
        return;
    }

    public boolean doViewsOverlap(@NonNull View r5, @NonNull View r6) {
        boolean r3 = false;
        if (r5.getVisibility() == 0) goto L5;
    L30:
        return false;
    L5:
        if (r6.getVisibility() != 0) goto L30;
        Rect r4 = acquireTempRect();
        if (r5.getParent() == this) goto L9;
        boolean r7 = true;
    L10:
        getChildRect(r5, r7, r4);
        Rect r8 = acquireTempRect();
        if (r6.getParent() == this) goto L13;
        boolean r9 = true;
    L14:
        getChildRect(r6, r9, r8);
    L24:
        th = move-exception;
        releaseTempRect(r4);
        releaseTempRect(r8);
        throw th;
    L16:
        if (r4.left <= r8.right) goto L18;
    L26:
        releaseTempRect(r4);
        releaseTempRect(r8);
        return r3;
    L18:
        if (r4.top > r8.bottom) goto L26;
        if (r4.right < r8.left) goto L26;
        if (r4.bottom < r8.top) goto L26;
        r3 = true;
        goto L26
    L13:
        r9 = false;
        goto L14
    L9:
        r7 = false;
        goto L10
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r17, View r18, long r19) {
        LayoutParams r3 = (LayoutParams) r18.getLayoutParams();
        Behavior r4 = r3.mBehavior;
        if (r4 == null) goto L15;
        float r5 = r4.getScrimOpacity(this, r18);
        if (r5 <= 0.0f) goto L15;
        if (this.mScrimPaint != null) goto L9;
        this.mScrimPaint = new Paint();
    L9:
        this.mScrimPaint.setColor(r3.mBehavior.getScrimColor(this, r18));
        this.mScrimPaint.setAlpha(clamp(Math.round(r5 * 255.0f), 0, 255));
        int r6 = r17.save();
        if (r18.isOpaque() == false) goto L12;
        r17.clipRect(r18.getLeft(), r18.getTop(), r18.getRight(), r18.getBottom(), Region.Op.DIFFERENCE);
    L12:
        r17.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.mScrimPaint);
        r17.restoreToCount(r6);
    L15:
        return super.drawChild(r17, r18, r19);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] r3 = getDrawableState();
        Drawable r4 = this.mStatusBarBackground;
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L11;
        invalidate();
        return;
    L11:
        return;
    L5:
        if (r4.isStateful() == false) goto L7;
        r5 = r4.setState(r3);
        goto L8
    }

    void ensurePreDrawListener() {
        int r3 = getChildCount();
        boolean r4 = false;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L9;
        if (hasDependencies(getChildAt(r5)) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        r4 = true;
    L9:
        if (r4 == this.mNeedsPreDrawListener) goto L17;
        if (r4 == false) goto L13;
        addPreDrawListener();
        return;
    L13:
        removePreDrawListener();
        return;
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return generateLayoutParams(r3);
    }

    void getChildRect(View r3, boolean r4, Rect r5) {
        if (r3.isLayoutRequested() == false) goto L5;
    L12:
        r5.setEmpty();
        return;
    L5:
        if (r3.getVisibility() == 8) goto L12;
        if (r4 == false) goto L10;
        getDescendantRect(r3, r5);
        return;
    L10:
        r5.set(r3.getLeft(), r3.getTop(), r3.getRight(), r3.getBottom());
    }

    @NonNull
    public List<View> getDependencies(@NonNull View r3) {
        List<View> r4 = this.mChildDag.getOutgoingEdges(r3);
        this.mTempDependenciesList.clear();
        if (r4 == null) goto L6;
        this.mTempDependenciesList.addAll(r4);
    L6:
        return this.mTempDependenciesList;
    }

    @VisibleForTesting
    final List<View> getDependencySortedChildren() {
        prepareChildren();
        return Collections.unmodifiableList(this.mDependencySortedChildren);
    }

    @NonNull
    public List<View> getDependents(@NonNull View r3) {
        List r4 = this.mChildDag.getIncomingEdges(r3);
        this.mTempDependenciesList.clear();
        if (r4 == null) goto L6;
        this.mTempDependenciesList.addAll(r4);
    L6:
        return this.mTempDependenciesList;
    }

    void getDescendantRect(View r3, Rect r4) {
        ViewGroupUtils.getDescendantRect(this, r3, r4);
    }

    void getDesiredAnchoredChildRect(View r10, int r11, Rect r12, Rect r13) {
        LayoutParams r6 = (LayoutParams) r10.getLayoutParams();
        int r7 = r10.getMeasuredWidth();
        int r8 = r10.getMeasuredHeight();
        getDesiredAnchoredChildRectWithoutConstraints(r10, r11, r12, r13, r6, r7, r8);
        constrainChildRect(r6, r13, r7, r8);
    }

    void getLastChildRect(View r3, Rect r4) {
        r4.set(((LayoutParams) r3.getLayoutParams()).getLastChildRect());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.mLastInsets;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.mNestedScrollingParentHelper.getNestedScrollAxes();
    }

    /* JADX WARN: Multi-variable type inference failed */
    LayoutParams getResolvedLayoutParams(View r7) {
        LayoutParams r3 = (LayoutParams) r7.getLayoutParams();
        if (r3.mBehaviorResolved == false) goto L5;
    L22:
        return r3;
    L5:
        if ((r7 instanceof AttachedBehavior) == false) goto L11;
        Behavior r8 = ((AttachedBehavior) r7).getBehavior();
        if (r8 != null) goto L9;
        Log.e(TAG, "Attached behavior class is null");
    L9:
        r3.setBehavior(r8);
        r3.mBehaviorResolved = true;
        return r3;
    L11:
        Class<?> r9 = r7.getClass();
        DefaultBehavior r4 = null;
    L12:
        if (r9 == null) goto L16;
        r4 = (DefaultBehavior) r9.getAnnotation(DefaultBehavior.class);
        if (r4 != null) goto L16;
        r9 = r9.getSuperclass();
    L16:
        if (r4 != null) goto L23;
    L21:
        r3.mBehaviorResolved = true;
        goto L22
    L23:
        r3.setBehavior(r4.value().getDeclaredConstructor(null).newInstance(null));     // Catch: Exception -> L19
    L19:
        e = move-exception;
        Log.e(TAG, "Default behavior class " + r4.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
        goto L21
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.mStatusBarBackground;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    public boolean isPointInChildBounds(@NonNull View r3, int r4, int r5) {
        Rect r6 = acquireTempRect();
        getDescendantRect(r3, r6);
        boolean r7 = r6.contains(r4, r5);     // Catch: Throwable -> L6
        releaseTempRect(r6);
        return r7;
    L6:
        th = move-exception;
        releaseTempRect(r6);
        throw th;
    }

    void offsetChildToAnchor(View r11, int r12) {
        LayoutParams r6 = (LayoutParams) r11.getLayoutParams();
        if (r6.mAnchorView == null) goto L21;
        Rect r4 = acquireTempRect();
        Rect r3 = acquireTempRect();
        Rect r5 = acquireTempRect();
        getDescendantRect(r6.mAnchorView, r4);
        boolean r9 = false;
        getChildRect(r11, false, r3);
        int r7 = r11.getMeasuredWidth();
        int r8 = r11.getMeasuredHeight();
        getDesiredAnchoredChildRectWithoutConstraints(r11, r12, r4, r5, r6, r7, r8);
        if (r5.left == r3.left) goto L7;
    L8:
        r9 = true;
    L9:
        constrainChildRect(r6, r5, r7, r8);
        int r13 = r5.left - r3.left;
        int r14 = r5.top - r3.top;
        if (r13 == 0) goto L12;
        ViewCompat.offsetLeftAndRight(r11, r13);
    L12:
        if (r14 == 0) goto L14;
        ViewCompat.offsetTopAndBottom(r11, r14);
    L14:
        if (r9 == false) goto L18;
        Behavior r15 = r6.getBehavior();
        if (r15 == null) goto L18;
        r15.onDependentViewChanged(this, r11, r6.mAnchorView);
    L18:
        releaseTempRect(r4);
        releaseTempRect(r3);
        releaseTempRect(r5);
        return;
    L7:
        if (r5.top == r3.top) goto L9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        resetTouchBehaviors(false);
        if (this.mNeedsPreDrawListener == false) goto L9;
        if (this.mOnPreDrawListener != null) goto L7;
        this.mOnPreDrawListener = new OnPreDrawListener(this);
    L7:
        getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
    L9:
        if (this.mLastInsets == null) goto L11;
    L13:
        this.mIsAttachedToWindow = true;
        return;
    L11:
        if (ViewCompat.getFitsSystemWindows(this) == false) goto L13;
        ViewCompat.requestApplyInsets(this);
        goto L13
    }

    final void onChildViewsChanged(int r18) {
        int r3 = ViewCompat.getLayoutDirection(this);
        int r4 = this.mDependencySortedChildren.size();
        Rect r5 = acquireTempRect();
        Rect r6 = acquireTempRect();
        Rect r7 = acquireTempRect();
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L61;
        View r9 = this.mDependencySortedChildren.get(r8);
        LayoutParams r10 = (LayoutParams) r9.getLayoutParams();
        if (r18 == 0) goto L7;
    L9:
        int r11 = 0;
    L10:
        if (r11 >= r8) goto L15;
        if (r10.mAnchorDirectChild != this.mDependencySortedChildren.get(r11)) goto L14;
        offsetChildToAnchor(r9, r3);
    L14:
        r11 = r11 + 1;
        goto L10
    L15:
        getChildRect(r9, true, r6);
        if (r10.insetEdge == 0) goto L34;
        if (r6.isEmpty() == true) goto L34;
        int r12 = GravityCompat.getAbsoluteGravity(r10.insetEdge, r3);
        int r13 = r12 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        if (r13 != 48) goto L22;
        r5.top = Math.max(r5.top, r6.bottom);
    L26:
        int r14 = r12 & 7;
        if (r14 != 3) goto L29;
        r5.left = Math.max(r5.left, r6.right);
        goto L34
    L29:
        if (r14 != 5) goto L34;
        r5.right = Math.max(r5.right, getWidth() - r6.left);
        goto L34
    L22:
        if (r13 != 80) goto L26;
        r5.bottom = Math.max(r5.bottom, getHeight() - r6.top);
    L34:
        if (r10.dodgeInsetEdges == 0) goto L39;
        if (r9.getVisibility() != 0) goto L39;
        offsetChildByInset(r9, r5, r3);
    L39:
        if (r18 == 2) goto L44;
        getLastChildRect(r9, r7);
        if (r7.equals(r6) == true) goto L60;
        recordLastChildRect(r9, r6);
    L60:
        r8 = r8 + 1;
    L44:
        int r15 = r8 + 1;
    L45:
        if (r15 >= r4) goto L60;
        View r16 = this.mDependencySortedChildren.get(r15);
        LayoutParams r17 = (LayoutParams) r16.getLayoutParams();
        Behavior r19 = r17.getBehavior();
        if (r19 == null) goto L59;
        if (r19.layoutDependsOn(this, r16, r9) == false) goto L59;
        if (r18 == 0) goto L52;
    L54:
        if (r18 == 2) goto L56;
        boolean r110 = r19.onDependentViewChanged(this, r16, r9);
    L57:
        if (r18 != 1) goto L59;
        r17.setChangedAfterNestedScroll(r110);
        goto L59
    L56:
        r19.onDependentViewRemoved(this, r16, r9);
        r110 = true;
        goto L57
    L52:
        if (r17.getChangedAfterNestedScroll() == false) goto L54;
        r17.resetChangedAfterNestedScroll();
    L59:
        r15 = r15 + 1;
        goto L45
    L7:
        if (r9.getVisibility() != 8) goto L9;
    L61:
        releaseTempRect(r5);
        releaseTempRect(r6);
        releaseTempRect(r7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        resetTouchBehaviors(false);
        if (this.mNeedsPreDrawListener == true) goto L5;
    L7:
        View r3 = this.mNestedScrollingTarget;
        if (r3 == null) goto L10;
        onStopNestedScroll(r3);
    L10:
        this.mIsAttachedToWindow = false;
        return;
    L5:
        if (this.mOnPreDrawListener == null) goto L7;
        getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        goto L7
    }

    @Override // android.view.View
    public void onDraw(Canvas r5) {
        super.onDraw(r5);
        if (this.mDrawStatusBarBackground == true) goto L5;
        return;
    L5:
        if (this.mStatusBarBackground == null) goto L14;
        WindowInsetsCompat r3 = this.mLastInsets;
        if (r3 == null) goto L9;
        int r4 = r3.getSystemWindowInsetTop();
    L10:
        if (r4 <= 0) goto L15;
        this.mStatusBarBackground.setBounds(0, 0, getWidth(), r4);
        this.mStatusBarBackground.draw(r5);
        return;
    L15:
        return;
    L9:
        r4 = 0;
        goto L10
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r4) {
        int r3 = r4.getActionMasked();
        if (r3 != 0) goto L5;
        resetTouchBehaviors(true);
    L5:
        boolean r5 = performIntercept(r4, 0);
        if (r3 != 1) goto L8;
    L11:
        resetTouchBehaviors(true);
        return r5;
    L8:
        if (r3 == 3) goto L11;
        return r5;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        int r8 = ViewCompat.getLayoutDirection(this);
        int r9 = this.mDependencySortedChildren.size();
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L13;
        View r11 = this.mDependencySortedChildren.get(r10);
        if (r11.getVisibility() == 8) goto L12;
        Behavior r12 = ((LayoutParams) r11.getLayoutParams()).getBehavior();
        if (r12 != null) goto L10;
    L11:
        onLayoutChild(r11, r8);
        goto L12
    L10:
        if (r12.onLayoutChild(this, r11, r8) == false) goto L11;
    L12:
        r10 = r10 + 1;
        goto L3
    }

    public void onLayoutChild(@NonNull View r3, int r4) {
        LayoutParams r5 = (LayoutParams) r3.getLayoutParams();
        if (r5.checkAnchorChanged() == true) goto L15;
        View r6 = r5.mAnchorView;
        if (r6 == null) goto L8;
        layoutChildWithAnchor(r3, r6, r4);
        return;
    L8:
        int r7 = r5.keyline;
        if (r7 < 0) goto L12;
        layoutChildWithKeyline(r3, r7, r4);
        return;
    L12:
        layoutChild(r3, r4);
        return;
    L15:
        throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
    }

    @Override // android.view.View
    protected void onMeasure(int r27, int r28) {
        CoordinatorLayout r3 = this;
        r3.prepareChildren();
        r3.ensurePreDrawListener();
        int r7 = r3.getPaddingLeft();
        int r4 = r3.getPaddingTop();
        int r8 = r3.getPaddingRight();
        int r5 = r3.getPaddingBottom();
        int r9 = ViewCompat.getLayoutDirection(r3);
        if (r9 != 1) goto L5;
        boolean r11 = true;
    L6:
        int r12 = View.MeasureSpec.getMode(r27);
        int r13 = View.MeasureSpec.getSize(r27);
        int r14 = View.MeasureSpec.getMode(r28);
        int r15 = View.MeasureSpec.getSize(r28);
        int r16 = r7 + r8;
        int r17 = r4 + r5;
        int r6 = r3.getSuggestedMinimumWidth();
        int r10 = r3.getSuggestedMinimumHeight();
        if (r3.mLastInsets != null) goto L9;
    L11:
        boolean r18 = false;
    L12:
        int r19 = r3.mDependencySortedChildren.size();
        int r20 = 0;
        int r21 = 0;
    L13:
        if (r20 >= r19) goto L52;
        View r22 = r3.mDependencySortedChildren.get(r20);
        int r23 = r6;
        if (r22.getVisibility() != 8) goto L17;
        int r24 = r19;
        int r25 = r20;
        int r110 = r7;
        int r26 = r9;
        r6 = r23;
        int r29 = r8;
    L51:
        r20 = r25 + 1;
        r7 = r110;
        r8 = r29;
        r9 = r26;
        r19 = r24;
        goto L13
    L17:
        LayoutParams r111 = (LayoutParams) r22.getLayoutParams();
        int r30 = r111.keyline;
        if (r30 < 0) goto L35;
        if (r12 == 0) goto L35;
        int r31 = r3.getKeyline(r30);
        int r32 = GravityCompat.getAbsoluteGravity(resolveKeylineGravity(r111.gravity), r9) & 7;
        int r210 = r10;
        if (r32 != 3) goto L24;
        if (r11 == true) goto L24;
    L26:
        int r33 = Math.max(0, (r13 - r8) - r31);
    L27:
        int r211 = r20;
        int r34 = r33;
        r25 = r211;
    L37:
        if (r18 == true) goto L39;
    L41:
        int r35 = r27;
        int r36 = r28;
    L42:
        Behavior r37 = r111.getBehavior();
        if (r37 == null) goto L48;
        r24 = r19;
        int r38 = r35;
        View r39 = r22;
        int r112 = r210;
        r26 = r9;
        int r40 = r112;
        r110 = r7;
        int r41 = r23;
        r29 = r8;
        int r42 = r21;
        int r43 = r36;
        boolean r44 = r37.onMeasureChild(this, r39, r38, r34, r43, 0);
        int r45 = r38;
        int r46 = r43;
        if (r44 == false) goto L49;
        r3 = this;
    L50:
        r6 = Math.max(r41, ((r16 + r39.getMeasuredWidth()) + ((ViewGroup.MarginLayoutParams) r111).leftMargin) + ((ViewGroup.MarginLayoutParams) r111).rightMargin);
        int r47 = Math.max(r40, ((r17 + r39.getMeasuredHeight()) + ((ViewGroup.MarginLayoutParams) r111).topMargin) + ((ViewGroup.MarginLayoutParams) r111).bottomMargin);
        r21 = View.combineMeasuredStates(r42, r39.getMeasuredState());
        r10 = r47;
    L49:
        View r48 = r39;
        r3 = this;
        r3.onMeasureChild(r48, r45, r34, r46, 0);
        r39 = r48;
        goto L50
    L48:
        int r113 = r210;
        r26 = r9;
        r40 = r113;
        r24 = r19;
        r110 = r7;
        r41 = r23;
        r46 = r36;
        r45 = r35;
        r39 = r22;
        r29 = r8;
        r42 = r21;
        goto L49
    L39:
        if (ViewCompat.getFitsSystemWindows(r22) == true) goto L41;
        int r49 = r3.mLastInsets.getSystemWindowInsetLeft() + r3.mLastInsets.getSystemWindowInsetRight();
        int r50 = r3.mLastInsets.getSystemWindowInsetTop() + r3.mLastInsets.getSystemWindowInsetBottom();
        r35 = View.MeasureSpec.makeMeasureSpec(r13 - r49, r12);
        r36 = View.MeasureSpec.makeMeasureSpec(r15 - r50, r14);
    L24:
        if (r32 != 5) goto L28;
        if (r11 == true) goto L26;
    L28:
        if (r32 != 5) goto L31;
        if (r11 == true) goto L31;
    L33:
        r33 = Math.max(0, r31 - r7);
    L31:
        if (r32 != 3) goto L36;
        if (r11 == true) goto L33;
    L36:
        r25 = r20;
        r34 = 0;
    L35:
        r210 = r10;
        goto L36
    L52:
        int r51 = r21;
        r3.setMeasuredDimension(View.resolveSizeAndState(r6, r27, (-16777216) & r51), View.resolveSizeAndState(r10, r28, r51 << 16));
        return;
    L9:
        if (ViewCompat.getFitsSystemWindows(r3) == false) goto L11;
        r18 = true;
        goto L12
    L5:
        r11 = false;
        goto L6
    }

    public void onMeasureChild(View r3, int r4, int r5, int r6, int r7) {
        measureChildWithMargins(r3, r4, r5, r6, r7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View r12, float r13, float r14, boolean r15) {
        int r3 = getChildCount();
        int r4 = 0;
        boolean r5 = false;
    L3:
        if (r4 >= r3) goto L15;
        View r6 = getChildAt(r4);
        if (r6.getVisibility() != 8) goto L7;
    L6:
        View r7 = r12;
        float r8 = r13;
        float r9 = r14;
        boolean r10 = r15;
    L13:
        r4 = r4 + 1;
        r12 = r7;
        r13 = r8;
        r14 = r9;
        r15 = r10;
        goto L3
    L7:
        LayoutParams r11 = (LayoutParams) r6.getLayoutParams();
        if (r11.isNestedScrollAccepted(0) == false) goto L6;
        Behavior r16 = r11.getBehavior();
        if (r16 == null) goto L6;
        r7 = r12;
        r8 = r13;
        r9 = r14;
        r10 = r15;
        r5 = r5 | r16.onNestedFling(this, r6, r7, r8, r9, r10);
        goto L13
    L15:
        if (r5 == false) goto L17;
        onChildViewsChanged(1);
    L17:
        return r5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View r11, float r12, float r13) {
        int r3 = getChildCount();
        int r4 = 0;
        boolean r5 = false;
    L3:
        if (r4 >= r3) goto L14;
        View r6 = getChildAt(r4);
        if (r6.getVisibility() != 8) goto L7;
    L6:
        View r7 = r11;
        float r8 = r12;
        float r9 = r13;
    L13:
        r4 = r4 + 1;
        r11 = r7;
        r12 = r8;
        r13 = r9;
        goto L3
    L7:
        LayoutParams r10 = (LayoutParams) r6.getLayoutParams();
        if (r10.isNestedScrollAccepted(0) == false) goto L6;
        Behavior r14 = r10.getBehavior();
        if (r14 == null) goto L6;
        r7 = r11;
        r8 = r12;
        r9 = r13;
        r5 = r5 | r14.onNestedPreFling(this, r6, r7, r8, r9);
        goto L13
    L14:
        return r5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View r7, int r8, int r9, int[] r10) {
        onNestedPreScroll(r7, r8, r9, r10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View r8, int r9, int r10, int r11, int r12) {
        onNestedScroll(r8, r9, r10, r11, r12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View r3, View r4, int r5) {
        onNestedScrollAccepted(r3, r4, r5, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r7) {
        if ((r7 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r7);
        return;
    L6:
        SavedState r8 = (SavedState) r7;
        super.onRestoreInstanceState(r8.getSuperState());
        SparseArray<Parcelable> r9 = r8.behaviorStates;
        int r3 = getChildCount();
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L15;
        View r5 = getChildAt(r4);
        int r6 = r5.getId();
        Behavior r10 = getResolvedLayoutParams(r5).getBehavior();
        if (r6 == (-1)) goto L14;
        if (r10 == null) goto L14;
        Parcelable r11 = r9.get(r6);
        if (r11 == null) goto L14;
        r10.onRestoreInstanceState(this, r5, r11);
    L14:
        r4 = r4 + 1;
        goto L7
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> r4 = new SparseArray();
        int r5 = getChildCount();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L11;
        View r7 = getChildAt(r6);
        int r8 = r7.getId();
        Behavior r9 = ((LayoutParams) r7.getLayoutParams()).getBehavior();
        if (r8 == (-1)) goto L10;
        if (r9 == null) goto L10;
        Parcelable r10 = r9.onSaveInstanceState(this, r7);
        if (r10 == null) goto L10;
        r4.append(r8, r10);
    L10:
        r6 = r6 + 1;
        goto L3
    L11:
        r3.behaviorStates = r4;
        return r3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View r3, View r4, int r5) {
        return onStartNestedScroll(r3, r4, r5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View r3) {
        onStopNestedScroll(r3, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r18) {
        int r3 = r18.getActionMasked();
        if (this.mBehaviorTouchView != null) goto L8;
        boolean r4 = performIntercept(r18, 1);
        if (r4 == true) goto L9;
    L7:
        boolean r6 = false;
    L12:
        MotionEvent r8 = null;
        if (this.mBehaviorTouchView != null) goto L15;
        r6 = r6 | super.onTouchEvent(r18);
    L17:
        if (r8 == null) goto L19;
        r8.recycle();
    L19:
        if (r3 != 1) goto L21;
    L24:
        resetTouchBehaviors(false);
        return r6;
    L21:
        if (r3 == 3) goto L24;
        return r6;
    L15:
        if (r4 == false) goto L17;
        long r9 = SystemClock.uptimeMillis();
        r8 = MotionEvent.obtain(r9, r9, 3, 0.0f, 0.0f, 0);
        super.onTouchEvent(r8);
    L9:
        Behavior r7 = ((LayoutParams) this.mBehaviorTouchView.getLayoutParams()).getBehavior();
        if (r7 == null) goto L7;
        r6 = r7.onTouchEvent(this, this.mBehaviorTouchView, r18);
        goto L12
    L8:
        r4 = false;
        goto L9
    }

    void recordLastChildRect(View r3, Rect r4) {
        ((LayoutParams) r3.getLayoutParams()).setLastChildRect(r4);
    }

    void removePreDrawListener() {
        if (this.mIsAttachedToWindow == true) goto L5;
    L7:
        this.mNeedsPreDrawListener = false;
        return;
    L5:
        if (this.mOnPreDrawListener == null) goto L7;
        getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        goto L7
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View r3, Rect r4, boolean r5) {
        Behavior r6 = ((LayoutParams) r3.getLayoutParams()).getBehavior();
        if (r6 == null) goto L9;
        if (r6.onRequestChildRectangleOnScreen(this, r3, r4, r5) == false) goto L9;
        return true;
    L9:
        return super.requestChildRectangleOnScreen(r3, r4, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r3) {
        super.requestDisallowInterceptTouchEvent(r3);
        if (r3 == true) goto L5;
        return;
    L5:
        if (this.mDisallowInterceptReset == true) goto L9;
        resetTouchBehaviors(false);
        this.mDisallowInterceptReset = true;
        return;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean r3) {
        super.setFitsSystemWindows(r3);
        setupForInsets();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener r3) {
        this.mOnHierarchyChangeListener = r3;
    }

    public void setStatusBarBackground(@Nullable Drawable r3) {
        Drawable r4 = this.mStatusBarBackground;
        if (r4 == r3) goto L21;
        Drawable r5 = null;
        if (r4 == null) goto L7;
        r4.setCallback(null);
    L7:
        if (r3 == null) goto L9;
        r5 = r3.mutate();
    L9:
        this.mStatusBarBackground = r5;
        if (r5 != null) goto L12;
    L19:
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L12:
        if (r5.isStateful() == false) goto L14;
        this.mStatusBarBackground.setState(getDrawableState());
    L14:
        DrawableCompat.setLayoutDirection(this.mStatusBarBackground, ViewCompat.getLayoutDirection(this));
        Drawable r6 = this.mStatusBarBackground;
        if (getVisibility() != 0) goto L17;
        boolean r7 = true;
    L18:
        r6.setVisible(r7, false);
        this.mStatusBarBackground.setCallback(this);
        goto L19
    L17:
        r7 = false;
        goto L18
    }

    public void setStatusBarBackgroundColor(@ColorInt int r3) {
        setStatusBarBackground(new ColorDrawable(r3));
    }

    public void setStatusBarBackgroundResource(@DrawableRes int r3) {
        if (r3 == 0) goto L4;
        Drawable r4 = ContextCompat.getDrawable(getContext(), r3);
    L5:
        setStatusBarBackground(r4);
        return;
    L4:
        r4 = null;
        goto L5
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        if (r3 != 0) goto L5;
        boolean r4 = true;
    L6:
        Drawable r5 = this.mStatusBarBackground;
        if (r5 != null) goto L9;
        return;
    L9:
        if (r5.isVisible() == r4) goto L13;
        this.mStatusBarBackground.setVisible(r4, false);
        return;
    L13:
        return;
    L5:
        r4 = false;
        goto L6
    }

    final WindowInsetsCompat setWindowInsets(WindowInsetsCompat r4) {
        if (ObjectsCompat.equals(this.mLastInsets, r4) == true) goto L17;
        this.mLastInsets = r4;
        boolean r3 = false;
        if (r4 != null) goto L7;
    L9:
        boolean r5 = false;
    L10:
        this.mDrawStatusBarBackground = r5;
        if (r5 == false) goto L13;
    L15:
        setWillNotDraw(r3);
        WindowInsetsCompat r6 = dispatchApplyWindowInsetsToBehaviors(r4);
        requestLayout();
        return r6;
    L13:
        if (getBackground() != null) goto L15;
        r3 = true;
        goto L15
    L7:
        if (r4.getSystemWindowInsetTop() <= 0) goto L9;
        r5 = true;
        goto L10
    L17:
        return r4;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable r3) {
        if (super.verifyDrawable(r3) == false) goto L5;
        return true;
    L5:
        if (r3 == this.mStatusBarBackground) goto L11;
        return false;
    L11:
        return true;
    }

    public CoordinatorLayout(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        return generateLayoutParams(r3);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View r15, int r16, int r17, int[] r18, int r19) {
        int r8 = getChildCount();
        boolean r3 = false;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
    L4:
        if (r10 >= r8) goto L25;
        View r4 = getChildAt(r10);
        if (r4.getVisibility() == 8) goto L24;
        LayoutParams r5 = (LayoutParams) r4.getLayoutParams();
        if (r5.isNestedScrollAccepted(r19) == false) goto L24;
        Behavior r6 = r5.getBehavior();
        if (r6 == null) goto L24;
        int[] r7 = this.mBehaviorConsumed;
        r7[0] = 0;
        r7[1] = 0;
        r6.onNestedPreScroll(this, r4, r15, r16, r17, r7, r19);
        int[] r9 = this.mBehaviorConsumed;
        if (r16 <= 0) goto L17;
        int r13 = Math.max(r11, r9[0]);
    L16:
        r11 = r13;
        int[] r14 = this.mBehaviorConsumed;
        if (r17 <= 0) goto L22;
        int r20 = Math.max(r12, r14[1]);
    L21:
        r12 = r20;
        r3 = true;
        goto L24
    L22:
        r20 = Math.min(r12, r14[1]);
        goto L21
    L17:
        r13 = Math.min(r11, r9[0]);
    L24:
        r10 = r10 + 1;
        goto L4
    L25:
        r18[0] = r11;
        r18[1] = r12;
        if (r3 == false) goto L34;
        onChildViewsChanged(1);
        return;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View r9, int r10, int r11, int r12, int r13, int r14) {
        onNestedScroll(r9, r10, r11, r12, r13, 0, this.mNestedScrollingV2ConsumedCompat);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View r10, View r11, int r12, int r13) {
        this.mNestedScrollingParentHelper.onNestedScrollAccepted(r10, r11, r12, r13);
        this.mNestedScrollingTarget = r11;
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        View r5 = getChildAt(r4);
        LayoutParams r6 = (LayoutParams) r5.getLayoutParams();
        if (r6.isNestedScrollAccepted(r13) == true) goto L7;
    L6:
        View r7 = r10;
        View r8 = r11;
        int r9 = r12;
        int r14 = r13;
    L10:
        r4 = r4 + 1;
        r10 = r7;
        r11 = r8;
        r12 = r9;
        r13 = r14;
        goto L3
    L7:
        Behavior r15 = r6.getBehavior();
        if (r15 == null) goto L6;
        r7 = r10;
        r8 = r11;
        r9 = r12;
        r14 = r13;
        r15.onNestedScrollAccepted(this, r5, r7, r8, r9, r14);
        goto L10
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View r13, View r14, int r15, int r16) {
        int r7 = getChildCount();
        int r9 = 0;
        boolean r10 = false;
    L3:
        if (r9 >= r7) goto L12;
        View r3 = getChildAt(r9);
        if (r3.getVisibility() == 8) goto L11;
        LayoutParams r11 = (LayoutParams) r3.getLayoutParams();
        Behavior r4 = r11.getBehavior();
        if (r4 == null) goto L10;
        boolean r5 = r4.onStartNestedScroll(this, r3, r13, r14, r15, r16);
        r10 = r10 | r5;
        r11.setNestedScrollAccepted(r16, r5);
        goto L11
    L10:
        r11.setNestedScrollAccepted(r16, false);
    L11:
        r9 = r9 + 1;
        goto L3
    L12:
        return r10;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View r6, int r7) {
        this.mNestedScrollingParentHelper.onStopNestedScroll(r6, r7);
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        View r5 = getChildAt(r4);
        LayoutParams r8 = (LayoutParams) r5.getLayoutParams();
        if (r8.isNestedScrollAccepted(r7) == false) goto L11;
        Behavior r9 = r8.getBehavior();
        if (r9 == null) goto L10;
        r9.onStopNestedScroll(this, r5, r6, r7);
    L10:
        r8.resetNestedScroll(r7);
        r8.resetChangedAfterNestedScroll();
    L11:
        r4 = r4 + 1;
        goto L3
    L12:
        this.mNestedScrollingTarget = null;
    }

    public CoordinatorLayout(@NonNull Context r10, @Nullable AttributeSet r11, @AttrRes int r12) {
        super(r10, r11, r12);
        this.mDependencySortedChildren = new ArrayList();
        this.mChildDag = new DirectedAcyclicGraph();
        this.mTempList1 = new ArrayList();
        this.mTempDependenciesList = new ArrayList();
        this.mBehaviorConsumed = new int[2];
        this.mNestedScrollingV2ConsumedCompat = new int[2];
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
        int r3 = 0;
        if (r12 != 0) goto L6;
        TypedArray r4 = r10.obtainStyledAttributes(r11, R.styleable.CoordinatorLayout, 0, R.style.Widget_Support_CoordinatorLayout);
    L5:
        TypedArray r6 = r4;
        if (Build.VERSION.SDK_INT < 29) goto L12;
        if (r12 != 0) goto L11;
        CoordinatorLayout r5 = this;
        Context r7 = r10;
        a.a(r5, r7, R.styleable.CoordinatorLayout, r11, r6, 0, R.style.Widget_Support_CoordinatorLayout);
    L13:
        int r13 = r6.getResourceId(R.styleable.CoordinatorLayout_keylines, 0);
        if (r13 == 0) goto L18;
        Resources r14 = r7.getResources();
        r5.mKeylines = r14.getIntArray(r13);
        float r15 = r14.getDisplayMetrics().density;
        int r16 = r5.mKeylines.length;
    L16:
        if (r3 >= r16) goto L18;
        int[] r17 = r5.mKeylines;
        r17[r3] = (int) (r17[r3] * r15);
        r3 = r3 + 1;
    L18:
        r5.mStatusBarBackground = r6.getDrawable(R.styleable.CoordinatorLayout_statusBarBackground);
        r6.recycle();
        setupForInsets();
        super.setOnHierarchyChangeListener(new HierarchyChangeListener(this));
        if (ViewCompat.getImportantForAccessibility(this) != 0) goto L23;
        ViewCompat.setImportantForAccessibility(this, 1);
        return;
    L23:
        return;
    L11:
        r7 = r10;
        r5 = this;
        a.a(r5, r7, R.styleable.CoordinatorLayout, r11, r6, r12, 0);
        goto L13
    L12:
        r5 = this;
        r7 = r10;
        goto L13
    L6:
        r4 = r10.obtainStyledAttributes(r11, R.styleable.CoordinatorLayout, r12, 0);
        goto L5
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(@NonNull View r17, int r18, int r19, int r20, int r21, int r22, @NonNull int[] r23) {
        int r10 = getChildCount();
        boolean r3 = false;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
    L4:
        if (r12 >= r10) goto L25;
        View r4 = getChildAt(r12);
        if (r4.getVisibility() == 8) goto L24;
        LayoutParams r5 = (LayoutParams) r4.getLayoutParams();
        if (r5.isNestedScrollAccepted(r22) == false) goto L24;
        Behavior r6 = r5.getBehavior();
        if (r6 == null) goto L24;
        int[] r9 = this.mBehaviorConsumed;
        r9[0] = 0;
        r9[1] = 0;
        r6.onNestedScroll(this, r4, r17, r18, r19, r20, r21, r22, r9);
        int[] r7 = this.mBehaviorConsumed;
        if (r20 <= 0) goto L17;
        int r8 = Math.max(r13, r7[0]);
    L16:
        r13 = r8;
        int[] r11 = this.mBehaviorConsumed;
        if (r21 <= 0) goto L22;
        int r15 = Math.max(r14, r11[1]);
    L21:
        r14 = r15;
        r3 = true;
        goto L24
    L22:
        r15 = Math.min(r14, r11[1]);
        goto L21
    L17:
        r8 = Math.min(r13, r7[0]);
    L24:
        r12 = r12 + 1;
        goto L4
    L25:
        r23[0] = r23[0] + r13;
        r23[1] = r23[1] + r14;
        if (r3 == false) goto L34;
        onChildViewsChanged(1);
        return;
    }

    @Override // android.view.ViewGroup
    protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof LayoutParams) == false) goto L7;
        return new LayoutParams((LayoutParams) r3);
    L7:
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r3);
    L11:
        return new LayoutParams(r3);
    }
}
