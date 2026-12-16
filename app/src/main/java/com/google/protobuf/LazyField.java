package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class LazyField extends LazyFieldLite {
    private final MessageLite defaultInstance;

    /* JADX INFO: renamed from: com.google.protobuf.LazyField$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class LazyEntry<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry f45299a;

        /* synthetic */ LazyEntry(Map.Entry r3, AnonymousClass1 r4) {
            this(r3);
        }

        public LazyField a() {
            return (LazyField) this.f45299a.getValue();
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f45299a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField r3 = (LazyField) this.f45299a.getValue();
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r3) {
            if ((r3 instanceof MessageLite) == false) goto L7;
            return ((LazyField) this.f45299a.getValue()).setValue((MessageLite) r3);
        L7:
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private LazyEntry(Map.Entry r3) {
            this.f45299a = r3;
        }
    }

    static class LazyIterator<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator f45300a;

        public LazyIterator(Iterator r3) {
            this.f45300a = r3;
        }

        public Map.Entry b() {
            Map.Entry r3 = (Map.Entry) this.f45300a.next();
            if ((r3.getValue() instanceof LazyField) == true) goto L5;
            return r3;
        L5:
            return new LazyEntry(r3, null);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45300a.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f45300a.remove();
        }
    }

    public LazyField(MessageLite r3, ExtensionRegistryLite r4, ByteString r5) {
        super(r4, r5);
        this.defaultInstance = r3;
    }

    @Override // com.google.protobuf.LazyFieldLite
    public boolean containsDefaultInstance() {
        if (super.containsDefaultInstance() == false) goto L5;
        return true;
    L5:
        if (this.value == this.defaultInstance) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.google.protobuf.LazyFieldLite
    public boolean equals(Object r3) {
        return getValue().equals(r3);
    }

    public MessageLite getValue() {
        return getValue(this.defaultInstance);
    }

    @Override // com.google.protobuf.LazyFieldLite
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
