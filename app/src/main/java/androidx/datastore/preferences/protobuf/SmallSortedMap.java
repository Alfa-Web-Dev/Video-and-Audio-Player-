package androidx.datastore.preferences.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private List<SmallSortedMap<K, V>.Entry> entryList;
    private boolean isImmutable;
    private volatile SmallSortedMap<K, V>.DescendingEntrySet lazyDescendingEntrySet;
    private volatile SmallSortedMap<K, V>.EntrySet lazyEntrySet;
    private Map<K, V> overflowEntries;
    private Map<K, V> overflowEntriesDescending;

    private class DescendingEntryIterator implements Iterator<Map.Entry<K, V>> {
        private Iterator<Map.Entry<K, V>> lazyOverflowIterator;
        private int pos;
        final /* synthetic */ SmallSortedMap this$0;

        private DescendingEntryIterator(SmallSortedMap r3) {
            this.this$0 = r3;
            this.pos = SmallSortedMap.access$600(r3).size();
        }

        private Iterator<Map.Entry<K, V>> getOverflowIterator() {
            if (this.lazyOverflowIterator != null) goto L6;
            this.lazyOverflowIterator = SmallSortedMap.access$900(this.this$0).entrySet().iterator();
        L6:
            return this.lazyOverflowIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int r3 = this.pos;
            if (r3 <= 0) goto L7;
            if (r3 > SmallSortedMap.access$600(this.this$0).size()) goto L7;
            return true;
        L7:
            if (getOverflowIterator().hasNext() == true) goto L12;
            return false;
        L12:
            return true;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (getOverflowIterator().hasNext() == true) goto L5;
            List r3 = SmallSortedMap.access$600(this.this$0);
            int r4 = this.pos - 1;
            this.pos = r4;
            return (Map.Entry) r3.get(r4);
        L5:
            return getOverflowIterator().next();
        }

        /* synthetic */ DescendingEntryIterator(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class DescendingEntrySet extends SmallSortedMap<K, V>.EntrySet {
        final /* synthetic */ SmallSortedMap this$0;

        private DescendingEntrySet(SmallSortedMap r3) {
            this.this$0 = r3;
            super(r3, null);
        }

        @Override // androidx.datastore.preferences.protobuf.SmallSortedMap.EntrySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new DescendingEntryIterator(this.this$0, null);
        }

        /* synthetic */ DescendingEntrySet(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class Entry implements Map.Entry<K, V>, Comparable<SmallSortedMap<K, V>.Entry> {
        private final K key;
        final /* synthetic */ SmallSortedMap this$0;
        private V value;

        Entry(SmallSortedMap r3, Map.Entry<K, V> r4) {
            this(r3, r4.getKey(), r4.getValue());
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return compareTo((Entry) r3);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Map.Entry) == true) goto L8;
            return false;
        L8:
            Map.Entry r6 = (Map.Entry) r5;
            if (equals(this.key, r6.getKey()) == true) goto L11;
        L13:
            return false;
        L11:
            if (equals(this.value, r6.getValue()) == false) goto L13;
            return true;
        }

        @Override // java.util.Map.Entry
        public /* bridge */ /* synthetic */ Object getKey() {
            return getKey();
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K r3 = this.key;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            V r6 = this.value;
            if (r6 == null) goto L11;
            r4 = r6.hashCode();
        L11:
            return r5 ^ r4;
        L5:
            r5 = r3.hashCode();
            goto L6
        }

        @Override // java.util.Map.Entry
        public V setValue(V r3) {
            SmallSortedMap.access$300(this.this$0);
            V r4 = this.value;
            this.value = r3;
            return r4;
        }

        public String toString() {
            return this.key + "=" + this.value;
        }

        Entry(SmallSortedMap r3, K r4, V r5) {
            this.this$0 = r3;
            this.key = r4;
            this.value = r5;
        }

        public int compareTo(SmallSortedMap<K, V>.Entry r3) {
            return getKey().compareTo(r3.getKey());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        private boolean equals(Object r3, Object r4) {
            if (r3 != null) goto L9;
            if (r4 != null) goto L6;
            return true;
        L6:
            return false;
        L9:
            return r3.equals(r4);
        }
    }

    private class EntryIterator implements Iterator<Map.Entry<K, V>> {
        private Iterator<Map.Entry<K, V>> lazyOverflowIterator;
        private boolean nextCalledBeforeRemove;
        private int pos;
        final /* synthetic */ SmallSortedMap this$0;

        private EntryIterator(SmallSortedMap r3) {
            this.this$0 = r3;
            this.pos = -1;
        }

        private Iterator<Map.Entry<K, V>> getOverflowIterator() {
            if (this.lazyOverflowIterator != null) goto L6;
            this.lazyOverflowIterator = SmallSortedMap.access$700(this.this$0).entrySet().iterator();
        L6:
            return this.lazyOverflowIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if ((this.pos + 1) >= SmallSortedMap.access$600(this.this$0).size()) goto L5;
        L11:
            return true;
        L5:
            if (SmallSortedMap.access$700(this.this$0).isEmpty() == false) goto L7;
            return false;
        L7:
            if (getOverflowIterator().hasNext() == true) goto L11;
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.nextCalledBeforeRemove == false) goto L11;
            this.nextCalledBeforeRemove = false;
            SmallSortedMap.access$300(this.this$0);
            if (this.pos >= SmallSortedMap.access$600(this.this$0).size()) goto L8;
            SmallSortedMap r3 = this.this$0;
            int r4 = this.pos;
            this.pos = r4 - 1;
            SmallSortedMap.access$800(r3, r4);
            return;
        L8:
            getOverflowIterator().remove();
            return;
        L11:
            throw new IllegalStateException("remove() was called before next()");
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            this.nextCalledBeforeRemove = true;
            int r3 = this.pos + 1;
            this.pos = r3;
            if (r3 >= SmallSortedMap.access$600(this.this$0).size()) goto L7;
            return (Map.Entry) SmallSortedMap.access$600(this.this$0).get(this.pos);
        L7:
            return getOverflowIterator().next();
        }

        /* synthetic */ EntryIterator(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    private class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        final /* synthetic */ SmallSortedMap this$0;

        private EntrySet(SmallSortedMap r3) {
            this.this$0 = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public /* bridge */ /* synthetic */ boolean add(Object r3) {
            return add((Map.Entry) r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.this$0.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            Object r5 = this.this$0.get(r4.getKey());
            Object r6 = r4.getValue();
            if (r5 == r6) goto L10;
            if (r5 != null) goto L6;
            return false;
        L6:
            if (r5.equals(r6) == true) goto L13;
            return false;
        L13:
            return true;
        L10:
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator(this.this$0, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            Map.Entry r4 = (Map.Entry) r3;
            if (contains(r4) == false) goto L6;
            this.this$0.remove(r4.getKey());
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.size();
        }

        /* synthetic */ EntrySet(SmallSortedMap r3, AnonymousClass1 r4) {
            this(r3);
        }

        public boolean add(Map.Entry<K, V> r3) {
            if (contains(r3) == true) goto L6;
            this.this$0.put(r3.getKey(), r3.getValue());
            return true;
        L6:
            return false;
        }
    }

    /* synthetic */ SmallSortedMap(AnonymousClass1 r3) {
        this();
    }

    static /* synthetic */ void access$300(SmallSortedMap r3) {
        r3.checkMutable();
    }

    static /* synthetic */ List access$600(SmallSortedMap r3) {
        return r3.entryList;
    }

    static /* synthetic */ Map access$700(SmallSortedMap r3) {
        return r3.overflowEntries;
    }

    static /* synthetic */ Object access$800(SmallSortedMap r3, int r4) {
        return r3.removeArrayEntryAt(r4);
    }

    static /* synthetic */ Map access$900(SmallSortedMap r3) {
        return r3.overflowEntriesDescending;
    }

    private int binarySearchInArray(K r5) {
        int r3 = this.entryList.size();
        int r4 = r3 - 1;
        if (r4 < 0) goto L11;
        int r6 = r5.compareTo(this.entryList.get(r4).getKey());
        if (r6 <= 0) goto L9;
        int r7 = r3 + 1;
    L8:
        return -r7;
    L9:
        if (r6 != 0) goto L11;
        return r4;
    L11:
        int r8 = 0;
    L12:
        if (r8 > r4) goto L19;
        int r9 = (r8 + r4) / 2;
        int r10 = r5.compareTo(this.entryList.get(r9).getKey());
        if (r10 < 0) goto L15;
        if (r10 <= 0) goto L18;
        r8 = r9 + 1;
        goto L12
    L18:
        return r9;
    L15:
        r4 = r9 - 1;
        goto L12
    L19:
        r7 = r8 + 1;
        goto L8
    }

    private void checkMutable() {
        if (this.isImmutable == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private void ensureEntryArrayMutable() {
        checkMutable();
        if (this.entryList.isEmpty() == true) goto L5;
        return;
    L5:
        if ((this.entryList instanceof ArrayList) == true) goto L9;
        this.entryList = new ArrayList(16);
        return;
    }

    private SortedMap<K, V> getOverflowEntriesMutable() {
        checkMutable();
        if (this.overflowEntries.isEmpty() == false) goto L8;
        if ((this.overflowEntries instanceof TreeMap) == true) goto L8;
        TreeMap r3 = new TreeMap();
        this.overflowEntries = r3;
        this.overflowEntriesDescending = r3.descendingMap();
    L8:
        return (SortedMap) this.overflowEntries;
    }

    static <FieldDescriptorType extends FieldSet.FieldDescriptorLite<FieldDescriptorType>> SmallSortedMap<FieldDescriptorType, Object> newFieldMap() {
        return (SmallSortedMap<FieldDescriptorType, Object>) new AnonymousClass1();
    }

    static <K extends Comparable<K>, V> SmallSortedMap<K, V> newInstanceForTest() {
        return new SmallSortedMap();
    }

    private V removeArrayEntryAt(int r5) {
        checkMutable();
        V r6 = this.entryList.remove(r5).getValue();
        if (this.overflowEntries.isEmpty() == true) goto L5;
        Iterator<Map.Entry<K, V>> r3 = getOverflowEntriesMutable().entrySet().iterator();
        this.entryList.add(new Entry(this, r3.next()));
        r3.remove();
    L5:
        return r6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        checkMutable();
        if (this.entryList.isEmpty() == true) goto L6;
        this.entryList.clear();
    L6:
        if (this.overflowEntries.isEmpty() == true) goto L9;
        this.overflowEntries.clear();
        return;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r3) {
        Comparable r4 = (Comparable) r3;
        if (binarySearchInArray(r4) < 0) goto L5;
        return true;
    L5:
        if (this.overflowEntries.containsKey(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    Set<Map.Entry<K, V>> descendingEntrySet() {
        if (this.lazyDescendingEntrySet != null) goto L6;
        this.lazyDescendingEntrySet = new DescendingEntrySet(this, null);
    L6:
        return this.lazyDescendingEntrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.lazyEntrySet != null) goto L6;
        this.lazyEntrySet = new EntrySet(this, null);
    L6:
        return this.lazyEntrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof SmallSortedMap) == false) goto L8;
        SmallSortedMap r9 = (SmallSortedMap) r8;
        int r3 = size();
        if (r3 == r9.size()) goto L12;
        return false;
    L12:
        int r4 = getNumArrayEntries();
        if (r4 != r9.getNumArrayEntries()) goto L15;
        int r5 = 0;
    L17:
        if (r5 >= r4) goto L22;
        if (getArrayEntryAt(r5).equals(r9.getArrayEntryAt(r5)) == false) goto L20;
        r5 = r5 + 1;
        goto L17
    L20:
        return false;
    L22:
        if (r4 != r3) goto L24;
        return true;
    L24:
        return this.overflowEntries.equals(r9.overflowEntries);
    L15:
        return entrySet().equals(r9.entrySet());
    L8:
        return super.equals(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object r3) {
        Comparable r4 = (Comparable) r3;
        int r5 = binarySearchInArray(r4);
        if (r5 < 0) goto L7;
        return this.entryList.get(r5).getValue();
    L7:
        return this.overflowEntries.get(r4);
    }

    public Map.Entry<K, V> getArrayEntryAt(int r3) {
        return this.entryList.get(r3);
    }

    public int getNumArrayEntries() {
        return this.entryList.size();
    }

    public int getNumOverflowEntries() {
        return this.overflowEntries.size();
    }

    public Iterable<Map.Entry<K, V>> getOverflowEntries() {
        if (this.overflowEntries.isEmpty() == false) goto L7;
        return Collections.EMPTY_SET;
    L7:
        return this.overflowEntries.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int r3 = getNumArrayEntries();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L6;
        r5 = r5 + this.entryList.get(r4).hashCode();
        r4 = r4 + 1;
        goto L3
    L6:
        if (getNumOverflowEntries() > 0) goto L8;
        return r5;
    L8:
        return r5 + this.overflowEntries.hashCode();
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public void makeImmutable() {
        if (this.isImmutable == false) goto L5;
        return;
    L5:
        if (this.overflowEntries.isEmpty() == false) goto L7;
        Map<K, V> r3 = Collections.EMPTY_MAP;
    L8:
        this.overflowEntries = r3;
        if (this.overflowEntriesDescending.isEmpty() == false) goto L11;
        Map<K, V> r4 = Collections.EMPTY_MAP;
    L12:
        this.overflowEntriesDescending = r4;
        this.isImmutable = true;
        return;
    L11:
        r4 = Collections.unmodifiableMap(this.overflowEntriesDescending);
        goto L12
    L7:
        r3 = Collections.unmodifiableMap(this.overflowEntries);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object r3, Object r4) {
        return put((Comparable) r3, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object r3) {
        checkMutable();
        Comparable r4 = (Comparable) r3;
        int r5 = binarySearchInArray(r4);
        if (r5 < 0) goto L7;
        return removeArrayEntryAt(r5);
    L7:
        if (this.overflowEntries.isEmpty() == false) goto L11;
        return null;
    L11:
        return this.overflowEntries.remove(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.entryList.size() + this.overflowEntries.size();
    }

    private SmallSortedMap() {
        this.entryList = Collections.EMPTY_LIST;
        Map<K, V> r3 = Collections.EMPTY_MAP;
        this.overflowEntries = r3;
        this.overflowEntriesDescending = r3;
    }

    public V put(K r5, V r6) {
        checkMutable();
        int r3 = binarySearchInArray(r5);
        if (r3 >= 0) goto L5;
        ensureEntryArrayMutable();
        int r4 = -(r3 + 1);
        if (r4 < 16) goto L11;
        return getOverflowEntriesMutable().put(r5, r6);
    L11:
        if (this.entryList.size() != 16) goto L13;
        SmallSortedMap<K, V>.Entry r7 = this.entryList.remove(15);
        getOverflowEntriesMutable().put(r7.getKey(), r7.getValue());
    L13:
        this.entryList.add(r4, new Entry(this, r5, r6));
        return null;
    L5:
        return this.entryList.get(r3).setValue(r6);
    }
}
