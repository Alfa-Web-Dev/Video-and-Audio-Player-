package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncListUtil<T> {
    static final boolean DEBUG = false;
    static final String TAG = "AsyncListUtil";
    boolean mAllowScrollHints;
    private final ThreadUtil.BackgroundCallback<T> mBackgroundCallback;
    final ThreadUtil.BackgroundCallback<T> mBackgroundProxy;
    final DataCallback<T> mDataCallback;
    int mDisplayedGeneration;
    int mItemCount;
    private final ThreadUtil.MainThreadCallback<T> mMainThreadCallback;
    final ThreadUtil.MainThreadCallback<T> mMainThreadProxy;
    final SparseIntArray mMissingPositions;
    final int[] mPrevRange;
    int mRequestedGeneration;
    private int mScrollHint;
    final Class<T> mTClass;
    final TileList<T> mTileList;
    final int mTileSize;
    final int[] mTmpRange;
    final int[] mTmpRangeExtended;
    final ViewCallback mViewCallback;

    public static abstract class DataCallback<T> {
        public DataCallback() {
        }

        @WorkerThread
        public abstract void fillData(@NonNull T[] r3, int r4, int r5);

        @WorkerThread
        public int getMaxCachedTiles() {
            return 10;
        }

        @WorkerThread
        public void recycleData(@NonNull T[] r3, int r4) {
        }

        @WorkerThread
        public abstract int refreshData();
    }

    public static abstract class ViewCallback {
        public static final int HINT_SCROLL_ASC = 2;
        public static final int HINT_SCROLL_DESC = 1;
        public static final int HINT_SCROLL_NONE = 0;

        public ViewCallback() {
        }

        @UiThread
        public void extendRangeInto(@NonNull int[] r7, @NonNull int[] r8, int r9) {
            int r3 = r7[1];
            int r10 = r7[0];
            int r4 = (r3 - r10) + 1;
            int r5 = r4 / 2;
            if (r9 != 1) goto L5;
            int r6 = r4;
        L6:
            r8[0] = r10 - r6;
            if (r9 == 2) goto L10;
            r4 = r5;
        L10:
            r8[1] = r3 + r4;
            return;
        L5:
            r6 = r5;
            goto L6
        }

        @UiThread
        public abstract void getItemRangeInto(@NonNull int[] r3);

        @UiThread
        public abstract void onDataRefresh();

        @UiThread
        public abstract void onItemLoaded(int r3);
    }

    public AsyncListUtil(@NonNull Class<T> r3, int r4, @NonNull DataCallback<T> r5, @NonNull ViewCallback r6) {
        this.mTmpRange = new int[2];
        this.mPrevRange = new int[2];
        this.mTmpRangeExtended = new int[2];
        this.mScrollHint = 0;
        this.mItemCount = 0;
        this.mDisplayedGeneration = 0;
        this.mRequestedGeneration = 0;
        this.mMissingPositions = new SparseIntArray();
        ThreadUtil.MainThreadCallback<T> r7 = new AnonymousClass1(this);
        this.mMainThreadCallback = r7;
        ThreadUtil.BackgroundCallback<T> r8 = new AnonymousClass2(this);
        this.mBackgroundCallback = r8;
        this.mTClass = r3;
        this.mTileSize = r4;
        this.mDataCallback = r5;
        this.mViewCallback = r6;
        this.mTileList = new TileList(r4);
        MessageThreadUtil r9 = new MessageThreadUtil();
        this.mMainThreadProxy = r9.getMainThreadProxy(r7);
        this.mBackgroundProxy = r9.getBackgroundProxy(r8);
        refresh();
    }

    private boolean isRefreshPending() {
        if (this.mRequestedGeneration == this.mDisplayedGeneration) goto L6;
        return true;
    L6:
        return false;
    }

    @Nullable
    public T getItem(int r4) {
        if (r4 < 0) goto L12;
        if (r4 >= this.mItemCount) goto L12;
        T r3 = this.mTileList.getItemAt(r4);
        if (r3 == null) goto L8;
    L10:
        return r3;
    L8:
        if (isRefreshPending() == true) goto L10;
        this.mMissingPositions.put(r4, 0);
    L12:
        throw new IndexOutOfBoundsException(r4 + " is not within 0 and " + this.mItemCount);
    }

    public int getItemCount() {
        return this.mItemCount;
    }

    void log(String r3, Object... r4) {
        Log.d(TAG, "[MAIN] " + String.format(r3, r4));
    }

    public void onRangeChanged() {
        if (isRefreshPending() == false) goto L5;
        return;
    L5:
        updateRange();
        this.mAllowScrollHints = true;
    }

    public void refresh() {
        this.mMissingPositions.clear();
        ThreadUtil.BackgroundCallback<T> r3 = this.mBackgroundProxy;
        int r4 = this.mRequestedGeneration + 1;
        this.mRequestedGeneration = r4;
        r3.refresh(r4);
    }

    void updateRange() {
        this.mViewCallback.getItemRangeInto(this.mTmpRange);
        int[] r3 = this.mTmpRange;
        int r4 = r3[0];
        int r5 = r3[1];
        if (r4 > r5) goto L24;
        if (r4 >= 0) goto L7;
        return;
    L7:
        if (r5 < this.mItemCount) goto L10;
        return;
    L10:
        if (this.mAllowScrollHints == true) goto L12;
        this.mScrollHint = 0;
    L22:
        int[] r6 = this.mPrevRange;
        r6[0] = r4;
        r6[1] = r5;
        this.mViewCallback.extendRangeInto(r3, this.mTmpRangeExtended, this.mScrollHint);
        int[] r7 = this.mTmpRangeExtended;
        r7[0] = Math.min(this.mTmpRange[0], Math.max(r7[0], 0));
        int[] r8 = this.mTmpRangeExtended;
        r8[1] = Math.max(this.mTmpRange[1], Math.min(r8[1], this.mItemCount - 1));
        ThreadUtil.BackgroundCallback<T> r9 = this.mBackgroundProxy;
        int[] r10 = this.mTmpRange;
        int r11 = r10[0];
        int r12 = r10[1];
        int[] r13 = this.mTmpRangeExtended;
        r9.updateRange(r11, r12, r13[0], r13[1], this.mScrollHint);
        return;
    L12:
        int[] r14 = this.mPrevRange;
        if (r4 > r14[1]) goto L21;
        int r15 = r14[0];
        if (r15 > r5) goto L21;
        if (r4 >= r15) goto L19;
        this.mScrollHint = 1;
        goto L22
    L19:
        if (r4 <= r15) goto L22;
        this.mScrollHint = 2;
    L21:
        this.mScrollHint = 0;
        goto L22
    }
}
