package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Internal {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final byte[] EMPTY_BYTE_ARRAY = null;
    public static final ByteBuffer EMPTY_BYTE_BUFFER = null;
    public static final CodedInputStream EMPTY_CODED_INPUT_STREAM = null;
    static final Charset ISO_8859_1 = null;
    static final Charset US_ASCII = null;
    static final Charset UTF_8 = null;

    public interface BooleanList extends ProtobufList<Boolean> {
        void addBoolean(boolean r3);

        boolean getBoolean(int r3);

        @Override // 
        ProtobufList<Boolean> mutableCopyWithCapacity(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: avoid collision after fix types in other method */
        /* bridge */ /* synthetic */ default ProtobufList<Boolean> mutableCopyWithCapacity2(int r3) {
            return mutableCopyWithCapacity(r3);
        }

        @CanIgnoreReturnValue
        boolean setBoolean(int r3, boolean r4);
    }

    public interface DoubleList extends ProtobufList<Double> {
        void addDouble(double r3);

        double getDouble(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        ProtobufList<Double> mutableCopyWithCapacity(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: avoid collision after fix types in other method */
        /* bridge */ /* synthetic */ default ProtobufList<Double> mutableCopyWithCapacity2(int r3) {
            return mutableCopyWithCapacity(r3);
        }

        @CanIgnoreReturnValue
        double setDouble(int r3, double r4);
    }

    public interface EnumLite {
        int getNumber();
    }

    public interface EnumLiteMap<T extends EnumLite> {
        T findValueByNumber(int r3);
    }

    public interface EnumVerifier {
        boolean isInRange(int r3);
    }

    public interface FloatList extends ProtobufList<Float> {
        void addFloat(float r3);

        float getFloat(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        ProtobufList<Float> mutableCopyWithCapacity(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: avoid collision after fix types in other method */
        /* bridge */ /* synthetic */ default ProtobufList<Float> mutableCopyWithCapacity2(int r3) {
            return mutableCopyWithCapacity(r3);
        }

        @CanIgnoreReturnValue
        float setFloat(int r3, float r4);
    }

    public interface IntList extends ProtobufList<Integer> {
        void addInt(int r3);

        int getInt(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        ProtobufList<Integer> mutableCopyWithCapacity(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: avoid collision after fix types in other method */
        /* bridge */ /* synthetic */ default ProtobufList<Integer> mutableCopyWithCapacity2(int r3) {
            return mutableCopyWithCapacity(r3);
        }

        @CanIgnoreReturnValue
        int setInt(int r3, int r4);
    }

    public static class IntListAdapter<T> extends AbstractList<T> {
        private final IntConverter<T> converter;
        private final IntList fromList;

        public interface IntConverter<T> {
            T convert(int r3);
        }

        public IntListAdapter(IntList r3, IntConverter<T> r4) {
            this.fromList = r3;
            this.converter = r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int r3) {
            return this.converter.convert(this.fromList.getInt(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public static class ListAdapter<F, T> extends AbstractList<T> {
        private final Converter<F, T> converter;
        private final List<F> fromList;

        public interface Converter<F, T> {
            T convert(F r3);
        }

        public ListAdapter(List<F> r3, Converter<F, T> r4) {
            this.fromList = r3;
            this.converter = r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int r3) {
            return (T) this.converter.convert(this.fromList.get(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public interface LongList extends ProtobufList<Long> {
        void addLong(long r3);

        long getLong(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        ProtobufList<Long> mutableCopyWithCapacity(int r3);

        @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
        /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: avoid collision after fix types in other method */
        /* bridge */ /* synthetic */ default ProtobufList<Long> mutableCopyWithCapacity2(int r3) {
            return mutableCopyWithCapacity(r3);
        }

        @CanIgnoreReturnValue
        long setLong(int r3, long r4);
    }

    public static class MapAdapter<K, V, RealValue> extends AbstractMap<K, V> {
        private final Map<K, RealValue> realMap;
        private final Converter<RealValue, V> valueConverter;

        public interface Converter<A, B> {
            A doBackward(B r3);

            B doForward(A r3);
        }

        private class EntryAdapter implements Map.Entry<K, V> {
            private final Map.Entry<K, RealValue> realEntry;
            final /* synthetic */ MapAdapter this$0;

            public EntryAdapter(MapAdapter r3, Map.Entry<K, RealValue> r4) {
                this.this$0 = r3;
                this.realEntry = r4;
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
            public K getKey() {
                return this.realEntry.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) MapAdapter.access$000(this.this$0).doForward(this.realEntry.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.realEntry.hashCode();
            }

            @Override // java.util.Map.Entry
            public V setValue(V r3) {
                RealValue r4 = this.realEntry.setValue((RealValue) MapAdapter.access$000(this.this$0).doBackward(r3));
                if (r4 != null) goto L7;
                return null;
            L7:
                return (V) MapAdapter.access$000(this.this$0).doForward(r4);
            }
        }

        private class IteratorAdapter implements Iterator<Map.Entry<K, V>> {
            private final Iterator<Map.Entry<K, RealValue>> realIterator;
            final /* synthetic */ MapAdapter this$0;

            public IteratorAdapter(MapAdapter r3, Iterator<Map.Entry<K, RealValue>> r4) {
                this.this$0 = r3;
                this.realIterator = r4;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.realIterator.hasNext();
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ Object next() {
                return next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.realIterator.remove();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return new EntryAdapter(this.this$0, this.realIterator.next());
            }
        }

        private class SetAdapter extends AbstractSet<Map.Entry<K, V>> {
            private final Set<Map.Entry<K, RealValue>> realSet;
            final /* synthetic */ MapAdapter this$0;

            public SetAdapter(MapAdapter r3, Set<Map.Entry<K, RealValue>> r4) {
                this.this$0 = r3;
                this.realSet = r4;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new IteratorAdapter(this.this$0, this.realSet.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.realSet.size();
            }
        }

        public MapAdapter(Map<K, RealValue> r3, Converter<RealValue, V> r4) {
            this.realMap = r3;
            this.valueConverter = r4;
        }

        static /* synthetic */ Converter access$000(MapAdapter r3) {
            return r3.valueConverter;
        }

        public static <T extends EnumLite> Converter<Integer, T> newEnumConverter(final EnumLiteMap<T> r3, final T r4) {
            return (Converter<Integer, T>) new AnonymousClass1(r3, r4);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new SetAdapter(this, this.realMap.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object r3) {
            RealValue r4 = this.realMap.get(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return this.valueConverter.doForward(r4);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(K r3, V r4) {
            RealValue r5 = this.realMap.put(r3, this.valueConverter.doBackward(r4));
            if (r5 != null) goto L7;
            return null;
        L7:
            return this.valueConverter.doForward(r5);
        }
    }

    public interface ProtobufList<E> extends List<E>, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        ProtobufList<E> mutableCopyWithCapacity(int r3);
    }

    static {
        US_ASCII = Charset.forName("US-ASCII");
        UTF_8 = Charset.forName("UTF-8");
        ISO_8859_1 = Charset.forName("ISO-8859-1");
        byte[] r3 = new byte[0];
        EMPTY_BYTE_ARRAY = r3;
        EMPTY_BYTE_BUFFER = ByteBuffer.wrap(r3);
        EMPTY_CODED_INPUT_STREAM = CodedInputStream.newInstance(r3);
    }

    private Internal() {
    }

    public static byte[] byteArrayDefaultValue(String r3) {
        return r3.getBytes(ISO_8859_1);
    }

    public static ByteBuffer byteBufferDefaultValue(String r3) {
        return ByteBuffer.wrap(byteArrayDefaultValue(r3));
    }

    public static ByteString bytesDefaultValue(String r3) {
        return ByteString.copyFrom(r3.getBytes(ISO_8859_1));
    }

    static <T> T checkNotNull(T r3) {
        r3.getClass();
        return r3;
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer r3) {
        ByteBuffer r4 = r3.duplicate();
        r4.clear();
        ByteBuffer r5 = ByteBuffer.allocate(r4.capacity());
        r5.put(r4);
        r5.clear();
        return r5;
    }

    public static boolean equals(List<byte[]> r4, List<byte[]> r5) {
        if (r4.size() == r5.size()) goto L5;
        return false;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= r4.size()) goto L12;
        if (Arrays.equals(r4.get(r3), r5.get(r3)) == false) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public static boolean equalsByteBuffer(ByteBuffer r3, ByteBuffer r4) {
        if (r3.capacity() == r4.capacity()) goto L6;
        return false;
    L6:
        ByteBuffer r5 = r3.duplicate();
        Java8Compatibility.clear(r5);
        ByteBuffer r6 = r4.duplicate();
        Java8Compatibility.clear(r6);
        return r5.equals(r6);
    }

    public static <T extends MessageLite> T getDefaultInstance(Class<T> r4) {
        java.lang.reflect.Method r3 = r4.getMethod("getDefaultInstance", null);     // Catch: Exception -> L4
        return (T) r3.invoke(r3, null);
    L4:
        e = move-exception;
        throw new RuntimeException("Failed to get default instance for " + r4, e);
    }

    public static int hashBoolean(boolean r3) {
        if (r3 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    public static int hashCode(List<byte[]> r3) {
        Iterator<byte[]> r4 = r3.iterator();
        int r5 = 1;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = (r5 * 31) + hashCode(r4.next());
        goto L4
    L6:
        return r5;
    }

    public static int hashCodeByteBuffer(List<ByteBuffer> r3) {
        Iterator<ByteBuffer> r4 = r3.iterator();
        int r5 = 1;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = (r5 * 31) + hashCodeByteBuffer(r4.next());
        goto L4
    L6:
        return r5;
    }

    public static int hashEnum(EnumLite r3) {
        return r3.getNumber();
    }

    public static int hashEnumList(List<? extends EnumLite> r3) {
        Iterator<? extends EnumLite> r4 = r3.iterator();
        int r5 = 1;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = (r5 * 31) + hashEnum(r4.next());
        goto L4
    L6:
        return r5;
    }

    public static int hashLong(long r3) {
        return (int) (r3 ^ (r3 >>> 32));
    }

    public static boolean isValidUtf8(ByteString r3) {
        return r3.isValidUtf8();
    }

    static Object mergeMessage(Object r3, Object r4) {
        return ((MessageLite) r3).toBuilder().mergeFrom((MessageLite) r4).buildPartial();
    }

    static int partialHash(int r3, byte[] r4, int r5, int r6) {
        int r7 = r5;
    L4:
        if (r7 >= (r5 + r6)) goto L6;
        r3 = (r3 * 31) + r4[r7];
        r7 = r7 + 1;
        goto L4
    L6:
        return r3;
    }

    public static String stringDefaultValue(String r3) {
        return new String(r3.getBytes(ISO_8859_1), UTF_8);
    }

    public static byte[] toByteArray(String r3) {
        return r3.getBytes(UTF_8);
    }

    public static String toStringUtf8(byte[] r3) {
        return new String(r3, UTF_8);
    }

    static <T> T checkNotNull(T r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }

    public static boolean isValidUtf8(byte[] r3) {
        return Utf8.isValidUtf8(r3);
    }

    public static int hashCode(byte[] r3) {
        return hashCode(r3, 0, r3.length);
    }

    public static int hashCodeByteBuffer(ByteBuffer r6) {
        if (r6.hasArray() == false) goto L8;
        int r7 = partialHash(r6.capacity(), r6.array(), r6.arrayOffset(), r6.capacity());
        if (r7 != 0) goto L7;
        return 1;
    L7:
        return r7;
    L8:
        int r3 = 4096;
        if (r6.capacity() > 4096) goto L12;
        r3 = r6.capacity();
    L12:
        byte[] r4 = new byte[r3];
        ByteBuffer r5 = r6.duplicate();
        Java8Compatibility.clear(r5);
        int r8 = r6.capacity();
    L14:
        if (r5.remaining() <= 0) goto L20;
        if (r5.remaining() > r3) goto L18;
        int r9 = r5.remaining();
    L19:
        r5.get(r4, 0, r9);
        r8 = partialHash(r8, r4, 0, r9);
        goto L14
    L18:
        r9 = r3;
        goto L19
    L20:
        if (r8 != 0) goto L22;
        return 1;
    L22:
        return r8;
    }

    static int hashCode(byte[] r3, int r4, int r5) {
        int r6 = partialHash(r5, r3, r4, r5);
        if (r6 != 0) goto L6;
        return 1;
    L6:
        return r6;
    }

    public static boolean equalsByteBuffer(List<ByteBuffer> r4, List<ByteBuffer> r5) {
        if (r4.size() == r5.size()) goto L5;
        return false;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= r4.size()) goto L12;
        if (equalsByteBuffer(r4.get(r3), r5.get(r3)) == false) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }
}
