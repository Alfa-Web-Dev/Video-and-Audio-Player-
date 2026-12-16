package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {
    private Entry<K, V> mEnd;
    private final WeakHashMap<SupportRemove<K, V>, Boolean> mIterators;
    private int mSize;
    Entry<K, V> mStart;

    static class AscendingIterator<K, V> extends ListIterator<K, V> {
        AscendingIterator(Entry<K, V> r3, Entry<K, V> r4) {
            super(r3, r4);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        Entry<K, V> backward(Entry<K, V> r3) {
            return r3.mPrevious;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        Entry<K, V> forward(Entry<K, V> r3) {
            return r3.mNext;
        }
    }

    private static class DescendingIterator<K, V> extends ListIterator<K, V> {
        DescendingIterator(Entry<K, V> r3, Entry<K, V> r4) {
            super(r3, r4);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        Entry<K, V> backward(Entry<K, V> r3) {
            return r3.mNext;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        Entry<K, V> forward(Entry<K, V> r3) {
            return r3.mPrevious;
        }
    }

    static class Entry<K, V> implements Map.Entry<K, V> {

        @NonNull
        final K mKey;
        Entry<K, V> mNext;
        Entry<K, V> mPrevious;

        @NonNull
        final V mValue;

        Entry(@NonNull K r3, @NonNull V r4) {
            this.mKey = r3;
            this.mValue = r4;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Entry) == true) goto L8;
            return false;
        L8:
            Entry r6 = (Entry) r5;
            if (this.mKey.equals(r6.mKey) == true) goto L11;
        L13:
            return false;
        L11:
            if (this.mValue.equals(r6.mValue) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public K getKey() {
            return this.mKey;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public V getValue() {
            return this.mValue;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.mKey.hashCode() ^ this.mValue.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V r3) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.mKey + "=" + this.mValue;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public class IteratorWithAdditions extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {
        private boolean mBeforeStart;
        private Entry<K, V> mCurrent;
        final /* synthetic */ SafeIterableMap this$0;

        IteratorWithAdditions(SafeIterableMap r3) {
            this.this$0 = r3;
            this.mBeforeStart = true;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.mBeforeStart == true) goto L5;
            Entry<K, V> r3 = this.mCurrent;
            if (r3 != null) goto L11;
        L13:
            return false;
        L11:
            if (r3.mNext == null) goto L13;
            return true;
        L5:
            if (this.this$0.mStart == null) goto L7;
            return true;
        L7:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        void supportRemove(@NonNull Entry<K, V> r3) {
            Entry<K, V> r4 = this.mCurrent;
            if (r3 != r4) goto L10;
            Entry<K, V> r5 = r4.mPrevious;
            this.mCurrent = r5;
            if (r5 != null) goto L7;
            boolean r6 = true;
        L8:
            this.mBeforeStart = r6;
            return;
        L7:
            r6 = false;
            goto L8
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (this.mBeforeStart == false) goto L5;
            this.mBeforeStart = false;
            this.mCurrent = this.this$0.mStart;
        L11:
            return this.mCurrent;
        L5:
            Entry<K, V> r3 = this.mCurrent;
            if (r3 == null) goto L8;
            Entry<K, V> r4 = r3.mNext;
        L9:
            this.mCurrent = r4;
            goto L11
        L8:
            r4 = null;
            goto L9
        }
    }

    private static abstract class ListIterator<K, V> extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {
        Entry<K, V> mExpectedEnd;
        Entry<K, V> mNext;

        ListIterator(Entry<K, V> r3, Entry<K, V> r4) {
            this.mExpectedEnd = r4;
            this.mNext = r3;
        }

        private Entry<K, V> nextNode() {
            Entry<K, V> r3 = this.mNext;
            Entry<K, V> r4 = this.mExpectedEnd;
            if (r3 == r4) goto L8;
            if (r4 != null) goto L7;
            return null;
        L7:
            return forward(r3);
        L8:
            return null;
        }

        abstract Entry<K, V> backward(Entry<K, V> r3);

        abstract Entry<K, V> forward(Entry<K, V> r3);

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.mNext == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        public void supportRemove(@NonNull Entry<K, V> r3) {
            if (this.mExpectedEnd == r3) goto L5;
        L7:
            Entry<K, V> r4 = this.mExpectedEnd;
            if (r4 != r3) goto L11;
            this.mExpectedEnd = backward(r4);
        L11:
            if (this.mNext != r3) goto L14;
            this.mNext = nextNode();
            return;
        L14:
            return;
        L5:
            if (r3 != this.mNext) goto L7;
            this.mNext = null;
            this.mExpectedEnd = null;
            goto L7
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            Entry<K, V> r3 = this.mNext;
            this.mNext = nextNode();
            return r3;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static abstract class SupportRemove<K, V> {
        public SupportRemove() {
        }

        abstract void supportRemove(@NonNull Entry<K, V> r3);
    }

    public SafeIterableMap() {
        this.mIterators = new WeakHashMap();
        this.mSize = 0;
    }

    @NonNull
    public Iterator<Map.Entry<K, V>> descendingIterator() {
        DescendingIterator r3 = new DescendingIterator(this.mEnd, this.mStart);
        this.mIterators.put(r3, Boolean.FALSE);
        return r3;
    }

    @Nullable
    public Map.Entry<K, V> eldest() {
        return this.mStart;
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof SafeIterableMap) == true) goto L8;
        return false;
    L8:
        SafeIterableMap r7 = (SafeIterableMap) r6;
        if (size() == r7.size()) goto L11;
        return false;
    L11:
        Iterator<Map.Entry<K, V>> r3 = iterator();
        Iterator<Map.Entry<K, V>> r8 = r7.iterator();
    L13:
        if (r3.hasNext() == false) goto L24;
        if (r8.hasNext() == false) goto L24;
        Map.Entry<K, V> r4 = r3.next();
        Map.Entry<K, V> r5 = r8.next();
        if (r4 != null) goto L19;
        if (r5 == null) goto L19;
    L22:
        return false;
    L19:
        if (r4 == null) goto L13;
        if (r4.equals(r5) == true) goto L13;
    L24:
        if (r3.hasNext() == false) goto L26;
    L28:
        return false;
    L26:
        if (r8.hasNext() == true) goto L28;
        return true;
    }

    @Nullable
    protected Entry<K, V> get(K r3) {
        Entry<K, V> r4 = this.mStart;
    L3:
        if (r4 == null) goto L8;
        if (r4.mKey.equals(r3) == true) goto L8;
        r4 = r4.mNext;
    L8:
        return r4;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> r3 = iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + r3.next().hashCode();
        goto L4
    L6:
        return r4;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        AscendingIterator r3 = new AscendingIterator(this.mStart, this.mEnd);
        this.mIterators.put(r3, Boolean.FALSE);
        return r3;
    }

    @NonNull
    public SafeIterableMap<K, V>.IteratorWithAdditions iteratorWithAdditions() {
        SafeIterableMap<K, V>.IteratorWithAdditions r3 = new IteratorWithAdditions(this);
        this.mIterators.put(r3, Boolean.FALSE);
        return r3;
    }

    @Nullable
    public Map.Entry<K, V> newest() {
        return this.mEnd;
    }

    Entry<K, V> put(@NonNull K r3, @NonNull V r4) {
        Entry<K, V> r5 = new Entry(r3, r4);
        this.mSize++;
        Entry<K, V> r6 = this.mEnd;
        if (r6 != null) goto L6;
        this.mStart = r5;
        this.mEnd = r5;
        return r5;
    L6:
        r6.mNext = r5;
        r5.mPrevious = r6;
        this.mEnd = r5;
        return r5;
    }

    public V putIfAbsent(@NonNull K r3, @NonNull V r4) {
        Entry<K, V> r5 = get(r3);
        if (r5 != null) goto L5;
        put(r3, r4);
        return null;
    L5:
        return r5.mValue;
    }

    public V remove(@NonNull K r4) {
        Entry<K, V> r5 = get(r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        this.mSize--;
        if (this.mIterators.isEmpty() == true) goto L11;
        Iterator<SupportRemove<K, V>> r3 = this.mIterators.keySet().iterator();
    L9:
        if (r3.hasNext() == false) goto L11;
        r3.next().supportRemove(r5);
    L11:
        Entry<K, V> r6 = r5.mPrevious;
        if (r6 == null) goto L14;
        r6.mNext = r5.mNext;
    L15:
        Entry<K, V> r7 = r5.mNext;
        if (r7 == null) goto L18;
        r7.mPrevious = r6;
    L19:
        r5.mNext = null;
        r5.mPrevious = null;
        return r5.mValue;
    L18:
        this.mEnd = r6;
        goto L19
    L14:
        this.mStart = r5.mNext;
        goto L15
    }

    public int size() {
        return this.mSize;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("[");
        Iterator<Map.Entry<K, V>> r4 = iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        r3.append(r4.next().toString());
        if (r4.hasNext() == false) goto L4;
        r3.append(", ");
        goto L4
    L8:
        r3.append("]");
        return r3.toString();
    }
}
