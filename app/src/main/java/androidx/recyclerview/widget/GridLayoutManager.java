package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class GridLayoutManager extends LinearLayoutManager {
    private static final boolean DEBUG = false;
    public static final int DEFAULT_SPAN_COUNT = -1;
    private static final String TAG = "GridLayoutManager";
    int[] mCachedBorders;
    final Rect mDecorInsets;
    boolean mPendingSpanCountChange;
    final SparseIntArray mPreLayoutSpanIndexCache;
    final SparseIntArray mPreLayoutSpanSizeCache;
    View[] mSet;
    int mSpanCount;
    SpanSizeLookup mSpanSizeLookup;
    private boolean mUsingSpansToEstimateScrollBarDimensions;

    public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
        public DefaultSpanSizeLookup() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanIndex(int r3, int r4) {
            return r3 % r4;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int r3) {
            return 1;
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {
        public static final int INVALID_SPAN_ID = -1;
        int mSpanIndex;
        int mSpanSize;

        public LayoutParams(Context r3, AttributeSet r4) {
            super(r3, r4);
            this.mSpanIndex = -1;
            this.mSpanSize = 0;
        }

        public int getSpanIndex() {
            return this.mSpanIndex;
        }

        public int getSpanSize() {
            return this.mSpanSize;
        }

        public LayoutParams(int r3, int r4) {
            super(r3, r4);
            this.mSpanIndex = -1;
            this.mSpanSize = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r3) {
            super(r3);
            this.mSpanIndex = -1;
            this.mSpanSize = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
            this.mSpanIndex = -1;
            this.mSpanSize = 0;
        }

        public LayoutParams(RecyclerView.LayoutParams r3) {
            super(r3);
            this.mSpanIndex = -1;
            this.mSpanSize = 0;
        }
    }

    public static abstract class SpanSizeLookup {
        private boolean mCacheSpanGroupIndices;
        private boolean mCacheSpanIndices;
        final SparseIntArray mSpanGroupIndexCache;
        final SparseIntArray mSpanIndexCache;

        public SpanSizeLookup() {
            this.mSpanIndexCache = new SparseIntArray();
            this.mSpanGroupIndexCache = new SparseIntArray();
            this.mCacheSpanIndices = false;
            this.mCacheSpanGroupIndices = false;
        }

        static int findFirstKeyLessThan(SparseIntArray r4, int r5) {
            int r3 = r4.size() - 1;
            int r6 = 0;
        L3:
            if (r6 > r3) goto L8;
            int r7 = (r6 + r3) >>> 1;
            if (r4.keyAt(r7) < r5) goto L6;
            r3 = r7 - 1;
            goto L3
        L6:
            r6 = r7 + 1;
            goto L3
        L8:
            int r8 = r6 - 1;
            if (r8 >= 0) goto L11;
            return -1;
        L11:
            if (r8 < r4.size()) goto L13;
            return -1;
        L13:
            return r4.keyAt(r8);
        }

        int getCachedSpanGroupIndex(int r3, int r4) {
            if (this.mCacheSpanGroupIndices == false) goto L5;
            int r5 = this.mSpanGroupIndexCache.get(r3, -1);
            if (r5 == (-1)) goto L9;
            return r5;
        L9:
            int r6 = getSpanGroupIndex(r3, r4);
            this.mSpanGroupIndexCache.put(r3, r6);
            return r6;
        L5:
            return getSpanGroupIndex(r3, r4);
        }

        int getCachedSpanIndex(int r3, int r4) {
            if (this.mCacheSpanIndices == false) goto L5;
            int r5 = this.mSpanIndexCache.get(r3, -1);
            if (r5 == (-1)) goto L9;
            return r5;
        L9:
            int r6 = getSpanIndex(r3, r4);
            this.mSpanIndexCache.put(r3, r6);
            return r6;
        L5:
            return getSpanIndex(r3, r4);
        }

        public int getSpanGroupIndex(int r7, int r8) {
            if (this.mCacheSpanGroupIndices == false) goto L9;
            int r3 = findFirstKeyLessThan(this.mSpanGroupIndexCache, r7);
            if (r3 == (-1)) goto L9;
            int r4 = this.mSpanGroupIndexCache.get(r3);
            int r5 = r3 + 1;
            int r6 = getCachedSpanIndex(r3, r8) + getSpanSize(r3);
            if (r6 != r8) goto L10;
            r4 = r4 + 1;
            r6 = 0;
        L10:
            int r9 = getSpanSize(r7);
        L11:
            if (r5 >= r7) goto L19;
            int r10 = getSpanSize(r5);
            r6 = r6 + r10;
            if (r6 != r8) goto L15;
            r4 = r4 + 1;
            r6 = 0;
        L17:
            r5 = r5 + 1;
            goto L11
        L15:
            if (r6 <= r8) goto L17;
            r4 = r4 + 1;
            r6 = r10;
            goto L17
        L19:
            if ((r6 + r9) > r8) goto L21;
            return r4;
        L21:
            return r4 + 1;
        L9:
            r4 = 0;
            r5 = 0;
            r6 = 0;
            goto L10
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        public int getSpanIndex(int r6, int r7) {
            int r3 = getSpanSize(r6);
            if (r3 != r7) goto L6;
            return 0;
        L6:
            if (this.mCacheSpanIndices == false) goto L10;
            int r4 = findFirstKeyLessThan(this.mSpanIndexCache, r6);
            if (r4 < 0) goto L10;
            int r5 = this.mSpanIndexCache.get(r4) + getSpanSize(r4);
        L17:
            r4 = r4 + 1;
        L11:
            if (r4 >= r6) goto L19;
            int r8 = getSpanSize(r4);
            r5 = r5 + r8;
            if (r5 != r7) goto L15;
            r5 = 0;
            goto L17
        L15:
            if (r5 <= r7) goto L17;
            r5 = r8;
            goto L17
        L19:
            if ((r3 + r5) > r7) goto L21;
            return r5;
        L21:
            return 0;
        L10:
            r4 = 0;
            r5 = 0;
            goto L11
        }

        public abstract int getSpanSize(int r3);

        public void invalidateSpanGroupIndexCache() {
            this.mSpanGroupIndexCache.clear();
        }

        public void invalidateSpanIndexCache() {
            this.mSpanIndexCache.clear();
        }

        public boolean isSpanGroupIndexCacheEnabled() {
            return this.mCacheSpanGroupIndices;
        }

        public boolean isSpanIndexCacheEnabled() {
            return this.mCacheSpanIndices;
        }

        public void setSpanGroupIndexCacheEnabled(boolean r3) {
            if (r3 == true) goto L4;
            this.mSpanGroupIndexCache.clear();
        L4:
            this.mCacheSpanGroupIndices = r3;
        }

        public void setSpanIndexCacheEnabled(boolean r3) {
            if (r3 == true) goto L4;
            this.mSpanGroupIndexCache.clear();
        L4:
            this.mCacheSpanIndices = r3;
        }
    }

    public GridLayoutManager(Context r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new DefaultSpanSizeLookup();
        this.mDecorInsets = new Rect();
        setSpanCount(RecyclerView.LayoutManager.getProperties(r3, r4, r5, r6).spanCount);
    }

    private void assignSpans(RecyclerView.Recycler r5, RecyclerView.State r6, int r7, boolean r8) {
        int r3 = 0;
        if (r8 == false) goto L5;
        int r4 = 1;
        int r9 = r7;
        int r10 = 0;
    L6:
        if (r10 == r9) goto L8;
        View r11 = this.mSet[r10];
        LayoutParams r12 = (LayoutParams) r11.getLayoutParams();
        int r13 = getSpanSize(r5, r6, getPosition(r11));
        r12.mSpanSize = r13;
        r12.mSpanIndex = r3;
        r3 = r3 + r13;
        r10 = r10 + r4;
        goto L6
    L8:
        return;
    L5:
        r10 = r7 - 1;
        r9 = -1;
        r4 = -1;
        goto L6
    }

    private void cachePreLayoutSpanMapping() {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        LayoutParams r5 = (LayoutParams) getChildAt(r4).getLayoutParams();
        int r6 = r5.getViewLayoutPosition();
        this.mPreLayoutSpanSizeCache.put(r6, r5.getSpanSize());
        this.mPreLayoutSpanIndexCache.put(r6, r5.getSpanIndex());
        r4 = r4 + 1;
        goto L3
    }

    private void calculateItemBorders(int r3) {
        this.mCachedBorders = calculateItemBorders(this.mCachedBorders, this.mSpanCount, r3);
    }

    private void clearPreLayoutSpanMappingCache() {
        this.mPreLayoutSpanSizeCache.clear();
        this.mPreLayoutSpanIndexCache.clear();
    }

    private int computeScrollOffsetWithSpanInfo(RecyclerView.State r10) {
        if (getChildCount() != 0) goto L5;
    L19:
        return 0;
    L5:
        if (r10.getItemCount() == 0) goto L19;
        ensureLayoutState();
        boolean r3 = isSmoothScrollbarEnabled();
        View r4 = findFirstVisibleChildClosestToStart(!r3, true);
        View r5 = findFirstVisibleChildClosestToEnd(!r3, true);
        if (r4 == null) goto L19;
        if (r5 == null) goto L19;
        int r6 = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(r4), this.mSpanCount);
        int r7 = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(r5), this.mSpanCount);
        int r8 = Math.min(r6, r7);
        int r9 = Math.max(r6, r7);
        int r11 = this.mSpanSizeLookup.getCachedSpanGroupIndex(r10.getItemCount() - 1, this.mSpanCount) + 1;
        if (this.mShouldReverseLayout == false) goto L14;
        int r12 = Math.max(0, (r11 - r9) - 1);
    L15:
        if (r3 == true) goto L18;
        return r12;
    L18:
        return Math.round((r12 * (Math.abs(this.mOrientationHelper.getDecoratedEnd(r5) - this.mOrientationHelper.getDecoratedStart(r4)) / ((this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(r5), this.mSpanCount) - this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(r4), this.mSpanCount)) + 1))) + (this.mOrientationHelper.getStartAfterPadding() - this.mOrientationHelper.getDecoratedStart(r4)));
    L14:
        r12 = Math.max(0, r8);
        goto L15
    }

    private int computeScrollRangeWithSpanInfo(RecyclerView.State r7) {
        if (getChildCount() != 0) goto L5;
    L17:
        return 0;
    L5:
        if (r7.getItemCount() == 0) goto L17;
        ensureLayoutState();
        View r3 = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
        View r4 = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
        if (r3 == null) goto L17;
        if (r4 == null) goto L17;
        if (isSmoothScrollbarEnabled() == false) goto L14;
        int r5 = this.mOrientationHelper.getDecoratedEnd(r4) - this.mOrientationHelper.getDecoratedStart(r3);
        int r6 = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(r3), this.mSpanCount);
        return (int) ((r5 / ((this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(r4), this.mSpanCount) - r6) + 1)) * (this.mSpanSizeLookup.getCachedSpanGroupIndex(r7.getItemCount() - 1, this.mSpanCount) + 1));
    L14:
        return this.mSpanSizeLookup.getCachedSpanGroupIndex(r7.getItemCount() - 1, this.mSpanCount) + 1;
    }

    private void ensureAnchorIsInCorrectSpan(RecyclerView.Recycler r5, RecyclerView.State r6, LinearLayoutManager.AnchorInfo r7, int r8) {
        if (r8 != 1) goto L5;
        boolean r9 = true;
    L6:
        int r3 = getSpanIndex(r5, r6, r7.mPosition);
        if (r9 == false) goto L13;
    L8:
        if (r3 <= 0) goto L12;
        int r10 = r7.mPosition;
        if (r10 <= 0) goto L24;
        int r11 = r10 - 1;
        r7.mPosition = r11;
        r3 = getSpanIndex(r5, r6, r11);
        goto L8
    L24:
        return;
    L12:
        return;
    L13:
        int r12 = r6.getItemCount() - 1;
        int r4 = r7.mPosition;
    L14:
        if (r4 >= r12) goto L18;
        int r13 = r4 + 1;
        int r14 = getSpanIndex(r5, r6, r13);
        if (r14 <= r3) goto L18;
        r4 = r13;
        r3 = r14;
    L18:
        r7.mPosition = r4;
        return;
    L5:
        r9 = false;
        goto L6
    }

    private void ensureViewSet() {
        View[] r3 = this.mSet;
        if (r3 != null) goto L5;
    L8:
        this.mSet = new View[this.mSpanCount];
        return;
    L5:
        if (r3.length != this.mSpanCount) goto L8;
    }

    private int getSpanGroupIndex(RecyclerView.Recycler r3, RecyclerView.State r4, int r5) {
        if (r4.isPreLayout() == false) goto L5;
        int r6 = r3.convertPreLayoutPositionToPostLayout(r5);
        if (r6 != (-1)) goto L11;
        Log.w(TAG, "Cannot find span size for pre layout position. " + r5);
        return 0;
    L11:
        return this.mSpanSizeLookup.getCachedSpanGroupIndex(r6, this.mSpanCount);
    L5:
        return this.mSpanSizeLookup.getCachedSpanGroupIndex(r5, this.mSpanCount);
    }

    private int getSpanIndex(RecyclerView.Recycler r3, RecyclerView.State r4, int r5) {
        if (r4.isPreLayout() == false) goto L5;
        int r6 = this.mPreLayoutSpanIndexCache.get(r5, -1);
        if (r6 == (-1)) goto L9;
        return r6;
    L9:
        int r7 = r3.convertPreLayoutPositionToPostLayout(r5);
        if (r7 != (-1)) goto L14;
        Log.w(TAG, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + r5);
        return 0;
    L14:
        return this.mSpanSizeLookup.getCachedSpanIndex(r7, this.mSpanCount);
    L5:
        return this.mSpanSizeLookup.getCachedSpanIndex(r5, this.mSpanCount);
    }

    private int getSpanSize(RecyclerView.Recycler r3, RecyclerView.State r4, int r5) {
        if (r4.isPreLayout() == false) goto L5;
        int r6 = this.mPreLayoutSpanSizeCache.get(r5, -1);
        if (r6 == (-1)) goto L9;
        return r6;
    L9:
        int r7 = r3.convertPreLayoutPositionToPostLayout(r5);
        if (r7 != (-1)) goto L14;
        Log.w(TAG, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + r5);
        return 1;
    L14:
        return this.mSpanSizeLookup.getSpanSize(r7);
    L5:
        return this.mSpanSizeLookup.getSpanSize(r5);
    }

    private void guessMeasurement(float r3, int r4) {
        calculateItemBorders(Math.max(Math.round(r3 * this.mSpanCount), r4));
    }

    private void measureChild(View r9, int r10, boolean r11) {
        LayoutParams r3 = (LayoutParams) r9.getLayoutParams();
        Rect r4 = r3.mDecorInsets;
        int r5 = ((r4.top + r4.bottom) + ((ViewGroup.MarginLayoutParams) r3).topMargin) + ((ViewGroup.MarginLayoutParams) r3).bottomMargin;
        int r6 = ((r4.left + r4.right) + ((ViewGroup.MarginLayoutParams) r3).leftMargin) + ((ViewGroup.MarginLayoutParams) r3).rightMargin;
        int r7 = getSpaceForSpanRange(r3.mSpanIndex, r3.mSpanSize);
        if (this.mOrientation != 1) goto L5;
        int r12 = RecyclerView.LayoutManager.getChildMeasureSpec(r7, r10, r6, ((ViewGroup.MarginLayoutParams) r3).width, false);
        int r8 = RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getHeightMode(), r5, ((ViewGroup.MarginLayoutParams) r3).height, true);
    L6:
        measureChildWithDecorationsAndMargin(r9, r12, r8, r11);
        return;
    L5:
        int r13 = RecyclerView.LayoutManager.getChildMeasureSpec(r7, r10, r5, ((ViewGroup.MarginLayoutParams) r3).height, false);
        int r14 = RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getWidthMode(), r6, ((ViewGroup.MarginLayoutParams) r3).width, true);
        r8 = r13;
        r12 = r14;
        goto L6
    }

    private void measureChildWithDecorationsAndMargin(View r3, int r4, int r5, boolean r6) {
        RecyclerView.LayoutParams r7 = (RecyclerView.LayoutParams) r3.getLayoutParams();
        if (r6 == false) goto L5;
        boolean r8 = shouldReMeasureChild(r3, r4, r5, r7);
    L6:
        if (r8 == false) goto L9;
        r3.measure(r4, r5);
        return;
    L9:
        return;
    L5:
        r8 = shouldMeasureChild(r3, r4, r5, r7);
        goto L6
    }

    private void updateMeasurements() {
        if (getOrientation() != 1) goto L6;
        int r3 = getWidth() - getPaddingRight();
        int r4 = getPaddingLeft();
    L7:
        calculateItemBorders(r3 - r4);
        return;
    L6:
        r3 = getHeight() - getPaddingBottom();
        r4 = getPaddingTop();
        goto L7
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams r3) {
        return r3 instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void collectPrefetchPositionsForLayoutState(RecyclerView.State r6, LinearLayoutManager.LayoutState r7, RecyclerView.LayoutManager.LayoutPrefetchRegistry r8) {
        int r3 = this.mSpanCount;
        int r4 = 0;
    L4:
        if (r4 >= this.mSpanCount) goto L9;
        if (r7.hasMore(r6) == false) goto L13;
        if (r3 <= 0) goto L14;
        int r5 = r7.mCurrentPosition;
        r8.addPosition(r5, Math.max(0, r7.mScrollingOffset));
        r3 = r3 - this.mSpanSizeLookup.getSpanSize(r5);
        r7.mCurrentPosition += r7.mItemDirection;
        r4 = r4 + 1;
        goto L4
    L14:
        return;
    L13:
        return;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State r3) {
        if (this.mUsingSpansToEstimateScrollBarDimensions == false) goto L7;
        return computeScrollOffsetWithSpanInfo(r3);
    L7:
        return super.computeHorizontalScrollOffset(r3);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State r3) {
        if (this.mUsingSpansToEstimateScrollBarDimensions == false) goto L7;
        return computeScrollRangeWithSpanInfo(r3);
    L7:
        return super.computeHorizontalScrollRange(r3);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State r3) {
        if (this.mUsingSpansToEstimateScrollBarDimensions == false) goto L7;
        return computeScrollOffsetWithSpanInfo(r3);
    L7:
        return super.computeVerticalScrollOffset(r3);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State r3) {
        if (this.mUsingSpansToEstimateScrollBarDimensions == false) goto L7;
        return computeScrollRangeWithSpanInfo(r3);
    L7:
        return super.computeVerticalScrollRange(r3);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View findReferenceChild(RecyclerView.Recycler r10, RecyclerView.State r11, boolean r12, boolean r13) {
        int r14 = getChildCount();
        int r3 = 1;
        if (r13 == false) goto L5;
        int r15 = getChildCount() - 1;
        int r16 = -1;
        r3 = -1;
    L6:
        int r4 = r11.getItemCount();
        ensureLayoutState();
        int r5 = this.mOrientationHelper.getStartAfterPadding();
        int r6 = this.mOrientationHelper.getEndAfterPadding();
        View r7 = null;
        View r8 = null;
    L7:
        if (r15 == r16) goto L27;
        View r9 = getChildAt(r15);
        int r17 = getPosition(r9);
        if (r17 < 0) goto L26;
        if (r17 >= r4) goto L26;
        if (getSpanIndex(r10, r11, r17) != 0) goto L26;
        if (((RecyclerView.LayoutParams) r9.getLayoutParams()).isItemRemoved() == false) goto L19;
        if (r8 != null) goto L26;
        r8 = r9;
        goto L26
    L19:
        if (this.mOrientationHelper.getDecoratedStart(r9) < r6) goto L21;
    L24:
        if (r7 != null) goto L26;
        r7 = r9;
        goto L26
    L21:
        if (this.mOrientationHelper.getDecoratedEnd(r9) < r5) goto L24;
        return r9;
    L26:
        r15 = r15 + r3;
        goto L7
    L27:
        if (r7 == null) goto L29;
        return r7;
    L29:
        return r8;
    L5:
        r16 = r14;
        r15 = 0;
        goto L6
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.mOrientation != 0) goto L7;
        return new LayoutParams(-2, -1);
    L7:
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context r3, AttributeSet r4) {
        return new LayoutParams(r3, r4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getColumnCountForAccessibility(RecyclerView.Recycler r3, RecyclerView.State r4) {
        if (this.mOrientation != 1) goto L7;
        return this.mSpanCount;
    L7:
        if (r4.getItemCount() >= 1) goto L11;
        return 0;
    L11:
        return getSpanGroupIndex(r3, r4, r4.getItemCount() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getRowCountForAccessibility(RecyclerView.Recycler r3, RecyclerView.State r4) {
        if (this.mOrientation != 0) goto L7;
        return this.mSpanCount;
    L7:
        if (r4.getItemCount() >= 1) goto L11;
        return 0;
    L11:
        return getSpanGroupIndex(r3, r4, r4.getItemCount() - 1) + 1;
    }

    int getSpaceForSpanRange(int r4, int r5) {
        if (this.mOrientation == 1) goto L5;
    L8:
        int[] r3 = this.mCachedBorders;
        return r3[r5 + r4] - r3[r4];
    L5:
        if (isLayoutRTL() == false) goto L8;
        int[] r6 = this.mCachedBorders;
        int r7 = this.mSpanCount;
        return r6[r7 - r4] - r6[(r7 - r4) - r5];
    }

    public int getSpanCount() {
        return this.mSpanCount;
    }

    public SpanSizeLookup getSpanSizeLookup() {
        return this.mSpanSizeLookup;
    }

    public boolean isUsingSpansToEstimateScrollbarDimensions() {
        return this.mUsingSpansToEstimateScrollBarDimensions;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void layoutChunk(RecyclerView.Recycler r18, RecyclerView.State r19, LinearLayoutManager.LayoutState r20, LinearLayoutManager.LayoutChunkResult r21) {
        int r4 = this.mOrientationHelper.getModeInOther();
        if (r4 == 1073741824) goto L5;
        boolean r9 = true;
    L7:
        if (getChildCount() <= 0) goto L9;
        int r10 = this.mCachedBorders[this.mSpanCount];
    L10:
        if (r9 == false) goto L13;
        updateMeasurements();
    L13:
        if (r20.mItemDirection != 1) goto L15;
        boolean r11 = true;
    L16:
        int r12 = this.mSpanCount;
        if (r11 == true) goto L19;
        r12 = getSpanIndex(r18, r19, r20.mCurrentPosition) + getSpanSize(r18, r19, r20.mCurrentPosition);
    L19:
        int r13 = 0;
    L21:
        if (r13 >= this.mSpanCount) goto L36;
        if (r20.hasMore(r19) == false) goto L36;
        if (r12 <= 0) goto L36;
        int r14 = r20.mCurrentPosition;
        int r15 = getSpanSize(r18, r19, r14);
        if (r15 > this.mSpanCount) goto L35;
        r12 = r12 - r15;
        if (r12 < 0) goto L36;
        View r8 = r20.next(r18);
        if (r8 == null) goto L36;
        this.mSet[r13] = r8;
        r13 = r13 + 1;
        goto L21
    L35:
        throw new IllegalArgumentException("Item at position " + r14 + " requires " + r15 + " spans but GridLayoutManager has only " + this.mSpanCount + " spans.");
    L36:
        if (r13 != 0) goto L39;
        r21.mFinished = true;
        return;
    L39:
        assignSpans(r18, r19, r13, r11);
        float r3 = 0.0f;
        int r5 = 0;
        int r16 = 0;
    L40:
        if (r5 >= r13) goto L56;
        View r17 = this.mSet[r5];
        if (r20.mScrapList != null) goto L46;
        if (r11 == false) goto L45;
        addView(r17);
    L49:
        calculateItemDecorationsForChild(r17, this.mDecorInsets);
        measureChild(r17, r4, false);
        int r110 = this.mOrientationHelper.getDecoratedMeasurement(r17);
        if (r110 <= r16) goto L52;
        r16 = r110;
    L52:
        float r111 = (this.mOrientationHelper.getDecoratedMeasurementInOther(r17) * 1.0f) / ((LayoutParams) r17.getLayoutParams()).mSpanSize;
        if (r111 <= r3) goto L55;
        r3 = r111;
    L55:
        r5 = r5 + 1;
        goto L40
    L45:
        addView(r17, 0);
        goto L49
    L46:
        if (r11 == false) goto L48;
        addDisappearingView(r17);
        goto L49
    L48:
        addDisappearingView(r17, 0);
        goto L49
    L56:
        if (r9 == false) goto L63;
        guessMeasurement(r3, r10);
        int r6 = 0;
        r16 = 0;
    L58:
        if (r6 >= r13) goto L63;
        View r7 = this.mSet[r6];
        measureChild(r7, 1073741824, true);
        int r22 = this.mOrientationHelper.getDecoratedMeasurement(r7);
        if (r22 <= r16) goto L62;
        r16 = r22;
    L62:
        r6 = r6 + 1;
    L63:
        int r23 = 0;
    L64:
        if (r23 >= r13) goto L74;
        View r24 = this.mSet[r23];
        if (this.mOrientationHelper.getDecoratedMeasurement(r24) == r16) goto L73;
        LayoutParams r25 = (LayoutParams) r24.getLayoutParams();
        Rect r26 = r25.mDecorInsets;
        int r112 = ((r26.top + r26.bottom) + ((ViewGroup.MarginLayoutParams) r25).topMargin) + ((ViewGroup.MarginLayoutParams) r25).bottomMargin;
        int r113 = ((r26.left + r26.right) + ((ViewGroup.MarginLayoutParams) r25).leftMargin) + ((ViewGroup.MarginLayoutParams) r25).rightMargin;
        int r27 = getSpaceForSpanRange(r25.mSpanIndex, r25.mSpanSize);
        if (this.mOrientation != 1) goto L70;
        int r28 = RecyclerView.LayoutManager.getChildMeasureSpec(r27, 1073741824, r113, ((ViewGroup.MarginLayoutParams) r25).width, false);
        int r29 = View.MeasureSpec.makeMeasureSpec(r16 - r112, 1073741824);
    L71:
        measureChildWithDecorationsAndMargin(r24, r28, r29, true);
        goto L73
    L70:
        int r114 = View.MeasureSpec.makeMeasureSpec(r16 - r113, 1073741824);
        r29 = RecyclerView.LayoutManager.getChildMeasureSpec(r27, 1073741824, r112, ((ViewGroup.MarginLayoutParams) r25).height, false);
        r28 = r114;
    L73:
        r23 = r23 + 1;
        goto L64
    L74:
        r21.mConsumed = r16;
        if (this.mOrientation != 1) goto L82;
        if (r20.mLayoutDirection != (-1)) goto L80;
        int r30 = r20.mOffset;
        int r31 = r30 - r16;
    L79:
        int r32 = r31;
        int r33 = 0;
        int r34 = 0;
    L86:
        int r35 = 0;
    L87:
        if (r35 >= r13) goto L102;
        View r36 = this.mSet[r35];
        LayoutParams r37 = (LayoutParams) r36.getLayoutParams();
        if (this.mOrientation == 1) goto L91;
        r32 = this.mCachedBorders[r37.mSpanIndex] + getPaddingTop();
        r30 = this.mOrientationHelper.getDecoratedMeasurementInOther(r36) + r32;
    L93:
        int r38 = r30;
        int r115 = r32;
        int r39 = r33;
        int r40 = r34;
        layoutDecoratedWithMargins(r36, r40, r115, r39, r38);
        r30 = r38;
        r34 = r40;
        r33 = r39;
        r32 = r115;
        if (r37.isItemRemoved() == false) goto L99;
    L100:
        r21.mIgnoreConsumed = true;
    L101:
        r21.mFocusable = r36.hasFocusable() | r21.mFocusable;
        r35 = r35 + 1;
        goto L87
    L99:
        if (r37.isItemChanged() == false) goto L101;
    L91:
        if (isLayoutRTL() == false) goto L94;
        r33 = getPaddingLeft() + this.mCachedBorders[this.mSpanCount - r37.mSpanIndex];
        r34 = r33 - this.mOrientationHelper.getDecoratedMeasurementInOther(r36);
        goto L93
    L94:
        r34 = this.mCachedBorders[r37.mSpanIndex] + getPaddingLeft();
        r33 = this.mOrientationHelper.getDecoratedMeasurementInOther(r36) + r34;
        goto L93
    L102:
        Arrays.fill(this.mSet, null);
        return;
    L80:
        r31 = r20.mOffset;
        r30 = r31 + r16;
        goto L79
    L82:
        if (r20.mLayoutDirection != (-1)) goto L85;
        int r41 = r20.mOffset;
        int r42 = r41 - r16;
    L84:
        r34 = r42;
        r32 = 0;
        r33 = r41;
        r30 = 0;
        goto L86
    L85:
        r42 = r20.mOffset;
        r41 = r42 + r16;
        goto L84
    L15:
        r11 = false;
        goto L16
    L9:
        r10 = 0;
        goto L10
    L5:
        r9 = false;
        goto L7
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void onAnchorReady(RecyclerView.Recycler r3, RecyclerView.State r4, LinearLayoutManager.AnchorInfo r5, int r6) {
        super.onAnchorReady(r3, r4, r5, r6);
        updateMeasurements();
        if (r4.getItemCount() > 0) goto L5;
    L7:
        ensureViewSet();
        return;
    L5:
        if (r4.isPreLayout() == true) goto L7;
        ensureAnchorIsInCorrectSpan(r3, r4, r5, r6);
        goto L7
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View r24, int r25, RecyclerView.Recycler r26, RecyclerView.State r27) {
        RecyclerView.Recycler r3 = r26;
        RecyclerView.State r4 = r27;
        View r5 = findContainingItemView(r24);
        View r6 = null;
        if (r5 != null) goto L5;
        return null;
    L5:
        LayoutParams r7 = (LayoutParams) r5.getLayoutParams();
        int r8 = r7.mSpanIndex;
        int r9 = r7.mSpanSize + r8;
        if (super.onFocusSearchFailed(r24, r25, r26, r27) != null) goto L9;
        return null;
    L9:
        if (convertFocusDirectionToLayoutDirection(r25) != 1) goto L11;
        boolean r10 = true;
    L13:
        if (r10 == this.mShouldReverseLayout) goto L15;
        int r11 = getChildCount() - 1;
        int r12 = -1;
        int r13 = -1;
    L17:
        if (this.mOrientation == 1) goto L19;
    L21:
        boolean r14 = false;
    L22:
        int r15 = getSpanGroupIndex(r3, r4, r11);
        int r16 = -1;
        int r17 = -1;
        int r18 = 0;
        int r19 = 0;
        int r110 = r11;
        View r20 = null;
    L23:
        if (r110 == r12) goto L26;
        int r21 = getSpanGroupIndex(r3, r4, r110);
        View r22 = getChildAt(r110);
        if (r22 == r5) goto L26;
        if (r22.hasFocusable() == false) goto L35;
        if (r21 == r15) goto L35;
        if (r6 != null) goto L26;
        View r111 = r5;
        View r23 = r6;
    L33:
        View r112 = r20;
        int r28 = r18;
    L34:
        int r29 = r17;
        int r30 = r19;
    L76:
        r17 = r29;
        r19 = r30;
        r20 = r112;
    L74:
        r18 = r28;
        r6 = r23;
    L77:
        r110 = r110 + r13;
        r3 = r26;
        r4 = r27;
        r5 = r111;
    L35:
        LayoutParams r31 = (LayoutParams) r22.getLayoutParams();
        int r32 = r31.mSpanIndex;
        r111 = r5;
        int r33 = r31.mSpanSize + r32;
        if (r22.hasFocusable() == false) goto L41;
        if (r32 != r8) goto L41;
        if (r33 != r9) goto L41;
        return r22;
    L41:
        if (r22.hasFocusable() == false) goto L44;
        if (r6 != null) goto L44;
    L46:
        r23 = r6;
    L47:
        r112 = r20;
        r28 = r18;
        r29 = r17;
        r30 = r19;
    L71:
        if (r22.hasFocusable() == false) goto L73;
        r17 = r29;
        r19 = r30;
        r16 = r31.mSpanIndex;
        r20 = r112;
        r6 = r22;
        r18 = Math.min(r33, r9) - Math.max(r32, r8);
        goto L77
    L73:
        int r34 = r31.mSpanIndex;
        r19 = Math.min(r33, r9) - Math.max(r32, r8);
        r20 = r22;
        r17 = r34;
    L44:
        if (r22.hasFocusable() == true) goto L48;
        if (r20 == null) goto L46;
    L48:
        r23 = r6;
        int r35 = Math.min(r33, r9) - Math.max(r32, r8);
        if (r22.hasFocusable() == false) goto L58;
        if (r35 > r18) goto L47;
        if (r35 != r18) goto L33;
        if (r32 <= r16) goto L55;
        boolean r36 = true;
    L56:
        if (r14 != r36) goto L33;
    L55:
        r36 = false;
        goto L56
    L58:
        if (r23 != null) goto L33;
        r112 = r20;
        r28 = r18;
        boolean r37 = true;
        if (isViewPartiallyVisible(r22, false, true) == false) goto L34;
        r30 = r19;
        if (r35 <= r30) goto L64;
        r29 = r17;
        goto L71
    L64:
        if (r35 != r30) goto L75;
        r29 = r17;
        if (r32 > r29) goto L69;
        r37 = false;
    L69:
        if (r14 != r37) goto L76;
    L75:
        r29 = r17;
    L26:
        View r210 = r6;
        View r113 = r20;
        if (r210 == null) goto L80;
        return r210;
    L80:
        return r113;
    L19:
        if (isLayoutRTL() == false) goto L21;
        r14 = true;
        goto L22
    L15:
        r12 = getChildCount();
        r13 = 1;
        r11 = 0;
        goto L17
    L11:
        r10 = false;
        goto L13
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler r8, RecyclerView.State r9, View r10, AccessibilityNodeInfoCompat r11) {
        ViewGroup.LayoutParams r3 = r10.getLayoutParams();
        if ((r3 instanceof LayoutParams) == true) goto L6;
        super.onInitializeAccessibilityNodeInfoForItem(r10, r11);
        return;
    L6:
        LayoutParams r4 = (LayoutParams) r3;
        int r5 = getSpanGroupIndex(r8, r9, r4.getViewLayoutPosition());
        if (this.mOrientation != 0) goto L10;
        r11.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(r4.getSpanIndex(), r4.getSpanSize(), r5, 1, false, false));
        return;
    L10:
        r11.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(r5, 1, r4.getSpanIndex(), r4.getSpanSize(), false, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView r3, int r4, int r5) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView r3) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView r3, int r4, int r5, int r6) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView r3, int r4, int r5) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView r3, int r4, int r5, Object r6) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler r3, RecyclerView.State r4) {
        if (r4.isPreLayout() == false) goto L5;
        cachePreLayoutSpanMapping();
    L5:
        super.onLayoutChildren(r3, r4);
        clearPreLayoutSpanMappingCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State r3) {
        super.onLayoutCompleted(r3);
        this.mPendingSpanCountChange = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int r3, RecyclerView.Recycler r4, RecyclerView.State r5) {
        updateMeasurements();
        ensureViewSet();
        return super.scrollHorizontallyBy(r3, r4, r5);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int r3, RecyclerView.Recycler r4, RecyclerView.State r5) {
        updateMeasurements();
        ensureViewSet();
        return super.scrollVerticallyBy(r3, r4, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect r5, int r6, int r7) {
        if (this.mCachedBorders != null) goto L5;
        super.setMeasuredDimension(r5, r6, r7);
    L5:
        int r3 = getPaddingLeft() + getPaddingRight();
        int r4 = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation != 1) goto L8;
        int r8 = RecyclerView.LayoutManager.chooseSize(r7, r5.height() + r4, getMinimumHeight());
        int[] r9 = this.mCachedBorders;
        int r10 = RecyclerView.LayoutManager.chooseSize(r6, r9[r9.length - 1] + r3, getMinimumWidth());
    L9:
        setMeasuredDimension(r10, r8);
        return;
    L8:
        r10 = RecyclerView.LayoutManager.chooseSize(r6, r5.width() + r3, getMinimumWidth());
        int[] r11 = this.mCachedBorders;
        r8 = RecyclerView.LayoutManager.chooseSize(r7, r11[r11.length - 1] + r4, getMinimumHeight());
        goto L9
    }

    public void setSpanCount(int r4) {
        if (r4 != this.mSpanCount) goto L5;
        return;
    L5:
        this.mPendingSpanCountChange = true;
        if (r4 < 1) goto L10;
        this.mSpanCount = r4;
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        requestLayout();
        return;
    L10:
        throw new IllegalArgumentException("Span count should be at least 1. Provided " + r4);
    }

    public void setSpanSizeLookup(SpanSizeLookup r3) {
        this.mSpanSizeLookup = r3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean r3) {
        if (r3 == true) goto L6;
        super.setStackFromEnd(false);
        return;
    L6:
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public void setUsingSpansToEstimateScrollbarDimensions(boolean r3) {
        this.mUsingSpansToEstimateScrollBarDimensions = r3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        if (this.mPendingSavedState == null) goto L5;
        return false;
    L5:
        if (this.mPendingSpanCountChange == true) goto L10;
        return true;
    L10:
        return false;
    }

    static int[] calculateItemBorders(int[] r5, int r6, int r7) {
        int r3 = 1;
        if (r5 != null) goto L5;
    L8:
        r5 = new int[r6 + 1];
    L9:
        int r4 = 0;
        r5[0] = 0;
        int r8 = r7 / r6;
        int r9 = r7 % r6;
        int r10 = 0;
    L10:
        if (r3 > r6) goto L18;
        r4 = r4 + r9;
        if (r4 > 0) goto L14;
    L16:
        int r11 = r8;
    L17:
        r10 = r10 + r11;
        r5[r3] = r10;
        r3 = r3 + 1;
        goto L10
    L14:
        if ((r6 - r4) >= r9) goto L16;
        r11 = r8 + 1;
        r4 = r4 - r6;
        goto L17
    L18:
        return r5;
    L5:
        if (r5.length != (r6 + 1)) goto L8;
        if (r5[r5.length - 1] == r7) goto L9;
        goto L8
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L7;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r3);
    L7:
        return new LayoutParams(r3);
    }

    public GridLayoutManager(Context r3, int r4) {
        super(r3);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new DefaultSpanSizeLookup();
        this.mDecorInsets = new Rect();
        setSpanCount(r4);
    }

    public GridLayoutManager(Context r3, int r4, int r5, boolean r6) {
        super(r3, r5, r6);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new DefaultSpanSizeLookup();
        this.mDecorInsets = new Rect();
        setSpanCount(r4);
    }
}
