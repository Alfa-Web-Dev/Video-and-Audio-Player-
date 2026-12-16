package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class Internal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f40484a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f40485b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f40486c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteBuffer f40487d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CodedInputStream f40488e = null;

    public interface BooleanList extends ProtobufList<Boolean> {
        @Override // 
        BooleanList mutableCopyWithCapacity(int r3);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* bridge */ /* synthetic */ default ProtobufList mutableCopyWithCapacity(int r3) {
            return mutableCopyWithCapacity(r3);
        }
    }

    public interface DoubleList extends ProtobufList<Double> {
        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        DoubleList mutableCopyWithCapacity(int r3);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* bridge */ /* synthetic */ default ProtobufList mutableCopyWithCapacity(int r3) {
            return mutableCopyWithCapacity(r3);
        }
    }

    public interface EnumLite {
        int getNumber();
    }

    public interface EnumLiteMap<T extends EnumLite> {
        EnumLite findValueByNumber(int r3);
    }

    public interface EnumVerifier {
        boolean isInRange(int r3);
    }

    public interface FloatList extends ProtobufList<Float> {
        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        FloatList mutableCopyWithCapacity(int r3);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* bridge */ /* synthetic */ default ProtobufList mutableCopyWithCapacity(int r3) {
            return mutableCopyWithCapacity(r3);
        }
    }

    public interface IntList extends ProtobufList<Integer> {
        int getInt(int r3);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        IntList mutableCopyWithCapacity(int r3);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* bridge */ /* synthetic */ default ProtobufList mutableCopyWithCapacity(int r3) {
            return mutableCopyWithCapacity(r3);
        }
    }

    public static class IntListAdapter<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IntList f40489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final IntConverter f40490b;

        public interface IntConverter<T> {
            Object convert(int r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int r3) {
            return this.f40490b.convert(this.f40489a.getInt(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f40489a.size();
        }
    }

    public static class ListAdapter<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f40491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Converter f40492b;

        public interface Converter<F, T> {
            Object convert(Object r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int r3) {
            return this.f40492b.convert(this.f40491a.get(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f40491a.size();
        }
    }

    public interface LongList extends ProtobufList<Long> {
        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        LongList mutableCopyWithCapacity(int r3);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* bridge */ /* synthetic */ default ProtobufList mutableCopyWithCapacity(int r3) {
            return mutableCopyWithCapacity(r3);
        }
    }

    public static class MapAdapter<K, V, RealValue> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f40493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Converter f40494b;

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.Internal$MapAdapter$1, reason: invalid class name */
        class AnonymousClass1 implements Converter<Integer, EnumLite> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ EnumLiteMap f40495a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ EnumLite f40496b;

            public Integer a(EnumLite r3) {
                return Integer.valueOf(r3.getNumber());
            }

            public EnumLite b(Integer r3) {
                EnumLite r4 = this.f40495a.findValueByNumber(r3.intValue());
                if (r4 == null) goto L5;
                return r4;
            L5:
                return this.f40496b;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter
            public /* bridge */ /* synthetic */ Object doBackward(Object r3) {
                return a((EnumLite) r3);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter
            public /* bridge */ /* synthetic */ Object doForward(Object r3) {
                return b((Integer) r3);
            }
        }

        public interface Converter<A, B> {
            Object doBackward(Object r3);

            Object doForward(Object r3);
        }

        private class EntryAdapter implements Map.Entry<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Map.Entry f40497a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MapAdapter f40498b;

            public EntryAdapter(MapAdapter r3, Map.Entry r4) {
                this.f40498b = r3;
                this.f40497a = r4;
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object r4) {
                if (r4 != this) goto L6;
                return true;
            L6:
                if ((r4 instanceof Map.Entry) == true) goto L9;
                return false;
            L9:
                if (getKey().equals(((Map.Entry) r4).getKey()) == true) goto L11;
            L13:
                return false;
            L11:
                if (getValue().equals(getValue()) == false) goto L13;
                return true;
            }

            @Override // java.util.Map.Entry
            public Object getKey() {
                return this.f40497a.getKey();
            }

            @Override // java.util.Map.Entry
            public Object getValue() {
                return MapAdapter.a(this.f40498b).doForward(this.f40497a.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.f40497a.hashCode();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Map.Entry
            public Object setValue(Object r3) {
                Object r4 = this.f40497a.setValue(MapAdapter.a(this.f40498b).doBackward(r3));
                if (r4 != null) goto L7;
                return null;
            L7:
                return MapAdapter.a(this.f40498b).doForward(r4);
            }
        }

        private class IteratorAdapter implements Iterator<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator f40499a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MapAdapter f40500b;

            public IteratorAdapter(MapAdapter r3, Iterator r4) {
                this.f40500b = r3;
                this.f40499a = r4;
            }

            public Map.Entry b() {
                return new EntryAdapter(this.f40500b, (Map.Entry) this.f40499a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f40499a.hasNext();
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ Object next() {
                return b();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f40499a.remove();
            }
        }

        private class SetAdapter extends AbstractSet<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Set f40501a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MapAdapter f40502b;

            public SetAdapter(MapAdapter r3, Set r4) {
                this.f40502b = r3;
                this.f40501a = r4;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new IteratorAdapter(this.f40502b, this.f40501a.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f40501a.size();
            }
        }

        static /* bridge */ /* synthetic */ Converter a(MapAdapter r3) {
            return r3.f40494b;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new SetAdapter(this, this.f40493a.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object r3) {
            Object r4 = this.f40493a.get(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return this.f40494b.doForward(r4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object r3, Object r4) {
            Object r5 = this.f40493a.put(r3, this.f40494b.doBackward(r4));
            if (r5 != null) goto L7;
            return null;
        L7:
            return this.f40494b.doForward(r5);
        }
    }

    public interface ProtobufList<E> extends List<E>, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        ProtobufList mutableCopyWithCapacity(int r3);
    }

    static {
        f40484a = Charset.forName("UTF-8");
        f40485b = Charset.forName("ISO-8859-1");
        byte[] r3 = new byte[0];
        f40486c = r3;
        f40487d = ByteBuffer.wrap(r3);
        f40488e = CodedInputStream.l(r3);
    }

    static Object a(Object r3) {
        r3.getClass();
        return r3;
    }

    static Object b(Object r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }

    public static int c(boolean r3) {
        if (r3 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    public static int d(byte[] r3) {
        return e(r3, 0, r3.length);
    }

    static int e(byte[] r3, int r4, int r5) {
        int r6 = i(r5, r3, r4, r5);
        if (r6 != 0) goto L6;
        return 1;
    L6:
        return r6;
    }

    public static int f(long r3) {
        return (int) (r3 ^ (r3 >>> 32));
    }

    public static boolean g(byte[] r3) {
        return Utf8.t(r3);
    }

    static Object h(Object r3, Object r4) {
        return ((MessageLite) r3).toBuilder().p((MessageLite) r4).buildPartial();
    }

    static int i(int r3, byte[] r4, int r5, int r6) {
        int r7 = r5;
    L4:
        if (r7 >= (r5 + r6)) goto L6;
        r3 = (r3 * 31) + r4[r7];
        r7 = r7 + 1;
        goto L4
    L6:
        return r3;
    }

    public static byte[] j(String r3) {
        return r3.getBytes(f40484a);
    }

    public static String k(byte[] r3) {
        return new String(r3, f40484a);
    }
}
