package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentTransaction;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper.ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final AnchorInfo mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final LayoutChunkResult mLayoutChunkResult;
    private LayoutState mLayoutState;
    int mOrientation;
    OrientationHelper mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    static class AnchorInfo {
        int mCoordinate;
        boolean mLayoutFromEnd;
        OrientationHelper mOrientationHelper;
        int mPosition;
        boolean mValid;

        AnchorInfo() {
            reset();
        }

        void assignCoordinateFromPadding() {
            if (this.mLayoutFromEnd == false) goto L5;
            int r3 = this.mOrientationHelper.getEndAfterPadding();
        L6:
            this.mCoordinate = r3;
            return;
        L5:
            r3 = this.mOrientationHelper.getStartAfterPadding();
            goto L6
        }

        public void assignFromView(View r3, int r4) {
            if (this.mLayoutFromEnd == false) goto L5;
            this.mCoordinate = this.mOrientationHelper.getDecoratedEnd(r3) + this.mOrientationHelper.getTotalSpaceChange();
        L6:
            this.mPosition = r4;
            return;
        L5:
            this.mCoordinate = this.mOrientationHelper.getDecoratedStart(r3);
            goto L6
        }

        public void assignFromViewAndKeepVisibleRect(View r5, int r6) {
            int r3 = this.mOrientationHelper.getTotalSpaceChange();
            if (r3 < 0) goto L6;
            assignFromView(r5, r6);
            return;
        L6:
            this.mPosition = r6;
            if (this.mLayoutFromEnd == false) goto L14;
            int r7 = (this.mOrientationHelper.getEndAfterPadding() - r3) - this.mOrientationHelper.getDecoratedEnd(r5);
            this.mCoordinate = this.mOrientationHelper.getEndAfterPadding() - r7;
            if (r7 <= 0) goto L20;
            int r4 = this.mCoordinate - this.mOrientationHelper.getDecoratedMeasurement(r5);
            int r8 = this.mOrientationHelper.getStartAfterPadding();
            int r9 = r4 - (r8 + Math.min(this.mOrientationHelper.getDecoratedStart(r5) - r8, 0));
            if (r9 >= 0) goto L21;
            this.mCoordinate += Math.min(r7, -r9);
            return;
        L21:
            return;
        L20:
            return;
        L14:
            int r10 = this.mOrientationHelper.getDecoratedStart(r5);
            int r11 = r10 - this.mOrientationHelper.getStartAfterPadding();
            this.mCoordinate = r10;
            if (r11 <= 0) goto L22;
            int r12 = (this.mOrientationHelper.getEndAfterPadding() - Math.min(0, (this.mOrientationHelper.getEndAfterPadding() - r3) - this.mOrientationHelper.getDecoratedEnd(r5))) - (r10 + this.mOrientationHelper.getDecoratedMeasurement(r5));
            if (r12 >= 0) goto L23;
            this.mCoordinate -= Math.min(r11, -r12);
            return;
        L23:
            return;
        }

        boolean isViewValidAsAnchor(View r3, RecyclerView.State r4) {
            RecyclerView.LayoutParams r5 = (RecyclerView.LayoutParams) r3.getLayoutParams();
            if (r5.isItemRemoved() == false) goto L5;
            return false;
        L5:
            if (r5.getViewLayoutPosition() >= 0) goto L7;
            return false;
        L7:
            if (r5.getViewLayoutPosition() >= r4.getItemCount()) goto L13;
            return true;
        L13:
            return false;
        }

        void reset() {
            this.mPosition = -1;
            this.mCoordinate = Integer.MIN_VALUE;
            this.mLayoutFromEnd = false;
            this.mValid = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.mPosition + ", mCoordinate=" + this.mCoordinate + ", mLayoutFromEnd=" + this.mLayoutFromEnd + ", mValid=" + this.mValid + '}';
        }
    }

    protected static class LayoutChunkResult {
        public int mConsumed;
        public boolean mFinished;
        public boolean mFocusable;
        public boolean mIgnoreConsumed;

        protected LayoutChunkResult() {
        }

        void resetInternal() {
            this.mConsumed = 0;
            this.mFinished = false;
            this.mIgnoreConsumed = false;
            this.mFocusable = false;
        }
    }

    static class LayoutState {
        static final int INVALID_LAYOUT = Integer.MIN_VALUE;
        static final int ITEM_DIRECTION_HEAD = -1;
        static final int ITEM_DIRECTION_TAIL = 1;
        static final int LAYOUT_END = 1;
        static final int LAYOUT_START = -1;
        static final int SCROLLING_OFFSET_NaN = Integer.MIN_VALUE;
        static final String TAG = "LLM#LayoutState";
        int mAvailable;
        int mCurrentPosition;
        int mExtraFillSpace;
        boolean mInfinite;
        boolean mIsPreLayout;
        int mItemDirection;
        int mLastScrollDelta;
        int mLayoutDirection;
        int mNoRecycleSpace;
        int mOffset;
        boolean mRecycle;
        List<RecyclerView.ViewHolder> mScrapList;
        int mScrollingOffset;

        LayoutState() {
            this.mRecycle = true;
            this.mExtraFillSpace = 0;
            this.mNoRecycleSpace = 0;
            this.mIsPreLayout = false;
            this.mScrapList = null;
        }

        private View nextViewFromScrapList() {
            int r3 = this.mScrapList.size();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L12;
            View r5 = this.mScrapList.get(r4).itemView;
            RecyclerView.LayoutParams r6 = (RecyclerView.LayoutParams) r5.getLayoutParams();
            if (r6.isItemRemoved() == true) goto L11;
            if (this.mCurrentPosition != r6.getViewLayoutPosition()) goto L11;
            assignPositionFromScrapList(r5);
            return r5;
        L11:
            r4 = r4 + 1;
            goto L3
        L12:
            return null;
        }

        public void assignPositionFromScrapList() {
            assignPositionFromScrapList(null);
        }

        boolean hasMore(RecyclerView.State r3) {
            int r4 = this.mCurrentPosition;
            if (r4 >= 0) goto L5;
            return false;
        L5:
            if (r4 >= r3.getItemCount()) goto L10;
            return true;
        L10:
            return false;
        }

        void log() {
            Log.d(TAG, "avail:" + this.mAvailable + ", ind:" + this.mCurrentPosition + ", dir:" + this.mItemDirection + ", offset:" + this.mOffset + ", layoutDir:" + this.mLayoutDirection);
        }

        View next(RecyclerView.Recycler r3) {
            if (this.mScrapList != null) goto L5;
            View r4 = r3.getViewForPosition(this.mCurrentPosition);
            this.mCurrentPosition += this.mItemDirection;
            return r4;
        L5:
            return nextViewFromScrapList();
        }

        public View nextViewInLimitedList(View r8) {
            int r3 = this.mScrapList.size();
            View r4 = null;
            int r5 = Integer.MAX_VALUE;
            int r6 = 0;
        L3:
            if (r6 >= r3) goto L17;
            View r7 = this.mScrapList.get(r6).itemView;
            RecyclerView.LayoutParams r9 = (RecyclerView.LayoutParams) r7.getLayoutParams();
            if (r7 == r8) goto L16;
            if (r9.isItemRemoved() == true) goto L16;
            int r10 = (r9.getViewLayoutPosition() - this.mCurrentPosition) * this.mItemDirection;
            if (r10 < 0) goto L16;
            if (r10 >= r5) goto L16;
            if (r10 == 0) goto L14;
            r4 = r7;
            r5 = r10;
            goto L16
        L14:
            return r7;
        L16:
            r6 = r6 + 1;
            goto L3
        L17:
            return r4;
        }

        public void assignPositionFromScrapList(View r3) {
            View r4 = nextViewInLimitedList(r3);
            if (r4 != null) goto L6;
            this.mCurrentPosition = -1;
            return;
        L6:
            this.mCurrentPosition = ((RecyclerView.LayoutParams) r4.getLayoutParams()).getViewLayoutPosition();
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean mAnchorLayoutFromEnd;
        int mAnchorOffset;
        int mAnchorPosition;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        boolean hasValidAnchor() {
            if (this.mAnchorPosition < 0) goto L6;
            return true;
        L6:
            return false;
        }

        void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeInt(this.mAnchorPosition);
            r3.writeInt(this.mAnchorOffset);
            r3.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
        }

        SavedState(Parcel r3) {
            this.mAnchorPosition = r3.readInt();
            this.mAnchorOffset = r3.readInt();
            boolean r4 = true;
            if (r3.readInt() == 1) goto L6;
            r4 = false;
        L6:
            this.mAnchorLayoutFromEnd = r4;
        }

        public SavedState(SavedState r3) {
            this.mAnchorPosition = r3.mAnchorPosition;
            this.mAnchorOffset = r3.mAnchorOffset;
            this.mAnchorLayoutFromEnd = r3.mAnchorLayoutFromEnd;
        }
    }

    public LinearLayoutManager(Context r3) {
        this(r3, 1, false);
    }

    private int computeScrollExtent(RecyclerView.State r7) {
        if (getChildCount() != 0) goto L6;
        return 0;
    L6:
        ensureLayoutState();
        return ScrollbarHelper.computeScrollExtent(r7, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollOffset(RecyclerView.State r8) {
        if (getChildCount() != 0) goto L6;
        return 0;
    L6:
        ensureLayoutState();
        return ScrollbarHelper.computeScrollOffset(r8, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollRange(RecyclerView.State r7) {
        if (getChildCount() != 0) goto L6;
        return 0;
    L6:
        ensureLayoutState();
        return ScrollbarHelper.computeScrollRange(r7, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        if (this.mShouldReverseLayout == false) goto L7;
        return findFirstPartiallyOrCompletelyInvisibleChild();
    L7:
        return findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        if (this.mShouldReverseLayout == false) goto L7;
        return findLastPartiallyOrCompletelyInvisibleChild();
    L7:
        return findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private int fixLayoutEndGap(int r3, RecyclerView.Recycler r4, RecyclerView.State r5, boolean r6) {
        int r7 = this.mOrientationHelper.getEndAfterPadding() - r3;
        if (r7 <= 0) goto L11;
        int r8 = -scrollBy(-r7, r4, r5);
        int r9 = r3 + r8;
        if (r6 == false) goto L10;
        int r10 = this.mOrientationHelper.getEndAfterPadding() - r9;
        if (r10 <= 0) goto L10;
        this.mOrientationHelper.offsetChildren(r10);
        return r10 + r8;
    L10:
        return r8;
    L11:
        return 0;
    }

    private int fixLayoutStartGap(int r3, RecyclerView.Recycler r4, RecyclerView.State r5, boolean r6) {
        int r7 = r3 - this.mOrientationHelper.getStartAfterPadding();
        if (r7 <= 0) goto L10;
        int r8 = -scrollBy(r7, r4, r5);
        int r9 = r3 + r8;
        if (r6 == false) goto L12;
        int r10 = r9 - this.mOrientationHelper.getStartAfterPadding();
        if (r10 <= 0) goto L13;
        this.mOrientationHelper.offsetChildren(-r10);
        return r8 - r10;
    L13:
        return r8;
    L12:
        return r8;
    L10:
        return 0;
    }

    private View getChildClosestToEnd() {
        if (this.mShouldReverseLayout == false) goto L5;
        int r3 = 0;
    L7:
        return getChildAt(r3);
    L5:
        r3 = getChildCount() - 1;
        goto L7
    }

    private View getChildClosestToStart() {
        if (this.mShouldReverseLayout == false) goto L5;
        int r3 = getChildCount() - 1;
    L7:
        return getChildAt(r3);
    L5:
        r3 = 0;
        goto L7
    }

    private void layoutForPredictiveAnimations(RecyclerView.Recycler r11, RecyclerView.State r12, int r13, int r14) {
        if (r12.willRunPredictiveAnimations() == true) goto L5;
        return;
    L5:
        if (getChildCount() != 0) goto L7;
        return;
    L7:
        if (r12.isPreLayout() == false) goto L9;
        return;
    L9:
        if (supportsPredictiveItemAnimations() == false) goto L39;
        List<RecyclerView.ViewHolder> r3 = r11.getScrapList();
        int r4 = r3.size();
        int r5 = getPosition(getChildAt(0));
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
    L12:
        if (r6 >= r4) goto L25;
        RecyclerView.ViewHolder r9 = r3.get(r6);
        if (r9.isRemoved() == true) goto L24;
        if (r9.getLayoutPosition() >= r5) goto L19;
        boolean r10 = true;
    L21:
        if (r10 == this.mShouldReverseLayout) goto L23;
        r7 = r7 + this.mOrientationHelper.getDecoratedMeasurement(r9.itemView);
        goto L24
    L23:
        r8 = r8 + this.mOrientationHelper.getDecoratedMeasurement(r9.itemView);
        goto L24
    L19:
        r10 = false;
    L24:
        r6 = r6 + 1;
        goto L12
    L25:
        this.mLayoutState.mScrapList = r3;
        if (r7 <= 0) goto L28;
        updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), r13);
        LayoutState r15 = this.mLayoutState;
        r15.mExtraFillSpace = r7;
        r15.mAvailable = 0;
        r15.assignPositionFromScrapList();
        fill(r11, this.mLayoutState, r12, false);
    L28:
        if (r8 <= 0) goto L30;
        updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), r14);
        LayoutState r16 = this.mLayoutState;
        r16.mExtraFillSpace = r8;
        r16.mAvailable = 0;
        r16.assignPositionFromScrapList();
        fill(r11, this.mLayoutState, r12, false);
    L30:
        this.mLayoutState.mScrapList = null;
        return;
    }

    private void logChildren() {
        Log.d(TAG, "internal representation of views on the screen");
        int r3 = 0;
    L4:
        if (r3 >= getChildCount()) goto L6;
        View r4 = getChildAt(r3);
        Log.d(TAG, "item " + getPosition(r4) + ", coord:" + this.mOrientationHelper.getDecoratedStart(r4));
        r3 = r3 + 1;
        goto L4
    L6:
        Log.d(TAG, "==============");
    }

    private void recycleByLayoutState(RecyclerView.Recycler r4, LayoutState r5) {
        if (r5.mRecycle == true) goto L5;
        return;
    L5:
        if (r5.mInfinite == true) goto L14;
        int r3 = r5.mScrollingOffset;
        int r6 = r5.mNoRecycleSpace;
        if (r5.mLayoutDirection != (-1)) goto L11;
        recycleViewsFromEnd(r4, r3, r6);
        return;
    L11:
        recycleViewsFromStart(r4, r3, r6);
        return;
    }

    private void recycleChildren(RecyclerView.Recycler r3, int r4, int r5) {
        if (r4 == r5) goto L10;
        if (r5 <= r4) goto L8;
        int r6 = r5 - 1;
    L6:
        if (r6 < r4) goto L13;
        removeAndRecycleViewAt(r6, r3);
        r6 = r6 - 1;
        goto L6
    L13:
        return;
    L8:
        if (r4 <= r5) goto L14;
        removeAndRecycleViewAt(r4, r3);
        r4 = r4 - 1;
        goto L8
    L14:
        return;
    }

    private void recycleViewsFromEnd(RecyclerView.Recycler r5, int r6, int r7) {
        int r3 = getChildCount();
        if (r6 < 0) goto L33;
        int r4 = (this.mOrientationHelper.getEnd() - r6) + r7;
        if (this.mShouldReverseLayout == false) goto L17;
        int r8 = 0;
    L8:
        if (r8 >= r3) goto L34;
        View r9 = getChildAt(r8);
        if (this.mOrientationHelper.getDecoratedStart(r9) < r4) goto L15;
        if (this.mOrientationHelper.getTransformedStartWithDecoration(r9) < r4) goto L15;
        r8 = r8 + 1;
    L15:
        recycleChildren(r5, 0, r8);
        return;
    L34:
        return;
    L17:
        int r10 = r3 - 1;
        int r11 = r10;
    L18:
        if (r11 < 0) goto L35;
        View r12 = getChildAt(r11);
        if (this.mOrientationHelper.getDecoratedStart(r12) < r4) goto L25;
        if (this.mOrientationHelper.getTransformedStartWithDecoration(r12) < r4) goto L25;
        r11 = r11 - 1;
    L25:
        recycleChildren(r5, r10, r11);
        return;
    L35:
        return;
    }

    private void recycleViewsFromStart(RecyclerView.Recycler r5, int r6, int r7) {
        if (r6 < 0) goto L32;
        int r8 = r6 - r7;
        int r9 = getChildCount();
        if (this.mShouldReverseLayout == false) goto L16;
        int r10 = r9 - 1;
        int r3 = r10;
    L7:
        if (r3 < 0) goto L33;
        View r4 = getChildAt(r3);
        if (this.mOrientationHelper.getDecoratedEnd(r4) > r8) goto L14;
        if (this.mOrientationHelper.getTransformedEndWithDecoration(r4) > r8) goto L14;
        r3 = r3 - 1;
    L14:
        recycleChildren(r5, r10, r3);
        return;
    L33:
        return;
    L16:
        int r11 = 0;
    L17:
        if (r11 >= r9) goto L34;
        View r12 = getChildAt(r11);
        if (this.mOrientationHelper.getDecoratedEnd(r12) > r8) goto L24;
        if (this.mOrientationHelper.getTransformedEndWithDecoration(r12) > r8) goto L24;
        r11 = r11 + 1;
    L24:
        recycleChildren(r5, 0, r11);
        return;
    L34:
        return;
    }

    private void resolveShouldLayoutReverse() {
        if (this.mOrientation != 1) goto L5;
    L9:
        this.mShouldReverseLayout = this.mReverseLayout;
        return;
    L5:
        if (isLayoutRTL() == false) goto L9;
        this.mShouldReverseLayout = !this.mReverseLayout;
    }

    private boolean updateAnchorFromChildren(RecyclerView.Recycler r6, RecyclerView.State r7, AnchorInfo r8) {
        boolean r3 = false;
        if (getChildCount() != 0) goto L5;
        return false;
    L5:
        View r4 = getFocusedChild();
        if (r4 != null) goto L8;
    L11:
        boolean r5 = this.mLastStackFromEnd;
        boolean r9 = this.mStackFromEnd;
        if (r5 == r9) goto L14;
        return false;
    L14:
        View r10 = findReferenceChild(r6, r7, r8.mLayoutFromEnd, r9);
        if (r10 == null) goto L35;
        r8.assignFromView(r10, getPosition(r10));
        if (r7.isPreLayout() == false) goto L19;
    L34:
        return true;
    L19:
        if (supportsPredictiveItemAnimations() == false) goto L34;
        int r11 = this.mOrientationHelper.getDecoratedStart(r10);
        int r12 = this.mOrientationHelper.getDecoratedEnd(r10);
        int r13 = this.mOrientationHelper.getStartAfterPadding();
        int r14 = this.mOrientationHelper.getEndAfterPadding();
        if (r12 > r13) goto L24;
        if (r11 >= r13) goto L24;
        boolean r15 = true;
    L25:
        if (r11 < r14) goto L28;
        if (r12 <= r14) goto L28;
        r3 = true;
    L28:
        if (r15 == true) goto L31;
        if (r3 == false) goto L34;
    L31:
        if (r8.mLayoutFromEnd == false) goto L33;
        r13 = r14;
    L33:
        r8.mCoordinate = r13;
    L24:
        r15 = false;
        goto L25
    L35:
        return false;
    L8:
        if (r8.isViewValidAsAnchor(r4, r7) == false) goto L11;
        r8.assignFromViewAndKeepVisibleRect(r4, getPosition(r4));
        return true;
    }

    private boolean updateAnchorFromPendingData(RecyclerView.State r5, AnchorInfo r6) {
        boolean r3 = false;
        if (r5.isPreLayout() == true) goto L60;
        int r4 = this.mPendingScrollPosition;
        if (r4 == (-1)) goto L60;
        if (r4 >= 0) goto L10;
    L59:
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        goto L60
    L10:
        if (r4 >= r5.getItemCount()) goto L59;
        r6.mPosition = this.mPendingScrollPosition;
        SavedState r7 = this.mPendingSavedState;
        if (r7 == null) goto L22;
        if (r7.hasValidAnchor() == false) goto L22;
        boolean r8 = this.mPendingSavedState.mAnchorLayoutFromEnd;
        r6.mLayoutFromEnd = r8;
        if (r8 == false) goto L19;
        r6.mCoordinate = this.mOrientationHelper.getEndAfterPadding() - this.mPendingSavedState.mAnchorOffset;
    L20:
        return true;
    L19:
        r6.mCoordinate = this.mOrientationHelper.getStartAfterPadding() + this.mPendingSavedState.mAnchorOffset;
    L22:
        if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) goto L54;
        View r9 = findViewByPosition(this.mPendingScrollPosition);
        if (r9 == null) goto L43;
        if (this.mOrientationHelper.getDecoratedMeasurement(r9) <= this.mOrientationHelper.getTotalSpace()) goto L30;
        r6.assignCoordinateFromPadding();
        return true;
    L30:
        if ((this.mOrientationHelper.getDecoratedStart(r9) - this.mOrientationHelper.getStartAfterPadding()) >= 0) goto L34;
        r6.mCoordinate = this.mOrientationHelper.getStartAfterPadding();
        r6.mLayoutFromEnd = false;
        return true;
    L34:
        if ((this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(r9)) >= 0) goto L38;
        r6.mCoordinate = this.mOrientationHelper.getEndAfterPadding();
        r6.mLayoutFromEnd = true;
        return true;
    L38:
        if (r6.mLayoutFromEnd == false) goto L40;
        int r10 = this.mOrientationHelper.getDecoratedEnd(r9) + this.mOrientationHelper.getTotalSpaceChange();
    L41:
        r6.mCoordinate = r10;
    L53:
        return true;
    L40:
        r10 = this.mOrientationHelper.getDecoratedStart(r9);
        goto L41
    L43:
        if (getChildCount() > 0) goto L45;
    L52:
        r6.assignCoordinateFromPadding();
        goto L53
    L45:
        if (this.mPendingScrollPosition >= getPosition(getChildAt(0))) goto L47;
        boolean r11 = true;
    L49:
        if (r11 != this.mShouldReverseLayout) goto L51;
        r3 = true;
    L51:
        r6.mLayoutFromEnd = r3;
        goto L52
    L47:
        r11 = false;
        goto L49
    L54:
        boolean r12 = this.mShouldReverseLayout;
        r6.mLayoutFromEnd = r12;
        if (r12 == false) goto L57;
        r6.mCoordinate = this.mOrientationHelper.getEndAfterPadding() - this.mPendingScrollPositionOffset;
    L58:
        return true;
    L57:
        r6.mCoordinate = this.mOrientationHelper.getStartAfterPadding() + this.mPendingScrollPositionOffset;
    L60:
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.Recycler r3, RecyclerView.State r4, AnchorInfo r5) {
        if (updateAnchorFromPendingData(r4, r5) == false) goto L6;
        return;
    L6:
        if (updateAnchorFromChildren(r3, r4, r5) == false) goto L8;
        return;
    L8:
        r5.assignCoordinateFromPadding();
        if (this.mStackFromEnd == false) goto L11;
        int r6 = r4.getItemCount() - 1;
    L12:
        r5.mPosition = r6;
        return;
    L11:
        r6 = 0;
        goto L12
    }

    private void updateLayoutState(int r5, int r6, boolean r7, RecyclerView.State r8) {
        this.mLayoutState.mInfinite = resolveIsInfinite();
        this.mLayoutState.mLayoutDirection = r5;
        int[] r3 = this.mReusableIntPair;
        boolean r4 = false;
        r3[0] = 0;
        int r9 = 1;
        r3[1] = 0;
        calculateExtraLayoutSpace(r8, r3);
        int r10 = Math.max(0, this.mReusableIntPair[0]);
        int r11 = Math.max(0, this.mReusableIntPair[1]);
        if (r5 != 1) goto L5;
        r4 = true;
    L5:
        LayoutState r12 = this.mLayoutState;
        if (r4 == false) goto L8;
        int r13 = r11;
    L9:
        r12.mExtraFillSpace = r13;
        if (r4 == true) goto L13;
        r10 = r11;
    L13:
        r12.mNoRecycleSpace = r10;
        if (r4 == false) goto L19;
        r12.mExtraFillSpace = r13 + this.mOrientationHelper.getEndPadding();
        View r14 = getChildClosestToEnd();
        LayoutState r15 = this.mLayoutState;
        if (this.mShouldReverseLayout == false) goto L18;
        r9 = -1;
    L18:
        r15.mItemDirection = r9;
        int r16 = getPosition(r14);
        LayoutState r17 = this.mLayoutState;
        r15.mCurrentPosition = r16 + r17.mItemDirection;
        r17.mOffset = this.mOrientationHelper.getDecoratedEnd(r14);
        int r18 = this.mOrientationHelper.getDecoratedEnd(r14) - this.mOrientationHelper.getEndAfterPadding();
    L24:
        LayoutState r19 = this.mLayoutState;
        r19.mAvailable = r6;
        if (r7 == false) goto L27;
        r19.mAvailable = r6 - r18;
    L27:
        r19.mScrollingOffset = r18;
        return;
    L19:
        View r20 = getChildClosestToStart();
        this.mLayoutState.mExtraFillSpace += this.mOrientationHelper.getStartAfterPadding();
        LayoutState r21 = this.mLayoutState;
        if (this.mShouldReverseLayout == true) goto L23;
        r9 = -1;
    L23:
        r21.mItemDirection = r9;
        int r22 = getPosition(r20);
        LayoutState r23 = this.mLayoutState;
        r21.mCurrentPosition = r22 + r23.mItemDirection;
        r23.mOffset = this.mOrientationHelper.getDecoratedStart(r20);
        r18 = (-this.mOrientationHelper.getDecoratedStart(r20)) + this.mOrientationHelper.getStartAfterPadding();
        goto L24
    L8:
        r13 = r10;
        goto L9
    }

    private void updateLayoutStateToFillEnd(AnchorInfo r3) {
        updateLayoutStateToFillEnd(r3.mPosition, r3.mCoordinate);
    }

    private void updateLayoutStateToFillStart(AnchorInfo r3) {
        updateLayoutStateToFillStart(r3.mPosition, r3.mCoordinate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String r3) {
        if (this.mPendingSavedState != null) goto L6;
        super.assertNotInLayoutOrScroll(r3);
        return;
    }

    protected void calculateExtraLayoutSpace(@NonNull RecyclerView.State r4, @NonNull int[] r5) {
        int r6 = getExtraLayoutSpace(r4);
        if (this.mLayoutState.mLayoutDirection != (-1)) goto L5;
        int r3 = 0;
    L6:
        r5[0] = r6;
        r5[1] = r3;
        return;
    L5:
        r3 = r6;
        r6 = 0;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.mOrientation != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.mOrientation != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int r3, int r4, RecyclerView.State r5, RecyclerView.LayoutManager.LayoutPrefetchRegistry r6) {
        if (this.mOrientation == 0) goto L7;
        r3 = r4;
    L7:
        if (getChildCount() == 0) goto L16;
        if (r3 == 0) goto L17;
        ensureLayoutState();
        if (r3 <= 0) goto L13;
        int r7 = 1;
    L14:
        updateLayoutState(r7, Math.abs(r3), true, r5);
        collectPrefetchPositionsForLayoutState(r5, this.mLayoutState, r6);
        return;
    L13:
        r7 = -1;
        goto L14
    L17:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectInitialPrefetchPositions(int r6, RecyclerView.LayoutManager.LayoutPrefetchRegistry r7) {
        SavedState r3 = this.mPendingSavedState;
        int r4 = -1;
        if (r3 != null) goto L5;
    L7:
        resolveShouldLayoutReverse();
        boolean r5 = this.mShouldReverseLayout;
        int r8 = this.mPendingScrollPosition;
        if (r8 != (-1)) goto L12;
        if (r5 == false) goto L11;
        r8 = r6 - 1;
        goto L12
    L11:
        r8 = 0;
    L12:
        if (r5 == true) goto L15;
        r4 = 1;
    L15:
        int r9 = 0;
    L17:
        if (r9 >= this.mInitialPrefetchItemCount) goto L21;
        if (r8 < 0) goto L25;
        if (r8 >= r6) goto L26;
        r7.addPosition(r8, 0);
        r8 = r8 + r4;
        r9 = r9 + 1;
        goto L17
    L26:
        return;
    L25:
        return;
    L21:
        return;
    L5:
        if (r3.hasValidAnchor() == false) goto L7;
        SavedState r10 = this.mPendingSavedState;
        r5 = r10.mAnchorLayoutFromEnd;
        r8 = r10.mAnchorPosition;
        goto L12
    }

    void collectPrefetchPositionsForLayoutState(RecyclerView.State r3, LayoutState r4, RecyclerView.LayoutManager.LayoutPrefetchRegistry r5) {
        int r6 = r4.mCurrentPosition;
        if (r6 >= 0) goto L5;
        return;
    L5:
        if (r6 >= r3.getItemCount()) goto L9;
        r5.addPosition(r6, Math.max(0, r4.mScrollingOffset));
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State r3) {
        return computeScrollExtent(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State r3) {
        return computeScrollOffset(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State r3) {
        return computeScrollRange(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int r4) {
        if (getChildCount() != 0) goto L6;
        return null;
    L6:
        boolean r3 = false;
        int r5 = 1;
        if (r4 >= getPosition(getChildAt(0))) goto L10;
        r3 = true;
    L10:
        if (r3 == this.mShouldReverseLayout) goto L13;
        r5 = -1;
    L13:
        if (this.mOrientation != 0) goto L17;
        return new PointF(r5, 0.0f);
    L17:
        return new PointF(0.0f, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State r3) {
        return computeScrollExtent(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State r3) {
        return computeScrollOffset(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State r3) {
        return computeScrollRange(r3);
    }

    int convertFocusDirectionToLayoutDirection(int r5) {
        if (r5 == 1) goto L39;
        if (r5 == 2) goto L32;
        if (r5 == 17) goto L28;
        if (r5 == 33) goto L24;
        if (r5 == 66) goto L20;
        if (r5 == 130) goto L16;
        return Integer.MIN_VALUE;
    L16:
        if (this.mOrientation != 1) goto L18;
        return 1;
    L18:
        return Integer.MIN_VALUE;
    L20:
        if (this.mOrientation != 0) goto L22;
        return 1;
    L22:
        return Integer.MIN_VALUE;
    L24:
        if (this.mOrientation != 1) goto L26;
        return -1;
    L26:
        return Integer.MIN_VALUE;
    L28:
        if (this.mOrientation != 0) goto L30;
        return -1;
    L30:
        return Integer.MIN_VALUE;
    L32:
        if (this.mOrientation != 1) goto L35;
        return 1;
    L35:
        if (isLayoutRTL() == false) goto L37;
        return -1;
    L37:
        return 1;
    L39:
        if (this.mOrientation != 1) goto L42;
        return -1;
    L42:
        if (isLayoutRTL() == false) goto L44;
        return 1;
    L44:
        return -1;
    }

    LayoutState createLayoutState() {
        return new LayoutState();
    }

    void ensureLayoutState() {
        if (this.mLayoutState != null) goto L6;
        this.mLayoutState = createLayoutState();
        return;
    }

    int fill(RecyclerView.Recycler r8, LayoutState r9, RecyclerView.State r10, boolean r11) {
        int r3 = r9.mAvailable;
        int r4 = r9.mScrollingOffset;
        if (r4 == Integer.MIN_VALUE) goto L7;
        if (r3 >= 0) goto L6;
        r9.mScrollingOffset = r4 + r3;
    L6:
        recycleByLayoutState(r8, r9);
    L7:
        int r5 = r9.mAvailable + r9.mExtraFillSpace;
        LayoutChunkResult r6 = this.mLayoutChunkResult;
    L9:
        if (r9.mInfinite == true) goto L12;
        if (r5 > 0) goto L12;
    L33:
        return r3 - r9.mAvailable;
    L12:
        if (r9.hasMore(r10) == false) goto L33;
        r6.resetInternal();
        layoutChunk(r8, r10, r9, r6);
        if (r6.mFinished == true) goto L33;
        r9.mOffset += r6.mConsumed * r9.mLayoutDirection;
        if (r6.mIgnoreConsumed == true) goto L19;
    L22:
        int r7 = r9.mAvailable;
        int r12 = r6.mConsumed;
        r9.mAvailable = r7 - r12;
        r5 = r5 - r12;
    L23:
        int r13 = r9.mScrollingOffset;
        if (r13 == Integer.MIN_VALUE) goto L29;
        int r14 = r13 + r6.mConsumed;
        r9.mScrollingOffset = r14;
        int r15 = r9.mAvailable;
        if (r15 >= 0) goto L28;
        r9.mScrollingOffset = r14 + r15;
    L28:
        recycleByLayoutState(r8, r9);
    L29:
        if (r11 == false) goto L9;
        if (r6.mFocusable == false) goto L9;
    L19:
        if (r9.mScrapList != null) goto L22;
        if (r10.isPreLayout() == true) goto L23;
        goto L22
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View r3 = findOneVisibleChild(0, getChildCount(), true, false);
        if (r3 != null) goto L7;
        return -1;
    L7:
        return getPosition(r3);
    }

    View findFirstVisibleChildClosestToEnd(boolean r3, boolean r4) {
        if (this.mShouldReverseLayout == false) goto L7;
        return findOneVisibleChild(0, getChildCount(), r3, r4);
    L7:
        return findOneVisibleChild(getChildCount() - 1, -1, r3, r4);
    }

    View findFirstVisibleChildClosestToStart(boolean r3, boolean r4) {
        if (this.mShouldReverseLayout == false) goto L7;
        return findOneVisibleChild(getChildCount() - 1, -1, r3, r4);
    L7:
        return findOneVisibleChild(0, getChildCount(), r3, r4);
    }

    public int findFirstVisibleItemPosition() {
        View r3 = findOneVisibleChild(0, getChildCount(), false, true);
        if (r3 != null) goto L7;
        return -1;
    L7:
        return getPosition(r3);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View r3 = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (r3 != null) goto L6;
        return -1;
    L6:
        return getPosition(r3);
    }

    public int findLastVisibleItemPosition() {
        View r3 = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (r3 != null) goto L6;
        return -1;
    L6:
        return getPosition(r3);
    }

    View findOnePartiallyOrCompletelyInvisibleChild(int r4, int r5) {
        ensureLayoutState();
        if (r5 > r4) goto L7;
        if (r5 < r4) goto L7;
        return getChildAt(r4);
    L7:
        if (this.mOrientationHelper.getDecoratedStart(getChildAt(r4)) >= this.mOrientationHelper.getStartAfterPadding()) goto L9;
        int r3 = 16644;
        int r6 = 16388;
    L11:
        if (this.mOrientation != 0) goto L15;
        return this.mHorizontalBoundCheck.findOneViewWithinBoundFlags(r4, r5, r3, r6);
    L15:
        return this.mVerticalBoundCheck.findOneViewWithinBoundFlags(r4, r5, r3, r6);
    L9:
        r3 = 4161;
        r6 = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
        goto L11
    }

    View findOneVisibleChild(int r3, int r4, boolean r5, boolean r6) {
        ensureLayoutState();
        int r7 = 320;
        if (r5 == false) goto L5;
        int r8 = 24579;
    L6:
        if (r6 == true) goto L10;
        r7 = 0;
    L10:
        if (this.mOrientation != 0) goto L14;
        return this.mHorizontalBoundCheck.findOneViewWithinBoundFlags(r3, r4, r8, r7);
    L14:
        return this.mVerticalBoundCheck.findOneViewWithinBoundFlags(r3, r4, r8, r7);
    L5:
        r8 = 320;
        goto L6
    }

    View findReferenceChild(RecyclerView.Recycler r17, RecyclerView.State r18, boolean r19, boolean r20) {
        ensureLayoutState();
        int r3 = getChildCount();
        if (r20 == false) goto L5;
        int r4 = getChildCount() - 1;
        int r5 = -1;
        int r6 = -1;
    L6:
        int r7 = r18.getItemCount();
        int r8 = this.mOrientationHelper.getStartAfterPadding();
        int r9 = this.mOrientationHelper.getEndAfterPadding();
        View r10 = null;
        View r11 = null;
        View r12 = null;
    L7:
        if (r4 == r5) goto L37;
        View r13 = getChildAt(r4);
        int r14 = getPosition(r13);
        int r15 = this.mOrientationHelper.getDecoratedStart(r13);
        int r16 = this.mOrientationHelper.getDecoratedEnd(r13);
        if (r14 < 0) goto L36;
        if (r14 >= r7) goto L36;
        if (((RecyclerView.LayoutParams) r13.getLayoutParams()).isItemRemoved() == false) goto L15;
        if (r12 != null) goto L36;
        r12 = r13;
        goto L36
    L15:
        if (r16 > r8) goto L18;
        if (r15 >= r8) goto L18;
        boolean r110 = true;
    L19:
        if (r15 < r9) goto L22;
        if (r16 <= r9) goto L22;
        boolean r111 = true;
    L23:
        if (r110 == true) goto L27;
        if (r111 == true) goto L27;
        return r13;
    L27:
        if (r19 == false) goto L32;
        if (r111 == true) goto L33;
        if (r10 != null) goto L36;
    L35:
        r10 = r13;
    L33:
        r11 = r13;
        goto L36
    L32:
        if (r110 == true) goto L33;
        if (r10 != null) goto L36;
    L22:
        r111 = false;
    L18:
        r110 = false;
    L36:
        r4 = r4 + r6;
        goto L7
    L37:
        if (r10 == null) goto L39;
        return r10;
    L39:
        if (r11 == null) goto L41;
        return r11;
    L41:
        return r12;
    L5:
        r5 = r3;
        r4 = 0;
        r6 = 1;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int r3) {
        int r4 = getChildCount();
        if (r4 != 0) goto L6;
        return null;
    L6:
        int r5 = r3 - getPosition(getChildAt(0));
        if (r5 < 0) goto L13;
        if (r5 >= r4) goto L13;
        View r6 = getChildAt(r5);
        if (getPosition(r6) != r3) goto L13;
        return r6;
    L13:
        return super.findViewByPosition(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Deprecated
    protected int getExtraLayoutSpace(RecyclerView.State r3) {
        if (r3.hasTargetScrollPosition() == true) goto L5;
        return 0;
    L5:
        return this.mOrientationHelper.getTotalSpace();
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    protected boolean isLayoutRTL() {
        if (getLayoutDirection() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    void layoutChunk(RecyclerView.Recycler r7, RecyclerView.State r8, LayoutState r9, LayoutChunkResult r10) {
        View r3 = r9.next(r7);
        if (r3 != null) goto L6;
        r10.mFinished = true;
        return;
    L6:
        RecyclerView.LayoutParams r11 = (RecyclerView.LayoutParams) r3.getLayoutParams();
        if (r9.mScrapList != null) goto L15;
        boolean r4 = this.mShouldReverseLayout;
        if (r9.mLayoutDirection != (-1)) goto L11;
        boolean r5 = true;
    L12:
        if (r4 != r5) goto L14;
        addView(r3);
    L22:
        measureChildWithMargins(r3, 0, 0);
        r10.mConsumed = this.mOrientationHelper.getDecoratedMeasurement(r3);
        if (this.mOrientation == 1) goto L25;
        int r6 = getPaddingTop();
        int r12 = this.mOrientationHelper.getDecoratedMeasurementInOther(r3) + r6;
        if (r9.mLayoutDirection != (-1)) goto L38;
        int r13 = r9.mOffset;
        int r14 = r13 - r10.mConsumed;
        int r15 = r13;
    L37:
        int r16 = r6;
    L39:
        layoutDecoratedWithMargins(r3, r14, r16, r15, r12);
        if (r11.isItemRemoved() == false) goto L42;
    L43:
        r10.mIgnoreConsumed = true;
    L44:
        r10.mFocusable = r3.hasFocusable();
        return;
    L42:
        if (r11.isItemChanged() == false) goto L44;
    L38:
        int r17 = r9.mOffset;
        r15 = r10.mConsumed + r17;
        r14 = r17;
        goto L37
    L25:
        if (isLayoutRTL() == false) goto L27;
        int r18 = getWidth() - getPaddingRight();
        int r19 = r18 - this.mOrientationHelper.getDecoratedMeasurementInOther(r3);
    L29:
        if (r9.mLayoutDirection != (-1)) goto L33;
        int r20 = r9.mOffset;
        int r21 = r20 - r10.mConsumed;
    L31:
        int r22 = r19;
        r16 = r21;
        r14 = r22;
        r12 = r20;
        r15 = r18;
        goto L39
    L33:
        r21 = r9.mOffset;
        r20 = r10.mConsumed + r21;
        goto L31
    L27:
        r19 = getPaddingLeft();
        r18 = this.mOrientationHelper.getDecoratedMeasurementInOther(r3) + r19;
        goto L29
    L14:
        addView(r3, 0);
        goto L22
    L11:
        r5 = false;
        goto L12
    L15:
        boolean r23 = this.mShouldReverseLayout;
        if (r9.mLayoutDirection != (-1)) goto L18;
        boolean r24 = true;
    L19:
        if (r23 != r24) goto L21;
        addDisappearingView(r3);
        goto L22
    L21:
        addDisappearingView(r3, 0);
        goto L22
    L18:
        r24 = false;
        goto L19
    }

    void onAnchorReady(RecyclerView.Recycler r3, RecyclerView.State r4, AnchorInfo r5, int r6) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView r3, RecyclerView.Recycler r4) {
        super.onDetachedFromWindow(r3, r4);
        if (this.mRecycleChildrenOnDetach == false) goto L6;
        removeAndRecycleAllViews(r4);
        r4.clear();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View r4, int r5, RecyclerView.Recycler r6, RecyclerView.State r7) {
        resolveShouldLayoutReverse();
        if (getChildCount() != 0) goto L5;
        return null;
    L5:
        int r8 = convertFocusDirectionToLayoutDirection(r5);
        if (r8 != Integer.MIN_VALUE) goto L8;
        return null;
    L8:
        ensureLayoutState();
        updateLayoutState(r8, (int) (this.mOrientationHelper.getTotalSpace() * MAX_SCROLL_FACTOR), false, r7);
        LayoutState r3 = this.mLayoutState;
        r3.mScrollingOffset = Integer.MIN_VALUE;
        r3.mRecycle = false;
        fill(r6, r3, r7, true);
        if (r8 != (-1)) goto L11;
        View r9 = findPartiallyOrCompletelyInvisibleChildClosestToStart();
    L12:
        if (r8 != (-1)) goto L14;
        View r10 = getChildClosestToStart();
    L16:
        if (r10.hasFocusable() == false) goto L20;
        if (r9 != null) goto L19;
        return null;
    L19:
        return r10;
    L20:
        return r9;
    L14:
        r10 = getChildClosestToEnd();
        goto L16
    L11:
        r9 = findPartiallyOrCompletelyInvisibleChildClosestToEnd();
        goto L12
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent r3) {
        super.onInitializeAccessibilityEvent(r3);
        if (getChildCount() <= 0) goto L6;
        r3.setFromIndex(findFirstVisibleItemPosition());
        r3.setToIndex(findLastVisibleItemPosition());
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler r9, RecyclerView.State r10) {
        int r3 = -1;
        if (this.mPendingSavedState != null) goto L7;
        if (this.mPendingScrollPosition != (-1)) goto L7;
    L10:
        SavedState r4 = this.mPendingSavedState;
        if (r4 != null) goto L13;
    L15:
        ensureLayoutState();
        this.mLayoutState.mRecycle = false;
        resolveShouldLayoutReverse();
        View r5 = getFocusedChild();
        AnchorInfo r6 = this.mAnchorInfo;
        if (r6.mValid == true) goto L18;
    L28:
        r6.reset();
        AnchorInfo r7 = this.mAnchorInfo;
        r7.mLayoutFromEnd = this.mShouldReverseLayout ^ this.mStackFromEnd;
        updateAnchorInfoForLayout(r9, r10, r7);
        this.mAnchorInfo.mValid = true;
    L29:
        LayoutState r8 = this.mLayoutState;
        if (r8.mLastScrollDelta < 0) goto L32;
        int r11 = 1;
    L33:
        r8.mLayoutDirection = r11;
        int[] r12 = this.mReusableIntPair;
        r12[0] = 0;
        r12[1] = 0;
        calculateExtraLayoutSpace(r10, r12);
        int r13 = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.getStartAfterPadding();
        int r14 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.getEndPadding();
        if (r10.isPreLayout() == false) goto L49;
        int r15 = this.mPendingScrollPosition;
        if (r15 == (-1)) goto L49;
        if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) goto L49;
        View r16 = findViewByPosition(r15);
        if (r16 == null) goto L49;
        if (this.mShouldReverseLayout == false) goto L45;
        int r17 = this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(r16);
        int r18 = this.mPendingScrollPositionOffset;
    L44:
        int r19 = r17 - r18;
        if (r19 <= 0) goto L48;
        r13 = r13 + r19;
        goto L49
    L48:
        r14 = r14 - r19;
        goto L49
    L45:
        r18 = this.mOrientationHelper.getDecoratedStart(r16) - this.mOrientationHelper.getStartAfterPadding();
        r17 = this.mPendingScrollPositionOffset;
    L49:
        AnchorInfo r20 = this.mAnchorInfo;
        if (r20.mLayoutFromEnd == false) goto L55;
        if (this.mShouldReverseLayout == false) goto L56;
    L53:
        r3 = 1;
    L56:
        onAnchorReady(r9, r10, r20, r3);
        detachAndScrapAttachedViews(r9);
        this.mLayoutState.mInfinite = resolveIsInfinite();
        this.mLayoutState.mIsPreLayout = r10.isPreLayout();
        this.mLayoutState.mNoRecycleSpace = 0;
        AnchorInfo r21 = this.mAnchorInfo;
        if (r21.mLayoutFromEnd == false) goto L64;
        updateLayoutStateToFillStart(r21);
        LayoutState r22 = this.mLayoutState;
        r22.mExtraFillSpace = r13;
        fill(r9, r22, r10, false);
        LayoutState r23 = this.mLayoutState;
        int r24 = r23.mOffset;
        int r25 = r23.mCurrentPosition;
        int r26 = r23.mAvailable;
        if (r26 <= 0) goto L61;
        r14 = r14 + r26;
    L61:
        updateLayoutStateToFillEnd(this.mAnchorInfo);
        LayoutState r27 = this.mLayoutState;
        r27.mExtraFillSpace = r14;
        r27.mCurrentPosition += r27.mItemDirection;
        fill(r9, r27, r10, false);
        LayoutState r28 = this.mLayoutState;
        int r29 = r28.mOffset;
        int r30 = r28.mAvailable;
        if (r30 <= 0) goto L71;
        updateLayoutStateToFillStart(r25, r24);
        LayoutState r31 = this.mLayoutState;
        r31.mExtraFillSpace = r30;
        fill(r9, r31, r10, false);
        r24 = this.mLayoutState.mOffset;
    L71:
        if (getChildCount() > 0) goto L73;
    L77:
        layoutForPredictiveAnimations(r9, r10, r24, r29);
        if (r10.isPreLayout() == true) goto L80;
        this.mOrientationHelper.onLayoutComplete();
    L81:
        this.mLastStackFromEnd = this.mStackFromEnd;
        return;
    L80:
        this.mAnchorInfo.reset();
        goto L81
    L73:
        if ((this.mShouldReverseLayout ^ this.mStackFromEnd) == false) goto L76;
        int r32 = fixLayoutEndGap(r29, r9, r10, true);
        int r33 = r24 + r32;
        int r34 = r29 + r32;
        int r35 = fixLayoutStartGap(r33, r9, r10, false);
    L75:
        r24 = r33 + r35;
        r29 = r34 + r35;
        goto L77
    L76:
        int r36 = fixLayoutStartGap(r24, r9, r10, true);
        r33 = r24 + r36;
        r34 = r29 + r36;
        r35 = fixLayoutEndGap(r34, r9, r10, false);
        goto L75
    L64:
        updateLayoutStateToFillEnd(r21);
        LayoutState r37 = this.mLayoutState;
        r37.mExtraFillSpace = r14;
        fill(r9, r37, r10, false);
        LayoutState r38 = this.mLayoutState;
        r29 = r38.mOffset;
        int r39 = r38.mCurrentPosition;
        int r40 = r38.mAvailable;
        if (r40 <= 0) goto L67;
        r13 = r13 + r40;
    L67:
        updateLayoutStateToFillStart(this.mAnchorInfo);
        LayoutState r41 = this.mLayoutState;
        r41.mExtraFillSpace = r13;
        r41.mCurrentPosition += r41.mItemDirection;
        fill(r9, r41, r10, false);
        LayoutState r42 = this.mLayoutState;
        r24 = r42.mOffset;
        int r43 = r42.mAvailable;
        if (r43 <= 0) goto L71;
        updateLayoutStateToFillEnd(r39, r29);
        LayoutState r44 = this.mLayoutState;
        r44.mExtraFillSpace = r43;
        fill(r9, r44, r10, false);
        r29 = this.mLayoutState.mOffset;
        goto L71
    L55:
        if (this.mShouldReverseLayout == false) goto L53;
    L32:
        r11 = -1;
        goto L33
    L18:
        if (this.mPendingScrollPosition != (-1)) goto L28;
        if (this.mPendingSavedState != null) goto L28;
        if (r5 == null) goto L29;
        if (this.mOrientationHelper.getDecoratedStart(r5) < this.mOrientationHelper.getEndAfterPadding()) goto L26;
    L27:
        this.mAnchorInfo.assignFromViewAndKeepVisibleRect(r5, getPosition(r5));
        goto L29
    L26:
        if (this.mOrientationHelper.getDecoratedEnd(r5) > this.mOrientationHelper.getStartAfterPadding()) goto L29;
    L13:
        if (r4.hasValidAnchor() == false) goto L15;
        this.mPendingScrollPosition = this.mPendingSavedState.mAnchorPosition;
    L7:
        if (r10.getItemCount() != 0) goto L10;
        removeAndRecycleAllViews(r9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State r3) {
        super.onLayoutCompleted(r3);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.reset();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == false) goto L9;
        SavedState r4 = (SavedState) r3;
        this.mPendingSavedState = r4;
        if (this.mPendingScrollPosition == (-1)) goto L7;
        r4.invalidateAnchor();
    L7:
        requestLayout();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) goto L5;
        SavedState r3 = new SavedState();
        if (getChildCount() <= 0) goto L14;
        ensureLayoutState();
        boolean r4 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        r3.mAnchorLayoutFromEnd = r4;
        if (r4 == false) goto L12;
        View r5 = getChildClosestToEnd();
        r3.mAnchorOffset = this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(r5);
        r3.mAnchorPosition = getPosition(r5);
        return r3;
    L12:
        View r6 = getChildClosestToStart();
        r3.mAnchorPosition = getPosition(r6);
        r3.mAnchorOffset = this.mOrientationHelper.getDecoratedStart(r6) - this.mOrientationHelper.getStartAfterPadding();
        return r3;
    L14:
        r3.invalidateAnchor();
        return r3;
    L5:
        return new SavedState(this.mPendingSavedState);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler
    public void prepareForDrop(@NonNull View r4, @NonNull View r5, int r6, int r7) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int r8 = getPosition(r4);
        int r9 = getPosition(r5);
        if (r8 >= r9) goto L5;
        byte r10 = 1;
    L7:
        if (this.mShouldReverseLayout == false) goto L13;
        if (r10 != 1) goto L11;
        scrollToPositionWithOffset(r9, this.mOrientationHelper.getEndAfterPadding() - (this.mOrientationHelper.getDecoratedStart(r5) + this.mOrientationHelper.getDecoratedMeasurement(r4)));
        return;
    L11:
        scrollToPositionWithOffset(r9, this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(r5));
        return;
    L13:
        if (r10 != (-1)) goto L16;
        scrollToPositionWithOffset(r9, this.mOrientationHelper.getDecoratedStart(r5));
        return;
    L16:
        scrollToPositionWithOffset(r9, this.mOrientationHelper.getDecoratedEnd(r5) - this.mOrientationHelper.getDecoratedMeasurement(r4));
        return;
    L5:
        r10 = -1;
        goto L7
    }

    boolean resolveIsInfinite() {
        if (this.mOrientationHelper.getMode() == 0) goto L5;
        return false;
    L5:
        if (this.mOrientationHelper.getEnd() != 0) goto L10;
        return true;
    L10:
        return false;
    }

    int scrollBy(int r6, RecyclerView.Recycler r7, RecyclerView.State r8) {
        if (getChildCount() == 0) goto L17;
        if (r6 == 0) goto L17;
        ensureLayoutState();
        this.mLayoutState.mRecycle = true;
        if (r6 <= 0) goto L9;
        int r3 = 1;
    L10:
        int r4 = Math.abs(r6);
        updateLayoutState(r3, r4, true, r8);
        LayoutState r5 = this.mLayoutState;
        int r9 = r5.mScrollingOffset + fill(r7, r5, r8, false);
        if (r9 >= 0) goto L13;
        return 0;
    L13:
        if (r4 <= r9) goto L15;
        r6 = r3 * r9;
    L15:
        this.mOrientationHelper.offsetChildren(-r6);
        this.mLayoutState.mLastScrollDelta = r6;
        return r6;
    L9:
        r3 = -1;
    L17:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int r3, RecyclerView.Recycler r4, RecyclerView.State r5) {
        if (this.mOrientation != 1) goto L7;
        return 0;
    L7:
        return scrollBy(r3, r4, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int r3) {
        this.mPendingScrollPosition = r3;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState r4 = this.mPendingSavedState;
        if (r4 == null) goto L5;
        r4.invalidateAnchor();
    L5:
        requestLayout();
    }

    public void scrollToPositionWithOffset(int r3, int r4) {
        this.mPendingScrollPosition = r3;
        this.mPendingScrollPositionOffset = r4;
        SavedState r5 = this.mPendingSavedState;
        if (r5 == null) goto L5;
        r5.invalidateAnchor();
    L5:
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int r3, RecyclerView.Recycler r4, RecyclerView.State r5) {
        if (this.mOrientation != 0) goto L7;
        return 0;
    L7:
        return scrollBy(r3, r4, r5);
    }

    public void setInitialPrefetchItemCount(int r3) {
        this.mInitialPrefetchItemCount = r3;
    }

    public void setOrientation(int r4) {
        if (r4 != 0) goto L4;
    L8:
        assertNotInLayoutOrScroll(null);
        if (r4 == this.mOrientation) goto L11;
    L14:
        OrientationHelper r3 = OrientationHelper.createOrientationHelper(this, r4);
        this.mOrientationHelper = r3;
        this.mAnchorInfo.mOrientationHelper = r3;
        this.mOrientation = r4;
        requestLayout();
        return;
    L11:
        if (this.mOrientationHelper == null) goto L14;
        return;
    L4:
        if (r4 == 1) goto L8;
        throw new IllegalArgumentException("invalid orientation:" + r4);
    }

    public void setRecycleChildrenOnDetach(boolean r3) {
        this.mRecycleChildrenOnDetach = r3;
    }

    public void setReverseLayout(boolean r3) {
        assertNotInLayoutOrScroll(null);
        if (r3 != this.mReverseLayout) goto L5;
        return;
    L5:
        this.mReverseLayout = r3;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean r3) {
        this.mSmoothScrollbarEnabled = r3;
    }

    public void setStackFromEnd(boolean r3) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd != r3) goto L5;
        return;
    L5:
        this.mStackFromEnd = r3;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    boolean shouldMeasureTwice() {
        if (getHeightMode() != 1073741824) goto L5;
        return false;
    L5:
        if (getWidthMode() != 1073741824) goto L7;
        return false;
    L7:
        if (hasFlexibleChildInBothOrientations() == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView r3, RecyclerView.State r4, int r5) {
        LinearSmoothScroller r6 = new LinearSmoothScroller(r3.getContext());
        r6.setTargetPosition(r5);
        startSmoothScroll(r6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        if (this.mPendingSavedState == null) goto L5;
        return false;
    L5:
        if (this.mLastStackFromEnd != this.mStackFromEnd) goto L10;
        return true;
    L10:
        return false;
    }

    void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        boolean r3 = true;
        if (getChildCount() < 1) goto L37;
        int r4 = getPosition(getChildAt(0));
        int r5 = this.mOrientationHelper.getDecoratedStart(getChildAt(0));
        if (this.mShouldReverseLayout == false) goto L22;
        int r6 = 1;
    L9:
        if (r6 >= getChildCount()) goto L44;
        View r7 = getChildAt(r6);
        int r8 = getPosition(r7);
        int r9 = this.mOrientationHelper.getDecoratedStart(r7);
        if (r8 < r4) goto L12;
        if (r9 > r5) goto L20;
        r6 = r6 + 1;
        goto L9
    L20:
        logChildren();
        throw new RuntimeException("detected invalid location");
    L12:
        logChildren();
        StringBuilder r10 = new StringBuilder();
        r10.append("detected invalid position. loc invalid? ");
        if (r9 < r5) goto L16;
        r3 = false;
    L16:
        r10.append(r3);
        throw new RuntimeException(r10.toString());
    L44:
        return;
    L22:
        int r11 = 1;
    L24:
        if (r11 >= getChildCount()) goto L45;
        View r12 = getChildAt(r11);
        int r13 = getPosition(r12);
        int r14 = this.mOrientationHelper.getDecoratedStart(r12);
        if (r13 < r4) goto L27;
        if (r14 < r5) goto L35;
        r11 = r11 + 1;
        goto L24
    L35:
        logChildren();
        throw new RuntimeException("detected invalid location");
    L27:
        logChildren();
        StringBuilder r15 = new StringBuilder();
        r15.append("detected invalid position. loc invalid? ");
        if (r14 < r5) goto L31;
        r3 = false;
    L31:
        r15.append(r3);
        throw new RuntimeException(r15.toString());
    L45:
        return;
    }

    public LinearLayoutManager(Context r3, int r4, boolean r5) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new AnchorInfo();
        this.mLayoutChunkResult = new LayoutChunkResult();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(r4);
        setReverseLayout(r5);
    }

    private void updateLayoutStateToFillEnd(int r4, int r5) {
        this.mLayoutState.mAvailable = this.mOrientationHelper.getEndAfterPadding() - r5;
        LayoutState r3 = this.mLayoutState;
        if (this.mShouldReverseLayout == false) goto L5;
        int r6 = -1;
    L6:
        r3.mItemDirection = r6;
        r3.mCurrentPosition = r4;
        r3.mLayoutDirection = 1;
        r3.mOffset = r5;
        r3.mScrollingOffset = Integer.MIN_VALUE;
        return;
    L5:
        r6 = 1;
        goto L6
    }

    private void updateLayoutStateToFillStart(int r3, int r4) {
        this.mLayoutState.mAvailable = r4 - this.mOrientationHelper.getStartAfterPadding();
        LayoutState r5 = this.mLayoutState;
        r5.mCurrentPosition = r3;
        if (this.mShouldReverseLayout == false) goto L5;
        int r6 = 1;
    L6:
        r5.mItemDirection = r6;
        r5.mLayoutDirection = -1;
        r5.mOffset = r4;
        r5.mScrollingOffset = Integer.MIN_VALUE;
        return;
    L5:
        r6 = -1;
        goto L6
    }

    public LinearLayoutManager(Context r3, AttributeSet r4, int r5, int r6) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new AnchorInfo();
        this.mLayoutChunkResult = new LayoutChunkResult();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.LayoutManager.Properties r7 = RecyclerView.LayoutManager.getProperties(r3, r4, r5, r6);
        setOrientation(r7.orientation);
        setReverseLayout(r7.reverseLayout);
        setStackFromEnd(r7.stackFromEnd);
    }
}
