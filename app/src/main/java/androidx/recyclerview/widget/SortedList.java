package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class SortedList<T> {
    private static final int CAPACITY_GROWTH = 10;
    private static final int DELETION = 2;
    private static final int INSERTION = 1;
    public static final int INVALID_POSITION = -1;
    private static final int LOOKUP = 4;
    private static final int MIN_CAPACITY = 10;
    private BatchedCallback mBatchedCallback;
    private Callback mCallback;
    T[] mData;
    private int mNewDataStart;
    private T[] mOldData;
    private int mOldDataSize;
    private int mOldDataStart;
    private int mSize;
    private final Class<T> mTClass;

    public static class BatchedCallback<T2> extends Callback<T2> {
        private final BatchingListUpdateCallback mBatchingListUpdateCallback;
        final Callback<T2> mWrappedCallback;

        public BatchedCallback(Callback<T2> r3) {
            this.mWrappedCallback = r3;
            this.mBatchingListUpdateCallback = new BatchingListUpdateCallback(r3);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public boolean areContentsTheSame(T2 r3, T2 r4) {
            return this.mWrappedCallback.areContentsTheSame(r3, r4);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public boolean areItemsTheSame(T2 r3, T2 r4) {
            return this.mWrappedCallback.areItemsTheSame(r3, r4);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, java.util.Comparator
        public int compare(T2 r3, T2 r4) {
            return this.mWrappedCallback.compare(r3, r4);
        }

        public void dispatchLastEvent() {
            this.mBatchingListUpdateCallback.dispatchLastEvent();
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        @Nullable
        public Object getChangePayload(T2 r3, T2 r4) {
            return this.mWrappedCallback.getChangePayload(r3, r4);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public void onChanged(int r3, int r4) {
            this.mBatchingListUpdateCallback.onChanged(r3, r4, null);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onInserted(int r3, int r4) {
            this.mBatchingListUpdateCallback.onInserted(r3, r4);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onMoved(int r3, int r4) {
            this.mBatchingListUpdateCallback.onMoved(r3, r4);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public void onRemoved(int r3, int r4) {
            this.mBatchingListUpdateCallback.onRemoved(r3, r4);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        public void onChanged(int r3, int r4, Object r5) {
            this.mBatchingListUpdateCallback.onChanged(r3, r4, r5);
        }
    }

    public static abstract class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
        public Callback() {
        }

        public abstract boolean areContentsTheSame(T2 r3, T2 r4);

        public abstract boolean areItemsTheSame(T2 r3, T2 r4);

        @Override // java.util.Comparator
        public abstract int compare(T2 r3, T2 r4);

        @Nullable
        public Object getChangePayload(T2 r3, T2 r4) {
            return null;
        }

        public abstract void onChanged(int r3, int r4);

        public void onChanged(int r3, int r4, Object r5) {
            onChanged(r3, r4);
        }
    }

    public SortedList(@NonNull Class<T> r3, @NonNull Callback<T> r4) {
        this(r3, r4, 10);
    }

    private void addAllInternal(T[] r3) {
        if (r3.length >= 1) goto L5;
        return;
    L5:
        int r4 = sortAndDedup(r3);
        if (this.mSize != 0) goto L9;
        this.mData = r3;
        this.mSize = r4;
        this.mCallback.onInserted(0, r4);
        return;
    L9:
        merge(r3, r4);
    }

    private void addToData(int r4, T r5) {
        int r3 = this.mSize;
        if (r4 > r3) goto L11;
        T[] r6 = this.mData;
        if (r3 != r6.length) goto L7;
        T[] r7 = (T[]) ((Object[]) Array.newInstance(this.mTClass, r6.length + 10));
        System.arraycopy(this.mData, 0, r7, 0, r4);
        r7[r4] = r5;
        System.arraycopy(this.mData, r4, r7, r4 + 1, this.mSize - r4);
        this.mData = r7;
    L8:
        this.mSize++;
        return;
    L7:
        System.arraycopy(r6, r4, r6, r4 + 1, r3 - r4);
        this.mData[r4] = r5;
        goto L8
    L11:
        throw new IndexOutOfBoundsException("cannot add item to " + r4 + " because size is " + this.mSize);
    }

    private T[] copyArray(T[] r4) {
        T[] r3 = (T[]) ((Object[]) Array.newInstance(this.mTClass, r4.length));
        System.arraycopy(r4, 0, r3, 0, r4.length);
        return r3;
    }

    private int findIndexOf(T r6, T[] r7, int r8, int r9, int r10) {
    L3:
        if (r8 >= r9) goto L17;
        int r3 = (r8 + r9) / 2;
        T r4 = r7[r3];
        int r5 = this.mCallback.compare(r4, r6);
        if (r5 < 0) goto L6;
        if (r5 == 0) goto L9;
        r9 = r3;
        goto L3
    L9:
        if (this.mCallback.areItemsTheSame(r4, r6) == true) goto L14;
        int r11 = linearEqualitySearch(r6, r3, r8, r9);
        if (r10 != 1) goto L15;
        if (r11 == (-1)) goto L14;
    L15:
        return r11;
    L14:
        return r3;
    L6:
        r8 = r3 + 1;
        goto L3
    L17:
        if (r10 != 1) goto L19;
        return r8;
    L19:
        return -1;
    }

    private int findSameItem(T r3, T[] r4, int r5, int r6) {
    L2:
        if (r5 >= r6) goto L7;
        if (this.mCallback.areItemsTheSame(r4[r5], r3) == true) goto L5;
        r5 = r5 + 1;
        goto L2
    L5:
        return r5;
    L7:
        return -1;
    }

    private int linearEqualitySearch(T r4, int r5, int r6, int r7) {
        int r3 = r5 - 1;
    L3:
        if (r3 < r6) goto L11;
        T r8 = this.mData[r3];
        if (this.mCallback.compare(r8, r4) != 0) goto L11;
        if (this.mCallback.areItemsTheSame(r8, r4) == true) goto L9;
        r3 = r3 - 1;
        goto L3
    L9:
        return r3;
    L11:
        r5 = r5 + 1;
        if (r5 >= r7) goto L19;
        T r9 = this.mData[r5];
        if (this.mCallback.compare(r9, r4) != 0) goto L29;
        if (this.mCallback.areItemsTheSame(r9, r4) == false) goto L11;
        return r5;
    L29:
        return -1;
    L19:
        return -1;
    }

    private void merge(T[] r9, int r10) {
        boolean r3 = this.mCallback instanceof BatchedCallback;
        if (r3 == true) goto L5;
        beginBatchedUpdates();
    L5:
        this.mOldData = this.mData;
        int r4 = 0;
        this.mOldDataStart = 0;
        int r5 = this.mSize;
        this.mOldDataSize = r5;
        this.mData = (T[]) ((Object[]) Array.newInstance(this.mTClass, (r5 + r10) + 10));
        this.mNewDataStart = 0;
    L6:
        int r6 = this.mOldDataStart;
        int r7 = this.mOldDataSize;
        if (r6 < r7) goto L9;
        if (r4 < r10) goto L9;
    L13:
        this.mOldData = null;
        if (r3 == true) goto L41;
        endBatchedUpdates();
        return;
    L41:
        return;
    L9:
        if (r6 == r7) goto L10;
        if (r4 == r10) goto L12;
        T r8 = this.mOldData[r6];
        T r11 = r9[r4];
        int r12 = this.mCallback.compare(r8, r11);
        if (r12 > 0) goto L19;
        if (r12 != 0) goto L26;
        if (this.mCallback.areItemsTheSame(r8, r11) == false) goto L26;
        T[] r13 = this.mData;
        int r14 = this.mNewDataStart;
        this.mNewDataStart = r14 + 1;
        r13[r14] = r11;
        r4 = r4 + 1;
        this.mOldDataStart++;
        if (this.mCallback.areContentsTheSame(r8, r11) == true) goto L6;
        Callback r15 = this.mCallback;
        r15.onChanged(this.mNewDataStart - 1, 1, r15.getChangePayload(r8, r11));
    L26:
        T[] r16 = this.mData;
        int r17 = this.mNewDataStart;
        this.mNewDataStart = r17 + 1;
        r16[r17] = r8;
        this.mOldDataStart++;
        goto L6
    L19:
        T[] r18 = this.mData;
        int r19 = this.mNewDataStart;
        this.mNewDataStart = r19 + 1;
        r18[r19] = r11;
        this.mSize++;
        r4 = r4 + 1;
        this.mCallback.onInserted(r19, 1);
        goto L6
    L12:
        int r20 = r7 - r6;
        System.arraycopy(this.mOldData, r6, this.mData, this.mNewDataStart, r20);
        this.mNewDataStart += r20;
        goto L13
    L10:
        int r110 = r10 - r4;
        System.arraycopy(r9, r4, this.mData, this.mNewDataStart, r110);
        int r21 = this.mNewDataStart + r110;
        this.mNewDataStart = r21;
        this.mSize += r110;
        this.mCallback.onInserted(r21 - r110, r110);
        goto L13
    }

    private void removeItemAtIndex(int r5, boolean r6) {
        T[] r3 = this.mData;
        System.arraycopy(r3, r5 + 1, r3, r5, (this.mSize - r5) - 1);
        int r4 = this.mSize - 1;
        this.mSize = r4;
        this.mData[r4] = null;
        if (r6 == false) goto L6;
        this.mCallback.onRemoved(r5, 1);
        return;
    }

    private void replaceAllInsert(T r3) {
        T[] r4 = this.mData;
        int r5 = this.mNewDataStart;
        r4[r5] = r3;
        this.mNewDataStart = r5 + 1;
        this.mSize++;
        this.mCallback.onInserted(r5, 1);
    }

    private void replaceAllInternal(@NonNull T[] r8) {
        boolean r3 = this.mCallback instanceof BatchedCallback;
        if (r3 == true) goto L5;
        beginBatchedUpdates();
    L5:
        this.mOldDataStart = 0;
        this.mOldDataSize = this.mSize;
        this.mOldData = this.mData;
        this.mNewDataStart = 0;
        int r4 = sortAndDedup(r8);
        this.mData = (T[]) ((Object[]) Array.newInstance(this.mTClass, r4));
    L6:
        int r5 = this.mNewDataStart;
        if (r5 >= r4) goto L9;
    L10:
        int r6 = this.mOldDataStart;
        int r7 = this.mOldDataSize;
        if (r6 >= r7) goto L12;
        if (r5 >= r4) goto L14;
        T r9 = this.mOldData[r6];
        T r10 = r8[r5];
        int r11 = this.mCallback.compare(r9, r10);
        if (r11 < 0) goto L21;
        if (r11 > 0) goto L23;
        if (this.mCallback.areItemsTheSame(r9, r10) == false) goto L26;
        T[] r12 = this.mData;
        int r13 = this.mNewDataStart;
        r12[r13] = r10;
        this.mOldDataStart++;
        this.mNewDataStart = r13 + 1;
        if (this.mCallback.areContentsTheSame(r9, r10) == true) goto L6;
        Callback r14 = this.mCallback;
        r14.onChanged(this.mNewDataStart - 1, 1, r14.getChangePayload(r9, r10));
        goto L6
    L26:
        replaceAllRemove();
        replaceAllInsert(r10);
        goto L6
    L23:
        replaceAllInsert(r10);
        goto L6
    L21:
        replaceAllRemove();
        goto L6
    L14:
        int r15 = r7 - r6;
        this.mSize -= r15;
        this.mCallback.onRemoved(r5, r15);
    L15:
        this.mOldData = null;
        if (r3 == true) goto L46;
        endBatchedUpdates();
        return;
    L46:
        return;
    L12:
        int r16 = r4 - r5;
        System.arraycopy(r8, r5, this.mData, r5, r16);
        this.mNewDataStart += r16;
        this.mSize += r16;
        this.mCallback.onInserted(r5, r16);
        goto L15
    L9:
        if (this.mOldDataStart >= this.mOldDataSize) goto L15;
        goto L10
    }

    private void replaceAllRemove() {
        this.mSize--;
        this.mOldDataStart++;
        this.mCallback.onRemoved(this.mNewDataStart, 1);
    }

    private int sortAndDedup(@NonNull T[] r8) {
        if (r8.length != 0) goto L5;
        return 0;
    L5:
        Arrays.sort(r8, this.mCallback);
        int r3 = 1;
        int r4 = 0;
        int r5 = 1;
    L7:
        if (r3 >= r8.length) goto L20;
        T r6 = r8[r3];
        if (this.mCallback.compare(r8[r4], r6) != 0) goto L16;
        int r7 = findSameItem(r6, r8, r4, r5);
        if (r7 == (-1)) goto L13;
        r8[r7] = r6;
    L19:
        r3 = r3 + 1;
        goto L7
    L13:
        if (r5 == r3) goto L15;
        r8[r5] = r6;
    L15:
        r5 = r5 + 1;
        goto L19
    L16:
        if (r5 == r3) goto L18;
        r8[r5] = r6;
    L18:
        r4 = r5;
        r5 = r5 + 1;
        goto L19
    L20:
        return r5;
    }

    private void throwIfInMutationOperation() {
        if (this.mOldData != null) goto L6;
        return;
    L6:
        throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
    }

    public int add(T r3) {
        throwIfInMutationOperation();
        return add(r3, true);
    }

    public void addAll(@NonNull T[] r3, boolean r4) {
        throwIfInMutationOperation();
        if (r3.length != 0) goto L5;
        return;
    L5:
        if (r4 == false) goto L8;
        addAllInternal(r3);
        return;
    L8:
        addAllInternal(copyArray(r3));
    }

    public void beginBatchedUpdates() {
        throwIfInMutationOperation();
        Callback r3 = this.mCallback;
        if ((r3 instanceof BatchedCallback) == false) goto L6;
        return;
    L6:
        if (this.mBatchedCallback != null) goto L8;
        this.mBatchedCallback = new BatchedCallback(r3);
    L8:
        this.mCallback = this.mBatchedCallback;
    }

    public void clear() {
        throwIfInMutationOperation();
        int r3 = this.mSize;
        if (r3 != 0) goto L5;
        return;
    L5:
        Arrays.fill(this.mData, 0, r3, null);
        this.mSize = 0;
        this.mCallback.onRemoved(0, r3);
    }

    public void endBatchedUpdates() {
        throwIfInMutationOperation();
        Callback r3 = this.mCallback;
        if ((r3 instanceof BatchedCallback) == false) goto L5;
        ((BatchedCallback) r3).dispatchLastEvent();
    L5:
        Callback r4 = this.mCallback;
        BatchedCallback r5 = this.mBatchedCallback;
        if (r4 != r5) goto L9;
        this.mCallback = r5.mWrappedCallback;
        return;
    }

    public T get(int r4) throws IndexOutOfBoundsException {
        if (r4 >= this.mSize) goto L14;
        if (r4 < 0) goto L14;
        T[] r3 = this.mOldData;
        if (r3 == null) goto L12;
        int r5 = this.mNewDataStart;
        if (r4 < r5) goto L12;
        return r3[(r4 - r5) + this.mOldDataStart];
    L12:
        return this.mData[r4];
    L14:
        throw new IndexOutOfBoundsException("Asked to get item at " + r4 + " but size is " + this.mSize);
    }

    public int indexOf(T r8) {
        if (this.mOldData == null) goto L13;
        int r9 = findIndexOf(r8, this.mData, 0, this.mNewDataStart, 4);
        if (r9 == (-1)) goto L7;
        return r9;
    L7:
        int r10 = findIndexOf(r8, this.mOldData, this.mOldDataStart, this.mOldDataSize, 4);
        if (r10 != (-1)) goto L10;
        return -1;
    L10:
        return (r10 - this.mOldDataStart) + this.mNewDataStart;
    L13:
        return findIndexOf(r8, this.mData, 0, this.mSize, 4);
    }

    public void recalculatePositionOfItemAt(int r3) {
        throwIfInMutationOperation();
        T r4 = get(r3);
        removeItemAtIndex(r3, false);
        int r5 = add(r4, false);
        if (r3 == r5) goto L6;
        this.mCallback.onMoved(r3, r5);
        return;
    }

    public boolean remove(T r3) {
        throwIfInMutationOperation();
        return remove(r3, true);
    }

    public T removeItemAt(int r3) {
        throwIfInMutationOperation();
        T r4 = get(r3);
        removeItemAtIndex(r3, true);
        return r4;
    }

    public void replaceAll(@NonNull T[] r3, boolean r4) {
        throwIfInMutationOperation();
        if (r4 == false) goto L6;
        replaceAllInternal(r3);
        return;
    L6:
        replaceAllInternal(copyArray(r3));
    }

    public int size() {
        return this.mSize;
    }

    public void updateItemAt(int r6, T r7) {
        throwIfInMutationOperation();
        T r3 = get(r6);
        if (r3 != r7) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r3 != r7) goto L11;
    L16:
        if (r4 == false) goto L18;
        Callback r5 = this.mCallback;
        r5.onChanged(r6, 1, r5.getChangePayload(r3, r7));
    L18:
        removeItemAtIndex(r6, false);
        int r8 = add(r7, false);
        if (r6 == r8) goto L23;
        this.mCallback.onMoved(r6, r8);
        return;
    L23:
        return;
    L11:
        if (this.mCallback.compare(r3, r7) != 0) goto L16;
        this.mData[r6] = r7;
        if (r4 == false) goto L22;
        Callback r9 = this.mCallback;
        r9.onChanged(r6, 1, r9.getChangePayload(r3, r7));
        return;
    L22:
        return;
    L5:
        if (this.mCallback.areContentsTheSame(r3, r7) == false) goto L8;
        r4 = false;
        goto L9
    }

    public SortedList(@NonNull Class<T> r3, @NonNull Callback<T> r4, int r5) {
        this.mTClass = r3;
        this.mData = (T[]) ((Object[]) Array.newInstance(r3, r5));
        this.mCallback = r4;
        this.mSize = 0;
    }

    private int add(T r7, boolean r8) {
        int r9 = findIndexOf(r7, this.mData, 0, this.mSize, 1);
        if (r9 != (-1)) goto L6;
        r9 = 0;
    L15:
        addToData(r9, r7);
        if (r8 == false) goto L18;
        this.mCallback.onInserted(r9, 1);
    L18:
        return r9;
    L6:
        if (r9 >= this.mSize) goto L15;
        T r3 = this.mData[r9];
        if (this.mCallback.areItemsTheSame(r3, r7) == false) goto L15;
        if (this.mCallback.areContentsTheSame(r3, r7) == false) goto L13;
        this.mData[r9] = r7;
        return r9;
    L13:
        this.mData[r9] = r7;
        Callback r10 = this.mCallback;
        r10.onChanged(r9, 1, r10.getChangePayload(r3, r7));
        return r9;
    }

    private boolean remove(T r7, boolean r8) {
        int r9 = findIndexOf(r7, this.mData, 0, this.mSize, 2);
        if (r9 != (-1)) goto L6;
        return false;
    L6:
        removeItemAtIndex(r9, r8);
        return true;
    }

    public void replaceAll(@NonNull T... r3) {
        replaceAll(r3, false);
    }

    public void addAll(@NonNull T... r3) {
        addAll(r3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void replaceAll(@NonNull Collection<T> r3) {
        replaceAll(r3.toArray((Object[]) Array.newInstance(this.mTClass, r3.size())), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addAll(@NonNull Collection<T> r3) {
        addAll(r3.toArray((Object[]) Array.newInstance(this.mTClass, r3.size())), true);
    }
}
