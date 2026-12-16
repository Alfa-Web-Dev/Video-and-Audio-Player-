package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.internal.ContainerHelpersKt;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {

    @Nullable
    ArrayMap<K, V>.EntrySet mEntrySet;

    @Nullable
    ArrayMap<K, V>.KeySet mKeySet;

    @Nullable
    ArrayMap<K, V>.ValueCollection mValues;

    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ ArrayMap this$0;

        EntrySet(ArrayMap r3) {
            this.this$0 = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NonNull
        public Iterator<Map.Entry<K, V>> iterator() {
            return new MapIterator(this.this$0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }
    }

    final class KeyIterator extends IndexBasedArrayIterator<K> {
        final /* synthetic */ ArrayMap this$0;

        KeyIterator(ArrayMap r3) {
            this.this$0 = r3;
            super(r3.size());
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        protected K elementAt(int r3) {
            return this.this$0.keyAt(r3);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        protected void removeAt(int r3) {
            this.this$0.removeAt(r3);
        }
    }

    final class KeySet implements Set<K> {
        final /* synthetic */ ArrayMap this$0;

        KeySet(ArrayMap r3) {
            this.this$0 = r3;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(@NonNull Collection<? extends K> r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object r3) {
            return this.this$0.containsKey(r3);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(@NonNull Collection<?> r3) {
            return this.this$0.containsAll(r3);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object r3) {
            return ArrayMap.equalsSetHelper(this, r3);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int r3 = this.this$0.size() - 1;
            int r4 = 0;
        L3:
            if (r3 < 0) goto L9;
            K r5 = this.this$0.keyAt(r3);
            if (r5 != null) goto L7;
            int r6 = 0;
        L8:
            r4 = r4 + r6;
            r3 = r3 - 1;
            goto L3
        L7:
            r6 = r5.hashCode();
            goto L8
        L9:
            return r4;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return this.this$0.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @NonNull
        public Iterator<K> iterator() {
            return new KeyIterator(this.this$0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object r3) {
            int r4 = this.this$0.indexOfKey(r3);
            if (r4 < 0) goto L6;
            this.this$0.removeAt(r4);
            return true;
        L6:
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(@NonNull Collection<?> r3) {
            return this.this$0.removeAll(r3);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(@NonNull Collection<?> r3) {
            return this.this$0.retainAll(r3);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.Set, java.util.Collection
        @NonNull
        public Object[] toArray() {
            int r3 = this.this$0.size();
            Object[] r4 = new Object[r3];
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            r4[r5] = this.this$0.keyAt(r5);
            r5 = r5 + 1;
            goto L3
        L5:
            return r4;
        }

        @Override // java.util.Set, java.util.Collection
        @NonNull
        public <T> T[] toArray(@NonNull T[] r4) {
            int r3 = size();
            if (r4.length >= r3) goto L5;
            r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), r3));
        L5:
            int r5 = 0;
        L6:
            if (r5 >= r3) goto L9;
            T[] r6 = r4;
            r6[r5] = this.this$0.keyAt(r5);
            r5 = r5 + 1;
            goto L6
        L9:
            if (r4.length <= r3) goto L11;
            r4[r3] = null;
        L11:
            return r4;
        }
    }

    final class MapIterator implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {
        int mEnd;
        boolean mEntryValid;
        int mIndex;
        final /* synthetic */ ArrayMap this$0;

        MapIterator(ArrayMap r3) {
            this.this$0 = r3;
            this.mEnd = r3.size() - 1;
            this.mIndex = -1;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r5) {
            if (this.mEntryValid == false) goto L15;
            if ((r5 instanceof Map.Entry) == true) goto L7;
            return false;
        L7:
            Map.Entry r6 = (Map.Entry) r5;
            if (ContainerHelpersKt.equal(r6.getKey(), this.this$0.keyAt(this.mIndex)) == true) goto L10;
        L13:
            return false;
        L10:
            if (ContainerHelpersKt.equal(r6.getValue(), this.this$0.valueAt(this.mIndex)) == false) goto L13;
            return true;
        L15:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.mEntryValid == false) goto L7;
            return this.this$0.keyAt(this.mIndex);
        L7:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.mEntryValid == false) goto L7;
            return this.this$0.valueAt(this.mIndex);
        L7:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.mIndex >= this.mEnd) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.mEntryValid == false) goto L14;
            K r3 = this.this$0.keyAt(this.mIndex);
            V r4 = this.this$0.valueAt(this.mIndex);
            int r5 = 0;
            if (r3 != null) goto L7;
            int r6 = 0;
        L8:
            if (r4 == null) goto L12;
            r5 = r4.hashCode();
        L12:
            return r6 ^ r5;
        L7:
            r6 = r3.hashCode();
            goto L8
        L14:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.mEntryValid == false) goto L7;
            this.this$0.removeAt(this.mIndex);
            this.mIndex--;
            this.mEnd--;
            this.mEntryValid = false;
            return;
        L7:
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public V setValue(V r3) {
            if (this.mEntryValid == false) goto L7;
            return this.this$0.setValueAt(this.mIndex, r3);
        L7:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (hasNext() == false) goto L7;
            this.mIndex++;
            this.mEntryValid = true;
            return this;
        L7:
            throw new NoSuchElementException();
        }
    }

    final class ValueCollection implements Collection<V> {
        final /* synthetic */ ArrayMap this$0;

        ValueCollection(ArrayMap r3) {
            this.this$0 = r3;
        }

        @Override // java.util.Collection
        public boolean add(V r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(@NonNull Collection<? extends V> r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object r3) {
            if (this.this$0.__restricted$indexOfValue(r3) < 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> r3) {
            Iterator<?> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L9;
            if (contains(r4.next()) == true) goto L4;
            return false;
        L9:
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.this$0.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        @NonNull
        public Iterator<V> iterator() {
            return new ValueIterator(this.this$0);
        }

        @Override // java.util.Collection
        public boolean remove(Object r3) {
            int r4 = this.this$0.__restricted$indexOfValue(r3);
            if (r4 < 0) goto L6;
            this.this$0.removeAt(r4);
            return true;
        L6:
            return false;
        }

        @Override // java.util.Collection
        public boolean removeAll(@NonNull Collection<?> r6) {
            int r3 = this.this$0.size();
            int r4 = 0;
            boolean r5 = false;
        L3:
            if (r4 >= r3) goto L8;
            if (r6.contains(this.this$0.valueAt(r4)) == false) goto L7;
            this.this$0.removeAt(r4);
            r4 = r4 - 1;
            r3 = r3 - 1;
            r5 = true;
        L7:
            r4 = r4 + 1;
            goto L3
        L8:
            return r5;
        }

        @Override // java.util.Collection
        public boolean retainAll(@NonNull Collection<?> r6) {
            int r3 = this.this$0.size();
            int r4 = 0;
            boolean r5 = false;
        L3:
            if (r4 >= r3) goto L8;
            if (r6.contains(this.this$0.valueAt(r4)) == true) goto L7;
            this.this$0.removeAt(r4);
            r4 = r4 - 1;
            r3 = r3 - 1;
            r5 = true;
        L7:
            r4 = r4 + 1;
            goto L3
        L8:
            return r5;
        }

        @Override // java.util.Collection
        public int size() {
            return this.this$0.size();
        }

        @Override // java.util.Collection
        @NonNull
        public Object[] toArray() {
            int r3 = this.this$0.size();
            Object[] r4 = new Object[r3];
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            r4[r5] = this.this$0.valueAt(r5);
            r5 = r5 + 1;
            goto L3
        L5:
            return r4;
        }

        @Override // java.util.Collection
        @NonNull
        public <T> T[] toArray(@NonNull T[] r4) {
            int r3 = size();
            if (r4.length >= r3) goto L5;
            r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), r3));
        L5:
            int r5 = 0;
        L6:
            if (r5 >= r3) goto L9;
            T[] r6 = r4;
            r6[r5] = this.this$0.valueAt(r5);
            r5 = r5 + 1;
            goto L6
        L9:
            if (r4.length <= r3) goto L11;
            r4[r3] = null;
        L11:
            return r4;
        }
    }

    final class ValueIterator extends IndexBasedArrayIterator<V> {
        final /* synthetic */ ArrayMap this$0;

        ValueIterator(ArrayMap r3) {
            this.this$0 = r3;
            super(r3.size());
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        protected V elementAt(int r3) {
            return this.this$0.valueAt(r3);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        protected void removeAt(int r3) {
            this.this$0.removeAt(r3);
        }
    }

    public ArrayMap() {
    }

    static <T> boolean equalsSetHelper(Set<T> r4, Object r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L13;
        Set r6 = (Set) r5;
        if (r4.size() != r6.size()) goto L13;
        if (r4.containsAll(r6) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean containsAll(@NonNull Collection<?> r3) {
        Iterator<?> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (containsKey(r4.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public boolean containsKey(@Nullable Object r3) {
        return super.containsKey(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public boolean containsValue(@Nullable Object r3) {
        return super.containsValue(r3);
    }

    @Override // java.util.Map
    @NonNull
    public Set<Map.Entry<K, V>> entrySet() {
        ArrayMap<K, V>.EntrySet r3 = this.mEntrySet;
        if (r3 != null) goto L6;
        ArrayMap<K, V>.EntrySet r4 = new EntrySet(this);
        this.mEntrySet = r4;
        return r4;
    L6:
        return r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public V get(@Nullable Object r3) {
        return (V) super.get(r3);
    }

    @Override // java.util.Map
    @NonNull
    public Set<K> keySet() {
        ArrayMap<K, V>.KeySet r3 = this.mKeySet;
        if (r3 != null) goto L6;
        ArrayMap<K, V>.KeySet r4 = new KeySet(this);
        this.mKeySet = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.Map
    public void putAll(@NonNull Map<? extends K, ? extends V> r3) {
        ensureCapacity(size() + r3.size());
        Iterator<Map.Entry<? extends K, ? extends V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends V> r5 = r4.next();
        put(r5.getKey(), r5.getValue());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public V remove(@Nullable Object r3) {
        return (V) super.remove(r3);
    }

    public boolean removeAll(@NonNull Collection<?> r3) {
        int r4 = size();
        Iterator<?> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        remove(r5.next());
        goto L4
    L7:
        if (r4 == size()) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean retainAll(@NonNull Collection<?> r5) {
        int r3 = size();
        int r4 = size() - 1;
    L3:
        if (r4 < 0) goto L9;
        if (r5.contains(keyAt(r4)) == true) goto L7;
        removeAt(r4);
    L7:
        r4 = r4 - 1;
        goto L3
    L9:
        if (r3 == size()) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // java.util.Map
    @NonNull
    public Collection<V> values() {
        ArrayMap<K, V>.ValueCollection r3 = this.mValues;
        if (r3 != null) goto L6;
        ArrayMap<K, V>.ValueCollection r4 = new ValueCollection(this);
        this.mValues = r4;
        return r4;
    L6:
        return r3;
    }

    public ArrayMap(int r3) {
        super(r3);
    }

    public ArrayMap(@Nullable SimpleArrayMap r3) {
        super(r3);
    }
}
