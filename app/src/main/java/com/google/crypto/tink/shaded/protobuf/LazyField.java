package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class LazyField extends LazyFieldLite {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MessageLite f40545f;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.LazyField$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class LazyEntry<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry f40546a;

        /* synthetic */ LazyEntry(Map.Entry r3, t r4) {
            this(r3);
        }

        public LazyField a() {
            return (LazyField) this.f40546a.getValue();
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f40546a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField r3 = (LazyField) this.f40546a.getValue();
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.i();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r3) {
            if ((r3 instanceof MessageLite) == false) goto L7;
            return ((LazyField) this.f40546a.getValue()).g((MessageLite) r3);
        L7:
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private LazyEntry(Map.Entry r3) {
            this.f40546a = r3;
        }
    }

    static class LazyIterator<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator f40547a;

        public LazyIterator(Iterator r3) {
            this.f40547a = r3;
        }

        public Map.Entry b() {
            Map.Entry r3 = (Map.Entry) this.f40547a.next();
            if ((r3.getValue() instanceof LazyField) == true) goto L5;
            return r3;
        L5:
            return new LazyEntry(r3, null);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f40547a.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f40547a.remove();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyFieldLite
    public boolean equals(Object r3) {
        return i().equals(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyFieldLite
    public int hashCode() {
        return i().hashCode();
    }

    public MessageLite i() {
        return f(this.f40545f);
    }

    public String toString() {
        return i().toString();
    }
}
