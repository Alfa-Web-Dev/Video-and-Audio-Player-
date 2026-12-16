package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ChildHelper {
    private static final boolean DEBUG = false;
    private static final String TAG = "ChildrenHelper";
    final Bucket mBucket;
    final Callback mCallback;
    final List<View> mHiddenViews;

    static class Bucket {
        static final int BITS_PER_WORD = 64;
        static final long LAST_BIT = Long.MIN_VALUE;
        long mData;
        Bucket mNext;

        Bucket() {
            this.mData = 0;
        }

        private void ensureNext() {
            if (this.mNext != null) goto L6;
            this.mNext = new Bucket();
            return;
        }

        void clear(int r5) {
            if (r5 < 64) goto L8;
            Bucket r3 = this.mNext;
            if (r3 == null) goto L10;
            r3.clear(r5 - 64);
            return;
        L10:
            return;
        L8:
            this.mData &= ~(1 << r5);
        }

        int countOnesBefore(int r7) {
            Bucket r3 = this.mNext;
            if (r3 != null) goto L9;
            if (r7 < 64) goto L8;
            return Long.bitCount(this.mData);
        L8:
            return Long.bitCount(this.mData & ((1 << r7) - 1));
        L9:
            if (r7 >= 64) goto L13;
            return Long.bitCount(this.mData & ((1 << r7) - 1));
        L13:
            return r3.countOnesBefore(r7 - 64) + Long.bitCount(this.mData);
        }

        boolean get(int r5) {
            if (r5 < 64) goto L7;
            ensureNext();
            return this.mNext.get(r5 - 64);
        L7:
            if ((this.mData & (1 << r5)) == 0) goto L10;
            return true;
        L10:
            return false;
        }

        void insert(int r10, boolean r11) {
            if (r10 < 64) goto L6;
            ensureNext();
            this.mNext.insert(r10 - 64, r11);
            return;
        L6:
            long r3 = this.mData;
            if ((Long.MIN_VALUE & r3) == 0) goto L9;
            boolean r4 = true;
        L10:
            long r7 = (1 << r10) - 1;
            this.mData = ((r3 & (~r7)) << 1) | (r3 & r7);
            if (r11 == false) goto L13;
            set(r10);
        L14:
            if (r4 == false) goto L16;
        L19:
            ensureNext();
            this.mNext.insert(0, r4);
            return;
        L16:
            if (this.mNext != null) goto L19;
            return;
        L13:
            clear(r10);
            goto L14
        L9:
            r4 = false;
            goto L10
        }

        boolean remove(int r11) {
            if (r11 < 64) goto L6;
            ensureNext();
            return this.mNext.remove(r11 - 64);
        L6:
            long r3 = 1 << r11;
            long r4 = this.mData;
            if ((r4 & r3) == 0) goto L9;
            boolean r12 = true;
        L10:
            long r5 = r4 & (~r3);
            this.mData = r5;
            long r6 = r3 - 1;
            this.mData = (r5 & r6) | Long.rotateRight((~r6) & r5, 1);
            Bucket r7 = this.mNext;
            if (r7 != null) goto L13;
        L16:
            return r12;
        L13:
            if (r7.get(0) == false) goto L15;
            set(63);
        L15:
            this.mNext.remove(0);
            goto L16
        L9:
            r12 = false;
            goto L10
        }

        void reset() {
            this.mData = 0;
            Bucket r3 = this.mNext;
            if (r3 == null) goto L6;
            r3.reset();
            return;
        }

        void set(int r5) {
            if (r5 < 64) goto L6;
            ensureNext();
            this.mNext.set(r5 - 64);
            return;
        L6:
            this.mData |= 1 << r5;
        }

        public String toString() {
            if (this.mNext != null) goto L7;
            return Long.toBinaryString(this.mData);
        L7:
            return this.mNext.toString() + "xx" + Long.toBinaryString(this.mData);
        }
    }

    interface Callback {
        void addView(View r3, int r4);

        void attachViewToParent(View r3, int r4, ViewGroup.LayoutParams r5);

        void detachViewFromParent(int r3);

        View getChildAt(int r3);

        int getChildCount();

        RecyclerView.ViewHolder getChildViewHolder(View r3);

        int indexOfChild(View r3);

        void onEnteredHiddenState(View r3);

        void onLeftHiddenState(View r3);

        void removeAllViews();

        void removeViewAt(int r3);
    }

    ChildHelper(Callback r3) {
        this.mCallback = r3;
        this.mBucket = new Bucket();
        this.mHiddenViews = new ArrayList();
    }

    private int getOffset(int r5) {
        if (r5 >= 0) goto L5;
        return -1;
    L5:
        int r3 = this.mCallback.getChildCount();
        int r4 = r5;
    L6:
        if (r4 >= r3) goto L14;
        int r6 = r5 - (r4 - this.mBucket.countOnesBefore(r4));
        if (r6 == 0) goto L10;
        r4 = r4 + r6;
    L10:
        if (this.mBucket.get(r4) == false) goto L12;
        r4 = r4 + 1;
        goto L10
    L12:
        return r4;
    L14:
        return -1;
    }

    private void hideViewInternal(View r3) {
        this.mHiddenViews.add(r3);
        this.mCallback.onEnteredHiddenState(r3);
    }

    private boolean unhideViewInternal(View r3) {
        if (this.mHiddenViews.remove(r3) == false) goto L6;
        this.mCallback.onLeftHiddenState(r3);
        return true;
    L6:
        return false;
    }

    void addView(View r3, boolean r4) {
        addView(r3, -1, r4);
    }

    void attachViewToParent(View r3, int r4, ViewGroup.LayoutParams r5, boolean r6) {
        if (r4 >= 0) goto L4;
        int r7 = this.mCallback.getChildCount();
    L5:
        this.mBucket.insert(r7, r6);
        if (r6 == false) goto L8;
        hideViewInternal(r3);
    L8:
        this.mCallback.attachViewToParent(r3, r7, r5);
        return;
    L4:
        r7 = getOffset(r4);
        goto L5
    }

    void detachViewFromParent(int r3) {
        int r4 = getOffset(r3);
        this.mBucket.remove(r4);
        this.mCallback.detachViewFromParent(r4);
    }

    View findHiddenNonRemovedView(int r6) {
        int r3 = this.mHiddenViews.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        View r5 = this.mHiddenViews.get(r4);
        RecyclerView.ViewHolder r7 = this.mCallback.getChildViewHolder(r5);
        if (r7.getLayoutPosition() != r6) goto L11;
        if (r7.isInvalid() == true) goto L11;
        if (r7.isRemoved() == true) goto L11;
        return r5;
    L11:
        r4 = r4 + 1;
        goto L3
    L12:
        return null;
    }

    View getChildAt(int r3) {
        int r4 = getOffset(r3);
        return this.mCallback.getChildAt(r4);
    }

    int getChildCount() {
        return this.mCallback.getChildCount() - this.mHiddenViews.size();
    }

    View getUnfilteredChildAt(int r3) {
        return this.mCallback.getChildAt(r3);
    }

    int getUnfilteredChildCount() {
        return this.mCallback.getChildCount();
    }

    void hide(View r4) {
        int r3 = this.mCallback.indexOfChild(r4);
        if (r3 < 0) goto L7;
        this.mBucket.set(r3);
        hideViewInternal(r4);
        return;
    L7:
        throw new IllegalArgumentException("view is not a child, cannot hide " + r4);
    }

    int indexOfChild(View r3) {
        int r4 = this.mCallback.indexOfChild(r3);
        if (r4 != (-1)) goto L6;
        return -1;
    L6:
        if (this.mBucket.get(r4) == false) goto L9;
        return -1;
    L9:
        return r4 - this.mBucket.countOnesBefore(r4);
    }

    boolean isHidden(View r3) {
        return this.mHiddenViews.contains(r3);
    }

    void removeAllViewsUnfiltered() {
        this.mBucket.reset();
        int r3 = this.mHiddenViews.size() - 1;
    L3:
        if (r3 < 0) goto L5;
        this.mCallback.onLeftHiddenState(this.mHiddenViews.get(r3));
        this.mHiddenViews.remove(r3);
        r3 = r3 - 1;
        goto L3
    L5:
        this.mCallback.removeAllViews();
    }

    void removeView(View r3) {
        int r4 = this.mCallback.indexOfChild(r3);
        if (r4 >= 0) goto L6;
        return;
    L6:
        if (this.mBucket.remove(r4) == false) goto L8;
        unhideViewInternal(r3);
    L8:
        this.mCallback.removeViewAt(r4);
    }

    void removeViewAt(int r3) {
        int r4 = getOffset(r3);
        View r5 = this.mCallback.getChildAt(r4);
        if (r5 != null) goto L6;
        return;
    L6:
        if (this.mBucket.remove(r4) == false) goto L8;
        unhideViewInternal(r5);
    L8:
        this.mCallback.removeViewAt(r4);
    }

    boolean removeViewIfHidden(View r4) {
        int r3 = this.mCallback.indexOfChild(r4);
        if (r3 != (-1)) goto L7;
        unhideViewInternal(r4);
        return true;
    L7:
        if (this.mBucket.get(r3) == false) goto L10;
        this.mBucket.remove(r3);
        unhideViewInternal(r4);
        this.mCallback.removeViewAt(r3);
        return true;
    L10:
        return false;
    }

    public String toString() {
        return this.mBucket.toString() + ", hidden list:" + this.mHiddenViews.size();
    }

    void unhide(View r4) {
        int r3 = this.mCallback.indexOfChild(r4);
        if (r3 < 0) goto L11;
        if (this.mBucket.get(r3) == false) goto L9;
        this.mBucket.clear(r3);
        unhideViewInternal(r4);
        return;
    L9:
        throw new RuntimeException("trying to unhide a view that was not hidden" + r4);
    L11:
        throw new IllegalArgumentException("view is not a child, cannot hide " + r4);
    }

    void addView(View r3, int r4, boolean r5) {
        if (r4 >= 0) goto L4;
        int r6 = this.mCallback.getChildCount();
    L5:
        this.mBucket.insert(r6, r5);
        if (r5 == false) goto L8;
        hideViewInternal(r3);
    L8:
        this.mCallback.addView(r3, r6);
        return;
    L4:
        r6 = getOffset(r4);
        goto L5
    }
}
