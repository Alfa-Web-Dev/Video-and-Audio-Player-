package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.StatefulAdapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewPager2 extends ViewGroup {
    public static final int OFFSCREEN_PAGE_LIMIT_DEFAULT = -1;
    public static final int ORIENTATION_HORIZONTAL = 0;
    public static final int ORIENTATION_VERTICAL = 1;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static boolean sFeatureEnhancedA11yEnabled = true;
    AccessibilityProvider mAccessibilityProvider;
    int mCurrentItem;
    private RecyclerView.AdapterDataObserver mCurrentItemDataSetChangeObserver;
    boolean mCurrentItemDirty;
    private CompositeOnPageChangeCallback mExternalPageChangeCallbacks;
    private FakeDrag mFakeDragger;
    private LinearLayoutManager mLayoutManager;
    private int mOffscreenPageLimit;
    private CompositeOnPageChangeCallback mPageChangeEventDispatcher;
    private PageTransformerAdapter mPageTransformerAdapter;
    private PagerSnapHelper mPagerSnapHelper;
    private Parcelable mPendingAdapterState;
    private int mPendingCurrentItem;
    RecyclerView mRecyclerView;
    private RecyclerView.ItemAnimator mSavedItemAnimator;
    private boolean mSavedItemAnimatorPresent;
    ScrollEventAdapter mScrollEventAdapter;
    private final Rect mTmpChildRect;
    private final Rect mTmpContainerRect;
    private boolean mUserInputEnabled;

    private abstract class AccessibilityProvider {
        final /* synthetic */ ViewPager2 this$0;

        private AccessibilityProvider(ViewPager2 r3) {
            this.this$0 = r3;
        }

        boolean handlesGetAccessibilityClassName() {
            return false;
        }

        boolean handlesLmPerformAccessibilityAction(int r3) {
            return false;
        }

        boolean handlesPerformAccessibilityAction(int r3, Bundle r4) {
            return false;
        }

        boolean handlesRvGetAccessibilityClassName() {
            return false;
        }

        void onAttachAdapter(@Nullable RecyclerView.Adapter<?> r3) {
        }

        void onDetachAdapter(@Nullable RecyclerView.Adapter<?> r3) {
        }

        String onGetAccessibilityClassName() {
            throw new IllegalStateException("Not implemented.");
        }

        void onInitialize(@NonNull CompositeOnPageChangeCallback r3, @NonNull RecyclerView r4) {
        }

        void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r3) {
        }

        void onLmInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfoCompat r3) {
        }

        boolean onLmPerformAccessibilityAction(int r3) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean onPerformAccessibilityAction(int r3, Bundle r4) {
            throw new IllegalStateException("Not implemented.");
        }

        void onRestorePendingState() {
        }

        CharSequence onRvGetAccessibilityClassName() {
            throw new IllegalStateException("Not implemented.");
        }

        void onRvInitializeAccessibilityEvent(@NonNull AccessibilityEvent r3) {
        }

        void onSetLayoutDirection() {
        }

        void onSetNewCurrentItem() {
        }

        void onSetOrientation() {
        }

        void onSetUserInputEnabled() {
        }

        /* synthetic */ AccessibilityProvider(ViewPager2 r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    class BasicAccessibilityProvider extends AccessibilityProvider {
        final /* synthetic */ ViewPager2 this$0;

        BasicAccessibilityProvider(ViewPager2 r3) {
            this.this$0 = r3;
            super(r3, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public boolean handlesLmPerformAccessibilityAction(int r3) {
            if (r3 == 8192) goto L7;
            if (r3 == 4096) goto L7;
            return false;
        L7:
            if (this.this$0.isUserInputEnabled() == true) goto L12;
            return true;
        L12:
            return false;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public boolean handlesRvGetAccessibilityClassName() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onLmInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfoCompat r3) {
            if (this.this$0.isUserInputEnabled() == true) goto L6;
            r3.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
            r3.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
            r3.setScrollable(false);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public boolean onLmPerformAccessibilityAction(int r3) {
            if (handlesLmPerformAccessibilityAction(r3) == false) goto L7;
            return false;
        L7:
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public CharSequence onRvGetAccessibilityClassName() {
            if (handlesRvGetAccessibilityClassName() == false) goto L7;
            return "androidx.viewpager.widget.ViewPager";
        L7:
            throw new IllegalStateException();
        }
    }

    private static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        private DataSetChangeObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int r3, int r4) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int r3, int r4) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int r3, int r4, int r5) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int r3, int r4) {
            onChanged();
        }

        /* synthetic */ DataSetChangeObserver(AnonymousClass1 r3) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int r3, int r4, @Nullable Object r5) {
            onChanged();
        }
    }

    private class LinearLayoutManagerImpl extends LinearLayoutManager {
        final /* synthetic */ ViewPager2 this$0;

        LinearLayoutManagerImpl(ViewPager2 r3, Context r4) {
            this.this$0 = r3;
            super(r4);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void calculateExtraLayoutSpace(@NonNull RecyclerView.State r3, @NonNull int[] r4) {
            int r5 = this.this$0.getOffscreenPageLimit();
            if (r5 != (-1)) goto L6;
            super.calculateExtraLayoutSpace(r3, r4);
            return;
        L6:
            int r6 = this.this$0.getPageSize() * r5;
            r4[0] = r6;
            r4[1] = r6;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.Recycler r3, @NonNull RecyclerView.State r4, @NonNull AccessibilityNodeInfoCompat r5) {
            super.onInitializeAccessibilityNodeInfo(r3, r4, r5);
            this.this$0.mAccessibilityProvider.onLmInitializeAccessibilityNodeInfo(r5);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean performAccessibilityAction(@NonNull RecyclerView.Recycler r3, @NonNull RecyclerView.State r4, int r5, @Nullable Bundle r6) {
            if (this.this$0.mAccessibilityProvider.handlesLmPerformAccessibilityAction(r5) == false) goto L7;
            return this.this$0.mAccessibilityProvider.onLmPerformAccessibilityAction(r5);
        L7:
            return super.performAccessibilityAction(r3, r4, r5, r6);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView r3, @NonNull View r4, @NonNull Rect r5, boolean r6, boolean r7) {
            return false;
        }
    }

    @IntRange(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface OffscreenPageLimit {
    }

    public static abstract class OnPageChangeCallback {
        public OnPageChangeCallback() {
        }

        public void onPageScrollStateChanged(int r3) {
        }

        public void onPageScrolled(int r3, float r4, @Px int r5) {
        }

        public void onPageSelected(int r3) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Orientation {
    }

    class PageAwareAccessibilityProvider extends AccessibilityProvider {
        private final AccessibilityViewCommand mActionPageBackward;
        private final AccessibilityViewCommand mActionPageForward;
        private RecyclerView.AdapterDataObserver mAdapterDataObserver;
        final /* synthetic */ ViewPager2 this$0;

        PageAwareAccessibilityProvider(ViewPager2 r3) {
            this.this$0 = r3;
            super(r3, null);
            this.mActionPageForward = new AnonymousClass1(this);
            this.mActionPageBackward = new AnonymousClass2(this);
        }

        private void addCollectionInfo(AccessibilityNodeInfo r4) {
            if (this.this$0.getAdapter() != null) goto L5;
            int r3 = 0;
            int r5 = 0;
        L9:
            AccessibilityNodeInfoCompat.wrap(r4).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(r3, r5, false, 0));
            return;
        L5:
            if (this.this$0.getOrientation() != 1) goto L7;
            r3 = this.this$0.getAdapter().getItemCount();
            r5 = 0;
            goto L9
        L7:
            r5 = this.this$0.getAdapter().getItemCount();
            r3 = 0;
            goto L9
        }

        private void addScrollActions(AccessibilityNodeInfo r4) {
            RecyclerView.Adapter r3 = this.this$0.getAdapter();
            if (r3 == null) goto L19;
            int r5 = r3.getItemCount();
            if (r5 != 0) goto L8;
            return;
        L8:
            if (this.this$0.isUserInputEnabled() == true) goto L11;
            return;
        L11:
            if (this.this$0.mCurrentItem <= 0) goto L14;
            r4.addAction(8192);
        L14:
            if (this.this$0.mCurrentItem >= (r5 - 1)) goto L16;
            r4.addAction(4096);
        L16:
            r4.setScrollable(true);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public boolean handlesGetAccessibilityClassName() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public boolean handlesPerformAccessibilityAction(int r3, Bundle r4) {
            if (r3 != 8192) goto L5;
            return true;
        L5:
            if (r3 == 4096) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onAttachAdapter(@Nullable RecyclerView.Adapter<?> r3) {
            updatePageAccessibilityActions();
            if (r3 == null) goto L6;
            r3.registerAdapterDataObserver(this.mAdapterDataObserver);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onDetachAdapter(@Nullable RecyclerView.Adapter<?> r3) {
            if (r3 == null) goto L5;
            r3.unregisterAdapterDataObserver(this.mAdapterDataObserver);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public String onGetAccessibilityClassName() {
            if (handlesGetAccessibilityClassName() == false) goto L7;
            return "androidx.viewpager.widget.ViewPager";
        L7:
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onInitialize(@NonNull CompositeOnPageChangeCallback r3, @NonNull RecyclerView r4) {
            ViewCompat.setImportantForAccessibility(r4, 2);
            this.mAdapterDataObserver = new AnonymousClass3(this);
            if (ViewCompat.getImportantForAccessibility(this.this$0) != 0) goto L6;
            ViewCompat.setImportantForAccessibility(this.this$0, 1);
            return;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r3) {
            addCollectionInfo(r3);
            addScrollActions(r3);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public boolean onPerformAccessibilityAction(int r3, Bundle r4) {
            if (handlesPerformAccessibilityAction(r3, r4) == false) goto L11;
            if (r3 != 8192) goto L7;
            int r5 = this.this$0.getCurrentItem() - 1;
        L8:
            setCurrentItemFromAccessibilityCommand(r5);
            return true;
        L7:
            r5 = this.this$0.getCurrentItem() + 1;
            goto L8
        L11:
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onRestorePendingState() {
            updatePageAccessibilityActions();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onRvInitializeAccessibilityEvent(@NonNull AccessibilityEvent r3) {
            r3.setSource(this.this$0);
            r3.setClassName(onGetAccessibilityClassName());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onSetLayoutDirection() {
            updatePageAccessibilityActions();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onSetNewCurrentItem() {
            updatePageAccessibilityActions();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onSetOrientation() {
            updatePageAccessibilityActions();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        public void onSetUserInputEnabled() {
            updatePageAccessibilityActions();
        }

        void setCurrentItemFromAccessibilityCommand(int r3) {
            if (this.this$0.isUserInputEnabled() == false) goto L6;
            this.this$0.setCurrentItemInternal(r3, true);
            return;
        }

        void updatePageAccessibilityActions() {
            ViewPager2 r3 = this.this$0;
            int r4 = R.id.accessibilityActionPageLeft;
            ViewCompat.removeAccessibilityAction(r3, R.id.accessibilityActionPageLeft);
            ViewCompat.removeAccessibilityAction(r3, R.id.accessibilityActionPageRight);
            ViewCompat.removeAccessibilityAction(r3, R.id.accessibilityActionPageUp);
            ViewCompat.removeAccessibilityAction(r3, R.id.accessibilityActionPageDown);
            if (this.this$0.getAdapter() == null) goto L35;
            int r5 = this.this$0.getAdapter().getItemCount();
            if (r5 != 0) goto L9;
            return;
        L9:
            if (this.this$0.isUserInputEnabled() == true) goto L12;
            return;
        L12:
            if (this.this$0.getOrientation() != 0) goto L27;
            boolean r6 = this.this$0.isRtl();
            if (r6 == false) goto L16;
            int r7 = 16908360;
        L17:
            if (r6 == false) goto L20;
            r4 = 16908361;
        L20:
            if (this.this$0.mCurrentItem >= (r5 - 1)) goto L23;
            ViewCompat.replaceAccessibilityAction(r3, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(r7, null), null, this.mActionPageForward);
        L23:
            if (this.this$0.mCurrentItem <= 0) goto L33;
            ViewCompat.replaceAccessibilityAction(r3, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(r4, null), null, this.mActionPageBackward);
            return;
        L33:
            return;
        L16:
            r7 = 16908361;
            goto L17
        L27:
            if (this.this$0.mCurrentItem >= (r5 - 1)) goto L30;
            ViewCompat.replaceAccessibilityAction(r3, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageDown, null), null, this.mActionPageForward);
        L30:
            if (this.this$0.mCurrentItem <= 0) goto L34;
            ViewCompat.replaceAccessibilityAction(r3, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageUp, null), null, this.mActionPageBackward);
            return;
        L34:
            return;
        }
    }

    public interface PageTransformer {
        void transformPage(@NonNull View r3, float r4);
    }

    private class PagerSnapHelperImpl extends PagerSnapHelper {
        final /* synthetic */ ViewPager2 this$0;

        PagerSnapHelperImpl(ViewPager2 r3) {
            this.this$0 = r3;
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        @Nullable
        public View findSnapView(RecyclerView.LayoutManager r3) {
            if (this.this$0.isFakeDragging() == false) goto L7;
            return null;
        L7:
            return super.findSnapView(r3);
        }
    }

    private class RecyclerViewImpl extends RecyclerView {
        final /* synthetic */ ViewPager2 this$0;

        RecyclerViewImpl(@NonNull ViewPager2 r3, Context r4) {
            this.this$0 = r3;
            super(r4);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        @RequiresApi(23)
        public CharSequence getAccessibilityClassName() {
            if (this.this$0.mAccessibilityProvider.handlesRvGetAccessibilityClassName() == false) goto L7;
            return this.this$0.mAccessibilityProvider.onRvGetAccessibilityClassName();
        L7:
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent r3) {
            super.onInitializeAccessibilityEvent(r3);
            r3.setFromIndex(this.this$0.mCurrentItem);
            r3.setToIndex(this.this$0.mCurrentItem);
            this.this$0.mAccessibilityProvider.onRvInitializeAccessibilityEvent(r3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent r3) {
            if (this.this$0.isUserInputEnabled() == true) goto L5;
            return false;
        L5:
            if (super.onInterceptTouchEvent(r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent r3) {
            if (this.this$0.isUserInputEnabled() == true) goto L5;
            return false;
        L5:
            if (super.onTouchEvent(r3) == false) goto L10;
            return true;
        L10:
            return false;
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        Parcelable mAdapterState;
        int mCurrentItem;
        int mRecyclerViewId;

        static {
            CREATOR = new AnonymousClass1();
        }

        @RequiresApi(24)
        SavedState(Parcel r3, ClassLoader r4) {
            super(r3, r4);
            readValues(r3, r4);
        }

        private void readValues(Parcel r3, ClassLoader r4) {
            this.mRecyclerViewId = r3.readInt();
            this.mCurrentItem = r3.readInt();
            this.mAdapterState = r3.readParcelable(r4);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeInt(this.mRecyclerViewId);
            r3.writeInt(this.mCurrentItem);
            r3.writeParcelable(this.mAdapterState, r4);
        }

        SavedState(Parcel r3) {
            super(r3);
            readValues(r3, null);
        }

        SavedState(Parcelable r3) {
            super(r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface ScrollState {
    }

    private static class SmoothScrollToPosition implements Runnable {
        private final int mPosition;
        private final RecyclerView mRecyclerView;

        SmoothScrollToPosition(int r3, RecyclerView r4) {
            this.mPosition = r3;
            this.mRecyclerView = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.mRecyclerView.smoothScrollToPosition(this.mPosition);
        }
    }

    static {
    }

    public ViewPager2(@NonNull Context r4) {
        super(r4);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new CompositeOnPageChangeCallback(3);
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new AnonymousClass1(this);
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(r4, null);
    }

    private RecyclerView.OnChildAttachStateChangeListener enforceChildFillListener() {
        return new AnonymousClass4(this);
    }

    private void initialize(Context r3, AttributeSet r4) {
        if (sFeatureEnhancedA11yEnabled == false) goto L5;
        AccessibilityProvider r5 = new PageAwareAccessibilityProvider(this);
    L6:
        this.mAccessibilityProvider = r5;
        RecyclerViewImpl r6 = new RecyclerViewImpl(this, r3);
        this.mRecyclerView = r6;
        r6.setId(ViewCompat.generateViewId());
        this.mRecyclerView.setDescendantFocusability(131072);
        LinearLayoutManagerImpl r7 = new LinearLayoutManagerImpl(this, r3);
        this.mLayoutManager = r7;
        this.mRecyclerView.setLayoutManager(r7);
        this.mRecyclerView.setScrollingTouchSlop(1);
        setOrientation(r3, r4);
        this.mRecyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mRecyclerView.addOnChildAttachStateChangeListener(enforceChildFillListener());
        ScrollEventAdapter r8 = new ScrollEventAdapter(this);
        this.mScrollEventAdapter = r8;
        this.mFakeDragger = new FakeDrag(this, r8, this.mRecyclerView);
        PagerSnapHelperImpl r9 = new PagerSnapHelperImpl(this);
        this.mPagerSnapHelper = r9;
        r9.attachToRecyclerView(this.mRecyclerView);
        this.mRecyclerView.addOnScrollListener(this.mScrollEventAdapter);
        CompositeOnPageChangeCallback r10 = new CompositeOnPageChangeCallback(3);
        this.mPageChangeEventDispatcher = r10;
        this.mScrollEventAdapter.setOnPageChangeCallback(r10);
        OnPageChangeCallback r11 = new AnonymousClass2(this);
        OnPageChangeCallback r12 = new AnonymousClass3(this);
        this.mPageChangeEventDispatcher.addOnPageChangeCallback(r11);
        this.mPageChangeEventDispatcher.addOnPageChangeCallback(r12);
        this.mAccessibilityProvider.onInitialize(this.mPageChangeEventDispatcher, this.mRecyclerView);
        this.mPageChangeEventDispatcher.addOnPageChangeCallback(this.mExternalPageChangeCallbacks);
        PageTransformerAdapter r13 = new PageTransformerAdapter(this.mLayoutManager);
        this.mPageTransformerAdapter = r13;
        this.mPageChangeEventDispatcher.addOnPageChangeCallback(r13);
        RecyclerView r14 = this.mRecyclerView;
        attachViewToParent(r14, 0, r14.getLayoutParams());
        return;
    L5:
        r5 = new BasicAccessibilityProvider(this);
        goto L6
    }

    private void registerCurrentItemDataSetTracker(@Nullable RecyclerView.Adapter<?> r3) {
        if (r3 == null) goto L5;
        r3.registerAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void restorePendingState() {
        if (this.mPendingCurrentItem == (-1)) goto L16;
        RecyclerView.Adapter r3 = getAdapter();
        if (r3 != 0) goto L8;
        return;
    L8:
        Parcelable r4 = this.mPendingAdapterState;
        if (r4 != null) goto L11;
    L14:
        int r5 = Math.max(0, Math.min(this.mPendingCurrentItem, r3.getItemCount() - 1));
        this.mCurrentItem = r5;
        this.mPendingCurrentItem = -1;
        this.mRecyclerView.scrollToPosition(r5);
        this.mAccessibilityProvider.onRestorePendingState();
        return;
    L11:
        if ((r3 instanceof StatefulAdapter) == false) goto L13;
        ((StatefulAdapter) r3).restoreState(r4);
    L13:
        this.mPendingAdapterState = null;
        goto L14
    }

    private void setOrientation(Context r9, AttributeSet r10) {
        TypedArray r5 = r9.obtainStyledAttributes(r10, androidx.viewpager2.R.styleable.ViewPager2);
        if (Build.VERSION.SDK_INT < 29) goto L12;
        a.a(this, r9, androidx.viewpager2.R.styleable.ViewPager2, r10, r5, 0, 0);
    L12:
        setOrientation(r5.getInt(androidx.viewpager2.R.styleable.ViewPager2_android_orientation, 0));     // Catch: Throwable -> L9
        r5.recycle();
        return;
    L9:
        th = move-exception;
        r5.recycle();
        throw th;
    }

    private void unregisterCurrentItemDataSetTracker(@Nullable RecyclerView.Adapter<?> r3) {
        if (r3 == null) goto L5;
        r3.unregisterAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
        return;
    }

    public void addItemDecoration(@NonNull RecyclerView.ItemDecoration r3) {
        this.mRecyclerView.addItemDecoration(r3);
    }

    public boolean beginFakeDrag() {
        return this.mFakeDragger.beginFakeDrag();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int r3) {
        return this.mRecyclerView.canScrollHorizontally(r3);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int r3) {
        return this.mRecyclerView.canScrollVertically(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> r4) {
        Parcelable r3 = r4.get(getId());
        if ((r3 instanceof SavedState) == false) goto L5;
        int r5 = ((SavedState) r3).mRecyclerViewId;
        r4.put(this.mRecyclerView.getId(), r4.get(r5));
        r4.remove(r5);
    L5:
        super.dispatchRestoreInstanceState(r4);
        restorePendingState();
    }

    public boolean endFakeDrag() {
        return this.mFakeDragger.endFakeDrag();
    }

    public boolean fakeDragBy(@Px @SuppressLint({"SupportAnnotationUsage"}) float r3) {
        return this.mFakeDragger.fakeDragBy(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi(23)
    public CharSequence getAccessibilityClassName() {
        if (this.mAccessibilityProvider.handlesGetAccessibilityClassName() == false) goto L7;
        return this.mAccessibilityProvider.onGetAccessibilityClassName();
    L7:
        return super.getAccessibilityClassName();
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mRecyclerView.getAdapter();
    }

    public int getCurrentItem() {
        return this.mCurrentItem;
    }

    @NonNull
    public RecyclerView.ItemDecoration getItemDecorationAt(int r3) {
        return this.mRecyclerView.getItemDecorationAt(r3);
    }

    public int getItemDecorationCount() {
        return this.mRecyclerView.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getOrientation() {
        return this.mLayoutManager.getOrientation();
    }

    int getPageSize() {
        RecyclerView r3 = this.mRecyclerView;
        if (getOrientation() != 0) goto L7;
        int r4 = r3.getWidth() - r3.getPaddingLeft();
        int r5 = r3.getPaddingRight();
    L6:
        return r4 - r5;
    L7:
        r4 = r3.getHeight() - r3.getPaddingTop();
        r5 = r3.getPaddingBottom();
        goto L6
    }

    public int getScrollState() {
        return this.mScrollEventAdapter.getScrollState();
    }

    public void invalidateItemDecorations() {
        this.mRecyclerView.invalidateItemDecorations();
    }

    public boolean isFakeDragging() {
        return this.mFakeDragger.isFakeDragging();
    }

    boolean isRtl() {
        if (this.mLayoutManager.getLayoutDirection() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isUserInputEnabled() {
        return this.mUserInputEnabled;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r3) {
        super.onInitializeAccessibilityNodeInfo(r3);
        this.mAccessibilityProvider.onInitializeAccessibilityNodeInfo(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
        int r9 = this.mRecyclerView.getMeasuredWidth();
        int r3 = this.mRecyclerView.getMeasuredHeight();
        Rect r10 = this.mTmpContainerRect;
        r10.left = getPaddingLeft();
        Rect r11 = this.mTmpContainerRect;
        r11.right = (r7 - r5) - getPaddingRight();
        Rect r12 = this.mTmpContainerRect;
        r12.top = getPaddingTop();
        Rect r13 = this.mTmpContainerRect;
        r13.bottom = (r8 - r6) - getPaddingBottom();
        Gravity.apply(8388659, r9, r3, this.mTmpContainerRect, this.mTmpChildRect);
        RecyclerView r14 = this.mRecyclerView;
        Rect r15 = this.mTmpChildRect;
        r14.layout(r15.left, r15.top, r15.right, r15.bottom);
        if (this.mCurrentItemDirty == false) goto L6;
        updateCurrentItem();
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r6, int r7) {
        measureChild(this.mRecyclerView, r6, r7);
        int r3 = this.mRecyclerView.getMeasuredWidth();
        int r4 = this.mRecyclerView.getMeasuredHeight();
        int r5 = this.mRecyclerView.getMeasuredState();
        int r8 = r3 + (getPaddingLeft() + getPaddingRight());
        int r9 = r4 + (getPaddingTop() + getPaddingBottom());
        int r10 = Math.max(r8, getSuggestedMinimumWidth());
        int r11 = Math.max(r9, getSuggestedMinimumHeight());
        setMeasuredDimension(View.resolveSizeAndState(r10, r6, r5), View.resolveSizeAndState(r11, r7, r5 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        SavedState r4 = (SavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        this.mPendingCurrentItem = r4.mCurrentItem;
        this.mPendingAdapterState = r4.mAdapterState;
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        r3.mRecyclerViewId = this.mRecyclerView.getId();
        int r4 = this.mPendingCurrentItem;
        if (r4 != (-1)) goto L5;
        r4 = this.mCurrentItem;
    L5:
        r3.mCurrentItem = r4;
        Parcelable r5 = this.mPendingAdapterState;
        if (r5 == null) goto L9;
        r3.mAdapterState = r5;
        return r3;
    L9:
        Object r6 = this.mRecyclerView.getAdapter();
        if ((r6 instanceof StatefulAdapter) == false) goto L12;
        r3.mAdapterState = ((StatefulAdapter) r6).saveState();
    L12:
        return r3;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View r3) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    @RequiresApi(16)
    public boolean performAccessibilityAction(int r3, Bundle r4) {
        if (this.mAccessibilityProvider.handlesPerformAccessibilityAction(r3, r4) == false) goto L7;
        return this.mAccessibilityProvider.onPerformAccessibilityAction(r3, r4);
    L7:
        return super.performAccessibilityAction(r3, r4);
    }

    public void registerOnPageChangeCallback(@NonNull OnPageChangeCallback r3) {
        this.mExternalPageChangeCallbacks.addOnPageChangeCallback(r3);
    }

    public void removeItemDecoration(@NonNull RecyclerView.ItemDecoration r3) {
        this.mRecyclerView.removeItemDecoration(r3);
    }

    public void removeItemDecorationAt(int r3) {
        this.mRecyclerView.removeItemDecorationAt(r3);
    }

    public void requestTransform() {
        if (this.mPageTransformerAdapter.getPageTransformer() != null) goto L5;
        return;
    L5:
        double r3 = this.mScrollEventAdapter.getRelativeScrollPosition();
        int r4 = (int) r3;
        float r5 = (float) (r3 - ((double) r4));
        this.mPageTransformerAdapter.onPageScrolled(r4, r5, Math.round(getPageSize() * r5));
    }

    public void setAdapter(@Nullable RecyclerView.Adapter r3) {
        RecyclerView.Adapter r4 = this.mRecyclerView.getAdapter();
        this.mAccessibilityProvider.onDetachAdapter(r4);
        unregisterCurrentItemDataSetTracker(r4);
        this.mRecyclerView.setAdapter(r3);
        this.mCurrentItem = 0;
        restorePendingState();
        this.mAccessibilityProvider.onAttachAdapter(r3);
        registerCurrentItemDataSetTracker(r3);
    }

    public void setCurrentItem(int r3) {
        setCurrentItem(r3, true);
    }

    void setCurrentItemInternal(int r9, boolean r10) {
        RecyclerView.Adapter r3 = getAdapter();
        if (r3 != null) goto L9;
        if (this.mPendingCurrentItem == (-1)) goto L19;
        this.mPendingCurrentItem = Math.max(r9, 0);
        return;
    L19:
        return;
    L9:
        if (r3.getItemCount() <= 0) goto L38;
        int r11 = Math.min(Math.max(r9, 0), r3.getItemCount() - 1);
        if (r11 == this.mCurrentItem) goto L14;
    L16:
        int r4 = this.mCurrentItem;
        if (r11 != r4) goto L20;
        if (r10 == false) goto L20;
        return;
    L20:
        double r5 = r4;
        this.mCurrentItem = r11;
        this.mAccessibilityProvider.onSetNewCurrentItem();
        if (this.mScrollEventAdapter.isIdle() == true) goto L23;
        r5 = this.mScrollEventAdapter.getRelativeScrollPosition();
    L23:
        this.mScrollEventAdapter.notifyProgrammaticScroll(r11, r10);
        if (r10 == true) goto L27;
        this.mRecyclerView.scrollToPosition(r11);
        return;
    L27:
        double r6 = r11;
        if (Math.abs(r6 - r5) <= 3.0d) goto L35;
        RecyclerView r12 = this.mRecyclerView;
        if (r6 <= r5) goto L32;
        int r7 = r11 - 3;
    L33:
        r12.scrollToPosition(r7);
        RecyclerView r13 = this.mRecyclerView;
        r13.post(new SmoothScrollToPosition(r11, r13));
        return;
    L32:
        r7 = r11 + 3;
        goto L33
    L35:
        this.mRecyclerView.smoothScrollToPosition(r11);
        return;
    L14:
        if (this.mScrollEventAdapter.isIdle() == false) goto L16;
        return;
    }

    @Override // android.view.View
    @RequiresApi(17)
    public void setLayoutDirection(int r3) {
        super.setLayoutDirection(r3);
        this.mAccessibilityProvider.onSetLayoutDirection();
    }

    public void setOffscreenPageLimit(int r3) {
        if (r3 < 1) goto L5;
    L9:
        this.mOffscreenPageLimit = r3;
        this.mRecyclerView.requestLayout();
        return;
    L5:
        if (r3 == (-1)) goto L9;
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setPageTransformer(@Nullable PageTransformer r4) {
        if (r4 == null) goto L9;
        if (this.mSavedItemAnimatorPresent == true) goto L7;
        this.mSavedItemAnimator = this.mRecyclerView.getItemAnimator();
        this.mSavedItemAnimatorPresent = true;
    L7:
        this.mRecyclerView.setItemAnimator(null);
    L12:
        if (r4 != this.mPageTransformerAdapter.getPageTransformer()) goto L14;
        return;
    L14:
        this.mPageTransformerAdapter.setPageTransformer(r4);
        requestTransform();
        return;
    L9:
        if (this.mSavedItemAnimatorPresent == false) goto L12;
        this.mRecyclerView.setItemAnimator(this.mSavedItemAnimator);
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        goto L12
    }

    public void setUserInputEnabled(boolean r3) {
        this.mUserInputEnabled = r3;
        this.mAccessibilityProvider.onSetUserInputEnabled();
    }

    void snapToPage() {
        View r3 = this.mPagerSnapHelper.findSnapView(this.mLayoutManager);
        if (r3 == null) goto L13;
        int[] r4 = this.mPagerSnapHelper.calculateDistanceToFinalSnap(this.mLayoutManager, r3);
        int r5 = r4[0];
        if (r5 == 0) goto L8;
    L11:
        this.mRecyclerView.smoothScrollBy(r5, r4[1]);
        return;
    L8:
        if (r4[1] != 0) goto L11;
        return;
    }

    public void unregisterOnPageChangeCallback(@NonNull OnPageChangeCallback r3) {
        this.mExternalPageChangeCallbacks.removeOnPageChangeCallback(r3);
    }

    void updateCurrentItem() {
        PagerSnapHelper r3 = this.mPagerSnapHelper;
        if (r3 == null) goto L15;
        View r4 = r3.findSnapView(this.mLayoutManager);
        if (r4 != null) goto L7;
        return;
    L7:
        int r5 = this.mLayoutManager.getPosition(r4);
        if (r5 != this.mCurrentItem) goto L10;
    L12:
        this.mCurrentItemDirty = false;
        return;
    L10:
        if (getScrollState() != 0) goto L12;
        this.mPageChangeEventDispatcher.onPageSelected(r5);
        goto L12
    L15:
        throw new IllegalStateException("Design assumption violated.");
    }

    public void addItemDecoration(@NonNull RecyclerView.ItemDecoration r3, int r4) {
        this.mRecyclerView.addItemDecoration(r3, r4);
    }

    public void setCurrentItem(int r3, boolean r4) {
        if (isFakeDragging() == true) goto L7;
        setCurrentItemInternal(r3, r4);
        return;
    L7:
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    public void setOrientation(int r3) {
        this.mLayoutManager.setOrientation(r3);
        this.mAccessibilityProvider.onSetOrientation();
    }

    public ViewPager2(@NonNull Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new CompositeOnPageChangeCallback(3);
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new AnonymousClass1(this);
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(r4, r5);
    }

    public ViewPager2(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new CompositeOnPageChangeCallback(3);
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new AnonymousClass1(this);
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(r3, r4);
    }

    @RequiresApi(21)
    public ViewPager2(@NonNull Context r3, @Nullable AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.mTmpContainerRect = new Rect();
        this.mTmpChildRect = new Rect();
        this.mExternalPageChangeCallbacks = new CompositeOnPageChangeCallback(3);
        this.mCurrentItemDirty = false;
        this.mCurrentItemDataSetChangeObserver = new AnonymousClass1(this);
        this.mPendingCurrentItem = -1;
        this.mSavedItemAnimator = null;
        this.mSavedItemAnimatorPresent = false;
        this.mUserInputEnabled = true;
        this.mOffscreenPageLimit = -1;
        initialize(r3, r4);
    }
}
