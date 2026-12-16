package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.TraceCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, NestedScrollingChild2, NestedScrollingChild3 {
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = false;
    static final boolean ALLOW_THREAD_GAP_WORK = false;
    static final boolean DEBUG = false;
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = null;
    static final int MAX_SCROLL_DURATION = 2000;
    private static final int[] NESTED_SCROLLING_ATTRS = null;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    static final boolean POST_UPDATES_ON_ANIMATION = false;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static final Interpolator sQuinticInterpolator = null;
    RecyclerViewAccessibilityDelegate mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    Adapter mAdapter;
    AdapterHelper mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private ChildDrawingOrderCallback mChildDrawingOrderCallback;
    ChildHelper mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;

    @NonNull
    private EdgeEffectFactory mEdgeEffectFactory;
    boolean mEnableFastScroller;

    @VisibleForTesting
    boolean mFirstLayoutComplete;
    GapWorker mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private OnItemTouchListener mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    ItemAnimator mItemAnimator;
    private ItemAnimator.ItemAnimatorListener mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<ItemDecoration> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;

    @VisibleForTesting
    LayoutManager mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final RecyclerViewDataObserver mObserver;
    private List<OnChildAttachStateChangeListener> mOnChildAttachStateListeners;
    private OnFlingListener mOnFlingListener;
    private final ArrayList<OnItemTouchListener> mOnItemTouchListeners;

    @VisibleForTesting
    final List<ViewHolder> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    boolean mPostedAnimatorRunner;
    GapWorker.LayoutPrefetchRegistryImpl mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final Recycler mRecycler;
    RecyclerListener mRecyclerListener;
    final List<RecyclerListener> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private OnScrollListener mScrollListener;
    private List<OnScrollListener> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private NestedScrollingChildHelper mScrollingChildHelper;
    final State mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final ViewFlinger mViewFlinger;
    private final ViewInfoStore.ProcessCallback mViewInfoProcessCallback;
    final ViewInfoStore mViewInfoStore;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$androidx$recyclerview$widget$RecyclerView$Adapter$StateRestorationPolicy = null;

        static {
            int[] r3 = new int[Adapter.StateRestorationPolicy.values().length];
            $SwitchMap$androidx$recyclerview$widget$RecyclerView$Adapter$StateRestorationPolicy = r3;
            r3[Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$androidx$recyclerview$widget$RecyclerView$Adapter$StateRestorationPolicy[Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static abstract class Adapter<VH extends ViewHolder> {
        private boolean mHasStableIds;
        private final AdapterDataObservable mObservable;
        private StateRestorationPolicy mStateRestorationPolicy;

        public static final enum StateRestorationPolicy extends Enum<StateRestorationPolicy> {
            private static final /* synthetic */ StateRestorationPolicy[] $VALUES = null;
            public static final StateRestorationPolicy ALLOW = null;
            public static final StateRestorationPolicy PREVENT = null;
            public static final StateRestorationPolicy PREVENT_WHEN_EMPTY = null;

            static {
                StateRestorationPolicy r3 = new StateRestorationPolicy("ALLOW", 0);
                ALLOW = r3;
                StateRestorationPolicy r4 = new StateRestorationPolicy("PREVENT_WHEN_EMPTY", 1);
                PREVENT_WHEN_EMPTY = r4;
                StateRestorationPolicy r5 = new StateRestorationPolicy("PREVENT", 2);
                PREVENT = r5;
                $VALUES = new StateRestorationPolicy[]{r3, r4, r5};
            }

            private StateRestorationPolicy(String r3, int r4) {
                super(r3, r4);
            }

            public static StateRestorationPolicy valueOf(String r3) {
                return (StateRestorationPolicy) Enum.valueOf(StateRestorationPolicy.class, r3);
            }

            public static StateRestorationPolicy[] values() {
                return (StateRestorationPolicy[]) $VALUES.clone();
            }
        }

        public Adapter() {
            this.mObservable = new AdapterDataObservable();
            this.mHasStableIds = false;
            this.mStateRestorationPolicy = StateRestorationPolicy.ALLOW;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void bindViewHolder(@NonNull VH r5, int r6) {
            if (r5.mBindingAdapter != null) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L11;
            r5.mPosition = r6;
            if (hasStableIds() == false) goto L10;
            r5.mItemId = getItemId(r6);
        L10:
            r5.setFlags(1, 519);
            TraceCompat.beginSection(RecyclerView.TRACE_BIND_VIEW_TAG);
        L11:
            r5.mBindingAdapter = this;
            onBindViewHolder(r5, r6, r5.getUnmodifiedPayloads());
            if (r3 == false) goto L18;
            r5.clearPayload();
            ViewGroup.LayoutParams r7 = r5.itemView.getLayoutParams();
            if ((r7 instanceof LayoutParams) == false) goto L16;
            ((LayoutParams) r7).mInsetsDirty = true;
        L16:
            TraceCompat.endSection();
            return;
        L18:
            return;
        L5:
            r3 = false;
            goto L6
        }

        boolean canRestoreState() {
            int r3 = AnonymousClass7.$SwitchMap$androidx$recyclerview$widget$RecyclerView$Adapter$StateRestorationPolicy[this.mStateRestorationPolicy.ordinal()];
            if (r3 != 1) goto L5;
        L10:
            return false;
        L5:
            if (r3 == 2) goto L8;
            return true;
        L8:
            if (getItemCount() <= 0) goto L10;
            return true;
        }

        @NonNull
        public final VH createViewHolder(@NonNull ViewGroup r3, int r4) {
            TraceCompat.beginSection(RecyclerView.TRACE_CREATE_VIEW_TAG);     // Catch: Throwable -> L7
            VH r5 = (VH) onCreateViewHolder(r3, r4);
            if (r5.itemView.getParent() != null) goto L10;
            r5.mItemViewType = r4;     // Catch: Throwable -> L7
            TraceCompat.endSection();
            return r5;
        L10:
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            TraceCompat.endSection();
            throw th;
        }

        public int findRelativeAdapterPositionIn(@NonNull Adapter<? extends ViewHolder> r3, @NonNull ViewHolder r4, int r5) {
            if (r3 != this) goto L4;
            return r5;
        L4:
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int r3) {
            return -1;
        }

        public int getItemViewType(int r3) {
            return 0;
        }

        @NonNull
        public final StateRestorationPolicy getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.hasObservers();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.notifyChanged();
        }

        public final void notifyItemChanged(int r3) {
            this.mObservable.notifyItemRangeChanged(r3, 1);
        }

        public final void notifyItemInserted(int r3) {
            this.mObservable.notifyItemRangeInserted(r3, 1);
        }

        public final void notifyItemMoved(int r3, int r4) {
            this.mObservable.notifyItemMoved(r3, r4);
        }

        public final void notifyItemRangeChanged(int r3, int r4) {
            this.mObservable.notifyItemRangeChanged(r3, r4);
        }

        public final void notifyItemRangeInserted(int r3, int r4) {
            this.mObservable.notifyItemRangeInserted(r3, r4);
        }

        public final void notifyItemRangeRemoved(int r3, int r4) {
            this.mObservable.notifyItemRangeRemoved(r3, r4);
        }

        public final void notifyItemRemoved(int r3) {
            this.mObservable.notifyItemRangeRemoved(r3, 1);
        }

        public void onAttachedToRecyclerView(@NonNull RecyclerView r3) {
        }

        public abstract void onBindViewHolder(@NonNull VH r3, int r4);

        public void onBindViewHolder(@NonNull VH r3, int r4, @NonNull List<Object> r5) {
            onBindViewHolder(r3, r4);
        }

        @NonNull
        public abstract VH onCreateViewHolder(@NonNull ViewGroup r3, int r4);

        public void onDetachedFromRecyclerView(@NonNull RecyclerView r3) {
        }

        public boolean onFailedToRecycleView(@NonNull VH r3) {
            return false;
        }

        public void onViewAttachedToWindow(@NonNull VH r3) {
        }

        public void onViewDetachedFromWindow(@NonNull VH r3) {
        }

        public void onViewRecycled(@NonNull VH r3) {
        }

        public void registerAdapterDataObserver(@NonNull AdapterDataObserver r3) {
            this.mObservable.registerObserver(r3);
        }

        public void setHasStableIds(boolean r3) {
            if (hasObservers() == true) goto L7;
            this.mHasStableIds = r3;
            return;
        L7:
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public void setStateRestorationPolicy(@NonNull StateRestorationPolicy r3) {
            this.mStateRestorationPolicy = r3;
            this.mObservable.notifyStateRestorationPolicyChanged();
        }

        public void unregisterAdapterDataObserver(@NonNull AdapterDataObserver r3) {
            this.mObservable.unregisterObserver(r3);
        }

        public final void notifyItemChanged(int r3, @Nullable Object r4) {
            this.mObservable.notifyItemRangeChanged(r3, 1, r4);
        }

        public final void notifyItemRangeChanged(int r3, int r4, @Nullable Object r5) {
            this.mObservable.notifyItemRangeChanged(r3, r4, r5);
        }
    }

    static class AdapterDataObservable extends Observable<AdapterDataObserver> {
        AdapterDataObservable() {
        }

        public boolean hasObservers() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void notifyChanged() {
            int r3 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r3 < 0) goto L5;
            ((AdapterDataObserver) ((Observable) this).mObservers.get(r3)).onChanged();
            r3 = r3 - 1;
            goto L3
        }

        public void notifyItemMoved(int r4, int r5) {
            int r3 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r3 < 0) goto L5;
            ((AdapterDataObserver) ((Observable) this).mObservers.get(r3)).onItemRangeMoved(r4, r5, 1);
            r3 = r3 - 1;
            goto L3
        }

        public void notifyItemRangeChanged(int r3, int r4) {
            notifyItemRangeChanged(r3, r4, null);
        }

        public void notifyItemRangeInserted(int r3, int r4) {
            int r5 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r5 < 0) goto L5;
            ((AdapterDataObserver) ((Observable) this).mObservers.get(r5)).onItemRangeInserted(r3, r4);
            r5 = r5 - 1;
            goto L3
        }

        public void notifyItemRangeRemoved(int r3, int r4) {
            int r5 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r5 < 0) goto L5;
            ((AdapterDataObserver) ((Observable) this).mObservers.get(r5)).onItemRangeRemoved(r3, r4);
            r5 = r5 - 1;
            goto L3
        }

        public void notifyStateRestorationPolicyChanged() {
            int r3 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r3 < 0) goto L5;
            ((AdapterDataObserver) ((Observable) this).mObservers.get(r3)).onStateRestorationPolicyChanged();
            r3 = r3 - 1;
            goto L3
        }

        public void notifyItemRangeChanged(int r3, int r4, @Nullable Object r5) {
            int r6 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r6 < 0) goto L5;
            ((AdapterDataObserver) ((Observable) this).mObservers.get(r6)).onItemRangeChanged(r3, r4, r5);
            r6 = r6 - 1;
            goto L3
        }
    }

    public static abstract class AdapterDataObserver {
        public AdapterDataObserver() {
        }

        public void onChanged() {
        }

        public void onItemRangeChanged(int r3, int r4) {
        }

        public void onItemRangeInserted(int r3, int r4) {
        }

        public void onItemRangeMoved(int r3, int r4, int r5) {
        }

        public void onItemRangeRemoved(int r3, int r4) {
        }

        public void onStateRestorationPolicyChanged() {
        }

        public void onItemRangeChanged(int r3, int r4, @Nullable Object r5) {
            onItemRangeChanged(r3, r4);
        }
    }

    public interface ChildDrawingOrderCallback {
        int onGetChildDrawingOrder(int r3, int r4);
    }

    public static class EdgeEffectFactory {
        public static final int DIRECTION_BOTTOM = 3;
        public static final int DIRECTION_LEFT = 0;
        public static final int DIRECTION_RIGHT = 2;
        public static final int DIRECTION_TOP = 1;

        @Retention(RetentionPolicy.SOURCE)
        public @interface EdgeDirection {
        }

        public EdgeEffectFactory() {
        }

        @NonNull
        protected EdgeEffect createEdgeEffect(@NonNull RecyclerView r3, int r4) {
            return new EdgeEffect(r3.getContext());
        }
    }

    public static abstract class ItemAnimator {
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_CHANGED = 2;
        public static final int FLAG_INVALIDATED = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_REMOVED = 8;
        private long mAddDuration;
        private long mChangeDuration;
        private ArrayList<ItemAnimatorFinishedListener> mFinishedListeners;
        private ItemAnimatorListener mListener;
        private long mMoveDuration;
        private long mRemoveDuration;

        @Retention(RetentionPolicy.SOURCE)
        public @interface AdapterChanges {
        }

        public interface ItemAnimatorFinishedListener {
            void onAnimationsFinished();
        }

        interface ItemAnimatorListener {
            void onAnimationFinished(@NonNull ViewHolder r3);
        }

        public static class ItemHolderInfo {
            public int bottom;
            public int changeFlags;
            public int left;
            public int right;
            public int top;

            public ItemHolderInfo() {
            }

            @NonNull
            public ItemHolderInfo setFrom(@NonNull ViewHolder r3) {
                return setFrom(r3, 0);
            }

            @NonNull
            public ItemHolderInfo setFrom(@NonNull ViewHolder r3, int r4) {
                View r5 = r3.itemView;
                this.left = r5.getLeft();
                this.top = r5.getTop();
                this.right = r5.getRight();
                this.bottom = r5.getBottom();
                return this;
            }
        }

        public ItemAnimator() {
            this.mListener = null;
            this.mFinishedListeners = new ArrayList();
            this.mAddDuration = 120;
            this.mRemoveDuration = 120;
            this.mMoveDuration = 250;
            this.mChangeDuration = 250;
        }

        static int buildAdapterChangeFlagsForAnimations(ViewHolder r4) {
            int r3 = r4.mFlags;
            int r5 = r3 & 14;
            if (r4.isInvalid() == false) goto L6;
            return 4;
        L6:
            if ((r3 & 4) != 0) goto L13;
            int r6 = r4.getOldPosition();
            int r7 = r4.getAbsoluteAdapterPosition();
            if (r6 == (-1)) goto L13;
            if (r7 == (-1)) goto L13;
            if (r6 == r7) goto L13;
            return r5 | 2048;
        L13:
            return r5;
        }

        public abstract boolean animateAppearance(@NonNull ViewHolder r3, @Nullable ItemHolderInfo r4, @NonNull ItemHolderInfo r5);

        public abstract boolean animateChange(@NonNull ViewHolder r3, @NonNull ViewHolder r4, @NonNull ItemHolderInfo r5, @NonNull ItemHolderInfo r6);

        public abstract boolean animateDisappearance(@NonNull ViewHolder r3, @NonNull ItemHolderInfo r4, @Nullable ItemHolderInfo r5);

        public abstract boolean animatePersistence(@NonNull ViewHolder r3, @NonNull ItemHolderInfo r4, @NonNull ItemHolderInfo r5);

        public boolean canReuseUpdatedViewHolder(@NonNull ViewHolder r3) {
            return true;
        }

        public final void dispatchAnimationFinished(@NonNull ViewHolder r3) {
            onAnimationFinished(r3);
            ItemAnimatorListener r4 = this.mListener;
            if (r4 == null) goto L6;
            r4.onAnimationFinished(r3);
            return;
        }

        public final void dispatchAnimationStarted(@NonNull ViewHolder r3) {
            onAnimationStarted(r3);
        }

        public final void dispatchAnimationsFinished() {
            int r3 = this.mFinishedListeners.size();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L5;
            this.mFinishedListeners.get(r4).onAnimationsFinished();
            r4 = r4 + 1;
            goto L3
        L5:
            this.mFinishedListeners.clear();
        }

        public abstract void endAnimation(@NonNull ViewHolder r3);

        public abstract void endAnimations();

        public long getAddDuration() {
            return this.mAddDuration;
        }

        public long getChangeDuration() {
            return this.mChangeDuration;
        }

        public long getMoveDuration() {
            return this.mMoveDuration;
        }

        public long getRemoveDuration() {
            return this.mRemoveDuration;
        }

        public abstract boolean isRunning();

        public final boolean isRunning(@Nullable ItemAnimatorFinishedListener r3) {
            boolean r4 = isRunning();
            if (r3 == null) goto L8;
            if (r4 == true) goto L7;
            r3.onAnimationsFinished();
            return r4;
        L7:
            this.mFinishedListeners.add(r3);
        L8:
            return r4;
        }

        @NonNull
        public ItemHolderInfo obtainHolderInfo() {
            return new ItemHolderInfo();
        }

        public void onAnimationFinished(@NonNull ViewHolder r3) {
        }

        public void onAnimationStarted(@NonNull ViewHolder r3) {
        }

        @NonNull
        public ItemHolderInfo recordPostLayoutInformation(@NonNull State r3, @NonNull ViewHolder r4) {
            return obtainHolderInfo().setFrom(r4);
        }

        @NonNull
        public ItemHolderInfo recordPreLayoutInformation(@NonNull State r3, @NonNull ViewHolder r4, int r5, @NonNull List<Object> r6) {
            return obtainHolderInfo().setFrom(r4);
        }

        public abstract void runPendingAnimations();

        public void setAddDuration(long r3) {
            this.mAddDuration = r3;
        }

        public void setChangeDuration(long r3) {
            this.mChangeDuration = r3;
        }

        void setListener(ItemAnimatorListener r3) {
            this.mListener = r3;
        }

        public void setMoveDuration(long r3) {
            this.mMoveDuration = r3;
        }

        public void setRemoveDuration(long r3) {
            this.mRemoveDuration = r3;
        }

        public boolean canReuseUpdatedViewHolder(@NonNull ViewHolder r3, @NonNull List<Object> r4) {
            return canReuseUpdatedViewHolder(r3);
        }
    }

    private class ItemAnimatorRestoreListener implements ItemAnimator.ItemAnimatorListener {
        final /* synthetic */ RecyclerView this$0;

        ItemAnimatorRestoreListener(RecyclerView r3) {
            this.this$0 = r3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorListener
        public void onAnimationFinished(ViewHolder r3) {
            r3.setIsRecyclable(true);
            if (r3.mShadowedHolder != null) goto L5;
        L7:
            r3.mShadowingHolder = null;
            if (r3.shouldBeKeptAsChild() == false) goto L10;
            return;
        L10:
            if (this.this$0.removeAnimatingView(r3.itemView) == false) goto L12;
            return;
        L12:
            if (r3.isTmpDetached() == false) goto L17;
            this.this$0.removeDetachedView(r3.itemView, false);
            return;
        L17:
            return;
        L5:
            if (r3.mShadowingHolder != null) goto L7;
            r3.mShadowedHolder = null;
            goto L7
        }
    }

    public static abstract class ItemDecoration {
        public ItemDecoration() {
        }

        @Deprecated
        public void getItemOffsets(@NonNull Rect r3, int r4, @NonNull RecyclerView r5) {
            r3.set(0, 0, 0, 0);
        }

        @Deprecated
        public void onDraw(@NonNull Canvas r3, @NonNull RecyclerView r4) {
        }

        @Deprecated
        public void onDrawOver(@NonNull Canvas r3, @NonNull RecyclerView r4) {
        }

        public void getItemOffsets(@NonNull Rect r3, @NonNull View r4, @NonNull RecyclerView r5, @NonNull State r6) {
            getItemOffsets(r3, ((LayoutParams) r4.getLayoutParams()).getViewLayoutPosition(), r5);
        }

        public void onDraw(@NonNull Canvas r3, @NonNull RecyclerView r4, @NonNull State r5) {
            onDraw(r3, r4);
        }

        public void onDrawOver(@NonNull Canvas r3, @NonNull RecyclerView r4, @NonNull State r5) {
            onDrawOver(r3, r4);
        }
    }

    public static abstract class LayoutManager {
        boolean mAutoMeasure;
        ChildHelper mChildHelper;
        private int mHeight;
        private int mHeightMode;
        ViewBoundsCheck mHorizontalBoundCheck;
        private final ViewBoundsCheck.Callback mHorizontalBoundCheckCallback;
        boolean mIsAttachedToWindow;
        private boolean mItemPrefetchEnabled;
        private boolean mMeasurementCacheEnabled;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        boolean mRequestedSimpleAnimations;

        @Nullable
        SmoothScroller mSmoothScroller;
        ViewBoundsCheck mVerticalBoundCheck;
        private final ViewBoundsCheck.Callback mVerticalBoundCheckCallback;
        private int mWidth;
        private int mWidthMode;

        public interface LayoutPrefetchRegistry {
            void addPosition(int r3, int r4);
        }

        public static class Properties {
            public int orientation;
            public boolean reverseLayout;
            public int spanCount;
            public boolean stackFromEnd;

            public Properties() {
            }
        }

        public LayoutManager() {
            ViewBoundsCheck.Callback r3 = new AnonymousClass1(this);
            this.mHorizontalBoundCheckCallback = r3;
            ViewBoundsCheck.Callback r4 = new AnonymousClass2(this);
            this.mVerticalBoundCheckCallback = r4;
            this.mHorizontalBoundCheck = new ViewBoundsCheck(r3);
            this.mVerticalBoundCheck = new ViewBoundsCheck(r4);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mAutoMeasure = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        private void addViewInt(View r5, int r6, boolean r7) {
            ViewHolder r3 = RecyclerView.getChildViewHolderInt(r5);
            if (r7 == false) goto L5;
        L8:
            this.mRecyclerView.mViewInfoStore.addToDisappearedInLayout(r3);
        L9:
            LayoutParams r8 = (LayoutParams) r5.getLayoutParams();
            if (r3.wasReturnedFromScrap() == true) goto L30;
            if (r3.isScrap() == true) goto L30;
            if (r5.getParent() != this.mRecyclerView) goto L24;
            int r4 = this.mChildHelper.indexOfChild(r5);
            if (r6 != (-1)) goto L19;
            r6 = this.mChildHelper.getChildCount();
        L19:
            if (r4 == (-1)) goto L23;
            if (r4 == r6) goto L35;
            this.mRecyclerView.mLayout.moveView(r4, r6);
        L35:
            if (r8.mPendingInvalidate == false) goto L38;
            r3.itemView.invalidate();
            r8.mPendingInvalidate = false;
            return;
        L38:
            return;
        L23:
            throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(r5) + this.mRecyclerView.exceptionLabel());
        L24:
            this.mChildHelper.addView(r5, r6, false);
            r8.mInsetsDirty = true;
            SmoothScroller r9 = this.mSmoothScroller;
            if (r9 == null) goto L35;
            if (r9.isRunning() == false) goto L35;
            this.mSmoothScroller.onChildAttachedToWindow(r5);
        L30:
            if (r3.isScrap() == false) goto L32;
            r3.unScrap();
        L33:
            this.mChildHelper.attachViewToParent(r5, r6, r5.getLayoutParams(), false);
            goto L35
        L32:
            r3.clearReturnedFromScrapFlag();
            goto L33
        L5:
            if (r3.isRemoved() == true) goto L8;
            this.mRecyclerView.mViewInfoStore.removeFromDisappearedInLayout(r3);
            goto L9
        }

        public static int chooseSize(int r3, int r4, int r5) {
            int r6 = View.MeasureSpec.getMode(r3);
            int r7 = View.MeasureSpec.getSize(r3);
            if (r6 == Integer.MIN_VALUE) goto L9;
            if (r6 != 1073741824) goto L7;
            return r7;
        L7:
            return Math.max(r4, r5);
        L9:
            return Math.min(r7, Math.max(r4, r5));
        }

        private void detachViewInternal(int r3, @NonNull View r4) {
            this.mChildHelper.detachViewFromParent(r3);
        }

        @Deprecated
        public static int getChildMeasureSpec(int r3, int r4, int r5, boolean r6) {
            int r7 = r3 - r4;
            int r8 = 0;
            int r9 = Math.max(0, r7);
            if (r6 == false) goto L7;
            if (r5 < 0) goto L6;
        L5:
            r8 = 1073741824;
        L16:
            return View.MeasureSpec.makeMeasureSpec(r5, r8);
        L6:
            r5 = 0;
            goto L16
        L7:
            if (r5 >= 0) goto L5;
            if (r5 != (-1)) goto L13;
            r5 = r9;
            goto L5
        L13:
            if (r5 != (-2)) goto L6;
            r8 = Integer.MIN_VALUE;
            r5 = r9;
            goto L16
        }

        private int[] getChildRectangleOnScreenScrollAmount(View r8, Rect r9) {
            int r3 = getPaddingLeft();
            int r4 = getPaddingTop();
            int r5 = getWidth() - getPaddingRight();
            int r6 = getHeight() - getPaddingBottom();
            int r7 = (r8.getLeft() + r9.left) - r8.getScrollX();
            int r10 = (r8.getTop() + r9.top) - r8.getScrollY();
            int r11 = r9.width() + r7;
            int r12 = r9.height() + r10;
            int r13 = r7 - r3;
            int r14 = Math.min(0, r13);
            int r15 = r10 - r4;
            int r16 = Math.min(0, r15);
            int r17 = r11 - r5;
            int r18 = Math.max(0, r17);
            int r19 = Math.max(0, r12 - r6);
            if (getLayoutDirection() != 1) goto L7;
            if (r18 != 0) goto L11;
            r18 = Math.max(r14, r17);
        L11:
            if (r16 != 0) goto L15;
            r16 = Math.min(r15, r19);
        L15:
            return new int[]{r18, r16};
        L7:
            if (r14 != 0) goto L10;
            r14 = Math.min(r13, r18);
        L10:
            r18 = r14;
            goto L11
        }

        public static Properties getProperties(@NonNull Context r3, @Nullable AttributeSet r4, int r5, int r6) {
            Properties r7 = new Properties();
            TypedArray r8 = r3.obtainStyledAttributes(r4, R.styleable.RecyclerView, r5, r6);
            r7.orientation = r8.getInt(R.styleable.RecyclerView_android_orientation, 1);
            r7.spanCount = r8.getInt(R.styleable.RecyclerView_spanCount, 1);
            r7.reverseLayout = r8.getBoolean(R.styleable.RecyclerView_reverseLayout, false);
            r7.stackFromEnd = r8.getBoolean(R.styleable.RecyclerView_stackFromEnd, false);
            r8.recycle();
            return r7;
        }

        private boolean isFocusedChildVisibleAfterScrolling(RecyclerView r7, int r8, int r9) {
            View r10 = r7.getFocusedChild();
            if (r10 != null) goto L5;
            return false;
        L5:
            int r3 = getPaddingLeft();
            int r4 = getPaddingTop();
            int r5 = getWidth() - getPaddingRight();
            int r6 = getHeight() - getPaddingBottom();
            Rect r11 = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(r10, r11);
            if ((r11.left - r8) < r5) goto L8;
        L16:
            return false;
        L8:
            if ((r11.right - r8) <= r3) goto L16;
            if ((r11.top - r9) >= r6) goto L16;
            if ((r11.bottom - r9) <= r4) goto L16;
            return true;
        }

        private static boolean isMeasurementUpToDate(int r3, int r4, int r5) {
            int r6 = View.MeasureSpec.getMode(r4);
            int r7 = View.MeasureSpec.getSize(r4);
            if (r5 <= 0) goto L7;
            if (r3 == r5) goto L7;
            return false;
        L7:
            if (r6 == Integer.MIN_VALUE) goto L16;
            if (r6 != 0) goto L10;
            return true;
        L10:
            if (r6 == 1073741824) goto L12;
            return false;
        L12:
            if (r7 != r3) goto L14;
            return true;
        L14:
            return false;
        L16:
            if (r7 < r3) goto L18;
            return true;
        L18:
            return false;
        }

        private void scrapOrRecycleView(Recycler r3, int r4, View r5) {
            ViewHolder r6 = RecyclerView.getChildViewHolderInt(r5);
            if (r6.shouldIgnore() == false) goto L6;
            return;
        L6:
            if (r6.isInvalid() == true) goto L8;
        L13:
            detachViewAt(r4);
            r3.scrapView(r5);
            this.mRecyclerView.mViewInfoStore.onViewDetached(r6);
            return;
        L8:
            if (r6.isRemoved() == true) goto L13;
            if (this.mRecyclerView.mAdapter.hasStableIds() == true) goto L13;
            removeViewAt(r4);
            r3.recycleViewHolderInternal(r6);
        }

        public void addDisappearingView(View r3) {
            addDisappearingView(r3, -1);
        }

        public void addView(View r3) {
            addView(r3, -1);
        }

        public void assertInLayoutOrScroll(String r3) {
            RecyclerView r4 = this.mRecyclerView;
            if (r4 == null) goto L6;
            r4.assertInLayoutOrScroll(r3);
            return;
        }

        public void assertNotInLayoutOrScroll(String r3) {
            RecyclerView r4 = this.mRecyclerView;
            if (r4 == null) goto L6;
            r4.assertNotInLayoutOrScroll(r3);
            return;
        }

        public void attachView(@NonNull View r3, int r4, LayoutParams r5) {
            ViewHolder r6 = RecyclerView.getChildViewHolderInt(r3);
            if (r6.isRemoved() == false) goto L5;
            this.mRecyclerView.mViewInfoStore.addToDisappearedInLayout(r6);
        L6:
            this.mChildHelper.attachViewToParent(r3, r4, r5, r6.isRemoved());
            return;
        L5:
            this.mRecyclerView.mViewInfoStore.removeFromDisappearedInLayout(r6);
            goto L6
        }

        public void calculateItemDecorationsForChild(@NonNull View r3, @NonNull Rect r4) {
            RecyclerView r5 = this.mRecyclerView;
            if (r5 != null) goto L6;
            r4.set(0, 0, 0, 0);
            return;
        L6:
            r4.set(r5.getItemDecorInsetsForChild(r3));
        }

        public boolean canScrollHorizontally() {
            return false;
        }

        public boolean canScrollVertically() {
            return false;
        }

        public boolean checkLayoutParams(LayoutParams r3) {
            if (r3 == null) goto L5;
            return true;
        L5:
            return false;
        }

        public void collectAdjacentPrefetchPositions(int r3, int r4, State r5, LayoutPrefetchRegistry r6) {
        }

        public void collectInitialPrefetchPositions(int r3, LayoutPrefetchRegistry r4) {
        }

        public int computeHorizontalScrollExtent(@NonNull State r3) {
            return 0;
        }

        public int computeHorizontalScrollOffset(@NonNull State r3) {
            return 0;
        }

        public int computeHorizontalScrollRange(@NonNull State r3) {
            return 0;
        }

        public int computeVerticalScrollExtent(@NonNull State r3) {
            return 0;
        }

        public int computeVerticalScrollOffset(@NonNull State r3) {
            return 0;
        }

        public int computeVerticalScrollRange(@NonNull State r3) {
            return 0;
        }

        public void detachAndScrapAttachedViews(@NonNull Recycler r3) {
            int r4 = getChildCount() - 1;
        L3:
            if (r4 < 0) goto L5;
            scrapOrRecycleView(r3, r4, getChildAt(r4));
            r4 = r4 - 1;
            goto L3
        }

        public void detachAndScrapView(@NonNull View r3, @NonNull Recycler r4) {
            scrapOrRecycleView(r4, this.mChildHelper.indexOfChild(r3), r3);
        }

        public void detachAndScrapViewAt(int r3, @NonNull Recycler r4) {
            scrapOrRecycleView(r4, r3, getChildAt(r3));
        }

        public void detachView(@NonNull View r3) {
            int r4 = this.mChildHelper.indexOfChild(r3);
            if (r4 < 0) goto L6;
            detachViewInternal(r4, r3);
            return;
        }

        public void detachViewAt(int r3) {
            detachViewInternal(r3, getChildAt(r3));
        }

        void dispatchAttachedToWindow(RecyclerView r3) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(r3);
        }

        void dispatchDetachedFromWindow(RecyclerView r3, Recycler r4) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(r3, r4);
        }

        public void endAnimation(View r3) {
            ItemAnimator r4 = this.mRecyclerView.mItemAnimator;
            if (r4 == null) goto L6;
            r4.endAnimation(RecyclerView.getChildViewHolderInt(r3));
            return;
        }

        @Nullable
        public View findContainingItemView(@NonNull View r3) {
            RecyclerView r4 = this.mRecyclerView;
            if (r4 != null) goto L5;
            return null;
        L5:
            View r5 = r4.findContainingItemView(r3);
            if (r5 != null) goto L9;
            return null;
        L9:
            if (this.mChildHelper.isHidden(r5) == false) goto L11;
            return null;
        L11:
            return r5;
        }

        @Nullable
        public View findViewByPosition(int r6) {
            int r3 = getChildCount();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L17;
            View r5 = getChildAt(r4);
            ViewHolder r7 = RecyclerView.getChildViewHolderInt(r5);
            if (r7 == null) goto L16;
            if (r7.getLayoutPosition() != r6) goto L16;
            if (r7.shouldIgnore() == true) goto L16;
            if (this.mRecyclerView.mState.isPreLayout() == true) goto L15;
            if (r7.isRemoved() == true) goto L16;
        L15:
            return r5;
        L16:
            r4 = r4 + 1;
            goto L3
        L17:
            return null;
        }

        public abstract LayoutParams generateDefaultLayoutParams();

        public LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
            if ((r3 instanceof LayoutParams) == false) goto L7;
            return new LayoutParams((LayoutParams) r3);
        L7:
            if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
            return new LayoutParams((ViewGroup.MarginLayoutParams) r3);
        L11:
            return new LayoutParams(r3);
        }

        public int getBaseline() {
            return -1;
        }

        public int getBottomDecorationHeight(@NonNull View r3) {
            return ((LayoutParams) r3.getLayoutParams()).mDecorInsets.bottom;
        }

        @Nullable
        public View getChildAt(int r3) {
            ChildHelper r4 = this.mChildHelper;
            if (r4 != null) goto L5;
            return null;
        L5:
            return r4.getChildAt(r3);
        }

        public int getChildCount() {
            ChildHelper r3 = this.mChildHelper;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.getChildCount();
        }

        public boolean getClipToPadding() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.mClipToPadding == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int getColumnCountForAccessibility(@NonNull Recycler r3, @NonNull State r4) {
            return -1;
        }

        public int getDecoratedBottom(@NonNull View r3) {
            return r3.getBottom() + getBottomDecorationHeight(r3);
        }

        public void getDecoratedBoundsWithMargins(@NonNull View r3, @NonNull Rect r4) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(r3, r4);
        }

        public int getDecoratedLeft(@NonNull View r3) {
            return r3.getLeft() - getLeftDecorationWidth(r3);
        }

        public int getDecoratedMeasuredHeight(@NonNull View r3) {
            Rect r4 = ((LayoutParams) r3.getLayoutParams()).mDecorInsets;
            return (r3.getMeasuredHeight() + r4.top) + r4.bottom;
        }

        public int getDecoratedMeasuredWidth(@NonNull View r3) {
            Rect r4 = ((LayoutParams) r3.getLayoutParams()).mDecorInsets;
            return (r3.getMeasuredWidth() + r4.left) + r4.right;
        }

        public int getDecoratedRight(@NonNull View r3) {
            return r3.getRight() + getRightDecorationWidth(r3);
        }

        public int getDecoratedTop(@NonNull View r3) {
            return r3.getTop() - getTopDecorationHeight(r3);
        }

        @Nullable
        public View getFocusedChild() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return null;
        L5:
            View r4 = r3.getFocusedChild();
            if (r4 != null) goto L8;
        L11:
            return null;
        L8:
            if (this.mChildHelper.isHidden(r4) == true) goto L11;
            return r4;
        }

        @Px
        public int getHeight() {
            return this.mHeight;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getItemCount() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 == null) goto L5;
            Adapter r4 = r3.getAdapter();
        L6:
            if (r4 != null) goto L8;
            return 0;
        L8:
            return r4.getItemCount();
        L5:
            r4 = null;
            goto L6
        }

        public int getItemViewType(@NonNull View r3) {
            return RecyclerView.getChildViewHolderInt(r3).getItemViewType();
        }

        public int getLayoutDirection() {
            return ViewCompat.getLayoutDirection(this.mRecyclerView);
        }

        public int getLeftDecorationWidth(@NonNull View r3) {
            return ((LayoutParams) r3.getLayoutParams()).mDecorInsets.left;
        }

        @Px
        public int getMinimumHeight() {
            return ViewCompat.getMinimumHeight(this.mRecyclerView);
        }

        @Px
        public int getMinimumWidth() {
            return ViewCompat.getMinimumWidth(this.mRecyclerView);
        }

        @Px
        public int getPaddingBottom() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.getPaddingBottom();
        }

        @Px
        public int getPaddingEnd() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return ViewCompat.getPaddingEnd(r3);
        }

        @Px
        public int getPaddingLeft() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.getPaddingLeft();
        }

        @Px
        public int getPaddingRight() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.getPaddingRight();
        }

        @Px
        public int getPaddingStart() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return ViewCompat.getPaddingStart(r3);
        }

        @Px
        public int getPaddingTop() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.getPaddingTop();
        }

        public int getPosition(@NonNull View r3) {
            return ((LayoutParams) r3.getLayoutParams()).getViewLayoutPosition();
        }

        public int getRightDecorationWidth(@NonNull View r3) {
            return ((LayoutParams) r3.getLayoutParams()).mDecorInsets.right;
        }

        public int getRowCountForAccessibility(@NonNull Recycler r3, @NonNull State r4) {
            return -1;
        }

        public int getSelectionModeForAccessibility(@NonNull Recycler r3, @NonNull State r4) {
            return 0;
        }

        public int getTopDecorationHeight(@NonNull View r3) {
            return ((LayoutParams) r3.getLayoutParams()).mDecorInsets.top;
        }

        public void getTransformedBoundingBox(@NonNull View r6, boolean r7, @NonNull Rect r8) {
            if (r7 == false) goto L4;
            Rect r9 = ((LayoutParams) r6.getLayoutParams()).mDecorInsets;
            r8.set(-r9.left, -r9.top, r6.getWidth() + r9.right, r6.getHeight() + r9.bottom);
        L6:
            if (this.mRecyclerView == null) goto L12;
            Matrix r10 = r6.getMatrix();
            if (r10 == null) goto L12;
            if (r10.isIdentity() == true) goto L12;
            RectF r3 = this.mRecyclerView.mTempRectF;
            r3.set(r8);
            r10.mapRect(r3);
            r8.set((int) Math.floor(r3.left), (int) Math.floor(r3.top), (int) Math.ceil(r3.right), (int) Math.ceil(r3.bottom));
        L12:
            r8.offset(r6.getLeft(), r6.getTop());
            return;
        L4:
            r8.set(0, 0, r6.getWidth(), r6.getHeight());
            goto L6
        }

        @Px
        public int getWidth() {
            return this.mWidth;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        boolean hasFlexibleChildInBothOrientations() {
            int r3 = getChildCount();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L11;
            ViewGroup.LayoutParams r5 = getChildAt(r4).getLayoutParams();
            if (r5.width >= 0) goto L10;
            if (r5.height >= 0) goto L10;
            return true;
        L10:
            r4 = r4 + 1;
            goto L3
        L11:
            return false;
        }

        public boolean hasFocus() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.hasFocus() == false) goto L10;
            return true;
        L10:
            return false;
        }

        public void ignoreView(@NonNull View r3) {
            ViewParent r4 = r3.getParent();
            RecyclerView r5 = this.mRecyclerView;
            if (r4 != r5) goto L9;
            if (r5.indexOfChild(r3) == (-1)) goto L9;
            ViewHolder r6 = RecyclerView.getChildViewHolderInt(r3);
            r6.addFlags(128);
            this.mRecyclerView.mViewInfoStore.removeViewHolder(r6);
            return;
        L9:
            throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.exceptionLabel());
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public boolean isAutoMeasureEnabled() {
            return this.mAutoMeasure;
        }

        public boolean isFocused() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.isFocused() == false) goto L10;
            return true;
        L10:
            return false;
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        public boolean isLayoutHierarchical(@NonNull Recycler r3, @NonNull State r4) {
            return false;
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public boolean isSmoothScrolling() {
            SmoothScroller r3 = this.mSmoothScroller;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.isRunning() == false) goto L10;
            return true;
        L10:
            return false;
        }

        public boolean isViewPartiallyVisible(@NonNull View r3, boolean r4, boolean r5) {
            if (this.mHorizontalBoundCheck.isViewWithinBoundFlags(r3, 24579) == true) goto L5;
        L7:
            boolean r6 = false;
        L8:
            if (r4 == false) goto L11;
            return r6;
        L11:
            return !r6;
        L5:
            if (this.mVerticalBoundCheck.isViewWithinBoundFlags(r3, 24579) == false) goto L7;
            r6 = true;
            goto L8
        }

        public void layoutDecorated(@NonNull View r3, int r4, int r5, int r6, int r7) {
            Rect r8 = ((LayoutParams) r3.getLayoutParams()).mDecorInsets;
            r3.layout(r4 + r8.left, r5 + r8.top, r6 - r8.right, r7 - r8.bottom);
        }

        public void layoutDecoratedWithMargins(@NonNull View r4, int r5, int r6, int r7, int r8) {
            LayoutParams r3 = (LayoutParams) r4.getLayoutParams();
            Rect r9 = r3.mDecorInsets;
            r4.layout((r5 + r9.left) + ((ViewGroup.MarginLayoutParams) r3).leftMargin, (r6 + r9.top) + ((ViewGroup.MarginLayoutParams) r3).topMargin, (r7 - r9.right) - ((ViewGroup.MarginLayoutParams) r3).rightMargin, (r8 - r9.bottom) - ((ViewGroup.MarginLayoutParams) r3).bottomMargin);
        }

        public void measureChild(@NonNull View r6, int r7, int r8) {
            LayoutParams r3 = (LayoutParams) r6.getLayoutParams();
            Rect r4 = this.mRecyclerView.getItemDecorInsetsForChild(r6);
            int r9 = r7 + (r4.left + r4.right);
            int r10 = r8 + (r4.top + r4.bottom);
            int r11 = getChildMeasureSpec(getWidth(), getWidthMode(), (getPaddingLeft() + getPaddingRight()) + r9, ((ViewGroup.MarginLayoutParams) r3).width, canScrollHorizontally());
            int r12 = getChildMeasureSpec(getHeight(), getHeightMode(), (getPaddingTop() + getPaddingBottom()) + r10, ((ViewGroup.MarginLayoutParams) r3).height, canScrollVertically());
            if (shouldMeasureChild(r6, r11, r12, r3) == false) goto L6;
            r6.measure(r11, r12);
            return;
        }

        public void measureChildWithMargins(@NonNull View r6, int r7, int r8) {
            LayoutParams r3 = (LayoutParams) r6.getLayoutParams();
            Rect r4 = this.mRecyclerView.getItemDecorInsetsForChild(r6);
            int r9 = r7 + (r4.left + r4.right);
            int r10 = r8 + (r4.top + r4.bottom);
            int r11 = getChildMeasureSpec(getWidth(), getWidthMode(), (((getPaddingLeft() + getPaddingRight()) + ((ViewGroup.MarginLayoutParams) r3).leftMargin) + ((ViewGroup.MarginLayoutParams) r3).rightMargin) + r9, ((ViewGroup.MarginLayoutParams) r3).width, canScrollHorizontally());
            int r12 = getChildMeasureSpec(getHeight(), getHeightMode(), (((getPaddingTop() + getPaddingBottom()) + ((ViewGroup.MarginLayoutParams) r3).topMargin) + ((ViewGroup.MarginLayoutParams) r3).bottomMargin) + r10, ((ViewGroup.MarginLayoutParams) r3).height, canScrollVertically());
            if (shouldMeasureChild(r6, r11, r12, r3) == false) goto L6;
            r6.measure(r11, r12);
            return;
        }

        public void moveView(int r3, int r4) {
            View r5 = getChildAt(r3);
            if (r5 == null) goto L7;
            detachViewAt(r3);
            attachView(r5, r4);
            return;
        L7:
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + r3 + this.mRecyclerView.toString());
        }

        public void offsetChildrenHorizontal(@Px int r3) {
            RecyclerView r4 = this.mRecyclerView;
            if (r4 == null) goto L6;
            r4.offsetChildrenHorizontal(r3);
            return;
        }

        public void offsetChildrenVertical(@Px int r3) {
            RecyclerView r4 = this.mRecyclerView;
            if (r4 == null) goto L6;
            r4.offsetChildrenVertical(r3);
            return;
        }

        public void onAdapterChanged(@Nullable Adapter r3, @Nullable Adapter r4) {
        }

        public boolean onAddFocusables(@NonNull RecyclerView r3, @NonNull ArrayList<View> r4, int r5, int r6) {
            return false;
        }

        @CallSuper
        public void onAttachedToWindow(RecyclerView r3) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView r3) {
        }

        @Nullable
        public View onFocusSearchFailed(@NonNull View r3, int r4, @NonNull Recycler r5, @NonNull State r6) {
            return null;
        }

        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent r3) {
            RecyclerView r4 = this.mRecyclerView;
            onInitializeAccessibilityEvent(r4.mRecycler, r4.mState, r3);
        }

        void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfoCompat r3) {
            RecyclerView r4 = this.mRecyclerView;
            onInitializeAccessibilityNodeInfo(r4.mRecycler, r4.mState, r3);
        }

        public void onInitializeAccessibilityNodeInfoForItem(@NonNull Recycler r3, @NonNull State r4, @NonNull View r5, @NonNull AccessibilityNodeInfoCompat r6) {
        }

        @Nullable
        public View onInterceptFocusSearch(@NonNull View r3, int r4) {
            return null;
        }

        public void onItemsAdded(@NonNull RecyclerView r3, int r4, int r5) {
        }

        public void onItemsChanged(@NonNull RecyclerView r3) {
        }

        public void onItemsMoved(@NonNull RecyclerView r3, int r4, int r5, int r6) {
        }

        public void onItemsRemoved(@NonNull RecyclerView r3, int r4, int r5) {
        }

        public void onItemsUpdated(@NonNull RecyclerView r3, int r4, int r5) {
        }

        public void onLayoutChildren(Recycler r3, State r4) {
            Log.e(RecyclerView.TAG, "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void onLayoutCompleted(State r3) {
        }

        public void onMeasure(@NonNull Recycler r3, @NonNull State r4, int r5, int r6) {
            this.mRecyclerView.defaultOnMeasure(r5, r6);
        }

        @Deprecated
        public boolean onRequestChildFocus(@NonNull RecyclerView r3, @NonNull View r4, @Nullable View r5) {
            if (isSmoothScrolling() == false) goto L5;
            return true;
        L5:
            if (r3.isComputingLayout() == true) goto L11;
            return false;
        L11:
            return true;
        }

        public void onRestoreInstanceState(Parcelable r3) {
        }

        @Nullable
        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int r3) {
        }

        void onSmoothScrollerStopped(SmoothScroller r3) {
            if (this.mSmoothScroller != r3) goto L6;
            this.mSmoothScroller = null;
            return;
        }

        boolean performAccessibilityAction(int r3, @Nullable Bundle r4) {
            RecyclerView r5 = this.mRecyclerView;
            return performAccessibilityAction(r5.mRecycler, r5.mState, r3, r4);
        }

        public boolean performAccessibilityActionForItem(@NonNull Recycler r3, @NonNull State r4, @NonNull View r5, int r6, @Nullable Bundle r7) {
            return false;
        }

        public void postOnAnimation(Runnable r3) {
            RecyclerView r4 = this.mRecyclerView;
            if (r4 == null) goto L6;
            ViewCompat.postOnAnimation(r4, r3);
            return;
        }

        public void removeAllViews() {
            int r3 = getChildCount() - 1;
        L3:
            if (r3 < 0) goto L5;
            this.mChildHelper.removeViewAt(r3);
            r3 = r3 - 1;
            goto L3
        }

        public void removeAndRecycleAllViews(@NonNull Recycler r3) {
            int r4 = getChildCount() - 1;
        L3:
            if (r4 < 0) goto L8;
            if (RecyclerView.getChildViewHolderInt(getChildAt(r4)).shouldIgnore() == true) goto L7;
            removeAndRecycleViewAt(r4, r3);
        L7:
            r4 = r4 - 1;
            goto L3
        }

        void removeAndRecycleScrapInt(Recycler r7) {
            int r3 = r7.getScrapCount();
            int r4 = r3 - 1;
        L3:
            if (r4 < 0) goto L15;
            View r5 = r7.getScrapViewAt(r4);
            ViewHolder r6 = RecyclerView.getChildViewHolderInt(r5);
            if (r6.shouldIgnore() == true) goto L14;
            r6.setIsRecyclable(false);
            if (r6.isTmpDetached() == false) goto L10;
            this.mRecyclerView.removeDetachedView(r5, false);
        L10:
            ItemAnimator r8 = this.mRecyclerView.mItemAnimator;
            if (r8 == null) goto L13;
            r8.endAnimation(r6);
        L13:
            r6.setIsRecyclable(true);
            r7.quickRecycleScrapView(r5);
        L14:
            r4 = r4 - 1;
            goto L3
        L15:
            r7.clearScrap();
            if (r3 <= 0) goto L22;
            this.mRecyclerView.invalidate();
            return;
        }

        public void removeAndRecycleView(@NonNull View r3, @NonNull Recycler r4) {
            removeView(r3);
            r4.recycleView(r3);
        }

        public void removeAndRecycleViewAt(int r3, @NonNull Recycler r4) {
            View r5 = getChildAt(r3);
            removeViewAt(r3);
            r4.recycleView(r5);
        }

        public boolean removeCallbacks(Runnable r3) {
            RecyclerView r4 = this.mRecyclerView;
            if (r4 != null) goto L5;
            return false;
        L5:
            return r4.removeCallbacks(r3);
        }

        public void removeDetachedView(@NonNull View r3) {
            this.mRecyclerView.removeDetachedView(r3, false);
        }

        public void removeView(View r3) {
            this.mChildHelper.removeView(r3);
        }

        public void removeViewAt(int r3) {
            if (getChildAt(r3) == null) goto L6;
            this.mChildHelper.removeViewAt(r3);
            return;
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView r7, @NonNull View r8, @NonNull Rect r9, boolean r10) {
            return requestChildRectangleOnScreen(r7, r8, r9, r10, false);
        }

        public void requestLayout() {
            RecyclerView r3 = this.mRecyclerView;
            if (r3 == null) goto L6;
            r3.requestLayout();
            return;
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        public int scrollHorizontallyBy(int r3, Recycler r4, State r5) {
            return 0;
        }

        public void scrollToPosition(int r3) {
        }

        public int scrollVerticallyBy(int r3, Recycler r4, State r5) {
            return 0;
        }

        @Deprecated
        public void setAutoMeasureEnabled(boolean r3) {
            this.mAutoMeasure = r3;
        }

        void setExactMeasureSpecsFrom(RecyclerView r3) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(r3.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(r3.getHeight(), 1073741824));
        }

        public final void setItemPrefetchEnabled(boolean r3) {
            if (r3 == this.mItemPrefetchEnabled) goto L8;
            this.mItemPrefetchEnabled = r3;
            this.mPrefetchMaxCountObserved = 0;
            RecyclerView r4 = this.mRecyclerView;
            if (r4 == null) goto L9;
            r4.mRecycler.updateViewCacheSize();
            return;
        L9:
            return;
        }

        void setMeasureSpecs(int r3, int r4) {
            this.mWidth = View.MeasureSpec.getSize(r3);
            int r5 = View.MeasureSpec.getMode(r3);
            this.mWidthMode = r5;
            if (r5 == 0) goto L5;
        L7:
            this.mHeight = View.MeasureSpec.getSize(r4);
            int r6 = View.MeasureSpec.getMode(r4);
            this.mHeightMode = r6;
            if (r6 == 0) goto L10;
            return;
        L10:
            if (RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC == true) goto L14;
            this.mHeight = 0;
            return;
        L14:
            return;
        L5:
            if (RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC == true) goto L7;
            this.mWidth = 0;
            goto L7
        }

        public void setMeasuredDimension(Rect r3, int r4, int r5) {
            int r6 = (r3.width() + getPaddingLeft()) + getPaddingRight();
            int r7 = (r3.height() + getPaddingTop()) + getPaddingBottom();
            setMeasuredDimension(chooseSize(r4, r6, getMinimumWidth()), chooseSize(r5, r7, getMinimumHeight()));
        }

        void setMeasuredDimensionFromChildren(int r9, int r10) {
            int r3 = getChildCount();
            if (r3 != 0) goto L6;
            this.mRecyclerView.defaultOnMeasure(r9, r10);
            return;
        L6:
            int r4 = Integer.MIN_VALUE;
            int r5 = Integer.MAX_VALUE;
            int r6 = 0;
            int r7 = Integer.MIN_VALUE;
            int r8 = Integer.MAX_VALUE;
        L7:
            if (r6 >= r3) goto L21;
            View r11 = getChildAt(r6);
            Rect r12 = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(r11, r12);
            int r13 = r12.left;
            if (r13 >= r8) goto L11;
            r8 = r13;
        L11:
            int r14 = r12.right;
            if (r14 <= r4) goto L14;
            r4 = r14;
        L14:
            int r15 = r12.top;
            if (r15 >= r5) goto L17;
            r5 = r15;
        L17:
            int r16 = r12.bottom;
            if (r16 <= r7) goto L20;
            r7 = r16;
        L20:
            r6 = r6 + 1;
            goto L7
        L21:
            this.mRecyclerView.mTempRect.set(r8, r5, r4, r7);
            setMeasuredDimension(this.mRecyclerView.mTempRect, r9, r10);
        }

        public void setMeasurementCacheEnabled(boolean r3) {
            this.mMeasurementCacheEnabled = r3;
        }

        void setRecyclerView(RecyclerView r3) {
            if (r3 != null) goto L4;
            this.mRecyclerView = null;
            this.mChildHelper = null;
            this.mWidth = 0;
            this.mHeight = 0;
        L5:
            this.mWidthMode = 1073741824;
            this.mHeightMode = 1073741824;
            return;
        L4:
            this.mRecyclerView = r3;
            this.mChildHelper = r3.mChildHelper;
            this.mWidth = r3.getWidth();
            this.mHeight = r3.getHeight();
            goto L5
        }

        boolean shouldMeasureChild(View r3, int r4, int r5, LayoutParams r6) {
            if (r3.isLayoutRequested() == false) goto L5;
            return true;
        L5:
            if (this.mMeasurementCacheEnabled == true) goto L7;
            return true;
        L7:
            if (isMeasurementUpToDate(r3.getWidth(), r4, ((ViewGroup.MarginLayoutParams) r6).width) == true) goto L9;
            return true;
        L9:
            if (isMeasurementUpToDate(r3.getHeight(), r5, ((ViewGroup.MarginLayoutParams) r6).height) == false) goto L17;
            return false;
        L17:
            return true;
        }

        boolean shouldMeasureTwice() {
            return false;
        }

        boolean shouldReMeasureChild(View r3, int r4, int r5, LayoutParams r6) {
            if (this.mMeasurementCacheEnabled == true) goto L5;
            return true;
        L5:
            if (isMeasurementUpToDate(r3.getMeasuredWidth(), r4, ((ViewGroup.MarginLayoutParams) r6).width) == true) goto L7;
            return true;
        L7:
            if (isMeasurementUpToDate(r3.getMeasuredHeight(), r5, ((ViewGroup.MarginLayoutParams) r6).height) == false) goto L14;
            return false;
        L14:
            return true;
        }

        public void smoothScrollToPosition(RecyclerView r3, State r4, int r5) {
            Log.e(RecyclerView.TAG, "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void startSmoothScroll(SmoothScroller r3) {
            SmoothScroller r4 = this.mSmoothScroller;
            if (r4 == null) goto L8;
            if (r3 == r4) goto L8;
            if (r4.isRunning() == false) goto L8;
            this.mSmoothScroller.stop();
        L8:
            this.mSmoothScroller = r3;
            r3.start(this.mRecyclerView, this);
        }

        public void stopIgnoringView(@NonNull View r3) {
            ViewHolder r4 = RecyclerView.getChildViewHolderInt(r3);
            r4.stopIgnoring();
            r4.resetInternal();
            r4.addFlags(4);
        }

        void stopSmoothScroller() {
            SmoothScroller r3 = this.mSmoothScroller;
            if (r3 == null) goto L6;
            r3.stop();
            return;
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        public void addDisappearingView(View r3, int r4) {
            addViewInt(r3, r4, true);
        }

        public void addView(View r3, int r4) {
            addViewInt(r3, r4, false);
        }

        @CallSuper
        public void onDetachedFromWindow(RecyclerView r3, Recycler r4) {
            onDetachedFromWindow(r3);
        }

        public void onInitializeAccessibilityEvent(@NonNull Recycler r3, @NonNull State r4, @NonNull AccessibilityEvent r5) {
            RecyclerView r6 = this.mRecyclerView;
            if (r6 == null) goto L20;
            if (r5 == null) goto L22;
            boolean r7 = true;
            if (r6.canScrollVertically(1) == false) goto L9;
        L16:
            r5.setScrollable(r7);
            Adapter r8 = this.mRecyclerView.mAdapter;
            if (r8 == null) goto L21;
            r5.setItemCount(r8.getItemCount());
            return;
        L21:
            return;
        L9:
            if (this.mRecyclerView.canScrollVertically(-1) == true) goto L16;
            if (this.mRecyclerView.canScrollHorizontally(-1) == true) goto L16;
            if (this.mRecyclerView.canScrollHorizontally(1) == true) goto L16;
            r7 = false;
            goto L16
        L22:
            return;
        }

        public void onInitializeAccessibilityNodeInfo(@NonNull Recycler r4, @NonNull State r5, @NonNull AccessibilityNodeInfoCompat r6) {
            if (this.mRecyclerView.canScrollVertically(-1) == false) goto L5;
        L6:
            r6.addAction(8192);
            r6.setScrollable(true);
        L8:
            if (this.mRecyclerView.canScrollVertically(1) == false) goto L10;
        L11:
            r6.addAction(4096);
            r6.setScrollable(true);
        L12:
            r6.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(getRowCountForAccessibility(r4, r5), getColumnCountForAccessibility(r4, r5), isLayoutHierarchical(r4, r5), getSelectionModeForAccessibility(r4, r5)));
            return;
        L10:
            if (this.mRecyclerView.canScrollHorizontally(1) == false) goto L12;
        L5:
            if (this.mRecyclerView.canScrollHorizontally(-1) == false) goto L8;
            goto L6
        }

        void onInitializeAccessibilityNodeInfoForItem(View r3, AccessibilityNodeInfoCompat r4) {
            ViewHolder r5 = RecyclerView.getChildViewHolderInt(r3);
            if (r5 != null) goto L5;
            return;
        L5:
            if (r5.isRemoved() == false) goto L7;
            return;
        L7:
            if (this.mChildHelper.isHidden(r5.itemView) == true) goto L12;
            RecyclerView r6 = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(r6.mRecycler, r6.mState, r3, r4);
            return;
        }

        public void onItemsUpdated(@NonNull RecyclerView r3, int r4, int r5, @Nullable Object r6) {
            onItemsUpdated(r3, r4, r5);
        }

        public boolean onRequestChildFocus(@NonNull RecyclerView r3, @NonNull State r4, @NonNull View r5, @Nullable View r6) {
            return onRequestChildFocus(r3, r5, r6);
        }

        public boolean performAccessibilityAction(@NonNull Recycler r8, @NonNull State r9, int r10, @Nullable Bundle r11) {
            RecyclerView r12 = this.mRecyclerView;
            if (r12 != null) goto L6;
            return false;
        L6:
            if (r10 == 4096) goto L20;
            if (r10 == 8192) goto L11;
            int r3 = 0;
            int r4 = 0;
        L26:
            if (r4 != 0) goto L29;
            if (r3 != 0) goto L29;
            return false;
        L29:
            this.mRecyclerView.smoothScrollBy(r3, r4, null, Integer.MIN_VALUE, true);
            return true;
        L11:
            if (r12.canScrollVertically(-1) == false) goto L13;
            int r13 = -((getHeight() - getPaddingTop()) - getPaddingBottom());
        L15:
            if (this.mRecyclerView.canScrollHorizontally(-1) == false) goto L18;
            int r14 = -((getWidth() - getPaddingLeft()) - getPaddingRight());
        L17:
            r4 = r13;
            r3 = r14;
        L18:
            r4 = r13;
            r3 = 0;
            goto L26
        L13:
            r13 = 0;
            goto L15
        L20:
            if (r12.canScrollVertically(1) == false) goto L22;
            r13 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        L24:
            if (this.mRecyclerView.canScrollHorizontally(1) == false) goto L18;
            r14 = (getWidth() - getPaddingLeft()) - getPaddingRight();
            goto L17
        L22:
            r13 = 0;
            goto L24
        }

        boolean performAccessibilityActionForItem(@NonNull View r8, int r9, @Nullable Bundle r10) {
            RecyclerView r3 = this.mRecyclerView;
            return performAccessibilityActionForItem(r3.mRecycler, r3.mState, r8, r9, r10);
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView r3, @NonNull View r4, @NonNull Rect r5, boolean r6, boolean r7) {
            int[] r8 = getChildRectangleOnScreenScrollAmount(r4, r5);
            int r9 = r8[0];
            int r10 = r8[1];
            if (r7 == true) goto L5;
        L6:
            if (r9 != 0) goto L10;
            if (r10 != 0) goto L10;
        L9:
            return false;
        L10:
            if (r6 == false) goto L12;
            r3.scrollBy(r9, r10);
        L13:
            return true;
        L12:
            r3.smoothScrollBy(r9, r10);
            goto L13
        L5:
            if (isFocusedChildVisibleAfterScrolling(r3, r9, r10) == false) goto L9;
            goto L6
        }

        public static int getChildMeasureSpec(int r4, int r5, int r6, int r7, boolean r8) {
            int r9 = Math.max(0, r4 - r6);
            if (r8 == false) goto L11;
            if (r7 < 0) goto L6;
        L5:
            r5 = 1073741824;
        L22:
            return View.MeasureSpec.makeMeasureSpec(r7, r5);
        L6:
            if (r7 != (-1)) goto L10;
            if (r5 == Integer.MIN_VALUE) goto L14;
            if (r5 == 0) goto L10;
            if (r5 != 1073741824) goto L10;
        L14:
            r7 = r9;
        L10:
            r5 = 0;
            r7 = 0;
            goto L22
        L11:
            if (r7 >= 0) goto L5;
            if (r7 == (-1)) goto L14;
            if (r7 != (-2)) goto L10;
            if (r5 == Integer.MIN_VALUE) goto L20;
            if (r5 == 1073741824) goto L20;
            r7 = r9;
            r5 = 0;
        L20:
            r7 = r9;
            r5 = Integer.MIN_VALUE;
            goto L22
        }

        public void attachView(@NonNull View r3, int r4) {
            attachView(r3, r4, (LayoutParams) r3.getLayoutParams());
        }

        public LayoutParams generateLayoutParams(Context r3, AttributeSet r4) {
            return new LayoutParams(r3, r4);
        }

        public void setMeasuredDimension(int r3, int r4) {
            RecyclerView.access$300(this.mRecyclerView, r3, r4);
        }

        public void attachView(@NonNull View r3) {
            attachView(r3, -1);
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        final Rect mDecorInsets;
        boolean mInsetsDirty;
        boolean mPendingInvalidate;
        ViewHolder mViewHolder;

        public LayoutParams(Context r3, AttributeSet r4) {
            super(r3, r4);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public int getAbsoluteAdapterPosition() {
            return this.mViewHolder.getAbsoluteAdapterPosition();
        }

        public int getBindingAdapterPosition() {
            return this.mViewHolder.getBindingAdapterPosition();
        }

        @Deprecated
        public int getViewAdapterPosition() {
            return this.mViewHolder.getBindingAdapterPosition();
        }

        public int getViewLayoutPosition() {
            return this.mViewHolder.getLayoutPosition();
        }

        @Deprecated
        public int getViewPosition() {
            return this.mViewHolder.getPosition();
        }

        public boolean isItemChanged() {
            return this.mViewHolder.isUpdated();
        }

        public boolean isItemRemoved() {
            return this.mViewHolder.isRemoved();
        }

        public boolean isViewInvalid() {
            return this.mViewHolder.isInvalid();
        }

        public boolean viewNeedsUpdate() {
            return this.mViewHolder.needsUpdate();
        }

        public LayoutParams(int r3, int r4) {
            super(r3, r4);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r3) {
            super(r3);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(LayoutParams r3) {
            super(r3);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }
    }

    public interface OnChildAttachStateChangeListener {
        void onChildViewAttachedToWindow(@NonNull View r3);

        void onChildViewDetachedFromWindow(@NonNull View r3);
    }

    public static abstract class OnFlingListener {
        public OnFlingListener() {
        }

        public abstract boolean onFling(int r3, int r4);
    }

    public interface OnItemTouchListener {
        boolean onInterceptTouchEvent(@NonNull RecyclerView r3, @NonNull MotionEvent r4);

        void onRequestDisallowInterceptTouchEvent(boolean r3);

        void onTouchEvent(@NonNull RecyclerView r3, @NonNull MotionEvent r4);
    }

    public static abstract class OnScrollListener {
        public OnScrollListener() {
        }

        public void onScrollStateChanged(@NonNull RecyclerView r3, int r4) {
        }

        public void onScrolled(@NonNull RecyclerView r3, int r4, int r5) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Orientation {
    }

    public static class RecycledViewPool {
        private static final int DEFAULT_MAX_SCRAP = 5;
        private int mAttachCount;
        SparseArray<ScrapData> mScrap;

        static class ScrapData {
            long mBindRunningAverageNs;
            long mCreateRunningAverageNs;
            int mMaxScrap;
            final ArrayList<ViewHolder> mScrapHeap;

            ScrapData() {
                this.mScrapHeap = new ArrayList();
                this.mMaxScrap = 5;
                this.mCreateRunningAverageNs = 0;
                this.mBindRunningAverageNs = 0;
            }
        }

        public RecycledViewPool() {
            this.mScrap = new SparseArray();
            this.mAttachCount = 0;
        }

        private ScrapData getScrapDataForType(int r3) {
            ScrapData r4 = this.mScrap.get(r3);
            if (r4 != null) goto L6;
            ScrapData r5 = new ScrapData();
            this.mScrap.put(r3, r5);
            return r5;
        L6:
            return r4;
        }

        void attach() {
            this.mAttachCount++;
        }

        public void clear() {
            int r3 = 0;
        L4:
            if (r3 >= this.mScrap.size()) goto L6;
            this.mScrap.valueAt(r3).mScrapHeap.clear();
            r3 = r3 + 1;
            goto L4
        }

        void detach() {
            this.mAttachCount--;
        }

        void factorInBindTime(int r3, long r4) {
            ScrapData r5 = getScrapDataForType(r3);
            r5.mBindRunningAverageNs = runningAverage(r5.mBindRunningAverageNs, r4);
        }

        void factorInCreateTime(int r3, long r4) {
            ScrapData r5 = getScrapDataForType(r3);
            r5.mCreateRunningAverageNs = runningAverage(r5.mCreateRunningAverageNs, r4);
        }

        @Nullable
        public ViewHolder getRecycledView(int r3) {
            ScrapData r4 = this.mScrap.get(r3);
            if (r4 != null) goto L5;
            return null;
        L5:
            if (r4.mScrapHeap.isEmpty() == true) goto L17;
            ArrayList<ViewHolder> r5 = r4.mScrapHeap;
            int r6 = r5.size() - 1;
        L7:
            if (r6 < 0) goto L18;
            if (r5.get(r6).isAttachedToTransitionOverlay() == false) goto L11;
            r6 = r6 - 1;
            goto L7
        L11:
            return r5.remove(r6);
        L18:
            return null;
        L17:
            return null;
        }

        public int getRecycledViewCount(int r3) {
            return getScrapDataForType(r3).mScrapHeap.size();
        }

        void onAdapterChanged(Adapter r3, Adapter r4, boolean r5) {
            if (r3 == null) goto L4;
            detach();
        L4:
            if (r5 == false) goto L6;
        L8:
            if (r4 == null) goto L11;
            attach();
            return;
        L11:
            return;
        L6:
            if (this.mAttachCount != 0) goto L8;
            clear();
            goto L8
        }

        public void putRecycledView(ViewHolder r4) {
            int r3 = r4.getItemViewType();
            ArrayList<ViewHolder> r5 = getScrapDataForType(r3).mScrapHeap;
            if (this.mScrap.get(r3).mMaxScrap > r5.size()) goto L5;
            return;
        L5:
            r4.resetInternal();
            r5.add(r4);
        }

        long runningAverage(long r5, long r7) {
            if (r5 != 0) goto L6;
            return r7;
        L6:
            return ((r5 / 4) * 3) + (r7 / 4);
        }

        public void setMaxRecycledViews(int r3, int r4) {
            ScrapData r5 = getScrapDataForType(r3);
            r5.mMaxScrap = r4;
            ArrayList<ViewHolder> r6 = r5.mScrapHeap;
        L4:
            if (r6.size() <= r4) goto L6;
            r6.remove(r6.size() - 1);
            goto L4
        }

        int size() {
            int r3 = 0;
            int r4 = 0;
        L4:
            if (r3 >= this.mScrap.size()) goto L9;
            ArrayList<ViewHolder> r5 = this.mScrap.valueAt(r3).mScrapHeap;
            if (r5 == null) goto L8;
            r4 = r4 + r5.size();
        L8:
            r3 = r3 + 1;
            goto L4
        L9:
            return r4;
        }

        boolean willBindInTime(int r5, long r6, long r8) {
            long r3 = getScrapDataForType(r5).mBindRunningAverageNs;
            if (r3 != 0) goto L5;
            return true;
        L5:
            if ((r6 + r3) < r8) goto L11;
            return false;
        L11:
            return true;
        }

        boolean willCreateInTime(int r5, long r6, long r8) {
            long r3 = getScrapDataForType(r5).mCreateRunningAverageNs;
            if (r3 != 0) goto L5;
            return true;
        L5:
            if ((r6 + r3) < r8) goto L11;
            return false;
        L11:
            return true;
        }
    }

    public final class Recycler {
        static final int DEFAULT_CACHE_SIZE = 2;
        final ArrayList<ViewHolder> mAttachedScrap;
        final ArrayList<ViewHolder> mCachedViews;
        ArrayList<ViewHolder> mChangedScrap;
        RecycledViewPool mRecyclerPool;
        private int mRequestedCacheMax;
        private final List<ViewHolder> mUnmodifiableAttachedScrap;
        private ViewCacheExtension mViewCacheExtension;
        int mViewCacheMax;
        final /* synthetic */ RecyclerView this$0;

        public Recycler(RecyclerView r3) {
            this.this$0 = r3;
            ArrayList<ViewHolder> r4 = new ArrayList();
            this.mAttachedScrap = r4;
            this.mChangedScrap = null;
            this.mCachedViews = new ArrayList();
            this.mUnmodifiableAttachedScrap = Collections.unmodifiableList(r4);
            this.mRequestedCacheMax = 2;
            this.mViewCacheMax = 2;
        }

        private void attachAccessibilityDelegateOnBind(ViewHolder r3) {
            if (this.this$0.isAccessibilityEnabled() == false) goto L15;
            View r4 = r3.itemView;
            if (ViewCompat.getImportantForAccessibility(r4) != 0) goto L7;
            ViewCompat.setImportantForAccessibility(r4, 1);
        L7:
            RecyclerViewAccessibilityDelegate r5 = this.this$0.mAccessibilityDelegate;
            if (r5 == null) goto L16;
            AccessibilityDelegateCompat r6 = r5.getItemDelegate();
            if ((r6 instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) == false) goto L13;
            ((RecyclerViewAccessibilityDelegate.ItemDelegate) r6).saveOriginalDelegate(r4);
        L13:
            ViewCompat.setAccessibilityDelegate(r4, r6);
            return;
        L16:
            return;
        }

        private void invalidateDisplayListInt(ViewHolder r3) {
            View r4 = r3.itemView;
            if ((r4 instanceof ViewGroup) == false) goto L6;
            invalidateDisplayListInt((ViewGroup) r4, false);
            return;
        }

        private boolean tryBindViewHolderByDeadline(@NonNull ViewHolder r8, int r9, int r10, long r11) {
            r8.mBindingAdapter = null;
            r8.mOwnerRecyclerView = this.this$0;
            int r3 = r8.getItemViewType();
            long r4 = this.this$0.getNanoTime();
            if (r11 != Long.MAX_VALUE) goto L5;
        L8:
            this.this$0.mAdapter.bindViewHolder(r8, r9);
            long r12 = this.this$0.getNanoTime();
            this.mRecyclerPool.factorInBindTime(r8.getItemViewType(), r12 - r4);
            attachAccessibilityDelegateOnBind(r8);
            if (this.this$0.mState.isPreLayout() == false) goto L13;
            r8.mPreLayoutPosition = r10;
            return true;
        L13:
            return true;
        L5:
            if (this.mRecyclerPool.willBindInTime(r3, r4, r11) == true) goto L8;
            return false;
        }

        void addViewHolderToRecycledViewPool(@NonNull ViewHolder r5, boolean r6) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(r5);
            View r3 = r5.itemView;
            RecyclerViewAccessibilityDelegate r4 = this.this$0.mAccessibilityDelegate;
            if (r4 == null) goto L9;
            AccessibilityDelegateCompat r7 = r4.getItemDelegate();
            if ((r7 instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) == false) goto L7;
            AccessibilityDelegateCompat r8 = ((RecyclerViewAccessibilityDelegate.ItemDelegate) r7).getAndRemoveOriginalDelegateForItem(r3);
        L8:
            ViewCompat.setAccessibilityDelegate(r3, r8);
            goto L9
        L7:
            r8 = null;
        L9:
            if (r6 == false) goto L11;
            dispatchViewRecycled(r5);
        L11:
            r5.mBindingAdapter = null;
            r5.mOwnerRecyclerView = null;
            getRecycledViewPool().putRecycledView(r5);
        }

        public void bindViewToPosition(@NonNull View r7, int r8) {
            ViewHolder r3 = RecyclerView.getChildViewHolderInt(r7);
            if (r3 == null) goto L24;
            int r4 = this.this$0.mAdapterHelper.findPositionOffset(r8);
            if (r4 < 0) goto L22;
            if (r4 >= this.this$0.mAdapter.getItemCount()) goto L22;
            tryBindViewHolderByDeadline(r3, r4, r8, Long.MAX_VALUE);
            ViewGroup.LayoutParams r9 = r3.itemView.getLayoutParams();
            if (r9 != null) goto L12;
            LayoutParams r10 = (LayoutParams) this.this$0.generateDefaultLayoutParams();
            r3.itemView.setLayoutParams(r10);
        L15:
            boolean r11 = true;
            r10.mInsetsDirty = true;
            r10.mViewHolder = r3;
            if (r3.itemView.getParent() == null) goto L19;
            r11 = false;
        L19:
            r10.mPendingInvalidate = r11;
            return;
        L12:
            if (this.this$0.checkLayoutParams(r9) == true) goto L14;
            r10 = (LayoutParams) this.this$0.generateLayoutParams(r9);
            r3.itemView.setLayoutParams(r10);
            goto L15
        L14:
            r10 = (LayoutParams) r9;
        L22:
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + r8 + "(offset:" + r4 + ").state:" + this.this$0.mState.getItemCount() + this.this$0.exceptionLabel());
        L24:
            throw new IllegalArgumentException("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter" + this.this$0.exceptionLabel());
        }

        public void clear() {
            this.mAttachedScrap.clear();
            recycleAndClearCachedViews();
        }

        void clearOldPositions() {
            int r3 = this.mCachedViews.size();
            int r4 = 0;
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            this.mCachedViews.get(r5).clearOldPosition();
            r5 = r5 + 1;
            goto L3
        L5:
            int r6 = this.mAttachedScrap.size();
            int r7 = 0;
        L6:
            if (r7 >= r6) goto L8;
            this.mAttachedScrap.get(r7).clearOldPosition();
            r7 = r7 + 1;
            goto L6
        L8:
            ArrayList<ViewHolder> r8 = this.mChangedScrap;
            if (r8 == null) goto L13;
            int r9 = r8.size();
        L11:
            if (r4 >= r9) goto L17;
            this.mChangedScrap.get(r4).clearOldPosition();
            r4 = r4 + 1;
            goto L11
        L17:
            return;
        }

        void clearScrap() {
            this.mAttachedScrap.clear();
            ArrayList<ViewHolder> r3 = this.mChangedScrap;
            if (r3 == null) goto L6;
            r3.clear();
            return;
        }

        public int convertPreLayoutPositionToPostLayout(int r4) {
            if (r4 < 0) goto L11;
            if (r4 >= this.this$0.mState.getItemCount()) goto L11;
            if (this.this$0.mState.isPreLayout() == true) goto L9;
            return r4;
        L9:
            return this.this$0.mAdapterHelper.findPositionOffset(r4);
        L11:
            throw new IndexOutOfBoundsException("invalid position " + r4 + ". State item count is " + this.this$0.mState.getItemCount() + this.this$0.exceptionLabel());
        }

        void dispatchViewRecycled(@NonNull ViewHolder r4) {
            RecyclerListener r3 = this.this$0.mRecyclerListener;
            if (r3 == null) goto L5;
            r3.onViewRecycled(r4);
        L5:
            int r5 = this.this$0.mRecyclerListeners.size();
            int r6 = 0;
        L6:
            if (r6 >= r5) goto L8;
            this.this$0.mRecyclerListeners.get(r6).onViewRecycled(r4);
            r6 = r6 + 1;
            goto L6
        L8:
            Adapter r7 = this.this$0.mAdapter;
            if (r7 == null) goto L11;
            r7.onViewRecycled(r4);
        L11:
            RecyclerView r8 = this.this$0;
            if (r8.mState == null) goto L16;
            r8.mViewInfoStore.removeViewHolder(r4);
            return;
        }

        ViewHolder getChangedScrapViewForPosition(int r10) {
            ArrayList<ViewHolder> r3 = this.mChangedScrap;
            if (r3 == null) goto L32;
            int r4 = r3.size();
            if (r4 == 0) goto L32;
            int r5 = 0;
            int r6 = 0;
        L9:
            if (r6 >= r4) goto L18;
            ViewHolder r7 = this.mChangedScrap.get(r6);
            if (r7.wasReturnedFromScrap() == true) goto L16;
            if (r7.getLayoutPosition() != r10) goto L16;
            r7.addFlags(32);
            return r7;
        L16:
            r6 = r6 + 1;
            goto L9
        L18:
            if (this.this$0.mAdapter.hasStableIds() == false) goto L32;
            int r11 = this.this$0.mAdapterHelper.findPositionOffset(r10);
            if (r11 <= 0) goto L32;
            if (r11 >= this.this$0.mAdapter.getItemCount()) goto L32;
            long r8 = this.this$0.mAdapter.getItemId(r11);
        L24:
            if (r5 >= r4) goto L32;
            ViewHolder r12 = this.mChangedScrap.get(r5);
            if (r12.wasReturnedFromScrap() == true) goto L31;
            if (r12.getItemId() != r8) goto L31;
            r12.addFlags(32);
            return r12;
        L31:
            r5 = r5 + 1;
        L32:
            return null;
        }

        RecycledViewPool getRecycledViewPool() {
            if (this.mRecyclerPool != null) goto L6;
            this.mRecyclerPool = new RecycledViewPool();
        L6:
            return this.mRecyclerPool;
        }

        int getScrapCount() {
            return this.mAttachedScrap.size();
        }

        @NonNull
        public List<ViewHolder> getScrapList() {
            return this.mUnmodifiableAttachedScrap;
        }

        ViewHolder getScrapOrCachedViewForId(long r6, int r8, boolean r9) {
            int r3 = this.mAttachedScrap.size() - 1;
        L3:
            if (r3 < 0) goto L19;
            ViewHolder r4 = this.mAttachedScrap.get(r3);
            if (r4.getItemId() != r6) goto L18;
            if (r4.wasReturnedFromScrap() == true) goto L18;
            if (r8 == r4.getItemViewType()) goto L10;
            if (r9 == true) goto L18;
            this.mAttachedScrap.remove(r3);
            this.this$0.removeDetachedView(r4.itemView, false);
            quickRecycleScrapView(r4.itemView);
            goto L18
        L10:
            r4.addFlags(32);
            if (r4.isRemoved() == true) goto L13;
        L15:
            return r4;
        L13:
            if (this.this$0.mState.isPreLayout() == true) goto L15;
            r4.setFlags(2, 14);
        L18:
            r3 = r3 - 1;
            goto L3
        L19:
            int r5 = this.mCachedViews.size();
        L20:
            r5 = r5 - 1;
            if (r5 < 0) goto L35;
            ViewHolder r7 = this.mCachedViews.get(r5);
            if (r7.getItemId() != r6) goto L20;
            if (r7.isAttachedToTransitionOverlay() == true) goto L20;
            if (r8 == r7.getItemViewType()) goto L28;
            if (r9 == true) goto L20;
            recycleCachedViewAt(r5);
            return null;
        L28:
            if (r9 == true) goto L30;
            this.mCachedViews.remove(r5);
        L30:
            return r7;
        L35:
            return null;
        }

        ViewHolder getScrapOrHiddenOrCachedHolderForPosition(int r6, boolean r7) {
            int r3 = this.mAttachedScrap.size();
            int r4 = 0;
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L17;
            ViewHolder r8 = this.mAttachedScrap.get(r5);
            if (r8.wasReturnedFromScrap() == true) goto L16;
            if (r8.getLayoutPosition() != r6) goto L16;
            if (r8.isInvalid() == true) goto L16;
            if (this.this$0.mState.mInPreLayout == true) goto L14;
            if (r8.isRemoved() == true) goto L16;
        L14:
            r8.addFlags(32);
            return r8;
        L16:
            r5 = r5 + 1;
            goto L3
        L17:
            if (r7 == true) goto L26;
            View r9 = this.this$0.mChildHelper.findHiddenNonRemovedView(r6);
            if (r9 == null) goto L26;
            ViewHolder r10 = RecyclerView.getChildViewHolderInt(r9);
            this.this$0.mChildHelper.unhide(r9);
            int r11 = this.this$0.mChildHelper.indexOfChild(r9);
            if (r11 == (-1)) goto L25;
            this.this$0.mChildHelper.detachViewFromParent(r11);
            scrapView(r9);
            r10.addFlags(8224);
            return r10;
        L25:
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + r10 + this.this$0.exceptionLabel());
        L26:
            int r12 = this.mCachedViews.size();
        L27:
            if (r4 >= r12) goto L38;
            ViewHolder r13 = this.mCachedViews.get(r4);
            if (r13.isInvalid() == true) goto L37;
            if (r13.getLayoutPosition() != r6) goto L37;
            if (r13.isAttachedToTransitionOverlay() == true) goto L37;
            if (r7 == true) goto L36;
            this.mCachedViews.remove(r4);
        L36:
            return r13;
        L37:
            r4 = r4 + 1;
            goto L27
        L38:
            return null;
        }

        View getScrapViewAt(int r3) {
            return this.mAttachedScrap.get(r3).itemView;
        }

        @NonNull
        public View getViewForPosition(int r3) {
            return getViewForPosition(r3, false);
        }

        void markItemDecorInsetsDirty() {
            int r3 = this.mCachedViews.size();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L8;
            LayoutParams r5 = (LayoutParams) this.mCachedViews.get(r4).itemView.getLayoutParams();
            if (r5 == null) goto L7;
            r5.mInsetsDirty = true;
        L7:
            r4 = r4 + 1;
            goto L3
        }

        void markKnownViewsInvalid() {
            int r3 = this.mCachedViews.size();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L8;
            ViewHolder r5 = this.mCachedViews.get(r4);
            if (r5 == null) goto L7;
            r5.addFlags(6);
            r5.addChangePayload(null);
        L7:
            r4 = r4 + 1;
            goto L3
        L8:
            Adapter r6 = this.this$0.mAdapter;
            if (r6 != null) goto L11;
        L14:
            recycleAndClearCachedViews();
            return;
        L11:
            if (r6.hasStableIds() == false) goto L14;
        }

        void offsetPositionRecordsForInsert(int r6, int r7) {
            int r3 = this.mCachedViews.size();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L10;
            ViewHolder r5 = this.mCachedViews.get(r4);
            if (r5 == null) goto L9;
            if (r5.mPosition < r6) goto L9;
            r5.offsetPosition(r7, false);
        L9:
            r4 = r4 + 1;
            goto L3
        }

        void offsetPositionRecordsForMove(int r9, int r10) {
            if (r9 >= r10) goto L4;
            int r3 = -1;
            int r4 = r9;
            int r5 = r10;
        L5:
            int r6 = this.mCachedViews.size();
            int r7 = 0;
        L6:
            if (r7 >= r6) goto L17;
            ViewHolder r8 = this.mCachedViews.get(r7);
            if (r8 == null) goto L16;
            int r11 = r8.mPosition;
            if (r11 < r4) goto L16;
            if (r11 > r5) goto L16;
            if (r11 != r9) goto L15;
            r8.offsetPosition(r10 - r9, false);
            goto L16
        L15:
            r8.offsetPosition(r3, false);
        L16:
            r7 = r7 + 1;
            goto L6
        L17:
            return;
        L4:
            r3 = 1;
            r5 = r9;
            r4 = r10;
            goto L5
        }

        void offsetPositionRecordsForRemove(int r5, int r6, boolean r7) {
            int r3 = r5 + r6;
            int r4 = this.mCachedViews.size() - 1;
        L3:
            if (r4 < 0) goto L12;
            ViewHolder r8 = this.mCachedViews.get(r4);
            if (r8 == null) goto L11;
            int r9 = r8.mPosition;
            if (r9 < r3) goto L9;
            r8.offsetPosition(-r6, r7);
            goto L11
        L9:
            if (r9 < r5) goto L11;
            r8.addFlags(8);
            recycleCachedViewAt(r4);
        L11:
            r4 = r4 - 1;
            goto L3
        }

        void onAdapterChanged(Adapter r3, Adapter r4, boolean r5) {
            clear();
            getRecycledViewPool().onAdapterChanged(r3, r4, r5);
        }

        void quickRecycleScrapView(View r3) {
            ViewHolder r4 = RecyclerView.getChildViewHolderInt(r3);
            r4.mScrapContainer = null;
            r4.mInChangeScrap = false;
            r4.clearReturnedFromScrapFlag();
            recycleViewHolderInternal(r4);
        }

        void recycleAndClearCachedViews() {
            int r3 = this.mCachedViews.size() - 1;
        L3:
            if (r3 < 0) goto L5;
            recycleCachedViewAt(r3);
            r3 = r3 - 1;
            goto L3
        L5:
            this.mCachedViews.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK == false) goto L10;
            this.this$0.mPrefetchRegistry.clearPrefetchPositions();
            return;
        }

        void recycleCachedViewAt(int r3) {
            addViewHolderToRecycledViewPool(this.mCachedViews.get(r3), true);
            this.mCachedViews.remove(r3);
        }

        public void recycleView(@NonNull View r4) {
            ViewHolder r3 = RecyclerView.getChildViewHolderInt(r4);
            if (r3.isTmpDetached() == false) goto L6;
            this.this$0.removeDetachedView(r4, false);
        L6:
            if (r3.isScrap() == false) goto L9;
            r3.unScrap();
        L11:
            recycleViewHolderInternal(r3);
            if (this.this$0.mItemAnimator != null) goto L14;
            return;
        L14:
            if (r3.isRecyclable() == true) goto L18;
            this.this$0.mItemAnimator.endAnimation(r3);
            return;
        L18:
            return;
        L9:
            if (r3.wasReturnedFromScrap() == false) goto L11;
            r3.clearReturnedFromScrapFlag();
            goto L11
        }

        void recycleViewHolderInternal(ViewHolder r7) {
            boolean r3 = false;
            boolean r4 = true;
            if (r7.isScrap() == false) goto L5;
        L59:
            StringBuilder r5 = new StringBuilder();
            r5.append("Scrapped or attached views may not be recycled. isScrap:");
            r5.append(r7.isScrap());
            r5.append(" isAttached:");
            if (r7.itemView.getParent() == null) goto L62;
            r3 = true;
        L62:
            r5.append(r3);
            r5.append(this.this$0.exceptionLabel());
            throw new IllegalArgumentException(r5.toString());
        L5:
            if (r7.itemView.getParent() != null) goto L59;
            if (r7.isTmpDetached() == true) goto L58;
            if (r7.shouldIgnore() == true) goto L56;
            boolean r6 = r7.doesTransientStatePreventRecycling();
            Adapter r8 = this.this$0.mAdapter;
            if (r8 == null) goto L17;
            if (r6 == false) goto L17;
            if (r8.onFailedToRecycleView(r7) == false) goto L17;
            boolean r9 = true;
        L18:
            if (r9 == true) goto L24;
            if (r7.isRecyclable() == true) goto L24;
            r4 = false;
        L49:
            this.this$0.mViewInfoStore.removeViewHolder(r7);
            if (r3 == true) goto L66;
            if (r4 == true) goto L67;
            if (r6 == false) goto L68;
            r7.mBindingAdapter = null;
            r7.mOwnerRecyclerView = null;
            return;
        L68:
            return;
        L67:
            return;
        L66:
            return;
        L24:
            if (this.mViewCacheMax > 0) goto L26;
        L44:
            boolean r10 = false;
        L45:
            if (r10 == true) goto L48;
            addViewHolderToRecycledViewPool(r7, true);
        L47:
            r3 = r10;
            goto L49
        L48:
            r4 = false;
            goto L47
        L26:
            if (r7.hasAnyOfTheFlags(526) == true) goto L44;
            int r11 = this.mCachedViews.size();
            if (r11 < this.mViewCacheMax) goto L32;
            if (r11 <= 0) goto L32;
            recycleCachedViewAt(0);
            r11 = r11 - 1;
        L32:
            if (RecyclerView.ALLOW_THREAD_GAP_WORK == false) goto L43;
            if (r11 <= 0) goto L43;
            if (this.this$0.mPrefetchRegistry.lastPrefetchIncludedPosition(r7.mPosition) == true) goto L43;
            int r12 = r11 - 1;
        L37:
            if (r12 < 0) goto L42;
            if (this.this$0.mPrefetchRegistry.lastPrefetchIncludedPosition(this.mCachedViews.get(r12).mPosition) == false) goto L42;
            r12 = r12 - 1;
        L42:
            r11 = r12 + 1;
        L43:
            this.mCachedViews.add(r11, r7);
            r10 = true;
        L17:
            r9 = false;
            goto L18
        L56:
            throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + this.this$0.exceptionLabel());
        L58:
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + r7 + this.this$0.exceptionLabel());
        }

        void scrapView(View r3) {
            ViewHolder r4 = RecyclerView.getChildViewHolderInt(r3);
            if (r4.hasAnyOfTheFlags(12) == true) goto L15;
            if (r4.isUpdated() == false) goto L15;
            if (this.this$0.canReuseUpdatedViewHolder(r4) == true) goto L15;
            if (this.mChangedScrap != null) goto L12;
            this.mChangedScrap = new ArrayList();
        L12:
            r4.setScrapContainer(this, true);
            this.mChangedScrap.add(r4);
            return;
        L15:
            if (r4.isInvalid() == true) goto L17;
        L23:
            r4.setScrapContainer(this, false);
            this.mAttachedScrap.add(r4);
            return;
        L17:
            if (r4.isRemoved() == true) goto L23;
            if (this.this$0.mAdapter.hasStableIds() == true) goto L23;
            throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + this.this$0.exceptionLabel());
        }

        void setRecycledViewPool(RecycledViewPool r3) {
            RecycledViewPool r4 = this.mRecyclerPool;
            if (r4 == null) goto L5;
            r4.detach();
        L5:
            this.mRecyclerPool = r3;
            if (r3 != null) goto L8;
            return;
        L8:
            if (this.this$0.getAdapter() == null) goto L12;
            this.mRecyclerPool.attach();
            return;
        }

        void setViewCacheExtension(ViewCacheExtension r3) {
            this.mViewCacheExtension = r3;
        }

        public void setViewCacheSize(int r3) {
            this.mRequestedCacheMax = r3;
            updateViewCacheSize();
        }

        @Nullable
        ViewHolder tryGetViewHolderForPositionByDeadline(int r17, boolean r18, long r19) {
            if (r17 < 0) goto L111;
            if (r17 >= this.this$0.mState.getItemCount()) goto L111;
            boolean r6 = true;
            if (this.this$0.mState.isPreLayout() == false) goto L11;
            ViewHolder r3 = getChangedScrapViewForPosition(r17);
            if (r3 == null) goto L12;
            boolean r5 = true;
        L13:
            if (r3 != null) goto L28;
            r3 = getScrapOrHiddenOrCachedHolderForPosition(r17, r18);
            if (r3 == null) goto L28;
            if (validateViewHolderForOffsetPosition(r3) == true) goto L27;
            if (r18 == true) goto L26;
            r3.addFlags(4);
            if (r3.isScrap() == false) goto L23;
            this.this$0.removeDetachedView(r3.itemView, false);
            r3.unScrap();
        L25:
            recycleViewHolderInternal(r3);
            goto L26
        L23:
            if (r3.wasReturnedFromScrap() == false) goto L25;
            r3.clearReturnedFromScrapFlag();
        L26:
            r3 = null;
            goto L28
        L27:
            r5 = true;
        L28:
            if (r3 != null) goto L71;
            int r8 = this.this$0.mAdapterHelper.findPositionOffset(r17);
            if (r8 < 0) goto L73;
            if (r8 >= this.this$0.mAdapter.getItemCount()) goto L73;
            int r11 = this.this$0.mAdapter.getItemViewType(r8);
            if (this.this$0.mAdapter.hasStableIds() == false) goto L38;
            r3 = getScrapOrCachedViewForId(this.this$0.mAdapter.getItemId(r8), r11, r18);
            if (r3 == null) goto L38;
            r3.mPosition = r8;
            r5 = true;
        L38:
            if (r3 != null) goto L52;
            ViewCacheExtension r4 = this.mViewCacheExtension;
            if (r4 == null) goto L52;
            View r7 = r4.getViewForPositionAndType(this, r17, r11);
            if (r7 == null) goto L52;
            r3 = this.this$0.getChildViewHolder(r7);
            if (r3 == null) goto L51;
            if (r3.shouldIgnore() == false) goto L52;
            throw new IllegalArgumentException("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view." + this.this$0.exceptionLabel());
        L51:
            throw new IllegalArgumentException("getViewForPositionAndType returned a view which does not have a ViewHolder" + this.this$0.exceptionLabel());
        L52:
            if (r3 != null) goto L59;
            ViewHolder r9 = getRecycledViewPool().getRecycledView(r11);
            if (r9 == null) goto L58;
            r9.resetInternal();
            if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST == false) goto L58;
            invalidateDisplayListInt(r9);
        L58:
            r3 = r9;
        L59:
            if (r3 != null) goto L71;
            long r12 = this.this$0.getNanoTime();
            if (r19 != Long.MAX_VALUE) goto L63;
        L65:
            RecyclerView r10 = this.this$0;
            r3 = r10.mAdapter.createViewHolder(r10, r11);
            if (RecyclerView.ALLOW_THREAD_GAP_WORK == false) goto L70;
            RecyclerView r13 = RecyclerView.findNestedRecyclerView(r3.itemView);
            if (r13 == null) goto L70;
            r3.mNestedRecyclerView = new WeakReference(r13);
        L70:
            this.mRecyclerPool.factorInCreateTime(r11, this.this$0.getNanoTime() - r12);
            goto L71
        L63:
            if (this.mRecyclerPool.willCreateInTime(r11, r12, r19) == true) goto L65;
            return null;
        L73:
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + r17 + "(offset:" + r8 + ").state:" + this.this$0.mState.getItemCount() + this.this$0.exceptionLabel());
        L71:
            ViewHolder r14 = r3;
            boolean r15 = r5;
            if (r15 == false) goto L83;
            if (this.this$0.mState.isPreLayout() == true) goto L83;
            if (r14.hasAnyOfTheFlags(8192) == false) goto L83;
            r14.setFlags(0, 8192);
            if (this.this$0.mState.mRunSimpleAnimations == false) goto L83;
            int r16 = ItemAnimator.buildAdapterChangeFlagsForAnimations(r14) | 4096;
            RecyclerView r20 = this.this$0;
            this.this$0.recordAnimationInfoIfBouncedHiddenView(r14, r20.mItemAnimator.recordPreLayoutInformation(r20.mState, r14, r16, r14.getUnmodifiedPayloads()));
        L83:
            if (this.this$0.mState.isPreLayout() == false) goto L88;
            if (r14.isBound() == false) goto L88;
            r14.mPreLayoutPosition = r17;
        L94:
            boolean r21 = false;
        L96:
            ViewGroup.LayoutParams r22 = r14.itemView.getLayoutParams();
            if (r22 != null) goto L100;
            LayoutParams r23 = (LayoutParams) this.this$0.generateDefaultLayoutParams();
            r14.itemView.setLayoutParams(r23);
        L103:
            r23.mViewHolder = r14;
            if (r15 == false) goto L107;
            if (r21 == false) goto L107;
        L108:
            r23.mPendingInvalidate = r6;
            return r14;
        L107:
            r6 = false;
            goto L108
        L100:
            if (this.this$0.checkLayoutParams(r22) == true) goto L102;
            r23 = (LayoutParams) this.this$0.generateLayoutParams(r22);
            r14.itemView.setLayoutParams(r23);
            goto L103
        L102:
            r23 = (LayoutParams) r22;
        L88:
            if (r14.isBound() == true) goto L90;
        L95:
            r21 = tryBindViewHolderByDeadline(r14, this.this$0.mAdapterHelper.findPositionOffset(r17), r17, r19);
            goto L96
        L90:
            if (r14.needsUpdate() == true) goto L95;
            if (r14.isInvalid() == false) goto L94;
        L12:
            r5 = false;
            goto L13
        L11:
            r3 = null;
        L111:
            throw new IndexOutOfBoundsException("Invalid item position " + r17 + "(" + r17 + "). Item count:" + this.this$0.mState.getItemCount() + this.this$0.exceptionLabel());
        }

        void unscrapView(ViewHolder r3) {
            if (r3.mInChangeScrap == false) goto L5;
            this.mChangedScrap.remove(r3);
        L6:
            r3.mScrapContainer = null;
            r3.mInChangeScrap = false;
            r3.clearReturnedFromScrapFlag();
            return;
        L5:
            this.mAttachedScrap.remove(r3);
            goto L6
        }

        void updateViewCacheSize() {
            LayoutManager r3 = this.this$0.mLayout;
            if (r3 == null) goto L5;
            int r4 = r3.mPrefetchMaxCountObserved;
        L6:
            this.mViewCacheMax = this.mRequestedCacheMax + r4;
            int r5 = this.mCachedViews.size() - 1;
        L7:
            if (r5 < 0) goto L11;
            if (this.mCachedViews.size() <= this.mViewCacheMax) goto L14;
            recycleCachedViewAt(r5);
            r5 = r5 - 1;
            goto L7
        L14:
            return;
        L11:
            return;
        L5:
            r4 = 0;
            goto L6
        }

        boolean validateViewHolderForOffsetPosition(ViewHolder r8) {
            if (r8.isRemoved() == true) goto L5;
            int r3 = r8.mPosition;
            if (r3 < 0) goto L23;
            if (r3 >= this.this$0.mAdapter.getItemCount()) goto L23;
            if (this.this$0.mState.isPreLayout() == true) goto L16;
            if (this.this$0.mAdapter.getItemViewType(r8.mPosition) == r8.getItemViewType()) goto L16;
            return false;
        L16:
            if (this.this$0.mAdapter.hasStableIds() == true) goto L18;
            return true;
        L18:
            if (r8.getItemId() != this.this$0.mAdapter.getItemId(r8.mPosition)) goto L20;
            return true;
        L20:
            return false;
        L23:
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + r8 + this.this$0.exceptionLabel());
        L5:
            return this.this$0.mState.isPreLayout();
        }

        void viewRangeUpdate(int r4, int r5) {
            int r6 = r5 + r4;
            int r3 = this.mCachedViews.size() - 1;
        L3:
            if (r3 < 0) goto L12;
            ViewHolder r7 = this.mCachedViews.get(r3);
            if (r7 == null) goto L11;
            int r8 = r7.mPosition;
            if (r8 < r4) goto L11;
            if (r8 >= r6) goto L11;
            r7.addFlags(2);
            recycleCachedViewAt(r3);
        L11:
            r3 = r3 - 1;
            goto L3
        }

        View getViewForPosition(int r3, boolean r4) {
            return tryGetViewHolderForPositionByDeadline(r3, r4, Long.MAX_VALUE).itemView;
        }

        private void invalidateDisplayListInt(ViewGroup r5, boolean r6) {
            int r3 = r5.getChildCount() - 1;
        L3:
            if (r3 < 0) goto L8;
            View r4 = r5.getChildAt(r3);
            if ((r4 instanceof ViewGroup) == false) goto L7;
            invalidateDisplayListInt((ViewGroup) r4, true);
        L7:
            r3 = r3 - 1;
            goto L3
        L8:
            if (r6 == true) goto L11;
            return;
        L11:
            if (r5.getVisibility() != 4) goto L14;
            r5.setVisibility(0);
            r5.setVisibility(4);
            return;
        L14:
            int r7 = r5.getVisibility();
            r5.setVisibility(4);
            r5.setVisibility(r7);
        }
    }

    public interface RecyclerListener {
        void onViewRecycled(@NonNull ViewHolder r3);
    }

    private class RecyclerViewDataObserver extends AdapterDataObserver {
        final /* synthetic */ RecyclerView this$0;

        RecyclerViewDataObserver(RecyclerView r3) {
            this.this$0 = r3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            this.this$0.assertNotInLayoutOrScroll(null);
            RecyclerView r3 = this.this$0;
            r3.mState.mStructureChanged = true;
            r3.processDataSetCompletelyChanged(true);
            if (this.this$0.mAdapterHelper.hasPendingUpdates() == true) goto L6;
            this.this$0.requestLayout();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int r3, int r4, Object r5) {
            this.this$0.assertNotInLayoutOrScroll(null);
            if (this.this$0.mAdapterHelper.onItemRangeChanged(r3, r4, r5) == false) goto L6;
            triggerUpdateProcessor();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int r3, int r4) {
            this.this$0.assertNotInLayoutOrScroll(null);
            if (this.this$0.mAdapterHelper.onItemRangeInserted(r3, r4) == false) goto L6;
            triggerUpdateProcessor();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int r3, int r4, int r5) {
            this.this$0.assertNotInLayoutOrScroll(null);
            if (this.this$0.mAdapterHelper.onItemRangeMoved(r3, r4, r5) == false) goto L6;
            triggerUpdateProcessor();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int r3, int r4) {
            this.this$0.assertNotInLayoutOrScroll(null);
            if (this.this$0.mAdapterHelper.onItemRangeRemoved(r3, r4) == false) goto L6;
            triggerUpdateProcessor();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onStateRestorationPolicyChanged() {
            RecyclerView r3 = this.this$0;
            if (r3.mPendingSavedState == null) goto L13;
            Adapter r4 = r3.mAdapter;
            if (r4 != null) goto L8;
            return;
        L8:
            if (r4.canRestoreState() == false) goto L12;
            this.this$0.requestLayout();
            return;
        L12:
            return;
        }

        void triggerUpdateProcessor() {
            if (RecyclerView.POST_UPDATES_ON_ANIMATION == false) goto L10;
            RecyclerView r3 = this.this$0;
            if (r3.mHasFixedSize == false) goto L10;
            if (r3.mIsAttached == false) goto L10;
            ViewCompat.postOnAnimation(r3, r3.mUpdateChildViewsRunnable);
            return;
        L10:
            RecyclerView r4 = this.this$0;
            r4.mAdapterUpdateDuringMeasure = true;
            r4.requestLayout();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        Parcelable mLayoutState;

        static {
            CREATOR = new AnonymousClass1();
        }

        SavedState(Parcel r3, ClassLoader r4) {
            super(r3, r4);
            if (r4 != null) goto L6;
            r4 = LayoutManager.class.getClassLoader();
        L6:
            this.mLayoutState = r3.readParcelable(r4);
        }

        void copyFrom(SavedState r3) {
            this.mLayoutState = r3.mLayoutState;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeParcelable(this.mLayoutState, 0);
        }

        SavedState(Parcelable r3) {
            super(r3);
        }
    }

    public static class SimpleOnItemTouchListener implements OnItemTouchListener {
        public SimpleOnItemTouchListener() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(@NonNull RecyclerView r3, @NonNull MotionEvent r4) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean r3) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(@NonNull RecyclerView r3, @NonNull MotionEvent r4) {
        }
    }

    public static abstract class SmoothScroller {
        private LayoutManager mLayoutManager;
        private boolean mPendingInitialRun;
        private RecyclerView mRecyclerView;
        private final Action mRecyclingAction;
        private boolean mRunning;
        private boolean mStarted;
        private int mTargetPosition;
        private View mTargetView;

        public static class Action {
            public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
            private boolean mChanged;
            private int mConsecutiveUpdates;
            private int mDuration;
            private int mDx;
            private int mDy;
            private Interpolator mInterpolator;
            private int mJumpToPosition;

            public Action(@Px int r3, @Px int r4) {
                this(r3, r4, Integer.MIN_VALUE, null);
            }

            private void validate() {
                if (this.mInterpolator == null) goto L10;
                if (this.mDuration >= 1) goto L10;
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            L10:
                if (this.mDuration < 1) goto L13;
                return;
            L13:
                throw new IllegalStateException("Scroll duration must be a positive number");
            }

            public int getDuration() {
                return this.mDuration;
            }

            @Px
            public int getDx() {
                return this.mDx;
            }

            @Px
            public int getDy() {
                return this.mDy;
            }

            @Nullable
            public Interpolator getInterpolator() {
                return this.mInterpolator;
            }

            boolean hasJumpTarget() {
                if (this.mJumpToPosition < 0) goto L6;
                return true;
            L6:
                return false;
            }

            public void jumpTo(int r3) {
                this.mJumpToPosition = r3;
            }

            void runIfNecessary(RecyclerView r6) {
                int r3 = this.mJumpToPosition;
                if (r3 < 0) goto L7;
                this.mJumpToPosition = -1;
                r6.jumpToPositionForSmoothScroller(r3);
                this.mChanged = false;
                return;
            L7:
                if (this.mChanged == false) goto L13;
                validate();
                r6.mViewFlinger.smoothScrollBy(this.mDx, this.mDy, this.mDuration, this.mInterpolator);
                int r7 = this.mConsecutiveUpdates + 1;
                this.mConsecutiveUpdates = r7;
                if (r7 <= 10) goto L11;
                Log.e(RecyclerView.TAG, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
            L11:
                this.mChanged = false;
                return;
            L13:
                this.mConsecutiveUpdates = 0;
            }

            public void setDuration(int r3) {
                this.mChanged = true;
                this.mDuration = r3;
            }

            public void setDx(@Px int r3) {
                this.mChanged = true;
                this.mDx = r3;
            }

            public void setDy(@Px int r3) {
                this.mChanged = true;
                this.mDy = r3;
            }

            public void setInterpolator(@Nullable Interpolator r3) {
                this.mChanged = true;
                this.mInterpolator = r3;
            }

            public void update(@Px int r3, @Px int r4, int r5, @Nullable Interpolator r6) {
                this.mDx = r3;
                this.mDy = r4;
                this.mDuration = r5;
                this.mInterpolator = r6;
                this.mChanged = true;
            }

            public Action(@Px int r3, @Px int r4, int r5) {
                this(r3, r4, r5, null);
            }

            public Action(@Px int r3, @Px int r4, int r5, @Nullable Interpolator r6) {
                this.mJumpToPosition = -1;
                this.mChanged = false;
                this.mConsecutiveUpdates = 0;
                this.mDx = r3;
                this.mDy = r4;
                this.mDuration = r5;
                this.mInterpolator = r6;
            }
        }

        public interface ScrollVectorProvider {
            @Nullable
            PointF computeScrollVectorForPosition(int r3);
        }

        public SmoothScroller() {
            this.mTargetPosition = -1;
            this.mRecyclingAction = new Action(0, 0);
        }

        @Nullable
        public PointF computeScrollVectorForPosition(int r3) {
            Object r4 = getLayoutManager();
            if ((r4 instanceof ScrollVectorProvider) == true) goto L5;
            Log.w(RecyclerView.TAG, "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ScrollVectorProvider.class.getCanonicalName());
            return null;
        L5:
            return ((ScrollVectorProvider) r4).computeScrollVectorForPosition(r3);
        }

        public View findViewByPosition(int r3) {
            return this.mRecyclerView.mLayout.findViewByPosition(r3);
        }

        public int getChildCount() {
            return this.mRecyclerView.mLayout.getChildCount();
        }

        public int getChildPosition(View r3) {
            return this.mRecyclerView.getChildLayoutPosition(r3);
        }

        @Nullable
        public LayoutManager getLayoutManager() {
            return this.mLayoutManager;
        }

        public int getTargetPosition() {
            return this.mTargetPosition;
        }

        @Deprecated
        public void instantScrollToPosition(int r3) {
            this.mRecyclerView.scrollToPosition(r3);
        }

        public boolean isPendingInitialRun() {
            return this.mPendingInitialRun;
        }

        public boolean isRunning() {
            return this.mRunning;
        }

        protected void normalize(@NonNull PointF r3) {
            float r4 = r3.x;
            float r5 = r3.y;
            float r6 = (float) Math.sqrt((r4 * r4) + (r5 * r5));
            r3.x /= r6;
            r3.y /= r6;
        }

        void onAnimation(int r7, int r8) {
            RecyclerView r3 = this.mRecyclerView;
            if (this.mTargetPosition == (-1)) goto L5;
            if (r3 == null) goto L5;
        L7:
            if (this.mPendingInitialRun == true) goto L9;
        L19:
            this.mPendingInitialRun = false;
            View r4 = this.mTargetView;
            if (r4 == null) goto L26;
            if (getChildPosition(r4) != this.mTargetPosition) goto L24;
            onTargetFound(this.mTargetView, r3.mState, this.mRecyclingAction);
            this.mRecyclingAction.runIfNecessary(r3);
            stop();
            goto L26
        L24:
            Log.e(RecyclerView.TAG, "Passed over target position while smooth scrolling.");
            this.mTargetView = null;
        L26:
            if (this.mRunning == false) goto L33;
            onSeekTargetStep(r7, r8, r3.mState, this.mRecyclingAction);
            boolean r9 = this.mRecyclingAction.hasJumpTarget();
            this.mRecyclingAction.runIfNecessary(r3);
            if (r9 == true) goto L30;
            return;
        L30:
            if (this.mRunning == false) goto L35;
            this.mPendingInitialRun = true;
            r3.mViewFlinger.postOnAnimation();
            return;
        L35:
            return;
        L33:
            return;
        L9:
            if (this.mTargetView != null) goto L19;
            if (this.mLayoutManager == null) goto L19;
            PointF r5 = computeScrollVectorForPosition(this.mTargetPosition);
            if (r5 == null) goto L19;
            float r6 = r5.x;
            if (r6 == 0.0f) goto L17;
        L18:
            r3.scrollStep((int) Math.signum(r6), (int) Math.signum(r5.y), null);
            goto L19
        L17:
            if (r5.y == 0.0f) goto L19;
        L5:
            stop();
            goto L7
        }

        protected void onChildAttachedToWindow(View r3) {
            if (getChildPosition(r3) != getTargetPosition()) goto L6;
            this.mTargetView = r3;
            return;
        }

        protected abstract void onSeekTargetStep(@Px int r3, @Px int r4, @NonNull State r5, @NonNull Action r6);

        protected abstract void onStart();

        protected abstract void onStop();

        protected abstract void onTargetFound(@NonNull View r3, @NonNull State r4, @NonNull Action r5);

        public void setTargetPosition(int r3) {
            this.mTargetPosition = r3;
        }

        void start(RecyclerView r3, LayoutManager r4) {
            r3.mViewFlinger.stop();
            if (this.mStarted == false) goto L5;
            Log.w(RecyclerView.TAG, "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        L5:
            this.mRecyclerView = r3;
            this.mLayoutManager = r4;
            int r5 = this.mTargetPosition;
            if (r5 == (-1)) goto L10;
            r3.mState.mTargetPosition = r5;
            this.mRunning = true;
            this.mPendingInitialRun = true;
            this.mTargetView = findViewByPosition(getTargetPosition());
            onStart();
            this.mRecyclerView.mViewFlinger.postOnAnimation();
            this.mStarted = true;
            return;
        L10:
            throw new IllegalArgumentException("Invalid target position");
        }

        protected final void stop() {
            if (this.mRunning == true) goto L5;
            return;
        L5:
            this.mRunning = false;
            onStop();
            this.mRecyclerView.mState.mTargetPosition = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.onSmoothScrollerStopped(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }

    public static class State {
        static final int STEP_ANIMATIONS = 4;
        static final int STEP_LAYOUT = 2;
        static final int STEP_START = 1;
        private SparseArray<Object> mData;
        int mDeletedInvisibleItemCountSincePreviousLayout;
        long mFocusedItemId;
        int mFocusedItemPosition;
        int mFocusedSubChildId;
        boolean mInPreLayout;
        boolean mIsMeasuring;
        int mItemCount;
        int mLayoutStep;
        int mPreviousLayoutItemCount;
        int mRemainingScrollHorizontal;
        int mRemainingScrollVertical;
        boolean mRunPredictiveAnimations;
        boolean mRunSimpleAnimations;
        boolean mStructureChanged;
        int mTargetPosition;
        boolean mTrackOldChangeHolders;

        public State() {
            this.mTargetPosition = -1;
            this.mPreviousLayoutItemCount = 0;
            this.mDeletedInvisibleItemCountSincePreviousLayout = 0;
            this.mLayoutStep = 1;
            this.mItemCount = 0;
            this.mStructureChanged = false;
            this.mInPreLayout = false;
            this.mTrackOldChangeHolders = false;
            this.mIsMeasuring = false;
            this.mRunSimpleAnimations = false;
            this.mRunPredictiveAnimations = false;
        }

        void assertLayoutStep(int r4) {
            if ((this.mLayoutStep & r4) == 0) goto L6;
            return;
        L6:
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(r4) + " but it is " + Integer.toBinaryString(this.mLayoutStep));
        }

        public boolean didStructureChange() {
            return this.mStructureChanged;
        }

        public <T> T get(int r3) {
            SparseArray<Object> r4 = this.mData;
            if (r4 != null) goto L7;
            return null;
        L7:
            return (T) r4.get(r3);
        }

        public int getItemCount() {
            if (this.mInPreLayout == false) goto L7;
            return this.mPreviousLayoutItemCount - this.mDeletedInvisibleItemCountSincePreviousLayout;
        L7:
            return this.mItemCount;
        }

        public int getRemainingScrollHorizontal() {
            return this.mRemainingScrollHorizontal;
        }

        public int getRemainingScrollVertical() {
            return this.mRemainingScrollVertical;
        }

        public int getTargetScrollPosition() {
            return this.mTargetPosition;
        }

        public boolean hasTargetScrollPosition() {
            if (this.mTargetPosition == (-1)) goto L6;
            return true;
        L6:
            return false;
        }

        public boolean isMeasuring() {
            return this.mIsMeasuring;
        }

        public boolean isPreLayout() {
            return this.mInPreLayout;
        }

        void prepareForNestedPrefetch(Adapter r3) {
            this.mLayoutStep = 1;
            this.mItemCount = r3.getItemCount();
            this.mInPreLayout = false;
            this.mTrackOldChangeHolders = false;
            this.mIsMeasuring = false;
        }

        public void put(int r3, Object r4) {
            if (this.mData != null) goto L5;
            this.mData = new SparseArray();
        L5:
            this.mData.put(r3, r4);
        }

        public void remove(int r3) {
            SparseArray<Object> r4 = this.mData;
            if (r4 != null) goto L5;
            return;
        L5:
            r4.remove(r3);
        }

        public String toString() {
            return "State{mTargetPosition=" + this.mTargetPosition + ", mData=" + this.mData + ", mItemCount=" + this.mItemCount + ", mIsMeasuring=" + this.mIsMeasuring + ", mPreviousLayoutItemCount=" + this.mPreviousLayoutItemCount + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.mDeletedInvisibleItemCountSincePreviousLayout + ", mStructureChanged=" + this.mStructureChanged + ", mInPreLayout=" + this.mInPreLayout + ", mRunSimpleAnimations=" + this.mRunSimpleAnimations + ", mRunPredictiveAnimations=" + this.mRunPredictiveAnimations + '}';
        }

        public boolean willRunPredictiveAnimations() {
            return this.mRunPredictiveAnimations;
        }

        public boolean willRunSimpleAnimations() {
            return this.mRunSimpleAnimations;
        }
    }

    public static abstract class ViewCacheExtension {
        public ViewCacheExtension() {
        }

        @Nullable
        public abstract View getViewForPositionAndType(@NonNull Recycler r3, int r4, int r5);
    }

    class ViewFlinger implements Runnable {
        private boolean mEatRunOnAnimationRequest;
        Interpolator mInterpolator;
        private int mLastFlingX;
        private int mLastFlingY;
        OverScroller mOverScroller;
        private boolean mReSchedulePostAnimationCallback;
        final /* synthetic */ RecyclerView this$0;

        ViewFlinger(RecyclerView r3) {
            this.this$0 = r3;
            Interpolator r4 = RecyclerView.sQuinticInterpolator;
            this.mInterpolator = r4;
            this.mEatRunOnAnimationRequest = false;
            this.mReSchedulePostAnimationCallback = false;
            this.mOverScroller = new OverScroller(r3.getContext(), r4);
        }

        private int computeScrollDuration(int r3, int r4) {
            int r5 = Math.abs(r3);
            int r6 = Math.abs(r4);
            if (r5 <= r6) goto L5;
            boolean r7 = true;
        L6:
            RecyclerView r8 = this.this$0;
            if (r7 == false) goto L9;
            int r9 = r8.getWidth();
        L10:
            if (r7 == true) goto L14;
            r5 = r6;
        L14:
            return Math.min((int) (((r5 / r9) + 1.0f) * 300.0f), 2000);
        L9:
            r9 = r8.getHeight();
            goto L10
        L5:
            r7 = false;
            goto L6
        }

        private void internalPostOnAnimation() {
            this.this$0.removeCallbacks(this);
            ViewCompat.postOnAnimation(this.this$0, this);
        }

        public void fling(int r13, int r14) {
            this.this$0.setScrollState(2);
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            Interpolator r3 = this.mInterpolator;
            Interpolator r4 = RecyclerView.sQuinticInterpolator;
            if (r3 == r4) goto L5;
            this.mInterpolator = r4;
            this.mOverScroller = new OverScroller(this.this$0.getContext(), r4);
        L5:
            this.mOverScroller.fling(0, 0, r13, r14, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            postOnAnimation();
        }

        void postOnAnimation() {
            if (this.mEatRunOnAnimationRequest == false) goto L6;
            this.mReSchedulePostAnimationCallback = true;
            return;
        L6:
            internalPostOnAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView r3 = this.this$0;
            if (r3.mLayout != null) goto L6;
            stop();
            return;
        L6:
            this.mReSchedulePostAnimationCallback = false;
            this.mEatRunOnAnimationRequest = true;
            r3.consumePendingUpdateOperations();
            OverScroller r4 = this.mOverScroller;
            if (r4.computeScrollOffset() == false) goto L85;
            int r5 = r4.getCurrX();
            int r6 = r4.getCurrY();
            int r8 = r5 - this.mLastFlingX;
            int r9 = r6 - this.mLastFlingY;
            this.mLastFlingX = r5;
            this.mLastFlingY = r6;
            RecyclerView r7 = this.this$0;
            int[] r10 = r7.mReusableIntPair;
            r10[0] = 0;
            r10[1] = 0;
            if (r7.dispatchNestedPreScroll(r8, r9, r10, null, 1) == false) goto L12;
            int[] r11 = this.this$0.mReusableIntPair;
            r8 = r8 - r11[0];
            r9 = r9 - r11[1];
        L12:
            if (this.this$0.getOverScrollMode() == 2) goto L14;
            this.this$0.considerReleasingGlowsOnScroll(r8, r9);
        L14:
            RecyclerView r12 = this.this$0;
            if (r12.mAdapter == null) goto L31;
            int[] r13 = r12.mReusableIntPair;
            r13[0] = 0;
            r13[1] = 0;
            r12.scrollStep(r8, r9, r13);
            RecyclerView r14 = this.this$0;
            int[] r15 = r14.mReusableIntPair;
            int r16 = r15[0];
            int r17 = r15[1];
            r8 = r8 - r16;
            r9 = r9 - r17;
            SmoothScroller r18 = r14.mLayout.mSmoothScroller;
            if (r18 != null) goto L19;
        L29:
            int r19 = r17;
            int r110 = r16;
        L30:
            int r111 = r8;
            int r112 = r9;
            if (this.this$0.mItemDecorations.isEmpty() == true) goto L35;
            this.this$0.invalidate();
        L35:
            RecyclerView r113 = this.this$0;
            int[] r20 = r113.mReusableIntPair;
            r20[0] = 0;
            r20[1] = 0;
            r113.dispatchNestedScroll(r110, r19, r111, r112, null, 1, r20);
            RecyclerView r21 = this.this$0;
            int[] r22 = r21.mReusableIntPair;
            int r114 = r111 - r22[0];
            int r115 = r112 - r22[1];
            if (r110 != 0) goto L38;
            if (r19 != 0) goto L38;
        L40:
            if (RecyclerView.access$200(this.this$0) == true) goto L43;
            this.this$0.invalidate();
        L43:
            if (r4.getCurrX() != r4.getFinalX()) goto L45;
            boolean r23 = true;
        L47:
            if (r4.getCurrY() != r4.getFinalY()) goto L49;
            boolean r24 = true;
        L51:
            if (r4.isFinished() == true) goto L58;
            if (r23 == true) goto L54;
            if (r114 != 0) goto L54;
        L57:
            boolean r25 = false;
        L59:
            SmoothScroller r26 = this.this$0.mLayout.mSmoothScroller;
            if (r26 != null) goto L62;
        L64:
            if (r25 == true) goto L66;
        L82:
            postOnAnimation();
            RecyclerView r27 = this.this$0;
            GapWorker r28 = r27.mGapWorker;
            if (r28 == null) goto L85;
            r28.postFromTraversal(r27, r110, r19);
            goto L85
        L66:
            if (this.this$0.getOverScrollMode() == 2) goto L80;
            int r29 = (int) r4.getCurrVelocity();
            if (r114 >= 0) goto L70;
            int r30 = -r29;
        L73:
            if (r115 >= 0) goto L75;
            r29 = -r29;
        L78:
            this.this$0.absorbGlows(r30, r29);
            goto L80
        L75:
            if (r115 > 0) goto L78;
            r29 = 0;
            goto L78
        L70:
            if (r114 <= 0) goto L72;
            r30 = r29;
            goto L73
        L72:
            r30 = 0;
        L80:
            if (RecyclerView.ALLOW_THREAD_GAP_WORK == false) goto L85;
            this.this$0.mPrefetchRegistry.clearPrefetchPositions();
            goto L85
        L62:
            if (r26.isPendingInitialRun() == false) goto L64;
        L54:
            if (r24 == true) goto L58;
            if (r115 == 0) goto L57;
        L58:
            r25 = true;
            goto L59
        L49:
            r24 = false;
            goto L51
        L45:
            r23 = false;
        L38:
            r21.dispatchOnScrolled(r110, r19);
            goto L40
        L19:
            if (r18.isPendingInitialRun() == true) goto L29;
            if (r18.isRunning() == false) goto L29;
            int r116 = this.this$0.mState.getItemCount();
            if (r116 != 0) goto L26;
            r18.stop();
            goto L29
        L26:
            if (r18.getTargetPosition() < r116) goto L28;
            r18.setTargetPosition(r116 - 1);
            r18.onAnimation(r16, r17);
            goto L29
        L28:
            r18.onAnimation(r16, r17);
            goto L29
        L31:
            r110 = 0;
            r19 = 0;
        L85:
            SmoothScroller r31 = this.this$0.mLayout.mSmoothScroller;
            if (r31 != null) goto L88;
        L90:
            this.mEatRunOnAnimationRequest = false;
            if (this.mReSchedulePostAnimationCallback == false) goto L94;
            internalPostOnAnimation();
            return;
        L94:
            this.this$0.setScrollState(0);
            this.this$0.stopNestedScroll(1);
            return;
        L88:
            if (r31.isPendingInitialRun() == false) goto L90;
            r31.onAnimation(0, 0);
            goto L90
        }

        public void smoothScrollBy(int r7, int r8, int r9, @Nullable Interpolator r10) {
            if (r9 != Integer.MIN_VALUE) goto L5;
            r9 = computeScrollDuration(r7, r8);
        L5:
            int r5 = r9;
            if (r10 != null) goto L9;
            r10 = RecyclerView.sQuinticInterpolator;
        L9:
            if (this.mInterpolator == r10) goto L11;
            this.mInterpolator = r10;
            this.mOverScroller = new OverScroller(this.this$0.getContext(), r10);
        L11:
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            this.this$0.setScrollState(2);
            this.mOverScroller.startScroll(0, 0, r7, r8, r5);
            postOnAnimation();
        }

        public void stop() {
            this.this$0.removeCallbacks(this);
            this.mOverScroller.abortAnimation();
        }
    }

    public static abstract class ViewHolder {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = null;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f21948a = 0;

        @NonNull
        public final View itemView;
        Adapter<? extends ViewHolder> mBindingAdapter;
        int mFlags;
        boolean mInChangeScrap;
        private int mIsRecyclableCount;
        long mItemId;
        int mItemViewType;
        WeakReference<RecyclerView> mNestedRecyclerView;
        int mOldPosition;
        RecyclerView mOwnerRecyclerView;
        List<Object> mPayloads;

        @VisibleForTesting
        int mPendingAccessibilityState;
        int mPosition;
        int mPreLayoutPosition;
        Recycler mScrapContainer;
        ViewHolder mShadowedHolder;
        ViewHolder mShadowingHolder;
        List<Object> mUnmodifiedPayloads;
        private int mWasImportantForAccessibilityBeforeHidden;

        static {
            FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        }

        public ViewHolder(@NonNull View r4) {
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1;
            this.mItemViewType = -1;
            this.mPreLayoutPosition = -1;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            this.mPayloads = null;
            this.mUnmodifiedPayloads = null;
            this.mIsRecyclableCount = 0;
            this.mScrapContainer = null;
            this.mInChangeScrap = false;
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            if (r4 == null) goto L7;
            this.itemView = r4;
            return;
        L7:
            throw new IllegalArgumentException("itemView may not be null");
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads != null) goto L6;
            ArrayList r3 = new ArrayList();
            this.mPayloads = r3;
            this.mUnmodifiedPayloads = Collections.unmodifiableList(r3);
            return;
        }

        void addChangePayload(Object r3) {
            if (r3 != null) goto L7;
            addFlags(1024);
            return;
        L7:
            if ((1024 & this.mFlags) != 0) goto L10;
            createPayloadsIfNeeded();
            this.mPayloads.add(r3);
            return;
        }

        void addFlags(int r3) {
            this.mFlags = r3 | this.mFlags;
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void clearPayload() {
            List<Object> r3 = this.mPayloads;
            if (r3 == null) goto L5;
            r3.clear();
        L5:
            this.mFlags &= -1025;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        boolean doesTransientStatePreventRecycling() {
            if ((this.mFlags & 16) == 0) goto L5;
            return false;
        L5:
            if (ViewCompat.hasTransientState(this.itemView) == false) goto L10;
            return true;
        L10:
            return false;
        }

        void flagRemovedAndOffsetPosition(int r3, int r4, boolean r5) {
            addFlags(8);
            offsetPosition(r4, r5);
            this.mPosition = r3;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView r3 = this.mOwnerRecyclerView;
            if (r3 != null) goto L7;
            return -1;
        L7:
            return r3.getAdapterPositionInRecyclerView(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        @Nullable
        public final Adapter<? extends ViewHolder> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            if (this.mBindingAdapter != null) goto L5;
            return -1;
        L5:
            RecyclerView r3 = this.mOwnerRecyclerView;
            if (r3 != null) goto L8;
            return -1;
        L8:
            Adapter r4 = r3.getAdapter();
            if (r4 != null) goto L11;
            return -1;
        L11:
            int r5 = this.mOwnerRecyclerView.getAdapterPositionInRecyclerView(this);
            if (r5 != (-1)) goto L15;
            return -1;
        L15:
            return r4.findRelativeAdapterPositionIn(this.mBindingAdapter, this, r5);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int r3 = this.mPreLayoutPosition;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            return this.mPosition;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int r3 = this.mPreLayoutPosition;
            if (r3 == (-1)) goto L5;
            return r3;
        L5:
            return this.mPosition;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) goto L14;
            List<Object> r3 = this.mPayloads;
            if (r3 == null) goto L12;
            if (r3.size() == 0) goto L12;
            return this.mUnmodifiedPayloads;
        L12:
            return FULLUPDATE_PAYLOADS;
        L14:
            return FULLUPDATE_PAYLOADS;
        }

        boolean hasAnyOfTheFlags(int r3) {
            if ((r3 & this.mFlags) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        boolean isAdapterPositionUnknown() {
            if ((this.mFlags & 512) == 0) goto L5;
            return true;
        L5:
            if (isInvalid() == true) goto L11;
            return false;
        L11:
            return true;
        }

        boolean isAttachedToTransitionOverlay() {
            if (this.itemView.getParent() != null) goto L5;
            return false;
        L5:
            if (this.itemView.getParent() == this.mOwnerRecyclerView) goto L10;
            return true;
        L10:
            return false;
        }

        boolean isBound() {
            if ((this.mFlags & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        boolean isInvalid() {
            if ((this.mFlags & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public final boolean isRecyclable() {
            if ((this.mFlags & 16) == 0) goto L5;
            return false;
        L5:
            if (ViewCompat.hasTransientState(this.itemView) == true) goto L10;
            return true;
        L10:
            return false;
        }

        boolean isRemoved() {
            if ((this.mFlags & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        boolean isScrap() {
            if (this.mScrapContainer == null) goto L6;
            return true;
        L6:
            return false;
        }

        boolean isTmpDetached() {
            if ((this.mFlags & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        boolean isUpdated() {
            if ((this.mFlags & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        boolean needsUpdate() {
            if ((this.mFlags & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        void offsetPosition(int r3, boolean r4) {
            if (this.mOldPosition != (-1)) goto L6;
            this.mOldPosition = this.mPosition;
        L6:
            if (this.mPreLayoutPosition != (-1)) goto L8;
            this.mPreLayoutPosition = this.mPosition;
        L8:
            if (r4 == false) goto L10;
            this.mPreLayoutPosition += r3;
        L10:
            this.mPosition += r3;
            if (this.itemView.getLayoutParams() == null) goto L14;
            ((LayoutParams) this.itemView.getLayoutParams()).mInsetsDirty = true;
            return;
        }

        void onEnteredHiddenState(RecyclerView r3) {
            int r4 = this.mPendingAccessibilityState;
            if (r4 == (-1)) goto L5;
            this.mWasImportantForAccessibilityBeforeHidden = r4;
        L6:
            r3.setChildImportantForAccessibilityInternal(this, 4);
            return;
        L5:
            this.mWasImportantForAccessibilityBeforeHidden = ViewCompat.getImportantForAccessibility(this.itemView);
            goto L6
        }

        void onLeftHiddenState(RecyclerView r3) {
            r3.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition != (-1)) goto L6;
            this.mOldPosition = this.mPosition;
            return;
        }

        void setFlags(int r3, int r4) {
            int r5 = r3 & r4;
            this.mFlags = r5 | (this.mFlags & (~r4));
        }

        public final void setIsRecyclable(boolean r3) {
            int r4 = this.mIsRecyclableCount;
            if (r3 == false) goto L5;
            int r5 = r4 - 1;
        L6:
            this.mIsRecyclableCount = r5;
            if (r5 >= 0) goto L10;
            this.mIsRecyclableCount = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        L10:
            if (r3 == true) goto L14;
            if (r5 != 1) goto L14;
            this.mFlags |= 16;
            return;
        L14:
            if (r3 == false) goto L18;
            if (r5 != 0) goto L19;
            this.mFlags &= -17;
            return;
        L19:
            return;
        L18:
            return;
        L5:
            r5 = r4 + 1;
            goto L6
        }

        void setScrapContainer(Recycler r3, boolean r4) {
            this.mScrapContainer = r3;
            this.mInChangeScrap = r4;
        }

        boolean shouldBeKeptAsChild() {
            if ((this.mFlags & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        boolean shouldIgnore() {
            if ((this.mFlags & 128) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            if (getClass().isAnonymousClass() == false) goto L5;
            String r3 = "ViewHolder";
        L6:
            StringBuilder r4 = new StringBuilder(r3 + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap() == false) goto L14;
            r4.append(" scrap ");
            if (this.mInChangeScrap == false) goto L11;
            String r5 = "[changeScrap]";
        L12:
            r4.append(r5);
            goto L14
        L11:
            r5 = "[attachedScrap]";
        L14:
            if (isInvalid() == false) goto L17;
            r4.append(" invalid");
        L17:
            if (isBound() == true) goto L20;
            r4.append(" unbound");
        L20:
            if (needsUpdate() == false) goto L23;
            r4.append(" update");
        L23:
            if (isRemoved() == false) goto L26;
            r4.append(" removed");
        L26:
            if (shouldIgnore() == false) goto L29;
            r4.append(" ignored");
        L29:
            if (isTmpDetached() == false) goto L32;
            r4.append(" tmpDetached");
        L32:
            if (isRecyclable() == true) goto L35;
            r4.append(" not recyclable(" + this.mIsRecyclableCount + ")");
        L35:
            if (isAdapterPositionUnknown() == false) goto L38;
            r4.append(" undefined adapter position");
        L38:
            if (this.itemView.getParent() != null) goto L40;
            r4.append(" no parent");
        L40:
            r4.append("}");
            return r4.toString();
        L5:
            r3 = getClass().getSimpleName();
            goto L6
        }

        void unScrap() {
            this.mScrapContainer.unscrapView(this);
        }

        boolean wasReturnedFromScrap() {
            if ((this.mFlags & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        NESTED_SCROLLING_ATTRS = new int[]{android.R.attr.nestedScrollingEnabled};
        FORCE_INVALIDATE_DISPLAY_LIST = false;
        ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
        POST_UPDATES_ON_ANIMATION = true;
        ALLOW_THREAD_GAP_WORK = true;
        FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
        IGNORE_DETACHED_FOCUSED_CHILD = false;
        Class r3 = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, r3, r3};
        sQuinticInterpolator = new AnonymousClass3();
    }

    public RecyclerView(@NonNull Context r3) {
        this(r3, null);
    }

    static /* synthetic */ void access$000(RecyclerView r3, View r4, int r5, ViewGroup.LayoutParams r6) {
        r3.attachViewToParent(r4, r5, r6);
    }

    static /* synthetic */ void access$100(RecyclerView r3, int r4) {
        r3.detachViewFromParent(r4);
    }

    static /* synthetic */ boolean access$200(RecyclerView r3) {
        return r3.awakenScrollBars();
    }

    static /* synthetic */ void access$300(RecyclerView r3, int r4, int r5) {
        r3.setMeasuredDimension(r4, r5);
    }

    private void addAnimatingView(ViewHolder r6) {
        View r3 = r6.itemView;
        if (r3.getParent() != this) goto L5;
        boolean r4 = true;
    L6:
        this.mRecycler.unscrapView(getChildViewHolder(r3));
        if (r6.isTmpDetached() == false) goto L10;
        this.mChildHelper.attachViewToParent(r3, -1, r3.getLayoutParams(), true);
        return;
    L10:
        if (r4 == true) goto L13;
        this.mChildHelper.addView(r3, true);
        return;
    L13:
        this.mChildHelper.hide(r3);
        return;
    L5:
        r4 = false;
        goto L6
    }

    private void animateChange(@NonNull ViewHolder r3, @NonNull ViewHolder r4, @NonNull ItemAnimator.ItemHolderInfo r5, @NonNull ItemAnimator.ItemHolderInfo r6, boolean r7, boolean r8) {
        r3.setIsRecyclable(false);
        if (r7 == false) goto L5;
        addAnimatingView(r3);
    L5:
        if (r3 == r4) goto L10;
        if (r8 == false) goto L8;
        addAnimatingView(r4);
    L8:
        r3.mShadowedHolder = r4;
        addAnimatingView(r3);
        this.mRecycler.unscrapView(r3);
        r4.setIsRecyclable(false);
        r4.mShadowingHolder = r3;
    L10:
        if (this.mItemAnimator.animateChange(r3, r4, r5, r6) == false) goto L13;
        postAnimationRunner();
        return;
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    static void clearNestedRecyclerViewIfNotNested(@NonNull ViewHolder r3) {
        WeakReference<RecyclerView> r4 = r3.mNestedRecyclerView;
        if (r4 == null) goto L23;
        RecyclerView r5 = r4.get();
    L6:
        if (r5 == null) goto L14;
        if (r5 == r3.itemView) goto L24;
        Object r6 = r5.getParent();
        if ((r6 instanceof View) == true) goto L12;
        r5 = null;
        goto L6
    L12:
        r5 = (View) r6;
        goto L6
    L24:
        return;
    L14:
        r3.mNestedRecyclerView = null;
        return;
    }

    private void createLayoutManager(Context r7, String r8, AttributeSet r9, int r10, int r11) {
        if (r8 == null) goto L42;
        String r12 = r8.trim();
        if (r12.isEmpty() == true) goto L48;
        String r13 = getFullClassName(r7, r12);
    L10:
        e = move-exception;
        throw new IllegalStateException(r9.getPositionDescription() + ": Class is not a LayoutManager " + r13, e);
    L18:
        e = move-exception;
        throw new IllegalStateException(r9.getPositionDescription() + ": Unable to find LayoutManager " + r13, e);
    L12:
        e = move-exception;
        throw new IllegalStateException(r9.getPositionDescription() + ": Cannot access non-public constructor " + r13, e);
    L14:
        e = move-exception;
        throw new IllegalStateException(r9.getPositionDescription() + ": Could not instantiate the LayoutManager: " + r13, e);
    L16:
        e = move-exception;
        throw new IllegalStateException(r9.getPositionDescription() + ": Could not instantiate the LayoutManager: " + r13, e);
    L8:
        if (isInEditMode() == false) goto L20;
        ClassLoader r3 = getClass().getClassLoader();     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18
    L21:
        Class<? extends U> r4 = Class.forName(r13, false, r3).asSubclass(LayoutManager.class);     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18
        Constructor r5 = r4.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18 NoSuchMethodException -> L25
        Object[] r6 = {r7, r9, Integer.valueOf(r10), Integer.valueOf(r11)};     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18 NoSuchMethodException -> L25
    L28:
        r5.setAccessible(true);     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18
        setLayoutManager((LayoutManager) r5.newInstance(r6));     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18
        return;
    L25:
        e = move-exception;
        r6 = null;
        r5 = r4.getConstructor(null);     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18 NoSuchMethodException -> L29
    L29:
        e = move-exception;
        e.initCause(e);     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18
        throw new IllegalStateException(r9.getPositionDescription() + ": Error creating LayoutManager " + r13, e);     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18
    L20:
        r3 = r7.getClassLoader();     // Catch: ClassCastException -> L10 IllegalAccessException -> L12 InstantiationException -> L14 InvocationTargetException -> L16 ClassNotFoundException -> L18
        goto L21
    L48:
        return;
    }

    private boolean didChildRangeChange(int r5, int r6) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] r3 = this.mMinMaxLayoutPositions;
        if (r3[0] == r5) goto L5;
    L8:
        return true;
    L5:
        if (r3[1] != r6) goto L8;
        return false;
    }

    private void dispatchContentChangedIfNecessary() {
        int r3 = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (r3 != 0) goto L5;
        return;
    L5:
        if (isAccessibilityEnabled() == false) goto L9;
        AccessibilityEvent r4 = AccessibilityEvent.obtain();
        r4.setEventType(2048);
        AccessibilityEventCompat.setContentChangeTypes(r4, r3);
        sendAccessibilityEventUnchecked(r4);
        return;
    }

    private void dispatchLayoutStep1() {
        boolean r3 = true;
        this.mState.assertLayoutStep(1);
        fillRemainingScrollValues(this.mState);
        this.mState.mIsMeasuring = false;
        startInterceptRequestLayout();
        this.mViewInfoStore.clear();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        State r4 = this.mState;
        if (r4.mRunSimpleAnimations == true) goto L5;
    L7:
        r3 = false;
    L8:
        r4.mTrackOldChangeHolders = r3;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        r4.mInPreLayout = r4.mRunPredictiveAnimations;
        r4.mItemCount = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.mRunSimpleAnimations == false) goto L32;
        int r5 = this.mChildHelper.getChildCount();
        int r6 = 0;
    L11:
        if (r6 >= r5) goto L32;
        ViewHolder r7 = getChildViewHolderInt(this.mChildHelper.getChildAt(r6));
        if (r7.shouldIgnore() == true) goto L30;
        if (r7.isInvalid() == true) goto L17;
    L19:
        this.mViewInfoStore.addToPreLayout(r7, this.mItemAnimator.recordPreLayoutInformation(this.mState, r7, ItemAnimator.buildAdapterChangeFlagsForAnimations(r7), r7.getUnmodifiedPayloads()));
        if (this.mState.mTrackOldChangeHolders == false) goto L30;
        if (r7.isUpdated() == false) goto L30;
        if (r7.isRemoved() == true) goto L30;
        if (r7.shouldIgnore() == true) goto L30;
        if (r7.isInvalid() == true) goto L30;
        this.mViewInfoStore.addToOldChangeHolders(getChangedHolderKey(r7), r7);
        goto L30
    L17:
        if (this.mAdapter.hasStableIds() == true) goto L19;
    L30:
        r6 = r6 + 1;
    L32:
        if (this.mState.mRunPredictiveAnimations == false) goto L50;
        saveOldPositions();
        State r8 = this.mState;
        boolean r9 = r8.mStructureChanged;
        r8.mStructureChanged = false;
        this.mLayout.onLayoutChildren(this.mRecycler, r8);
        this.mState.mStructureChanged = r9;
        int r10 = 0;
    L35:
        if (r10 >= this.mChildHelper.getChildCount()) goto L49;
        ViewHolder r11 = getChildViewHolderInt(this.mChildHelper.getChildAt(r10));
        if (r11.shouldIgnore() == true) goto L48;
        if (this.mViewInfoStore.isInPreLayout(r11) == true) goto L48;
        int r12 = ItemAnimator.buildAdapterChangeFlagsForAnimations(r11);
        boolean r13 = r11.hasAnyOfTheFlags(8192);
        if (r13 == true) goto L44;
        r12 = r12 | 4096;
    L44:
        ItemAnimator.ItemHolderInfo r14 = this.mItemAnimator.recordPreLayoutInformation(this.mState, r11, r12, r11.getUnmodifiedPayloads());
        if (r13 == false) goto L47;
        recordAnimationInfoIfBouncedHiddenView(r11, r14);
        goto L48
    L47:
        this.mViewInfoStore.addToAppearedInPreLayoutHolders(r11, r14);
    L48:
        r10 = r10 + 1;
        goto L35
    L49:
        clearOldPositions();
    L51:
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.mLayoutStep = 2;
        return;
    L50:
        clearOldPositions();
        goto L51
    L5:
        if (this.mItemsChanged == false) goto L7;
        goto L7
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.assertLayoutStep(6);
        this.mAdapterHelper.consumeUpdatesInOnePass();
        this.mState.mItemCount = this.mAdapter.getItemCount();
        this.mState.mDeletedInvisibleItemCountSincePreviousLayout = 0;
        if (this.mPendingSavedState != null) goto L5;
    L10:
        State r3 = this.mState;
        r3.mInPreLayout = false;
        this.mLayout.onLayoutChildren(this.mRecycler, r3);
        State r4 = this.mState;
        r4.mStructureChanged = false;
        if (r4.mRunSimpleAnimations == true) goto L13;
    L15:
        boolean r5 = false;
    L16:
        r4.mRunSimpleAnimations = r5;
        r4.mLayoutStep = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        return;
    L13:
        if (this.mItemAnimator == null) goto L15;
        r5 = true;
        goto L16
    L5:
        if (this.mAdapter.canRestoreState() == false) goto L10;
        Parcelable r6 = this.mPendingSavedState.mLayoutState;
        if (r6 == null) goto L9;
        this.mLayout.onRestoreInstanceState(r6);
    L9:
        this.mPendingSavedState = null;
        goto L10
    }

    private void dispatchLayoutStep3() {
        this.mState.assertLayoutStep(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        State r3 = this.mState;
        r3.mLayoutStep = 1;
        if (r3.mRunSimpleAnimations == false) goto L24;
        int r4 = this.mChildHelper.getChildCount() - 1;
    L5:
        if (r4 < 0) goto L23;
        ViewHolder r5 = getChildViewHolderInt(this.mChildHelper.getChildAt(r4));
        if (r5.shouldIgnore() == true) goto L22;
        long r6 = getChangedHolderKey(r5);
        ItemAnimator.ItemHolderInfo r7 = this.mItemAnimator.recordPostLayoutInformation(this.mState, r5);
        ViewHolder r8 = this.mViewInfoStore.getFromOldChangeHolders(r6);
        if (r8 != null) goto L12;
    L21:
        this.mViewInfoStore.addToPostLayout(r5, r7);
        goto L22
    L12:
        if (r8.shouldIgnore() == true) goto L21;
        boolean r9 = this.mViewInfoStore.isDisappearing(r8);
        boolean r10 = this.mViewInfoStore.isDisappearing(r5);
        if (r9 == false) goto L17;
        if (r8 != r5) goto L17;
        this.mViewInfoStore.addToPostLayout(r5, r7);
    L17:
        ItemAnimator.ItemHolderInfo r11 = this.mViewInfoStore.popFromPreLayout(r8);
        this.mViewInfoStore.addToPostLayout(r5, r7);
        ItemAnimator.ItemHolderInfo r12 = this.mViewInfoStore.popFromPostLayout(r5);
        if (r11 != null) goto L20;
        handleMissingPreInfoForChangeError(r6, r5, r8);
        goto L22
    L20:
        animateChange(r8, r5, r11, r12, r9, r10);
    L22:
        r4 = r4 - 1;
        goto L5
    L23:
        RecyclerView r13 = this;
        r13.mViewInfoStore.process(r13.mViewInfoProcessCallback);
    L25:
        r13.mLayout.removeAndRecycleScrapInt(r13.mRecycler);
        State r14 = r13.mState;
        r14.mPreviousLayoutItemCount = r14.mItemCount;
        r13.mDataSetHasChangedAfterLayout = false;
        r13.mDispatchItemsChangedEvent = false;
        r14.mRunSimpleAnimations = false;
        r14.mRunPredictiveAnimations = false;
        r13.mLayout.mRequestedSimpleAnimations = false;
        ArrayList<ViewHolder> r15 = r13.mRecycler.mChangedScrap;
        if (r15 == null) goto L28;
        r15.clear();
    L28:
        LayoutManager r16 = r13.mLayout;
        if (r16.mPrefetchMaxObservedInInitialPrefetch == false) goto L31;
        r16.mPrefetchMaxCountObserved = 0;
        r16.mPrefetchMaxObservedInInitialPrefetch = false;
        r13.mRecycler.updateViewCacheSize();
    L31:
        r13.mLayout.onLayoutCompleted(r13.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        r13.mViewInfoStore.clear();
        int[] r17 = r13.mMinMaxLayoutPositions;
        if (didChildRangeChange(r17[0], r17[1]) == false) goto L34;
        dispatchOnScrolled(0, 0);
    L34:
        recoverFocusFromState();
        resetFocusInfo();
        return;
    L24:
        r13 = this;
        goto L25
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent r3) {
        OnItemTouchListener r4 = this.mInterceptingOnItemTouchListener;
        if (r4 == null) goto L5;
        r4.onTouchEvent(this, r3);
        int r5 = r3.getAction();
        if (r5 == 3) goto L13;
        if (r5 == 1) goto L13;
    L14:
        return true;
    L13:
        this.mInterceptingOnItemTouchListener = null;
        goto L14
    L5:
        if (r3.getAction() != 0) goto L9;
        return false;
    L9:
        return findInterceptingOnItemTouchListener(r3);
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent r7) {
        int r3 = r7.getAction();
        int r4 = this.mOnItemTouchListeners.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L11;
        OnItemTouchListener r6 = this.mOnItemTouchListeners.get(r5);
        if (r6.onInterceptTouchEvent(this, r7) == false) goto L10;
        if (r3 == 3) goto L10;
        this.mInterceptingOnItemTouchListener = r6;
        return true;
    L10:
        r5 = r5 + 1;
        goto L3
    L11:
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] r9) {
        int r3 = this.mChildHelper.getChildCount();
        if (r3 != 0) goto L6;
        r9[0] = -1;
        r9[1] = -1;
        return;
    L6:
        int r4 = Integer.MAX_VALUE;
        int r5 = Integer.MIN_VALUE;
        int r6 = 0;
    L7:
        if (r6 >= r3) goto L17;
        ViewHolder r7 = getChildViewHolderInt(this.mChildHelper.getChildAt(r6));
        if (r7.shouldIgnore() == true) goto L16;
        int r8 = r7.getLayoutPosition();
        if (r8 >= r4) goto L14;
        r4 = r8;
    L14:
        if (r8 <= r5) goto L16;
        r5 = r8;
    L16:
        r6 = r6 + 1;
        goto L7
    L17:
        r9[0] = r4;
        r9[1] = r5;
    }

    @Nullable
    static RecyclerView findNestedRecyclerView(@NonNull View r4) {
        if ((r4 instanceof ViewGroup) == true) goto L6;
        return null;
    L6:
        if ((r4 instanceof RecyclerView) == true) goto L8;
        ViewGroup r5 = (ViewGroup) r4;
        int r3 = r5.getChildCount();
        int r6 = 0;
    L10:
        if (r6 >= r3) goto L15;
        RecyclerView r7 = findNestedRecyclerView(r5.getChildAt(r6));
        if (r7 != null) goto L13;
        r6 = r6 + 1;
        goto L10
    L13:
        return r7;
    L15:
        return null;
    L8:
        return (RecyclerView) r4;
    }

    @Nullable
    private View findNextViewToFocus() {
        State r3 = this.mState;
        int r4 = r3.mFocusedItemPosition;
        if (r4 != (-1)) goto L6;
        r4 = 0;
    L6:
        int r5 = r3.getItemCount();
        int r6 = r4;
    L7:
        if (r6 >= r5) goto L16;
        ViewHolder r7 = findViewHolderForAdapterPosition(r6);
        if (r7 == null) goto L16;
        if (r7.itemView.hasFocusable() == true) goto L14;
        r6 = r6 + 1;
        goto L7
    L14:
        return r7.itemView;
    L16:
        int r8 = Math.min(r5, r4);
    L17:
        r8 = r8 - 1;
        if (r8 < 0) goto L27;
        ViewHolder r9 = findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L21;
        if (r9.itemView.hasFocusable() == false) goto L17;
        return r9.itemView;
    L21:
        return null;
    L27:
        return null;
    }

    static ViewHolder getChildViewHolderInt(View r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return ((LayoutParams) r3.getLayoutParams()).mViewHolder;
    }

    static void getDecoratedBoundsWithMarginsInt(View r6, Rect r7) {
        LayoutParams r3 = (LayoutParams) r6.getLayoutParams();
        Rect r4 = r3.mDecorInsets;
        r7.set((r6.getLeft() - r4.left) - ((ViewGroup.MarginLayoutParams) r3).leftMargin, (r6.getTop() - r4.top) - ((ViewGroup.MarginLayoutParams) r3).topMargin, (r6.getRight() + r4.right) + ((ViewGroup.MarginLayoutParams) r3).rightMargin, (r6.getBottom() + r4.bottom) + ((ViewGroup.MarginLayoutParams) r3).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View r4) {
        int r3 = r4.getId();
    L4:
        if (r4.isFocused() == true) goto L12;
        if ((r4 instanceof ViewGroup) == false) goto L12;
        if (r4.hasFocus() == false) goto L12;
        r4 = ((ViewGroup) r4).getFocusedChild();
        if (r4.getId() == (-1)) goto L4;
        r3 = r4.getId();
    L12:
        return r3;
    }

    private String getFullClassName(Context r3, String r4) {
        if (r4.charAt(0) != '.') goto L7;
        return r3.getPackageName() + r4;
    L7:
        if (r4.contains(".") == false) goto L10;
        return r4;
    L10:
        return RecyclerView.class.getPackage().getName() + '.' + r4;
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.mScrollingChildHelper != null) goto L6;
        this.mScrollingChildHelper = new NestedScrollingChildHelper(this);
    L6:
        return this.mScrollingChildHelper;
    }

    private void handleMissingPreInfoForChangeError(long r6, ViewHolder r8, ViewHolder r9) {
        int r3 = this.mChildHelper.getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L18;
        ViewHolder r5 = getChildViewHolderInt(this.mChildHelper.getChildAt(r4));
        if (r5 == r8) goto L17;
        if (getChangedHolderKey(r5) != r6) goto L17;
        Adapter r7 = this.mAdapter;
        if (r7 == null) goto L16;
        if (r7.hasStableIds() == false) goto L16;
        throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + r5 + " \n View Holder 2:" + r8 + exceptionLabel());
    L16:
        throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + r5 + " \n View Holder 2:" + r8 + exceptionLabel());
    L17:
        r4 = r4 + 1;
        goto L3
    L18:
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + r9 + " cannot be found but it is necessary for " + r8 + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int r3 = this.mChildHelper.getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L14;
        ViewHolder r5 = getChildViewHolderInt(this.mChildHelper.getChildAt(r4));
        if (r5 == null) goto L13;
        if (r5.shouldIgnore() == true) goto L13;
        if (r5.isUpdated() == false) goto L13;
        return true;
    L13:
        r4 = r4 + 1;
        goto L3
    L14:
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        if (ViewCompat.getImportantForAutofill(this) != 0) goto L6;
        ViewCompat.setImportantForAutofill(this, 8);
        return;
    }

    private void initChildrenHelper() {
        this.mChildHelper = new ChildHelper(new AnonymousClass5(this));
    }

    private boolean isPreferredNextFocus(View r10, View r11, int r12) {
        if (r11 == null) goto L85;
        if (r11 == this) goto L85;
        if (r11 == r10) goto L85;
        if (findContainingItemView(r11) != null) goto L11;
        return false;
    L11:
        if (r10 != null) goto L14;
        return true;
    L14:
        if (findContainingItemView(r10) != null) goto L16;
        return true;
    L16:
        this.mTempRect.set(0, 0, r10.getWidth(), r10.getHeight());
        this.mTempRect2.set(0, 0, r11.getWidth(), r11.getHeight());
        offsetDescendantRectToMyCoords(r10, this.mTempRect);
        offsetDescendantRectToMyCoords(r11, this.mTempRect2);
        byte r13 = -1;
        if (this.mLayout.getLayoutDirection() != 1) goto L19;
        int r14 = -1;
    L20:
        Rect r3 = this.mTempRect;
        int r4 = r3.left;
        Rect r5 = this.mTempRect2;
        int r6 = r5.left;
        if (r4 < r6) goto L25;
        if (r3.right <= r6) goto L25;
    L27:
        int r7 = r3.right;
        int r8 = r5.right;
        if (r7 > r8) goto L30;
        if (r4 >= r8) goto L30;
    L32:
        int r9 = 0;
    L33:
        int r15 = r3.top;
        int r16 = r5.top;
        if (r15 < r16) goto L38;
        if (r3.bottom <= r16) goto L38;
    L40:
        int r17 = r3.bottom;
        int r18 = r5.bottom;
        if (r17 > r18) goto L43;
        if (r15 >= r18) goto L43;
    L45:
        r13 = 0;
    L46:
        if (r12 != 1) goto L48;
        if (r13 < 0) goto L84;
        if (r13 == 0) goto L81;
    L83:
        return false;
    L81:
        if ((r9 * r14) >= 0) goto L83;
    L84:
        return true;
    L48:
        if (r12 != 2) goto L50;
        if (r13 > 0) goto L77;
        if (r13 == 0) goto L74;
    L76:
        return false;
    L74:
        if ((r9 * r14) <= 0) goto L76;
    L77:
        return true;
    L50:
        if (r12 != 17) goto L52;
        if (r9 >= 0) goto L70;
        return true;
    L70:
        return false;
    L52:
        if (r12 != 33) goto L54;
        if (r13 >= 0) goto L67;
        return true;
    L67:
        return false;
    L54:
        if (r12 != 66) goto L56;
        if (r9 <= 0) goto L64;
        return true;
    L64:
        return false;
    L56:
        if (r12 != 130) goto L61;
        if (r13 <= 0) goto L59;
        return true;
    L59:
        return false;
    L61:
        throw new IllegalArgumentException("Invalid direction: " + r12 + exceptionLabel());
    L43:
        if (r15 <= r16) goto L45;
    L38:
        if (r3.bottom >= r5.bottom) goto L40;
        r13 = 1;
    L30:
        if (r4 <= r6) goto L32;
        r9 = -1;
    L25:
        if (r3.right >= r5.right) goto L27;
        r9 = 1;
        goto L33
    L19:
        r14 = 1;
    L85:
        return false;
    }

    private void nestedScrollByInternal(int r12, int r13, @Nullable MotionEvent r14, int r15) {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L7;
        Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L7:
        if (this.mLayoutSuppressed == false) goto L9;
        return;
    L9:
        int[] r4 = this.mReusableIntPair;
        int r5 = 0;
        r4[0] = 0;
        r4[1] = 0;
        boolean r6 = r3.canScrollHorizontally();
        boolean r7 = this.mLayout.canScrollVertically();
        if (r7 == false) goto L12;
        int r8 = (r6 ? 1 : 0) | 2;
    L13:
        startNestedScroll(r8, r15);
        if (r6 == false) goto L16;
        int r9 = r12;
    L17:
        if (r7 == false) goto L19;
        int r10 = r13;
    L21:
        if (dispatchNestedPreScroll(r9, r10, this.mReusableIntPair, this.mScrollOffset, r15) == false) goto L23;
        int[] r16 = this.mReusableIntPair;
        r12 = r12 - r16[0];
        r13 = r13 - r16[1];
    L23:
        if (r6 == false) goto L25;
        int r17 = r12;
    L26:
        if (r7 == false) goto L28;
        r5 = r13;
    L28:
        scrollByInternal(r17, r5, r14, r15);
        GapWorker r18 = this.mGapWorker;
        if (r18 == null) goto L33;
        if (r12 != 0) goto L32;
        if (r13 == 0) goto L33;
    L32:
        r18.postFromTraversal(this, r12, r13);
    L33:
        stopNestedScroll(r15);
        return;
    L25:
        r17 = 0;
        goto L26
    L19:
        r10 = 0;
        goto L21
    L16:
        r9 = 0;
        goto L17
    L12:
        r8 = r6 ? 1 : 0;
        goto L13
    }

    private void onPointerUp(MotionEvent r4) {
        int r3 = r4.getActionIndex();
        if (r4.getPointerId(r3) != this.mScrollPointerId) goto L9;
        if (r3 != 0) goto L6;
        int r5 = 1;
    L7:
        this.mScrollPointerId = r4.getPointerId(r5);
        int r6 = (int) (r4.getX(r5) + 0.5f);
        this.mLastTouchX = r6;
        this.mInitialTouchX = r6;
        int r7 = (int) (r4.getY(r5) + 0.5f);
        this.mLastTouchY = r7;
        this.mInitialTouchY = r7;
        return;
    L6:
        r5 = 0;
        goto L7
    }

    private boolean predictiveItemAnimationsEnabled() {
        if (this.mItemAnimator != null) goto L5;
        return false;
    L5:
        if (this.mLayout.supportsPredictiveItemAnimations() == false) goto L10;
        return true;
    L10:
        return false;
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        if (this.mDataSetHasChangedAfterLayout == false) goto L8;
        this.mAdapterHelper.reset();
        if (this.mDispatchItemsChangedEvent == false) goto L8;
        this.mLayout.onItemsChanged(this);
    L8:
        if (predictiveItemAnimationsEnabled() == false) goto L10;
        this.mAdapterHelper.preProcess();
    L11:
        boolean r3 = true;
        if (this.mItemsAddedOrRemoved == false) goto L14;
    L17:
        boolean r4 = true;
    L18:
        State r5 = this.mState;
        if (this.mFirstLayoutComplete == true) goto L21;
    L31:
        boolean r6 = false;
    L32:
        r5.mRunSimpleAnimations = r6;
        State r7 = this.mState;
        if (r7.mRunSimpleAnimations == false) goto L40;
        if (r4 == false) goto L40;
        if (this.mDataSetHasChangedAfterLayout == true) goto L40;
        if (predictiveItemAnimationsEnabled() == false) goto L40;
    L41:
        r7.mRunPredictiveAnimations = r3;
        return;
    L40:
        r3 = false;
        goto L41
    L21:
        if (this.mItemAnimator == null) goto L31;
        boolean r8 = this.mDataSetHasChangedAfterLayout;
        if (r8 == true) goto L27;
        if (r4 == true) goto L27;
        if (this.mLayout.mRequestedSimpleAnimations == false) goto L31;
    L27:
        if (r8 == true) goto L29;
    L30:
        r6 = true;
        goto L32
    L29:
        if (this.mAdapter.hasStableIds() == false) goto L31;
    L14:
        if (this.mItemsChanged == true) goto L17;
        r4 = false;
        goto L18
    L10:
        this.mAdapterHelper.consumeUpdatesInOnePass();
        goto L11
    }

    private void pullGlows(float r7, float r8, float r9, float r10) {
        boolean r3 = true;
        if (r8 >= 0.0f) goto L7;
        ensureLeftGlow();
        EdgeEffectCompat.onPull(this.mLeftGlow, (-r8) / getWidth(), 1.0f - (r9 / getHeight()));
    L5:
        boolean r11 = true;
    L11:
        if (r10 >= 0.0f) goto L14;
        ensureTopGlow();
        EdgeEffectCompat.onPull(this.mTopGlow, (-r10) / getHeight(), r7 / getWidth());
    L17:
        if (r3 == false) goto L19;
    L24:
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L19:
        if (r8 != 0.0f) goto L24;
        if (r10 != 0.0f) goto L24;
        return;
    L14:
        if (r10 <= 0.0f) goto L16;
        ensureBottomGlow();
        EdgeEffectCompat.onPull(this.mBottomGlow, r10 / getHeight(), 1.0f - (r7 / getWidth()));
        goto L17
    L16:
        r3 = r11;
        goto L17
    L7:
        if (r8 <= 0.0f) goto L9;
        ensureRightGlow();
        EdgeEffectCompat.onPull(this.mRightGlow, r8 / getWidth(), r9 / getHeight());
        goto L5
    L9:
        r11 = false;
        goto L11
    }

    private void recoverFocusFromState() {
        if (this.mPreserveFocusAfterLayout == true) goto L5;
        return;
    L5:
        if (this.mAdapter != null) goto L7;
        return;
    L7:
        if (hasFocus() == true) goto L9;
        return;
    L9:
        if (getDescendantFocusability() != 393216) goto L11;
        return;
    L11:
        if (getDescendantFocusability() != 131072) goto L16;
        if (isFocused() == false) goto L16;
        return;
    L16:
        if (isFocused() == true) goto L30;
        View r3 = getFocusedChild();
        if (IGNORE_DETACHED_FOCUSED_CHILD == false) goto L28;
        if (r3.getParent() == null) goto L24;
        if (r3.hasFocus() == true) goto L28;
    L24:
        if (this.mChildHelper.getChildCount() != 0) goto L30;
        requestFocus();
        return;
    L28:
        if (this.mChildHelper.isHidden(r3) == true) goto L30;
        return;
    L30:
        View r4 = null;
        if (this.mState.mFocusedItemId != (-1)) goto L33;
    L35:
        ViewHolder r5 = null;
    L36:
        if (r5 == null) goto L44;
        if (this.mChildHelper.isHidden(r5.itemView) == true) goto L44;
        if (r5.itemView.hasFocusable() == false) goto L44;
        r4 = r5.itemView;
    L46:
        if (r4 == null) goto L60;
        int r6 = this.mState.mFocusedSubChildId;
        if (r6 == (-1)) goto L54;
        View r7 = r4.findViewById(r6);
        if (r7 == null) goto L54;
        if (r7.isFocusable() == false) goto L54;
        r4 = r7;
    L54:
        r4.requestFocus();
        return;
    L60:
        return;
    L44:
        if (this.mChildHelper.getChildCount() <= 0) goto L46;
        r4 = findNextViewToFocus();
        goto L46
    L33:
        if (this.mAdapter.hasStableIds() == false) goto L35;
        r5 = findViewHolderForItemId(this.mState.mFocusedItemId);
        goto L36
    }

    private void releaseGlows() {
        EdgeEffect r3 = this.mLeftGlow;
        if (r3 == null) goto L5;
        r3.onRelease();
        boolean r4 = this.mLeftGlow.isFinished();
    L6:
        EdgeEffect r5 = this.mTopGlow;
        if (r5 == null) goto L9;
        r5.onRelease();
        r4 = r4 | this.mTopGlow.isFinished();
    L9:
        EdgeEffect r6 = this.mRightGlow;
        if (r6 == null) goto L12;
        r6.onRelease();
        r4 = r4 | this.mRightGlow.isFinished();
    L12:
        EdgeEffect r7 = this.mBottomGlow;
        if (r7 == null) goto L15;
        r7.onRelease();
        r4 = r4 | this.mBottomGlow.isFinished();
    L15:
        if (r4 == false) goto L18;
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L18:
        return;
    L5:
        r4 = false;
        goto L6
    }

    private void requestChildOnScreen(@NonNull View r12, @Nullable View r13) {
        if (r13 == null) goto L4;
        View r3 = r13;
    L5:
        this.mTempRect.set(0, 0, r3.getWidth(), r3.getHeight());
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if ((r4 instanceof LayoutParams) == false) goto L10;
        LayoutParams r5 = (LayoutParams) r4;
        if (r5.mInsetsDirty == true) goto L10;
        Rect r6 = r5.mDecorInsets;
        Rect r7 = this.mTempRect;
        r7.left -= r6.left;
        r7.right += r6.right;
        r7.top -= r6.top;
        r7.bottom += r6.bottom;
    L10:
        if (r13 == null) goto L12;
        offsetDescendantRectToMyCoords(r13, this.mTempRect);
        offsetRectIntoDescendantCoords(r12, this.mTempRect);
    L12:
        LayoutManager r8 = this.mLayout;
        Rect r9 = this.mTempRect;
        boolean r10 = !this.mFirstLayoutComplete;
        if (r13 != null) goto L16;
        boolean r11 = true;
    L17:
        r8.requestChildRectangleOnScreen(this, r12, r9, r10, r11);
        return;
    L16:
        r11 = false;
        goto L17
    L4:
        r3 = r12;
        goto L5
    }

    private void resetFocusInfo() {
        State r3 = this.mState;
        r3.mFocusedItemId = -1;
        r3.mFocusedItemPosition = -1;
        r3.mFocusedSubChildId = -1;
    }

    private void resetScroll() {
        VelocityTracker r3 = this.mVelocityTracker;
        if (r3 == null) goto L5;
        r3.clear();
    L5:
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        ViewHolder r3 = null;
        if (this.mPreserveFocusAfterLayout == true) goto L5;
    L9:
        View r4 = null;
    L10:
        if (r4 == null) goto L13;
        r3 = findContainingViewHolder(r4);
    L13:
        if (r3 != null) goto L16;
        resetFocusInfo();
        return;
    L16:
        State r5 = this.mState;
        if (this.mAdapter.hasStableIds() == false) goto L19;
        long r6 = r3.getItemId();
    L20:
        r5.mFocusedItemId = r6;
        State r7 = this.mState;
        if (this.mDataSetHasChangedAfterLayout == false) goto L24;
        int r8 = -1;
    L27:
        r7.mFocusedItemPosition = r8;
        this.mState.mFocusedSubChildId = getDeepestFocusedViewWithId(r3.itemView);
        return;
    L24:
        if (r3.isRemoved() == false) goto L26;
        r8 = r3.mOldPosition;
        goto L27
    L26:
        r8 = r3.getAbsoluteAdapterPosition();
        goto L27
    L19:
        r6 = -1;
        goto L20
    L5:
        if (hasFocus() == false) goto L9;
        if (this.mAdapter == null) goto L9;
        r4 = getFocusedChild();
        goto L10
    }

    private void setAdapterInternal(@Nullable Adapter r3, boolean r4, boolean r5) {
        Adapter r6 = this.mAdapter;
        if (r6 == null) goto L5;
        r6.unregisterAdapterDataObserver(this.mObserver);
        this.mAdapter.onDetachedFromRecyclerView(this);
    L5:
        if (r4 == false) goto L7;
        if (r5 == true) goto L7;
    L8:
        this.mAdapterHelper.reset();
        Adapter r7 = this.mAdapter;
        this.mAdapter = r3;
        if (r3 == null) goto L11;
        r3.registerAdapterDataObserver(this.mObserver);
        r3.onAttachedToRecyclerView(this);
    L11:
        LayoutManager r8 = this.mLayout;
        if (r8 == null) goto L14;
        r8.onAdapterChanged(r7, this.mAdapter);
    L14:
        this.mRecycler.onAdapterChanged(r7, this.mAdapter, r4);
        this.mState.mStructureChanged = true;
        return;
    L7:
        removeAndRecycleViews();
        goto L8
    }

    private void stopScrollersInternal() {
        this.mViewFlinger.stop();
        LayoutManager r3 = this.mLayout;
        if (r3 == null) goto L6;
        r3.stopSmoothScroller();
        return;
    }

    void absorbGlows(int r3, int r4) {
        if (r3 >= 0) goto L6;
        ensureLeftGlow();
        if (this.mLeftGlow.isFinished() == false) goto L10;
        this.mLeftGlow.onAbsorb(-r3);
    L10:
        if (r4 >= 0) goto L14;
        ensureTopGlow();
        if (this.mTopGlow.isFinished() == false) goto L18;
        this.mTopGlow.onAbsorb(-r4);
    L18:
        if (r3 != 0) goto L22;
        if (r4 != 0) goto L22;
        return;
    L22:
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L14:
        if (r4 <= 0) goto L18;
        ensureBottomGlow();
        if (this.mBottomGlow.isFinished() == false) goto L18;
        this.mBottomGlow.onAbsorb(r4);
        goto L18
    L6:
        if (r3 <= 0) goto L10;
        ensureRightGlow();
        if (this.mRightGlow.isFinished() == false) goto L10;
        this.mRightGlow.onAbsorb(r3);
        goto L10
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> r3, int r4, int r5) {
        LayoutManager r6 = this.mLayout;
        if (r6 != null) goto L5;
    L8:
        super.addFocusables(r3, r4, r5);
        return;
    L5:
        if (r6.onAddFocusables(this, r3, r4, r5) == false) goto L8;
    }

    public void addItemDecoration(@NonNull ItemDecoration r3, int r4) {
        LayoutManager r5 = this.mLayout;
        if (r5 == null) goto L6;
        r5.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
    L6:
        if (this.mItemDecorations.isEmpty() == false) goto L8;
        setWillNotDraw(false);
    L8:
        if (r4 >= 0) goto L10;
        this.mItemDecorations.add(r3);
    L11:
        markItemDecorInsetsDirty();
        requestLayout();
        return;
    L10:
        this.mItemDecorations.add(r4, r3);
        goto L11
    }

    public void addOnChildAttachStateChangeListener(@NonNull OnChildAttachStateChangeListener r3) {
        if (this.mOnChildAttachStateListeners != null) goto L5;
        this.mOnChildAttachStateListeners = new ArrayList();
    L5:
        this.mOnChildAttachStateListeners.add(r3);
    }

    public void addOnItemTouchListener(@NonNull OnItemTouchListener r3) {
        this.mOnItemTouchListeners.add(r3);
    }

    public void addOnScrollListener(@NonNull OnScrollListener r3) {
        if (this.mScrollListeners != null) goto L5;
        this.mScrollListeners = new ArrayList();
    L5:
        this.mScrollListeners.add(r3);
    }

    public void addRecyclerListener(@NonNull RecyclerListener r3) {
        if (r3 == null) goto L4;
        boolean r4 = true;
    L5:
        Preconditions.checkArgument(r4, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(r3);
        return;
    L4:
        r4 = false;
        goto L5
    }

    void animateAppearance(@NonNull ViewHolder r3, @Nullable ItemAnimator.ItemHolderInfo r4, @NonNull ItemAnimator.ItemHolderInfo r5) {
        r3.setIsRecyclable(false);
        if (this.mItemAnimator.animateAppearance(r3, r4, r5) == false) goto L6;
        postAnimationRunner();
        return;
    }

    void animateDisappearance(@NonNull ViewHolder r3, @NonNull ItemAnimator.ItemHolderInfo r4, @Nullable ItemAnimator.ItemHolderInfo r5) {
        addAnimatingView(r3);
        r3.setIsRecyclable(false);
        if (this.mItemAnimator.animateDisappearance(r3, r4, r5) == false) goto L6;
        postAnimationRunner();
        return;
    }

    void assertInLayoutOrScroll(String r3) {
        if (isComputingLayout() == true) goto L9;
        if (r3 != null) goto L8;
        throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + exceptionLabel());
    L8:
        throw new IllegalStateException(r3 + exceptionLabel());
    }

    void assertNotInLayoutOrScroll(String r3) {
        if (isComputingLayout() == false) goto L10;
        if (r3 != null) goto L8;
        throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + exceptionLabel());
    L8:
        throw new IllegalStateException(r3);
    L10:
        if (this.mDispatchScrollCounter <= 0) goto L13;
        Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + exceptionLabel()));
        return;
    }

    boolean canReuseUpdatedViewHolder(ViewHolder r3) {
        ItemAnimator r4 = this.mItemAnimator;
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.canReuseUpdatedViewHolder(r3, r3.getUnmodifiedPayloads()) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof LayoutParams) == true) goto L5;
        return false;
    L5:
        if (this.mLayout.checkLayoutParams((LayoutParams) r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    void clearOldPositions() {
        int r3 = this.mChildHelper.getUnfilteredChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        ViewHolder r5 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r4));
        if (r5.shouldIgnore() == true) goto L7;
        r5.clearOldPosition();
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        this.mRecycler.clearOldPositions();
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<OnChildAttachStateChangeListener> r3 = this.mOnChildAttachStateListeners;
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    public void clearOnScrollListeners() {
        List<OnScrollListener> r3 = this.mScrollListeners;
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r3.canScrollHorizontally() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeHorizontalScrollExtent(this.mState);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r3.canScrollHorizontally() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeHorizontalScrollOffset(this.mState);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r3.canScrollHorizontally() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeHorizontalScrollRange(this.mState);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r3.canScrollVertically() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeVerticalScrollExtent(this.mState);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r3.canScrollVertically() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeVerticalScrollOffset(this.mState);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r3.canScrollVertically() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeVerticalScrollRange(this.mState);
    }

    void considerReleasingGlowsOnScroll(int r3, int r4) {
        EdgeEffect r5 = this.mLeftGlow;
        if (r5 != null) goto L5;
    L8:
        boolean r6 = false;
    L9:
        EdgeEffect r7 = this.mRightGlow;
        if (r7 != null) goto L12;
    L15:
        EdgeEffect r8 = this.mTopGlow;
        if (r8 != null) goto L18;
    L21:
        EdgeEffect r9 = this.mBottomGlow;
        if (r9 != null) goto L24;
    L27:
        if (r6 == false) goto L30;
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L30:
        return;
    L24:
        if (r9.isFinished() == true) goto L27;
        if (r4 >= 0) goto L27;
        this.mBottomGlow.onRelease();
        r6 = r6 | this.mBottomGlow.isFinished();
        goto L27
    L18:
        if (r8.isFinished() == true) goto L21;
        if (r4 <= 0) goto L21;
        this.mTopGlow.onRelease();
        r6 = r6 | this.mTopGlow.isFinished();
        goto L21
    L12:
        if (r7.isFinished() == true) goto L15;
        if (r3 >= 0) goto L15;
        this.mRightGlow.onRelease();
        r6 = r6 | this.mRightGlow.isFinished();
        goto L15
    L5:
        if (r5.isFinished() == true) goto L8;
        if (r3 <= 0) goto L8;
        this.mLeftGlow.onRelease();
        r6 = this.mLeftGlow.isFinished();
        goto L9
    }

    void consumePendingUpdateOperations() {
        if (this.mFirstLayoutComplete == true) goto L5;
    L26:
        TraceCompat.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
        dispatchLayout();
        TraceCompat.endSection();
        return;
    L5:
        if (this.mDataSetHasChangedAfterLayout == true) goto L26;
        if (this.mAdapterHelper.hasPendingUpdates() == true) goto L11;
        return;
    L11:
        if (this.mAdapterHelper.hasAnyUpdateTypes(4) == false) goto L23;
        if (this.mAdapterHelper.hasAnyUpdateTypes(11) == true) goto L23;
        TraceCompat.beginSection(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mAdapterHelper.preProcess();
        if (this.mLayoutWasDefered == false) goto L17;
    L20:
        stopInterceptRequestLayout(true);
        onExitLayoutOrScroll();
        TraceCompat.endSection();
        return;
    L17:
        if (hasUpdatedView() == false) goto L19;
        dispatchLayout();
        goto L20
    L19:
        this.mAdapterHelper.consumePostponedUpdates();
    L23:
        if (this.mAdapterHelper.hasPendingUpdates() == false) goto L28;
        TraceCompat.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
        dispatchLayout();
        TraceCompat.endSection();
        return;
    }

    void defaultOnMeasure(int r3, int r4) {
        setMeasuredDimension(LayoutManager.chooseSize(r3, getPaddingLeft() + getPaddingRight(), ViewCompat.getMinimumWidth(this)), LayoutManager.chooseSize(r4, getPaddingTop() + getPaddingBottom(), ViewCompat.getMinimumHeight(this)));
    }

    void dispatchChildAttached(View r3) {
        ViewHolder r4 = getChildViewHolderInt(r3);
        onChildAttachedToWindow(r3);
        Adapter r5 = this.mAdapter;
        if (r5 == null) goto L6;
        if (r4 == null) goto L6;
        r5.onViewAttachedToWindow(r4);
    L6:
        List<OnChildAttachStateChangeListener> r6 = this.mOnChildAttachStateListeners;
        if (r6 == null) goto L11;
        int r7 = r6.size() - 1;
    L9:
        if (r7 < 0) goto L13;
        this.mOnChildAttachStateListeners.get(r7).onChildViewAttachedToWindow(r3);
        r7 = r7 - 1;
        goto L9
    L13:
        return;
    }

    void dispatchChildDetached(View r3) {
        ViewHolder r4 = getChildViewHolderInt(r3);
        onChildDetachedFromWindow(r3);
        Adapter r5 = this.mAdapter;
        if (r5 == null) goto L6;
        if (r4 == null) goto L6;
        r5.onViewDetachedFromWindow(r4);
    L6:
        List<OnChildAttachStateChangeListener> r6 = this.mOnChildAttachStateListeners;
        if (r6 == null) goto L11;
        int r7 = r6.size() - 1;
    L9:
        if (r7 < 0) goto L13;
        this.mOnChildAttachStateListeners.get(r7).onChildViewDetachedFromWindow(r3);
        r7 = r7 - 1;
        goto L9
    L13:
        return;
    }

    void dispatchLayout() {
        if (this.mAdapter != null) goto L7;
        Log.w(TAG, "No adapter attached; skipping layout");
        return;
    L7:
        if (this.mLayout != null) goto L10;
        Log.e(TAG, "No layout manager attached; skipping layout");
        return;
    L10:
        this.mState.mIsMeasuring = false;
        if (this.mLastAutoMeasureSkippedDueToExact == true) goto L13;
    L17:
        boolean r3 = false;
    L18:
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.mLayoutStep != 1) goto L22;
        dispatchLayoutStep1();
        this.mLayout.setExactMeasureSpecsFrom(this);
        dispatchLayoutStep2();
    L31:
        dispatchLayoutStep3();
        return;
    L22:
        if (this.mAdapterHelper.hasUpdates() == true) goto L30;
        if (r3 == true) goto L30;
        if (this.mLayout.getWidth() != getWidth()) goto L30;
        if (this.mLayout.getHeight() != getHeight()) goto L30;
        this.mLayout.setExactMeasureSpecsFrom(this);
    L30:
        this.mLayout.setExactMeasureSpecsFrom(this);
        dispatchLayoutStep2();
        goto L31
    L13:
        if (this.mLastAutoMeasureNonExactMeasuredWidth == getWidth()) goto L15;
    L16:
        r3 = true;
        goto L18
    L15:
        if (this.mLastAutoMeasureNonExactMeasuredHeight == getHeight()) goto L17;
        goto L16
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float r3, float r4, boolean r5) {
        return getScrollingChildHelper().dispatchNestedFling(r3, r4, r5);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float r3, float r4) {
        return getScrollingChildHelper().dispatchNestedPreFling(r3, r4);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int r3, int r4, int[] r5, int[] r6) {
        return getScrollingChildHelper().dispatchNestedPreScroll(r3, r4, r5, r6);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int r7, int r8, int r9, int r10, int[] r11) {
        return getScrollingChildHelper().dispatchNestedScroll(r7, r8, r9, r10, r11);
    }

    void dispatchOnScrollStateChanged(int r3) {
        LayoutManager r4 = this.mLayout;
        if (r4 == null) goto L5;
        r4.onScrollStateChanged(r3);
    L5:
        onScrollStateChanged(r3);
        OnScrollListener r5 = this.mScrollListener;
        if (r5 == null) goto L8;
        r5.onScrollStateChanged(this, r3);
    L8:
        List<OnScrollListener> r6 = this.mScrollListeners;
        if (r6 == null) goto L13;
        int r7 = r6.size() - 1;
    L11:
        if (r7 < 0) goto L15;
        this.mScrollListeners.get(r7).onScrollStateChanged(this, r3);
        r7 = r7 - 1;
        goto L11
    L15:
        return;
    }

    void dispatchOnScrolled(int r5, int r6) {
        this.mDispatchScrollCounter++;
        int r3 = getScrollX();
        int r4 = getScrollY();
        onScrollChanged(r3, r4, r3 - r5, r4 - r6);
        onScrolled(r5, r6);
        OnScrollListener r7 = this.mScrollListener;
        if (r7 == null) goto L5;
        r7.onScrolled(this, r5, r6);
    L5:
        List<OnScrollListener> r8 = this.mScrollListeners;
        if (r8 == null) goto L10;
        int r9 = r8.size() - 1;
    L8:
        if (r9 < 0) goto L10;
        this.mScrollListeners.get(r9).onScrolled(this, r5, r6);
        r9 = r9 - 1;
    L10:
        this.mDispatchScrollCounter--;
    }

    void dispatchPendingImportantForAccessibilityChanges() {
        int r3 = this.mPendingAccessibilityImportanceChange.size() - 1;
    L3:
        if (r3 < 0) goto L13;
        ViewHolder r4 = this.mPendingAccessibilityImportanceChange.get(r3);
        if (r4.itemView.getParent() != this) goto L12;
        if (r4.shouldIgnore() == true) goto L12;
        int r5 = r4.mPendingAccessibilityState;
        if (r5 == (-1)) goto L12;
        ViewCompat.setImportantForAccessibility(r4.itemView, r5);
        r4.mPendingAccessibilityState = -1;
    L12:
        r3 = r3 - 1;
        goto L3
    L13:
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r3) {
        onPopulateAccessibilityEvent(r3);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> r3) {
        dispatchThawSelfOnly(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> r3) {
        dispatchFreezeSelfOnly(r3);
    }

    @Override // android.view.View
    public void draw(Canvas r8) {
        super.draw(r8);
        int r3 = this.mItemDecorations.size();
        boolean r4 = false;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        this.mItemDecorations.get(r5).onDrawOver(r8, this, this.mState);
        r5 = r5 + 1;
        goto L3
    L5:
        EdgeEffect r6 = this.mLeftGlow;
        boolean r7 = true;
        if (r6 != null) goto L8;
    L20:
        boolean r9 = false;
    L21:
        EdgeEffect r10 = this.mTopGlow;
        if (r10 != null) goto L24;
    L35:
        EdgeEffect r11 = this.mRightGlow;
        if (r11 != null) goto L38;
    L50:
        EdgeEffect r12 = this.mBottomGlow;
        if (r12 != null) goto L53;
    L64:
        if (r9 == false) goto L66;
    L72:
        r7 = r9;
    L73:
        if (r7 == false) goto L77;
        ViewCompat.postInvalidateOnAnimation(this);
        return;
    L77:
        return;
    L66:
        if (this.mItemAnimator == null) goto L72;
        if (this.mItemDecorations.size() <= 0) goto L72;
        if (this.mItemAnimator.isRunning() == false) goto L72;
    L53:
        if (r12.isFinished() == true) goto L64;
        int r13 = r8.save();
        r8.rotate(180.0f);
        if (this.mClipToPadding == false) goto L57;
        r8.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
    L58:
        EdgeEffect r14 = this.mBottomGlow;
        if (r14 != null) goto L61;
    L63:
        r9 = r9 | r4;
        r8.restoreToCount(r13);
        goto L64
    L61:
        if (r14.draw(r8) == false) goto L63;
        r4 = true;
        goto L63
    L57:
        r8.translate(-getWidth(), -getHeight());
        goto L58
    L38:
        if (r11.isFinished() == true) goto L50;
        int r15 = r8.save();
        int r16 = getWidth();
        if (this.mClipToPadding == false) goto L42;
        int r17 = getPaddingTop();
    L43:
        r8.rotate(90.0f);
        r8.translate(r17, -r16);
        EdgeEffect r18 = this.mRightGlow;
        if (r18 != null) goto L46;
    L48:
        boolean r19 = false;
    L49:
        r9 = r9 | r19;
        r8.restoreToCount(r15);
        goto L50
    L46:
        if (r18.draw(r8) == false) goto L48;
        r19 = true;
        goto L49
    L42:
        r17 = 0;
        goto L43
    L24:
        if (r10.isFinished() == true) goto L35;
        int r20 = r8.save();
        if (this.mClipToPadding == false) goto L28;
        r8.translate(getPaddingLeft(), getPaddingTop());
    L28:
        EdgeEffect r21 = this.mTopGlow;
        if (r21 != null) goto L31;
    L33:
        boolean r22 = false;
    L34:
        r9 = r9 | r22;
        r8.restoreToCount(r20);
        goto L35
    L31:
        if (r21.draw(r8) == false) goto L33;
        r22 = true;
        goto L34
    L8:
        if (r6.isFinished() == true) goto L20;
        int r23 = r8.save();
        if (this.mClipToPadding == false) goto L12;
        int r24 = getPaddingBottom();
    L13:
        r8.rotate(270.0f);
        r8.translate((-getHeight()) + r24, 0.0f);
        EdgeEffect r25 = this.mLeftGlow;
        if (r25 != null) goto L16;
    L18:
        r9 = false;
    L19:
        r8.restoreToCount(r23);
        goto L21
    L16:
        if (r25.draw(r8) == false) goto L18;
        r9 = true;
        goto L19
    L12:
        r24 = 0;
        goto L13
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas r3, View r4, long r5) {
        return super.drawChild(r3, r4, r5);
    }

    void ensureBottomGlow() {
        if (this.mBottomGlow == null) goto L5;
        return;
    L5:
        EdgeEffect r3 = this.mEdgeEffectFactory.createEdgeEffect(this, 3);
        this.mBottomGlow = r3;
        if (this.mClipToPadding == false) goto L9;
        r3.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        return;
    L9:
        r3.setSize(getMeasuredWidth(), getMeasuredHeight());
    }

    void ensureLeftGlow() {
        if (this.mLeftGlow == null) goto L5;
        return;
    L5:
        EdgeEffect r3 = this.mEdgeEffectFactory.createEdgeEffect(this, 0);
        this.mLeftGlow = r3;
        if (this.mClipToPadding == false) goto L9;
        r3.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        return;
    L9:
        r3.setSize(getMeasuredHeight(), getMeasuredWidth());
    }

    void ensureRightGlow() {
        if (this.mRightGlow == null) goto L5;
        return;
    L5:
        EdgeEffect r3 = this.mEdgeEffectFactory.createEdgeEffect(this, 2);
        this.mRightGlow = r3;
        if (this.mClipToPadding == false) goto L9;
        r3.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        return;
    L9:
        r3.setSize(getMeasuredHeight(), getMeasuredWidth());
    }

    void ensureTopGlow() {
        if (this.mTopGlow == null) goto L5;
        return;
    L5:
        EdgeEffect r3 = this.mEdgeEffectFactory.createEdgeEffect(this, 1);
        this.mTopGlow = r3;
        if (this.mClipToPadding == false) goto L9;
        r3.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        return;
    L9:
        r3.setSize(getMeasuredWidth(), getMeasuredHeight());
    }

    String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    final void fillRemainingScrollValues(State r4) {
        if (getScrollState() != 2) goto L6;
        OverScroller r3 = this.mViewFlinger.mOverScroller;
        r4.mRemainingScrollHorizontal = r3.getFinalX() - r3.getCurrX();
        r4.mRemainingScrollVertical = r3.getFinalY() - r3.getCurrY();
        return;
    L6:
        r4.mRemainingScrollHorizontal = 0;
        r4.mRemainingScrollVertical = 0;
    }

    @Nullable
    public View findChildViewUnder(float r6, float r7) {
        int r3 = this.mChildHelper.getChildCount() - 1;
    L3:
        if (r3 < 0) goto L14;
        View r4 = this.mChildHelper.getChildAt(r3);
        float r5 = r4.getTranslationX();
        float r8 = r4.getTranslationY();
        if (r6 < (r4.getLeft() + r5)) goto L13;
        if (r6 > (r4.getRight() + r5)) goto L13;
        if (r7 < (r4.getTop() + r8)) goto L13;
        if (r7 > (r4.getBottom() + r8)) goto L13;
        return r4;
    L13:
        r3 = r3 - 1;
        goto L3
    L14:
        return null;
    }

    @Nullable
    public View findContainingItemView(@NonNull View r3) {
        ViewParent r4 = r3.getParent();
    L3:
        if (r4 == null) goto L8;
        if (r4 == this) goto L8;
        if ((r4 instanceof View) == false) goto L8;
        r3 = r4;
        r4 = r3.getParent();
    L8:
        if (r4 != this) goto L10;
        return r3;
    L10:
        return null;
    }

    @Nullable
    public ViewHolder findContainingViewHolder(@NonNull View r3) {
        View r4 = findContainingItemView(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return getChildViewHolder(r4);
    }

    @Nullable
    public ViewHolder findViewHolderForAdapterPosition(int r6) {
        ViewHolder r3 = null;
        if (this.mDataSetHasChangedAfterLayout == false) goto L5;
        return null;
    L5:
        int r4 = this.mChildHelper.getUnfilteredChildCount();
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L18;
        ViewHolder r7 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r5));
        if (r7 == null) goto L17;
        if (r7.isRemoved() == true) goto L17;
        if (getAdapterPositionInRecyclerView(r7) != r6) goto L17;
        if (this.mChildHelper.isHidden(r7.itemView) == false) goto L16;
        r3 = r7;
        goto L17
    L16:
        return r7;
    L17:
        r5 = r5 + 1;
        goto L6
    L18:
        return r3;
    }

    public ViewHolder findViewHolderForItemId(long r7) {
        Adapter r3 = this.mAdapter;
        ViewHolder r4 = null;
        if (r3 != null) goto L5;
    L20:
        return r4;
    L5:
        if (r3.hasStableIds() == false) goto L20;
        int r5 = this.mChildHelper.getUnfilteredChildCount();
        int r6 = 0;
    L8:
        if (r6 >= r5) goto L20;
        ViewHolder r8 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r6));
        if (r8 == null) goto L19;
        if (r8.isRemoved() == true) goto L19;
        if (r8.getItemId() != r7) goto L19;
        if (this.mChildHelper.isHidden(r8.itemView) == false) goto L18;
        r4 = r8;
        goto L19
    L18:
        return r8;
    L19:
        r6 = r6 + 1;
        goto L8
    }

    @Nullable
    public ViewHolder findViewHolderForLayoutPosition(int r3) {
        return findViewHolderForPosition(r3, false);
    }

    @Nullable
    @Deprecated
    public ViewHolder findViewHolderForPosition(int r3) {
        return findViewHolderForPosition(r3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean fling(int r8, int r9) {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L7;
        Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return false;
    L7:
        if (this.mLayoutSuppressed == false) goto L9;
        return false;
    L9:
        int r4 = r3.canScrollHorizontally();
        boolean r5 = this.mLayout.canScrollVertically();
        if (r4 != 0) goto L12;
    L13:
        r8 = 0;
    L14:
        if (r5 == true) goto L16;
    L17:
        r9 = 0;
    L18:
        if (r8 != 0) goto L21;
        if (r9 != 0) goto L21;
        return false;
    L21:
        float r6 = r8;
        float r7 = r9;
        if (dispatchNestedPreFling(r6, r7) == false) goto L24;
    L39:
        return false;
    L24:
        if (r4 != 0) goto L28;
        if (r5 == true) goto L28;
        boolean r10 = false;
    L29:
        dispatchNestedFling(r6, r7, r10);
        OnFlingListener r11 = this.mOnFlingListener;
        if (r11 != null) goto L32;
    L34:
        if (r10 == false) goto L39;
        if (r5 == false) goto L37;
        r4 = (r4 == true ? 1 : 0) | 2;
    L37:
        startNestedScroll(r4, 1);
        int r12 = this.mMaxFlingVelocity;
        int r13 = Math.max(-r12, Math.min(r8, r12));
        int r14 = this.mMaxFlingVelocity;
        this.mViewFlinger.fling(r13, Math.max(-r14, Math.min(r9, r14)));
        return true;
    L32:
        if (r11.onFling(r8, r9) == false) goto L34;
        return true;
    L28:
        r10 = true;
        goto L29
    L16:
        if (Math.abs(r9) >= this.mMinFlingVelocity) goto L18;
    L12:
        if (Math.abs(r8) >= this.mMinFlingVelocity) goto L14;
        goto L13
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View r9, int r10) {
        View r3 = this.mLayout.onInterceptFocusSearch(r9, r10);
        if (r3 == null) goto L5;
        return r3;
    L5:
        boolean r4 = true;
        if (this.mAdapter != null) goto L8;
    L14:
        boolean r5 = false;
    L15:
        FocusFinder r6 = FocusFinder.getInstance();
        if (r5 == true) goto L18;
    L61:
        View r7 = r6.findNextFocus(this, r9, r10);
        if (r7 != null) goto L68;
        if (r5 == false) goto L68;
        consumePendingUpdateOperations();
        if (findContainingItemView(r9) != null) goto L67;
        return null;
    L67:
        startInterceptRequestLayout();
        View r8 = this.mLayout.onFocusSearchFailed(r9, r10, this.mRecycler, this.mState);
        stopInterceptRequestLayout(false);
    L69:
        if (r8 == null) goto L79;
        if (r8.hasFocusable() == true) goto L79;
        if (getFocusedChild() == null) goto L75;
        requestChildOnScreen(r8, null);
        return r9;
    L75:
        return super.focusSearch(r9, r10);
    L79:
        if (isPreferredNextFocus(r9, r8, r10) == false) goto L82;
        return r8;
    L82:
        return super.focusSearch(r9, r10);
    L68:
        r8 = r7;
        goto L69
    L18:
        if (r10 == 2) goto L21;
        if (r10 != 1) goto L61;
    L21:
        if (this.mLayout.canScrollVertically() == false) goto L32;
        if (r10 != 2) goto L24;
        int r11 = 130;
    L26:
        if (r6.findNextFocus(this, r9, r11) != null) goto L28;
        boolean r12 = true;
    L30:
        if (FORCE_ABS_FOCUS_SEARCH_DIRECTION == false) goto L33;
        r10 = r11;
    L33:
        if (r12 == false) goto L35;
    L55:
        if (r12 == false) goto L60;
        consumePendingUpdateOperations();
        if (findContainingItemView(r9) != null) goto L59;
        return null;
    L59:
        startInterceptRequestLayout();
        this.mLayout.onFocusSearchFailed(r9, r10, this.mRecycler, this.mState);
        stopInterceptRequestLayout(false);
    L60:
        r8 = r6.findNextFocus(this, r9, r10);
        goto L69
    L35:
        if (this.mLayout.canScrollHorizontally() == false) goto L55;
        if (this.mLayout.getLayoutDirection() != 1) goto L39;
        boolean r13 = true;
    L40:
        if (r10 != 2) goto L42;
        boolean r14 = true;
    L44:
        if ((r13 ^ r14) == false) goto L46;
        int r15 = 66;
    L48:
        if (r6.findNextFocus(this, r9, r15) == null) goto L52;
        r4 = false;
    L52:
        if (FORCE_ABS_FOCUS_SEARCH_DIRECTION == false) goto L54;
        r10 = r15;
    L54:
        r12 = r4;
        goto L55
    L46:
        r15 = 17;
        goto L48
    L42:
        r14 = false;
        goto L44
    L39:
        r13 = false;
        goto L40
    L28:
        r12 = false;
        goto L30
    L24:
        r11 = 33;
        goto L26
    L32:
        r12 = false;
        goto L33
    L8:
        if (this.mLayout == null) goto L14;
        if (isComputingLayout() == true) goto L14;
        if (this.mLayoutSuppressed == true) goto L14;
        r5 = true;
        goto L15
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager r3 = this.mLayout;
        if (r3 == null) goto L7;
        return r3.generateDefaultLayoutParams();
    L7:
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        LayoutManager r4 = this.mLayout;
        if (r4 == null) goto L7;
        return r4.generateLayoutParams(getContext(), r3);
    L7:
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @Nullable
    public Adapter getAdapter() {
        return this.mAdapter;
    }

    int getAdapterPositionInRecyclerView(ViewHolder r3) {
        if (r3.hasAnyOfTheFlags(524) == false) goto L5;
        return -1;
    L5:
        if (r3.isBound() == true) goto L8;
        return -1;
    L8:
        return this.mAdapterHelper.applyPendingUpdatesToPosition(r3.mPosition);
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager r3 = this.mLayout;
        if (r3 == null) goto L7;
        return r3.getBaseline();
    L7:
        return super.getBaseline();
    }

    long getChangedHolderKey(ViewHolder r3) {
        if (this.mAdapter.hasStableIds() == false) goto L7;
        return r3.getItemId();
    L7:
        return r3.mPosition;
    }

    public int getChildAdapterPosition(@NonNull View r3) {
        ViewHolder r4 = getChildViewHolderInt(r3);
        if (r4 != null) goto L5;
        return -1;
    L5:
        return r4.getAbsoluteAdapterPosition();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int r3, int r4) {
        ChildDrawingOrderCallback r5 = this.mChildDrawingOrderCallback;
        if (r5 != null) goto L7;
        return super.getChildDrawingOrder(r3, r4);
    L7:
        return r5.onGetChildDrawingOrder(r3, r4);
    }

    public long getChildItemId(@NonNull View r4) {
        Adapter r3 = this.mAdapter;
        if (r3 != null) goto L5;
    L11:
        return -1;
    L5:
        if (r3.hasStableIds() == false) goto L11;
        ViewHolder r5 = getChildViewHolderInt(r4);
        if (r5 == null) goto L11;
        return r5.getItemId();
    }

    public int getChildLayoutPosition(@NonNull View r3) {
        ViewHolder r4 = getChildViewHolderInt(r3);
        if (r4 != null) goto L5;
        return -1;
    L5:
        return r4.getLayoutPosition();
    }

    @Deprecated
    public int getChildPosition(@NonNull View r3) {
        return getChildAdapterPosition(r3);
    }

    public ViewHolder getChildViewHolder(@NonNull View r4) {
        ViewParent r3 = r4.getParent();
        if (r3 == null) goto L9;
        if (r3 == this) goto L9;
        throw new IllegalArgumentException("View " + r4 + " is not a direct child of " + this);
    L9:
        return getChildViewHolderInt(r4);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    @Nullable
    public RecyclerViewAccessibilityDelegate getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(@NonNull View r3, @NonNull Rect r4) {
        getDecoratedBoundsWithMarginsInt(r3, r4);
    }

    @NonNull
    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    @Nullable
    public ItemAnimator getItemAnimator() {
        return this.mItemAnimator;
    }

    Rect getItemDecorInsetsForChild(View r9) {
        LayoutParams r3 = (LayoutParams) r9.getLayoutParams();
        if (r3.mInsetsDirty == true) goto L7;
        return r3.mDecorInsets;
    L7:
        if (this.mState.isPreLayout() == true) goto L9;
    L14:
        Rect r4 = r3.mDecorInsets;
        r4.set(0, 0, 0, 0);
        int r5 = this.mItemDecorations.size();
        int r6 = 0;
    L15:
        if (r6 >= r5) goto L17;
        this.mTempRect.set(0, 0, 0, 0);
        this.mItemDecorations.get(r6).getItemOffsets(this.mTempRect, r9, this, this.mState);
        int r7 = r4.left;
        Rect r8 = this.mTempRect;
        r4.left = r7 + r8.left;
        r4.top += r8.top;
        r4.right += r8.right;
        r4.bottom += r8.bottom;
        r6 = r6 + 1;
        goto L15
    L17:
        r3.mInsetsDirty = false;
        return r4;
    L9:
        if (r3.isItemChanged() == true) goto L13;
        if (r3.isViewInvalid() == false) goto L14;
    L13:
        return r3.mDecorInsets;
    }

    @NonNull
    public ItemDecoration getItemDecorationAt(int r4) {
        int r3 = getItemDecorationCount();
        if (r4 < 0) goto L8;
        if (r4 >= r3) goto L8;
        return this.mItemDecorations.get(r4);
    L8:
        throw new IndexOutOfBoundsException(r4 + " is an invalid index for size " + r3);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    @Nullable
    public LayoutManager getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK == true) goto L5;
        return 0;
    L5:
        return System.nanoTime();
    }

    @Nullable
    public OnFlingListener getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    @NonNull
    public RecycledViewPool getRecycledViewPool() {
        return this.mRecycler.getRecycledViewPool();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().hasNestedScrollingParent();
    }

    public boolean hasPendingAdapterUpdates() {
        if (this.mFirstLayoutComplete == true) goto L5;
        return true;
    L5:
        if (this.mDataSetHasChangedAfterLayout == false) goto L7;
        return true;
    L7:
        if (this.mAdapterHelper.hasPendingUpdates() == true) goto L14;
        return false;
    L14:
        return true;
    }

    void initAdapterManager() {
        this.mAdapterHelper = new AdapterHelper(new AnonymousClass6(this));
    }

    @VisibleForTesting
    void initFastScroller(StateListDrawable r11, Drawable r12, StateListDrawable r13, Drawable r14) {
        if (r11 == null) goto L9;
        if (r12 == null) goto L9;
        if (r13 == null) goto L9;
        if (r14 == null) goto L9;
        Resources r3 = getContext().getResources();
        new FastScroller(this, r11, r12, r13, r14, r3.getDimensionPixelSize(R.dimen.fastscroll_default_thickness), r3.getDimensionPixelSize(R.dimen.fastscroll_minimum_range), r3.getDimensionPixelOffset(R.dimen.fastscroll_margin));
        return;
    L9:
        throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + exceptionLabel());
    }

    void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() != 0) goto L5;
        return;
    L5:
        LayoutManager r3 = this.mLayout;
        if (r3 == null) goto L8;
        r3.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
    L8:
        markItemDecorInsetsDirty();
        requestLayout();
    }

    boolean isAccessibilityEnabled() {
        AccessibilityManager r3 = this.mAccessibilityManager;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isEnabled() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isAnimating() {
        ItemAnimator r3 = this.mItemAnimator;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isRunning() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        if (this.mLayoutOrScrollCounter <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().isNestedScrollingEnabled();
    }

    void jumpToPositionForSmoothScroller(int r3) {
        if (this.mLayout != null) goto L5;
        return;
    L5:
        setScrollState(2);
        this.mLayout.scrollToPosition(r3);
        awakenScrollBars();
    }

    void markItemDecorInsetsDirty() {
        int r3 = this.mChildHelper.getUnfilteredChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        ((LayoutParams) this.mChildHelper.getUnfilteredChildAt(r4).getLayoutParams()).mInsetsDirty = true;
        r4 = r4 + 1;
        goto L3
    L5:
        this.mRecycler.markItemDecorInsetsDirty();
    }

    void markKnownViewsInvalid() {
        int r3 = this.mChildHelper.getUnfilteredChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L10;
        ViewHolder r5 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r4));
        if (r5 == null) goto L9;
        if (r5.shouldIgnore() == true) goto L9;
        r5.addFlags(6);
    L9:
        r4 = r4 + 1;
        goto L3
    L10:
        markItemDecorInsetsDirty();
        this.mRecycler.markKnownViewsInvalid();
    }

    public void nestedScrollBy(int r3, int r4) {
        nestedScrollByInternal(r3, r4, null, 1);
    }

    public void offsetChildrenHorizontal(@Px int r4) {
        int r3 = this.mChildHelper.getChildCount();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        this.mChildHelper.getChildAt(r5).offsetLeftAndRight(r4);
        r5 = r5 + 1;
        goto L3
    }

    public void offsetChildrenVertical(@Px int r4) {
        int r3 = this.mChildHelper.getChildCount();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        this.mChildHelper.getChildAt(r5).offsetTopAndBottom(r4);
        r5 = r5 + 1;
        goto L3
    }

    void offsetPositionRecordsForInsert(int r6, int r7) {
        int r3 = this.mChildHelper.getUnfilteredChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        ViewHolder r5 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r4));
        if (r5 == null) goto L11;
        if (r5.shouldIgnore() == true) goto L11;
        if (r5.mPosition < r6) goto L11;
        r5.offsetPosition(r7, false);
        this.mState.mStructureChanged = true;
    L11:
        r4 = r4 + 1;
        goto L3
    L12:
        this.mRecycler.offsetPositionRecordsForInsert(r6, r7);
        requestLayout();
    }

    void offsetPositionRecordsForMove(int r10, int r11) {
        int r3 = this.mChildHelper.getUnfilteredChildCount();
        if (r10 >= r11) goto L5;
        int r4 = -1;
        int r5 = r10;
        int r6 = r11;
    L6:
        int r7 = 0;
    L7:
        if (r7 >= r3) goto L19;
        ViewHolder r8 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r7));
        if (r8 == null) goto L18;
        int r9 = r8.mPosition;
        if (r9 < r5) goto L18;
        if (r9 > r6) goto L18;
        if (r9 != r10) goto L16;
        r8.offsetPosition(r11 - r10, false);
    L17:
        this.mState.mStructureChanged = true;
        goto L18
    L16:
        r8.offsetPosition(r4, false);
    L18:
        r7 = r7 + 1;
        goto L7
    L19:
        this.mRecycler.offsetPositionRecordsForMove(r10, r11);
        requestLayout();
        return;
    L5:
        r6 = r10;
        r5 = r11;
        r4 = 1;
        goto L6
    }

    void offsetPositionRecordsForRemove(int r8, int r9, boolean r10) {
        int r3 = r8 + r9;
        int r4 = this.mChildHelper.getUnfilteredChildCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L14;
        ViewHolder r6 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r5));
        if (r6 == null) goto L13;
        if (r6.shouldIgnore() == true) goto L13;
        int r7 = r6.mPosition;
        if (r7 < r3) goto L11;
        r6.offsetPosition(-r9, r10);
        this.mState.mStructureChanged = true;
        goto L13
    L11:
        if (r7 < r8) goto L13;
        r6.flagRemovedAndOffsetPosition(r8 - 1, -r9, r10);
        this.mState.mStructureChanged = true;
    L13:
        r5 = r5 + 1;
        goto L3
    L14:
        this.mRecycler.offsetPositionRecordsForRemove(r8, r9, r10);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        boolean r3 = true;
        this.mIsAttached = true;
        if (this.mFirstLayoutComplete == true) goto L5;
    L7:
        r3 = false;
    L8:
        this.mFirstLayoutComplete = r3;
        LayoutManager r4 = this.mLayout;
        if (r4 == null) goto L11;
        r4.dispatchAttachedToWindow(this);
    L11:
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK == false) goto L25;
        ThreadLocal<GapWorker> r5 = GapWorker.sGapWorker;
        GapWorker r6 = r5.get();
        this.mGapWorker = r6;
        if (r6 != null) goto L23;
        this.mGapWorker = new GapWorker();
        Display r7 = ViewCompat.getDisplay(this);
        if (isInEditMode() == true) goto L21;
        if (r7 == null) goto L21;
        float r8 = r7.getRefreshRate();
        if (r8 < 30.0f) goto L21;
    L22:
        GapWorker r9 = this.mGapWorker;
        r9.mFrameIntervalNs = (long) (1.0E9f / r8);
        r5.set(r9);
    L21:
        r8 = 60.0f;
    L23:
        this.mGapWorker.add(this);
        return;
    L25:
        return;
    L5:
        if (isLayoutRequested() == true) goto L7;
        goto L7
    }

    public void onChildAttachedToWindow(@NonNull View r3) {
    }

    public void onChildDetachedFromWindow(@NonNull View r3) {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ItemAnimator r3 = this.mItemAnimator;
        if (r3 == null) goto L5;
        r3.endAnimations();
    L5:
        stopScroll();
        this.mIsAttached = false;
        LayoutManager r4 = this.mLayout;
        if (r4 == null) goto L8;
        r4.dispatchDetachedFromWindow(this, this.mRecycler);
    L8:
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.onDetach();
        if (ALLOW_THREAD_GAP_WORK == false) goto L14;
        GapWorker r5 = this.mGapWorker;
        if (r5 == null) goto L15;
        r5.remove(this);
        this.mGapWorker = null;
        return;
    L15:
        return;
    }

    @Override // android.view.View
    public void onDraw(Canvas r5) {
        super.onDraw(r5);
        int r3 = this.mItemDecorations.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        this.mItemDecorations.get(r4).onDraw(r5, this, this.mState);
        r4 = r4 + 1;
        goto L3
    }

    void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent r6) {
        if (this.mLayout != null) goto L6;
        return false;
    L6:
        if (this.mLayoutSuppressed == false) goto L9;
        return false;
    L9:
        if (r6.getAction() == 8) goto L11;
    L34:
        return false;
    L11:
        if ((r6.getSource() & 2) == 0) goto L21;
        if (this.mLayout.canScrollVertically() == false) goto L15;
        float r3 = -r6.getAxisValue(9);
    L17:
        if (this.mLayout.canScrollHorizontally() == false) goto L19;
        float r4 = r6.getAxisValue(10);
    L30:
        if (r3 == 0.0f) goto L32;
    L33:
        nestedScrollByInternal((int) (r4 * this.mScaledHorizontalScrollFactor), (int) (r3 * this.mScaledVerticalScrollFactor), r6, 1);
        goto L34
    L32:
        if (r4 == 0.0f) goto L34;
    L19:
        r4 = 0.0f;
        goto L30
    L15:
        r3 = 0.0f;
        goto L17
    L21:
        if ((r6.getSource() & 4194304) == 0) goto L28;
        float r5 = r6.getAxisValue(26);
        if (this.mLayout.canScrollVertically() == false) goto L26;
        r3 = -r5;
        goto L19
    L26:
        if (this.mLayout.canScrollHorizontally() == false) goto L28;
        r4 = r5;
        r3 = 0.0f;
    L28:
        r3 = 0.0f;
        r4 = 0.0f;
        goto L30
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r9) {
        if (this.mLayoutSuppressed == false) goto L5;
        return false;
    L5:
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(r9) == false) goto L9;
        cancelScroll();
        return true;
    L9:
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L12;
        return false;
    L12:
        boolean r4 = r3.canScrollHorizontally();
        boolean r5 = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker != null) goto L15;
        this.mVelocityTracker = VelocityTracker.obtain();
    L15:
        this.mVelocityTracker.addMovement(r9);
        int r6 = r9.getActionMasked();
        int r7 = r9.getActionIndex();
        if (r6 == 0) goto L49;
        if (r6 == 1) goto L47;
        if (r6 != 2) goto L20;
        int r8 = r9.findPointerIndex(this.mScrollPointerId);
        if (r8 >= 0) goto L33;
        Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
        return false;
    L33:
        int r10 = (int) (r9.getX(r8) + 0.5f);
        int r11 = (int) (r9.getY(r8) + 0.5f);
        if (this.mScrollState == 1) goto L59;
        int r12 = r10 - this.mInitialTouchX;
        int r13 = r11 - this.mInitialTouchY;
        if (r4 == true) goto L38;
    L40:
        boolean r14 = false;
    L41:
        if (r5 == true) goto L43;
    L45:
        if (r14 == false) goto L59;
        setScrollState(1);
        goto L59
    L43:
        if (Math.abs(r13) <= this.mTouchSlop) goto L45;
        this.mLastTouchY = r11;
        r14 = true;
        goto L45
    L38:
        if (Math.abs(r12) <= this.mTouchSlop) goto L40;
        this.mLastTouchX = r10;
        r14 = true;
    L59:
        if (this.mScrollState != 1) goto L61;
        return true;
    L61:
        return false;
    L20:
        if (r6 != 3) goto L22;
        cancelScroll();
        goto L59
    L22:
        if (r6 != 5) goto L24;
        this.mScrollPointerId = r9.getPointerId(r7);
        int r15 = (int) (r9.getX(r7) + 0.5f);
        this.mLastTouchX = r15;
        this.mInitialTouchX = r15;
        int r16 = (int) (r9.getY(r7) + 0.5f);
        this.mLastTouchY = r16;
        this.mInitialTouchY = r16;
        goto L59
    L24:
        if (r6 != 6) goto L59;
        onPointerUp(r9);
        goto L59
    L47:
        this.mVelocityTracker.clear();
        stopNestedScroll(0);
        goto L59
    L49:
        if (this.mIgnoreMotionEventTillDown == false) goto L51;
        this.mIgnoreMotionEventTillDown = false;
    L51:
        this.mScrollPointerId = r9.getPointerId(0);
        int r17 = (int) (r9.getX() + 0.5f);
        this.mLastTouchX = r17;
        this.mInitialTouchX = r17;
        int r18 = (int) (r9.getY() + 0.5f);
        this.mLastTouchY = r18;
        this.mInitialTouchY = r18;
        if (this.mScrollState != 2) goto L54;
        getParent().requestDisallowInterceptTouchEvent(true);
        setScrollState(1);
        stopNestedScroll(1);
    L54:
        int[] r19 = this.mNestedOffsets;
        r19[1] = 0;
        r19[0] = 0;
        int r20 = r4;
        if (r5 == false) goto L57;
        r20 = (r4 ? 1 : 0) | 2;
    L57:
        startNestedScroll(r20, 0);
        goto L59
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        TraceCompat.beginSection(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        TraceCompat.endSection();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    protected void onMeasure(int r8, int r9) {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L6;
        defaultOnMeasure(r8, r9);
        return;
    L6:
        boolean r4 = false;
        if (r3.isAutoMeasureEnabled() == false) goto L26;
        int r5 = View.MeasureSpec.getMode(r8);
        int r6 = View.MeasureSpec.getMode(r9);
        this.mLayout.onMeasure(this.mRecycler, this.mState, r8, r9);
        if (r5 != 1073741824) goto L12;
        if (r6 != 1073741824) goto L12;
        r4 = true;
    L12:
        this.mLastAutoMeasureSkippedDueToExact = r4;
        if (r4 == false) goto L15;
        return;
    L15:
        if (this.mAdapter != null) goto L18;
        return;
    L18:
        if (this.mState.mLayoutStep != 1) goto L20;
        dispatchLayoutStep1();
    L20:
        this.mLayout.setMeasureSpecs(r8, r9);
        this.mState.mIsMeasuring = true;
        dispatchLayoutStep2();
        this.mLayout.setMeasuredDimensionFromChildren(r8, r9);
        if (this.mLayout.shouldMeasureTwice() == false) goto L23;
        this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        this.mState.mIsMeasuring = true;
        dispatchLayoutStep2();
        this.mLayout.setMeasuredDimensionFromChildren(r8, r9);
    L23:
        this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
        this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
        return;
    L26:
        if (this.mHasFixedSize == false) goto L30;
        this.mLayout.onMeasure(this.mRecycler, this.mState, r8, r9);
        return;
    L30:
        if (this.mAdapterUpdateDuringMeasure == false) goto L37;
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        onExitLayoutOrScroll();
        State r7 = this.mState;
        if (r7.mRunPredictiveAnimations == false) goto L34;
        r7.mInPreLayout = true;
    L35:
        this.mAdapterUpdateDuringMeasure = false;
        stopInterceptRequestLayout(false);
    L40:
        Adapter r10 = this.mAdapter;
        if (r10 == null) goto L43;
        this.mState.mItemCount = r10.getItemCount();
    L44:
        startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, r8, r9);
        stopInterceptRequestLayout(false);
        this.mState.mInPreLayout = false;
        return;
    L43:
        this.mState.mItemCount = 0;
        goto L44
    L34:
        this.mAdapterHelper.consumeUpdatesInOnePass();
        this.mState.mInPreLayout = false;
        goto L35
    L37:
        if (this.mState.mRunPredictiveAnimations == false) goto L40;
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int r3, Rect r4) {
        if (isComputingLayout() == false) goto L7;
        return false;
    L7:
        return super.onRequestFocusInDescendants(r3, r4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        SavedState r4 = (SavedState) r3;
        this.mPendingSavedState = r4;
        super.onRestoreInstanceState(r4.getSuperState());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        SavedState r4 = this.mPendingSavedState;
        if (r4 == null) goto L6;
        r3.copyFrom(r4);
        return r3;
    L6:
        LayoutManager r5 = this.mLayout;
        if (r5 == null) goto L10;
        r3.mLayoutState = r5.onSaveInstanceState();
        return r3;
    L10:
        r3.mLayoutState = null;
        return r3;
    }

    public void onScrollStateChanged(int r3) {
    }

    public void onScrolled(@Px int r3, @Px int r4) {
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        if (r3 != r5) goto L7;
        if (r4 != r6) goto L7;
        return;
    L7:
        invalidateGlows();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r17) {
        if (this.mLayoutSuppressed == false) goto L5;
    L105:
        return false;
    L5:
        if (this.mIgnoreMotionEventTillDown == true) goto L105;
        if (dispatchToOnItemTouchListeners(r17) == false) goto L11;
        cancelScroll();
        return true;
    L11:
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L14;
        return false;
    L14:
        boolean r9 = r3.canScrollHorizontally();
        boolean r10 = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker != null) goto L17;
        this.mVelocityTracker = VelocityTracker.obtain();
    L17:
        int r4 = r17.getActionMasked();
        int r5 = r17.getActionIndex();
        if (r4 != 0) goto L20;
        int[] r6 = this.mNestedOffsets;
        r6[1] = 0;
        r6[0] = 0;
    L20:
        MotionEvent r11 = MotionEvent.obtain(r17);
        int[] r7 = this.mNestedOffsets;
        r11.offsetLocation(r7[0], r7[1]);
        if (r4 == 0) goto L98;
        if (r4 != 1) goto L24;
        this.mVelocityTracker.addMovement(r11);
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
        if (r9 == false) goto L86;
        float r8 = -this.mVelocityTracker.getXVelocity(this.mScrollPointerId);
    L87:
        if (r10 == false) goto L89;
        float r12 = -this.mVelocityTracker.getYVelocity(this.mScrollPointerId);
    L91:
        if (r8 != 0.0f) goto L95;
        if (r12 != 0.0f) goto L95;
    L96:
        setScrollState(0);
    L97:
        resetScroll();
    L103:
        r11.recycle();
        return true;
    L95:
        if (fling((int) r8, (int) r12) == true) goto L97;
    L89:
        r12 = 0.0f;
        goto L91
    L86:
        r8 = 0.0f;
        goto L87
    L24:
        if (r4 != 2) goto L26;
        int r13 = r17.findPointerIndex(this.mScrollPointerId);
        if (r13 >= 0) goto L39;
        Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
        return false;
    L39:
        int r14 = (int) (r17.getX(r13) + 0.5f);
        int r15 = (int) (r17.getY(r13) + 0.5f);
        int r16 = this.mLastTouchX - r14;
        int r18 = this.mLastTouchY - r15;
        if (this.mScrollState == 1) goto L56;
        if (r9 == false) goto L47;
        if (r16 <= 0) goto L44;
        r16 = Math.max(0, r16 - this.mTouchSlop);
    L45:
        if (r16 == 0) goto L47;
        boolean r19 = true;
    L48:
        if (r10 == false) goto L54;
        if (r18 <= 0) goto L51;
        r18 = Math.max(0, r18 - this.mTouchSlop);
    L52:
        if (r18 == 0) goto L54;
        r19 = true;
        goto L54
    L51:
        r18 = Math.min(0, r18 + this.mTouchSlop);
    L54:
        if (r19 == false) goto L56;
        setScrollState(1);
        goto L56
    L44:
        r16 = Math.min(0, r16 + this.mTouchSlop);
    L47:
        r19 = false;
    L56:
        int r110 = r16;
        int r111 = r18;
        if (this.mScrollState != 1) goto L102;
        int[] r20 = this.mReusableIntPair;
        r20[0] = 0;
        r20[1] = 0;
        if (r9 == false) goto L61;
        int r21 = r110;
    L62:
        if (r10 == false) goto L64;
        int r22 = r111;
    L66:
        if (dispatchNestedPreScroll(r21, r22, r20, this.mScrollOffset, 0) == false) goto L68;
        int[] r23 = this.mReusableIntPair;
        r110 = r110 - r23[0];
        r111 = r111 - r23[1];
        int[] r24 = this.mNestedOffsets;
        int r25 = r24[0];
        int[] r26 = this.mScrollOffset;
        r24[0] = r25 + r26[0];
        r24[1] = r24[1] + r26[1];
        getParent().requestDisallowInterceptTouchEvent(true);
    L68:
        int[] r27 = this.mScrollOffset;
        this.mLastTouchX = r14 - r27[0];
        this.mLastTouchY = r15 - r27[1];
        if (r9 == false) goto L71;
        int r28 = r110;
    L72:
        if (r10 == false) goto L74;
        int r29 = r111;
    L76:
        if (scrollByInternal(r28, r29, r17, 0) == false) goto L78;
        getParent().requestDisallowInterceptTouchEvent(true);
    L78:
        GapWorker r30 = this.mGapWorker;
        if (r30 == null) goto L102;
        if (r110 != 0) goto L82;
        if (r111 == 0) goto L102;
    L82:
        r30.postFromTraversal(this, r110, r111);
        goto L102
    L74:
        r29 = 0;
        goto L76
    L71:
        r28 = 0;
        goto L72
    L64:
        r22 = 0;
        goto L66
    L61:
        r21 = 0;
    L102:
        this.mVelocityTracker.addMovement(r11);
        goto L103
    L26:
        if (r4 != 3) goto L28;
        cancelScroll();
        goto L102
    L28:
        if (r4 != 5) goto L30;
        this.mScrollPointerId = r17.getPointerId(r5);
        int r31 = (int) (r17.getX(r5) + 0.5f);
        this.mLastTouchX = r31;
        this.mInitialTouchX = r31;
        int r32 = (int) (r17.getY(r5) + 0.5f);
        this.mLastTouchY = r32;
        this.mInitialTouchY = r32;
        goto L102
    L30:
        if (r4 != 6) goto L102;
        onPointerUp(r17);
        goto L102
    L98:
        this.mScrollPointerId = r17.getPointerId(0);
        int r33 = (int) (r17.getX() + 0.5f);
        this.mLastTouchX = r33;
        this.mInitialTouchX = r33;
        int r34 = (int) (r17.getY() + 0.5f);
        this.mLastTouchY = r34;
        this.mInitialTouchY = r34;
        int r35 = r9;
        if (r10 == false) goto L101;
        r35 = (r9 ? 1 : 0) | 2;
    L101:
        startNestedScroll(r35, 0);
        goto L102
    }

    void postAnimationRunner() {
        if (this.mPostedAnimatorRunner == false) goto L5;
        return;
    L5:
        if (this.mIsAttached == false) goto L9;
        ViewCompat.postOnAnimation(this, this.mItemAnimatorRunner);
        this.mPostedAnimatorRunner = true;
        return;
    }

    void processDataSetCompletelyChanged(boolean r3) {
        this.mDispatchItemsChangedEvent = r3 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    void recordAnimationInfoIfBouncedHiddenView(ViewHolder r4, ItemAnimator.ItemHolderInfo r5) {
        r4.setFlags(0, 8192);
        if (this.mState.mTrackOldChangeHolders == true) goto L5;
    L11:
        this.mViewInfoStore.addToPreLayout(r4, r5);
        return;
    L5:
        if (r4.isUpdated() == false) goto L11;
        if (r4.isRemoved() == true) goto L11;
        if (r4.shouldIgnore() == true) goto L11;
        long r3 = getChangedHolderKey(r4);
        this.mViewInfoStore.addToOldChangeHolders(r3, r4);
        goto L11
    }

    void removeAndRecycleViews() {
        ItemAnimator r3 = this.mItemAnimator;
        if (r3 == null) goto L5;
        r3.endAnimations();
    L5:
        LayoutManager r4 = this.mLayout;
        if (r4 == null) goto L8;
        r4.removeAndRecycleAllViews(this.mRecycler);
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
    L8:
        this.mRecycler.clear();
    }

    boolean removeAnimatingView(View r3) {
        startInterceptRequestLayout();
        boolean r4 = this.mChildHelper.removeViewIfHidden(r3);
        if (r4 == false) goto L5;
        ViewHolder r5 = getChildViewHolderInt(r3);
        this.mRecycler.unscrapView(r5);
        this.mRecycler.recycleViewHolderInternal(r5);
    L5:
        stopInterceptRequestLayout(!r4);
        return r4;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View r3, boolean r4) {
        ViewHolder r5 = getChildViewHolderInt(r3);
        if (r5 != null) goto L5;
    L12:
        r3.clearAnimation();
        dispatchChildDetached(r3);
        super.removeDetachedView(r3, r4);
        return;
    L5:
        if (r5.isTmpDetached() == false) goto L8;
        r5.clearTmpDetachFlag();
        goto L12
    L8:
        if (r5.shouldIgnore() == true) goto L12;
        throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + r5 + exceptionLabel());
    }

    public void removeItemDecoration(@NonNull ItemDecoration r3) {
        LayoutManager r4 = this.mLayout;
        if (r4 == null) goto L5;
        r4.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
    L5:
        this.mItemDecorations.remove(r3);
        if (this.mItemDecorations.isEmpty() == true) goto L8;
    L12:
        markItemDecorInsetsDirty();
        requestLayout();
        return;
    L8:
        if (getOverScrollMode() != 2) goto L10;
        boolean r5 = true;
    L11:
        setWillNotDraw(r5);
        goto L12
    L10:
        r5 = false;
        goto L11
    }

    public void removeItemDecorationAt(int r4) {
        int r3 = getItemDecorationCount();
        if (r4 < 0) goto L8;
        if (r4 >= r3) goto L8;
        removeItemDecoration(getItemDecorationAt(r4));
        return;
    L8:
        throw new IndexOutOfBoundsException(r4 + " is an invalid index for size " + r3);
    }

    public void removeOnChildAttachStateChangeListener(@NonNull OnChildAttachStateChangeListener r3) {
        List<OnChildAttachStateChangeListener> r4 = this.mOnChildAttachStateListeners;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.remove(r3);
    }

    public void removeOnItemTouchListener(@NonNull OnItemTouchListener r3) {
        this.mOnItemTouchListeners.remove(r3);
        if (this.mInterceptingOnItemTouchListener != r3) goto L6;
        this.mInterceptingOnItemTouchListener = null;
        return;
    }

    public void removeOnScrollListener(@NonNull OnScrollListener r3) {
        List<OnScrollListener> r4 = this.mScrollListeners;
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    public void removeRecyclerListener(@NonNull RecyclerListener r3) {
        this.mRecyclerListeners.remove(r3);
    }

    void repositionShadowingViews() {
        int r3 = this.mChildHelper.getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L14;
        View r5 = this.mChildHelper.getChildAt(r4);
        ViewHolder r6 = getChildViewHolder(r5);
        if (r6 == null) goto L13;
        ViewHolder r7 = r6.mShadowingHolder;
        if (r7 == null) goto L13;
        View r8 = r7.itemView;
        int r9 = r5.getLeft();
        int r10 = r5.getTop();
        if (r9 == r8.getLeft()) goto L11;
    L12:
        r8.layout(r9, r10, r8.getWidth() + r9, r8.getHeight() + r10);
        goto L13
    L11:
        if (r10 != r8.getTop()) goto L12;
    L13:
        r4 = r4 + 1;
        goto L3
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View r3, View r4) {
        if (this.mLayout.onRequestChildFocus(this, this.mState, r3, r4) == true) goto L6;
        if (r4 == null) goto L6;
        requestChildOnScreen(r3, r4);
    L6:
        super.requestChildFocus(r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View r3, Rect r4, boolean r5) {
        return this.mLayout.requestChildRectangleOnScreen(this, r3, r4, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r4) {
        int r3 = this.mOnItemTouchListeners.size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        this.mOnItemTouchListeners.get(r5).onRequestDisallowInterceptTouchEvent(r4);
        r5 = r5 + 1;
        goto L3
    L5:
        super.requestDisallowInterceptTouchEvent(r4);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth == 0) goto L5;
    L8:
        this.mLayoutWasDefered = true;
        return;
    L5:
        if (this.mLayoutSuppressed == true) goto L8;
        super.requestLayout();
    }

    void saveOldPositions() {
        int r3 = this.mChildHelper.getUnfilteredChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        ViewHolder r5 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r4));
        if (r5.shouldIgnore() == true) goto L7;
        r5.saveOldPosition();
    L7:
        r4 = r4 + 1;
        goto L3
    }

    @Override // android.view.View
    public void scrollBy(int r4, int r5) {
        LayoutManager r3 = this.mLayout;
        if (r3 != null) goto L7;
        Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L7:
        if (this.mLayoutSuppressed == true) goto L23;
        boolean r6 = r3.canScrollHorizontally();
        boolean r7 = this.mLayout.canScrollVertically();
        if (r6 == true) goto L15;
        if (r7 == true) goto L15;
        return;
    L15:
        if (r6 == true) goto L18;
        r4 = 0;
    L18:
        if (r7 == true) goto L21;
        r5 = 0;
    L21:
        scrollByInternal(r4, r5, null, 0);
        return;
    }

    boolean scrollByInternal(int r17, int r18, MotionEvent r19, int r20) {
        consumePendingUpdateOperations();
        if (this.mAdapter == null) goto L5;
        int[] r3 = this.mReusableIntPair;
        r3[0] = 0;
        r3[1] = 0;
        scrollStep(r17, r18, r3);
        int[] r4 = this.mReusableIntPair;
        int r5 = r4[0];
        int r6 = r4[1];
        int r7 = r17 - r5;
        int r8 = r18 - r6;
        int r9 = r6;
        int r10 = r5;
    L7:
        if (this.mItemDecorations.isEmpty() == true) goto L9;
        invalidate();
    L9:
        int[] r11 = this.mReusableIntPair;
        r11[0] = 0;
        r11[1] = 0;
        dispatchNestedScroll(r10, r9, r7, r8, this.mScrollOffset, r20, r11);
        int[] r12 = this.mReusableIntPair;
        int r13 = r12[0];
        int r14 = r7 - r13;
        int r15 = r12[1];
        int r16 = r8 - r15;
        if (r13 != 0) goto L14;
        if (r15 != 0) goto L14;
        boolean r21 = false;
    L15:
        int r22 = this.mLastTouchX;
        int[] r23 = this.mScrollOffset;
        int r110 = r23[0];
        this.mLastTouchX = r22 - r110;
        int r24 = this.mLastTouchY;
        int r25 = r23[1];
        this.mLastTouchY = r24 - r25;
        int[] r26 = this.mNestedOffsets;
        r26[0] = r26[0] + r110;
        r26[1] = r26[1] + r25;
        if (getOverScrollMode() == 2) goto L22;
        if (r19 != null) goto L19;
    L21:
        considerReleasingGlowsOnScroll(r17, r18);
        goto L22
    L19:
        if (MotionEventCompat.isFromSource(r19, 8194) == true) goto L21;
        pullGlows(r19.getX(), r14, r19.getY(), r16);
    L22:
        if (r10 != 0) goto L24;
        if (r9 != 0) goto L24;
    L26:
        if (awakenScrollBars() == true) goto L28;
        invalidate();
    L28:
        if (r21 == true) goto L33;
        if (r10 != 0) goto L33;
        if (r9 != 0) goto L33;
        return false;
    L33:
        return true;
    L24:
        dispatchOnScrolled(r10, r9);
    L14:
        r21 = true;
        goto L15
    L5:
        r10 = 0;
        r9 = 0;
        r7 = 0;
        r8 = 0;
        goto L7
    }

    void scrollStep(int r5, int r6, @Nullable int[] r7) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        TraceCompat.beginSection(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        if (r5 == 0) goto L5;
        int r8 = this.mLayout.scrollHorizontallyBy(r5, this.mRecycler, this.mState);
    L6:
        if (r6 == 0) goto L8;
        int r9 = this.mLayout.scrollVerticallyBy(r6, this.mRecycler, this.mState);
    L9:
        TraceCompat.endSection();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (r7 == null) goto L13;
        r7[0] = r8;
        r7[1] = r9;
        return;
    L13:
        return;
    L8:
        r9 = 0;
        goto L9
    L5:
        r8 = 0;
        goto L6
    }

    @Override // android.view.View
    public void scrollTo(int r3, int r4) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int r3) {
        if (this.mLayoutSuppressed == false) goto L5;
        return;
    L5:
        stopScroll();
        LayoutManager r4 = this.mLayout;
        if (r4 != null) goto L9;
        Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L9:
        r4.scrollToPosition(r3);
        awakenScrollBars();
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent r3) {
        if (shouldDeferAccessibilityEvent(r3) == false) goto L5;
        return;
    L5:
        super.sendAccessibilityEventUnchecked(r3);
    }

    public void setAccessibilityDelegateCompat(@Nullable RecyclerViewAccessibilityDelegate r3) {
        this.mAccessibilityDelegate = r3;
        ViewCompat.setAccessibilityDelegate(this, r3);
    }

    public void setAdapter(@Nullable Adapter r3) {
        setLayoutFrozen(false);
        setAdapterInternal(r3, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@Nullable ChildDrawingOrderCallback r3) {
        if (r3 != this.mChildDrawingOrderCallback) goto L5;
        return;
    L5:
        this.mChildDrawingOrderCallback = r3;
        if (r3 == null) goto L8;
        boolean r4 = true;
    L9:
        setChildrenDrawingOrderEnabled(r4);
        return;
    L8:
        r4 = false;
        goto L9
    }

    @VisibleForTesting
    boolean setChildImportantForAccessibilityInternal(ViewHolder r3, int r4) {
        if (isComputingLayout() == false) goto L6;
        r3.mPendingAccessibilityState = r4;
        this.mPendingAccessibilityImportanceChange.add(r3);
        return false;
    L6:
        ViewCompat.setImportantForAccessibility(r3.itemView, r4);
        return true;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean r3) {
        if (r3 == this.mClipToPadding) goto L5;
        invalidateGlows();
    L5:
        this.mClipToPadding = r3;
        super.setClipToPadding(r3);
        if (this.mFirstLayoutComplete == false) goto L9;
        requestLayout();
        return;
    }

    public void setEdgeEffectFactory(@NonNull EdgeEffectFactory r3) {
        Preconditions.checkNotNull(r3);
        this.mEdgeEffectFactory = r3;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean r3) {
        this.mHasFixedSize = r3;
    }

    public void setItemAnimator(@Nullable ItemAnimator r3) {
        ItemAnimator r4 = this.mItemAnimator;
        if (r4 == null) goto L5;
        r4.endAnimations();
        this.mItemAnimator.setListener(null);
    L5:
        this.mItemAnimator = r3;
        if (r3 == null) goto L9;
        r3.setListener(this.mItemAnimatorListener);
        return;
    }

    public void setItemViewCacheSize(int r3) {
        this.mRecycler.setViewCacheSize(r3);
    }

    @Deprecated
    public void setLayoutFrozen(boolean r3) {
        suppressLayout(r3);
    }

    public void setLayoutManager(@Nullable LayoutManager r4) {
        if (r4 != this.mLayout) goto L5;
        return;
    L5:
        stopScroll();
        if (this.mLayout == null) goto L14;
        ItemAnimator r3 = this.mItemAnimator;
        if (r3 == null) goto L10;
        r3.endAnimations();
    L10:
        this.mLayout.removeAndRecycleAllViews(this.mRecycler);
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        this.mRecycler.clear();
        if (this.mIsAttached == false) goto L13;
        this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
    L13:
        this.mLayout.setRecyclerView(null);
        this.mLayout = null;
    L15:
        this.mChildHelper.removeAllViewsUnfiltered();
        this.mLayout = r4;
        if (r4 != null) goto L18;
    L24:
        this.mRecycler.updateViewCacheSize();
        requestLayout();
        return;
    L18:
        if (r4.mRecyclerView != null) goto L23;
        r4.setRecyclerView(this);
        if (this.mIsAttached == false) goto L24;
        this.mLayout.dispatchAttachedToWindow(this);
        goto L24
    L23:
        throw new IllegalArgumentException("LayoutManager " + r4 + " is already attached to a RecyclerView:" + r4.mRecyclerView.exceptionLabel());
    L14:
        this.mRecycler.clear();
        goto L15
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition r3) {
        if (r3 != null) goto L6;
        super.setLayoutTransition(null);
        return;
    L6:
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean r3) {
        getScrollingChildHelper().setNestedScrollingEnabled(r3);
    }

    public void setOnFlingListener(@Nullable OnFlingListener r3) {
        this.mOnFlingListener = r3;
    }

    @Deprecated
    public void setOnScrollListener(@Nullable OnScrollListener r3) {
        this.mScrollListener = r3;
    }

    public void setPreserveFocusAfterLayout(boolean r3) {
        this.mPreserveFocusAfterLayout = r3;
    }

    public void setRecycledViewPool(@Nullable RecycledViewPool r3) {
        this.mRecycler.setRecycledViewPool(r3);
    }

    @Deprecated
    public void setRecyclerListener(@Nullable RecyclerListener r3) {
        this.mRecyclerListener = r3;
    }

    void setScrollState(int r3) {
        if (r3 != this.mScrollState) goto L5;
        return;
    L5:
        this.mScrollState = r3;
        if (r3 == 2) goto L8;
        stopScrollersInternal();
    L8:
        dispatchOnScrollStateChanged(r3);
    }

    public void setScrollingTouchSlop(int r4) {
        ViewConfiguration r3 = ViewConfiguration.get(getContext());
        if (r4 != 0) goto L5;
    L9:
        this.mTouchSlop = r3.getScaledTouchSlop();
        return;
    L5:
        if (r4 == 1) goto L7;
        Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + r4 + "; using default value");
        goto L9
    L7:
        this.mTouchSlop = r3.getScaledPagingTouchSlop();
    }

    public void setViewCacheExtension(@Nullable ViewCacheExtension r3) {
        this.mRecycler.setViewCacheExtension(r3);
    }

    boolean shouldDeferAccessibilityEvent(AccessibilityEvent r3) {
        int r4 = 0;
        if (isComputingLayout() == false) goto L12;
        if (r3 == null) goto L6;
        int r5 = AccessibilityEventCompat.getContentChangeTypes(r3);
    L7:
        if (r5 == 0) goto L10;
        r4 = r5;
    L10:
        this.mEatenAccessibilityChangeFlags |= r4;
        return true;
    L6:
        r5 = 0;
        goto L7
    L12:
        return false;
    }

    public void smoothScrollBy(@Px int r3, @Px int r4) {
        smoothScrollBy(r3, r4, null);
    }

    public void smoothScrollToPosition(int r3) {
        if (this.mLayoutSuppressed == false) goto L5;
        return;
    L5:
        LayoutManager r4 = this.mLayout;
        if (r4 != null) goto L9;
        Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L9:
        r4.smoothScrollToPosition(this, this.mState, r3);
    }

    void startInterceptRequestLayout() {
        int r3 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = r3;
        if (r3 == 1) goto L5;
        return;
    L5:
        if (this.mLayoutSuppressed == true) goto L9;
        this.mLayoutWasDefered = false;
        return;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int r3) {
        return getScrollingChildHelper().startNestedScroll(r3);
    }

    void stopInterceptRequestLayout(boolean r4) {
        if (this.mInterceptRequestLayoutDepth >= 1) goto L6;
        this.mInterceptRequestLayoutDepth = 1;
    L6:
        if (r4 == true) goto L11;
        if (this.mLayoutSuppressed == true) goto L11;
        this.mLayoutWasDefered = false;
    L11:
        if (this.mInterceptRequestLayoutDepth != 1) goto L25;
        if (r4 == false) goto L23;
        if (this.mLayoutWasDefered == false) goto L23;
        if (this.mLayoutSuppressed == true) goto L23;
        if (this.mLayout == null) goto L23;
        if (this.mAdapter == null) goto L23;
        dispatchLayout();
    L23:
        if (this.mLayoutSuppressed == true) goto L25;
        this.mLayoutWasDefered = false;
    L25:
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        getScrollingChildHelper().stopNestedScroll();
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean r10) {
        if (r10 == this.mLayoutSuppressed) goto L17;
        assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
        if (r10 == true) goto L15;
        this.mLayoutSuppressed = false;
        if (this.mLayoutWasDefered == true) goto L9;
    L13:
        this.mLayoutWasDefered = false;
        return;
    L9:
        if (this.mLayout == null) goto L13;
        if (this.mAdapter == null) goto L13;
        requestLayout();
        goto L13
    L15:
        long r3 = SystemClock.uptimeMillis();
        onTouchEvent(MotionEvent.obtain(r3, r3, 3, 0.0f, 0.0f, 0));
        this.mLayoutSuppressed = true;
        this.mIgnoreMotionEventTillDown = true;
        stopScroll();
        return;
    }

    public void swapAdapter(@Nullable Adapter r3, boolean r4) {
        setLayoutFrozen(false);
        setAdapterInternal(r3, true, r4);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    void viewRangeUpdate(int r7, int r8, Object r9) {
        int r3 = this.mChildHelper.getUnfilteredChildCount();
        int r4 = r7 + r8;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L14;
        View r6 = this.mChildHelper.getUnfilteredChildAt(r5);
        ViewHolder r10 = getChildViewHolderInt(r6);
        if (r10 == null) goto L13;
        if (r10.shouldIgnore() == true) goto L13;
        int r11 = r10.mPosition;
        if (r11 < r7) goto L13;
        if (r11 >= r4) goto L13;
        r10.addFlags(2);
        r10.addChangePayload(r9);
        ((LayoutParams) r6.getLayoutParams()).mInsetsDirty = true;
    L13:
        r5 = r5 + 1;
        goto L3
    L14:
        this.mRecycler.viewRangeUpdate(r7, r8);
    }

    public RecyclerView(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, R.attr.recyclerViewStyle);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int r7, int r8, int[] r9, int[] r10, int r11) {
        return getScrollingChildHelper().dispatchNestedPreScroll(r7, r8, r9, r10, r11);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int r8, int r9, int r10, int r11, int[] r12, int r13) {
        return getScrollingChildHelper().dispatchNestedScroll(r8, r9, r10, r11, r12, r13);
    }

    @Nullable
    ViewHolder findViewHolderForPosition(int r6, boolean r7) {
        int r3 = this.mChildHelper.getUnfilteredChildCount();
        ViewHolder r4 = null;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L20;
        ViewHolder r8 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(r5));
        if (r8 == null) goto L19;
        if (r8.isRemoved() == true) goto L19;
        if (r7 == false) goto L13;
        if (r8.mPosition != r6) goto L19;
    L16:
        if (this.mChildHelper.isHidden(r8.itemView) == false) goto L18;
        r4 = r8;
        goto L19
    L18:
        return r8;
    L13:
        if (r8.getLayoutPosition() == r6) goto L16;
    L19:
        r5 = r5 + 1;
        goto L3
    L20:
        return r4;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int r3) {
        return getScrollingChildHelper().hasNestedScrollingParent(r3);
    }

    void onExitLayoutOrScroll(boolean r3) {
        int r4 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = r4;
        if (r4 >= 1) goto L8;
        this.mLayoutOrScrollCounter = 0;
        if (r3 == false) goto L9;
        dispatchContentChangedIfNecessary();
        dispatchPendingImportantForAccessibilityChanges();
        return;
    L9:
        return;
    }

    public void smoothScrollBy(@Px int r3, @Px int r4, @Nullable Interpolator r5) {
        smoothScrollBy(r3, r4, r5, Integer.MIN_VALUE);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int r3, int r4) {
        return getScrollingChildHelper().startNestedScroll(r3, r4);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int r3) {
        getScrollingChildHelper().stopNestedScroll(r3);
    }

    public RecyclerView(@NonNull Context r11, @Nullable AttributeSet r12, int r13) {
        super(r11, r12, r13);
        this.mObserver = new RecyclerViewDataObserver(this);
        this.mRecycler = new Recycler(this);
        this.mViewInfoStore = new ViewInfoStore();
        this.mUpdateChildViewsRunnable = new AnonymousClass1(this);
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList();
        this.mOnItemTouchListeners = new ArrayList();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = new EdgeEffectFactory();
        this.mItemAnimator = new DefaultItemAnimator();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new ViewFlinger(this);
        if (ALLOW_THREAD_GAP_WORK == false) goto L5;
        GapWorker.LayoutPrefetchRegistryImpl r3 = new GapWorker.LayoutPrefetchRegistryImpl();
    L6:
        this.mPrefetchRegistry = r3;
        this.mState = new State();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new ItemAnimatorRestoreListener(this);
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new AnonymousClass2(this);
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new AnonymousClass4(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration r4 = ViewConfiguration.get(r11);
        this.mTouchSlop = r4.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = ViewConfigurationCompat.getScaledHorizontalScrollFactor(r4, r11);
        this.mScaledVerticalScrollFactor = ViewConfigurationCompat.getScaledVerticalScrollFactor(r4, r11);
        this.mMinFlingVelocity = r4.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = r4.getScaledMaximumFlingVelocity();
        if (getOverScrollMode() != 2) goto L9;
        boolean r5 = true;
    L10:
        setWillNotDraw(r5);
        this.mItemAnimator.setListener(this.mItemAnimatorListener);
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (ViewCompat.getImportantForAccessibility(this) != 0) goto L13;
        ViewCompat.setImportantForAccessibility(this, 1);
    L13:
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(this));
        TypedArray r6 = r11.obtainStyledAttributes(r12, R.styleable.RecyclerView, r13, 0);
        ViewCompat.saveAttributeDataForStyleable(this, r11, R.styleable.RecyclerView, r12, r6, r13, 0);
        String r7 = r6.getString(R.styleable.RecyclerView_layoutManager);
        if (r6.getInt(R.styleable.RecyclerView_android_descendantFocusability, -1) != (-1)) goto L16;
        setDescendantFocusability(262144);
    L16:
        this.mClipToPadding = r6.getBoolean(R.styleable.RecyclerView_android_clipToPadding, true);
        boolean r8 = r6.getBoolean(R.styleable.RecyclerView_fastScrollEnabled, false);
        this.mEnableFastScroller = r8;
        if (r8 == false) goto L19;
        initFastScroller((StateListDrawable) r6.getDrawable(R.styleable.RecyclerView_fastScrollVerticalThumbDrawable), r6.getDrawable(R.styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) r6.getDrawable(R.styleable.RecyclerView_fastScrollHorizontalThumbDrawable), r6.getDrawable(R.styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
    L19:
        r6.recycle();
        createLayoutManager(r11, r7, r12, r13, 0);
        int[] r9 = NESTED_SCROLLING_ATTRS;
        TypedArray r10 = r11.obtainStyledAttributes(r12, r9, r13, 0);
        ViewCompat.saveAttributeDataForStyleable(this, r11, r9, r12, r10, r13, 0);
        boolean r14 = r10.getBoolean(0, true);
        r10.recycle();
        setNestedScrollingEnabled(r14);
        return;
    L9:
        r5 = false;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int r9, int r10, int r11, int r12, int[] r13, int r14, @NonNull int[] r15) {
        getScrollingChildHelper().dispatchNestedScroll(r9, r10, r11, r12, r13, r14, r15);
    }

    public void smoothScrollBy(@Px int r7, @Px int r8, @Nullable Interpolator r9, int r10) {
        smoothScrollBy(r7, r8, r9, r10, false);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        LayoutManager r4 = this.mLayout;
        if (r4 == null) goto L7;
        return r4.generateLayoutParams(r3);
    L7:
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    void smoothScrollBy(@Px int r3, @Px int r4, @Nullable Interpolator r5, int r6, boolean r7) {
        LayoutManager r8 = this.mLayout;
        if (r8 != null) goto L7;
        Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L7:
        if (this.mLayoutSuppressed == true) goto L34;
        int r9 = 0;
        if (r8.canScrollHorizontally() == true) goto L13;
        r3 = 0;
    L13:
        if (this.mLayout.canScrollVertically() == true) goto L15;
        r4 = 0;
    L15:
        if (r3 != 0) goto L20;
        if (r4 != 0) goto L20;
        return;
    L20:
        if (r6 == Integer.MIN_VALUE) goto L25;
        if (r6 > 0) goto L25;
        scrollBy(r3, r4);
        return;
    L25:
        if (r7 == true) goto L27;
    L32:
        this.mViewFlinger.smoothScrollBy(r3, r4, r6, r5);
        return;
    L27:
        if (r3 == 0) goto L29;
        r9 = 1;
    L29:
        if (r4 == 0) goto L31;
        r9 = r9 | 2;
    L31:
        startNestedScroll(r9, 1);
        goto L32
    }

    public void addItemDecoration(@NonNull ItemDecoration r3) {
        addItemDecoration(r3, -1);
    }
}
