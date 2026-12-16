package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class LazyField extends LazyFieldLite {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MessageLite f89455e;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.LazyField$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class LazyEntry<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry f89456a;

        /* synthetic */ LazyEntry(Map.Entry r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f89456a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField r3 = (LazyField) this.f89456a.getValue();
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.e();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object r3) {
            if ((r3 instanceof MessageLite) == false) goto L7;
            return ((LazyField) this.f89456a.getValue()).d((MessageLite) r3);
        L7:
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private LazyEntry(Map.Entry r3) {
            this.f89456a = r3;
        }
    }

    static class LazyIterator<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator f89457a;

        public LazyIterator(Iterator r3) {
            this.f89457a = r3;
        }

        public Map.Entry b() {
            Map.Entry r3 = (Map.Entry) this.f89457a.next();
            if ((r3.getValue() instanceof LazyField) == true) goto L5;
            return r3;
        L5:
            return new LazyEntry(r3, null);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f89457a.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return b();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f89457a.remove();
        }
    }

    public MessageLite e() {
        return c(this.f89455e);
    }

    public boolean equals(Object r3) {
        return e().equals(r3);
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        return e().toString();
    }
}
