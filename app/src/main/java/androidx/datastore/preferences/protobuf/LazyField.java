package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LazyField extends LazyFieldLite {
    private final MessageLite defaultInstance;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.LazyField$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class LazyEntry<K> implements Map.Entry<K, Object> {
        private Map.Entry<K, LazyField> entry;

        /* synthetic */ LazyEntry(Map.Entry r3, AnonymousClass1 r4) {
            this(r3);
        }

        public LazyField getField() {
            return this.entry.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.entry.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField r3 = this.entry.getValue();
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r3) {
            if ((r3 instanceof MessageLite) == false) goto L7;
            return this.entry.getValue().setValue((MessageLite) r3);
        L7:
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private LazyEntry(Map.Entry<K, LazyField> r3) {
            this.entry = r3;
        }
    }

    static class LazyIterator<K> implements Iterator<Map.Entry<K, Object>> {
        private Iterator<Map.Entry<K, Object>> iterator;

        public LazyIterator(Iterator<Map.Entry<K, Object>> r3) {
            this.iterator = r3;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> r3 = this.iterator.next();
            if ((r3.getValue() instanceof LazyField) == true) goto L5;
            return r3;
        L5:
            return new LazyEntry(r3, null);
        }
    }

    public LazyField(MessageLite r3, ExtensionRegistryLite r4, ByteString r5) {
        super(r4, r5);
        this.defaultInstance = r3;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyFieldLite
    public boolean containsDefaultInstance() {
        if (super.containsDefaultInstance() == false) goto L5;
        return true;
    L5:
        if (this.value == this.defaultInstance) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyFieldLite
    public boolean equals(Object r3) {
        return getValue().equals(r3);
    }

    public MessageLite getValue() {
        return getValue(this.defaultInstance);
    }

    @Override // androidx.datastore.preferences.protobuf.LazyFieldLite
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
