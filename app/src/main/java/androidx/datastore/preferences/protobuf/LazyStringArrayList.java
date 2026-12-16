package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public class LazyStringArrayList extends AbstractProtobufList<String> implements LazyStringList, RandomAccess {

    @Deprecated
    public static final LazyStringList EMPTY = null;
    private static final LazyStringArrayList EMPTY_LIST = null;
    private final List<Object> list;

    private static class ByteArrayListView extends AbstractList<byte[]> implements RandomAccess {
        private final LazyStringArrayList list;

        ByteArrayListView(LazyStringArrayList r3) {
            this.list = r3;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
            add(r3, (byte[]) r4);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return get(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object remove(int r3) {
            return remove(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return set(r3, (byte[]) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }

        public void add(int r3, byte[] r4) {
            LazyStringArrayList.access$200(this.list, r3, r4);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] get(int r3) {
            return this.list.getByteArray(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] remove(int r3) {
            String r4 = this.list.remove(r3);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.access$100(r4);
        }

        public byte[] set(int r3, byte[] r4) {
            Object r5 = LazyStringArrayList.access$000(this.list, r3, r4);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.access$100(r5);
        }
    }

    private static class ByteStringListView extends AbstractList<ByteString> implements RandomAccess {
        private final LazyStringArrayList list;

        ByteStringListView(LazyStringArrayList r3) {
            this.list = r3;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
            add(r3, (ByteString) r4);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r3) {
            return get(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object remove(int r3) {
            return remove(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
            return set(r3, (ByteString) r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }

        public void add(int r3, ByteString r4) {
            LazyStringArrayList.access$500(this.list, r3, r4);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public ByteString get(int r3) {
            return this.list.getByteString(r3);
        }

        @Override // java.util.AbstractList, java.util.List
        public ByteString remove(int r3) {
            String r4 = this.list.remove(r3);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.access$400(r4);
        }

        public ByteString set(int r3, ByteString r4) {
            Object r5 = LazyStringArrayList.access$300(this.list, r3, r4);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.access$400(r5);
        }
    }

    static {
        LazyStringArrayList r3 = new LazyStringArrayList(false);
        EMPTY_LIST = r3;
        EMPTY = r3;
    }

    public LazyStringArrayList() {
        this(10);
    }

    static /* synthetic */ Object access$000(LazyStringArrayList r3, int r4, byte[] r5) {
        return r3.setAndReturn(r4, r5);
    }

    static /* synthetic */ byte[] access$100(Object r3) {
        return asByteArray(r3);
    }

    static /* synthetic */ void access$200(LazyStringArrayList r3, int r4, byte[] r5) {
        r3.add(r4, r5);
    }

    static /* synthetic */ Object access$300(LazyStringArrayList r3, int r4, ByteString r5) {
        return r3.setAndReturn(r4, r5);
    }

    static /* synthetic */ ByteString access$400(Object r3) {
        return asByteString(r3);
    }

    static /* synthetic */ void access$500(LazyStringArrayList r3, int r4, ByteString r5) {
        r3.add(r4, r5);
    }

    private static byte[] asByteArray(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L7;
        return (byte[]) r3;
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return Internal.toByteArray((String) r3);
    L11:
        return ((ByteString) r3).toByteArray();
    }

    private static ByteString asByteString(Object r3) {
        if ((r3 instanceof ByteString) == false) goto L7;
        return (ByteString) r3;
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return ByteString.copyFromUtf8((String) r3);
    L11:
        return ByteString.copyFrom((byte[]) r3);
    }

    private static String asString(Object r3) {
        if ((r3 instanceof String) == false) goto L7;
        return (String) r3;
    L7:
        if ((r3 instanceof ByteString) == false) goto L11;
        return ((ByteString) r3).toStringUtf8();
    L11:
        return Internal.toStringUtf8((byte[]) r3);
    }

    public static LazyStringArrayList emptyList() {
        return EMPTY_LIST;
    }

    private Object setAndReturn(int r3, ByteString r4) {
        ensureIsMutable();
        return this.list.set(r3, r4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        add(r3, (String) r4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> r3) {
        return addAll(size(), r3);
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public boolean addAllByteArray(Collection<byte[]> r3) {
        ensureIsMutable();
        boolean r4 = this.list.addAll(r3);
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public boolean addAllByteString(Collection<? extends ByteString> r3) {
        ensureIsMutable();
        boolean r4 = this.list.addAll(r3);
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public List<byte[]> asByteArrayList() {
        return new ByteArrayListView(this);
    }

    @Override // androidx.datastore.preferences.protobuf.ProtocolStringList
    public List<ByteString> asByteStringList() {
        return new ByteStringListView(this);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ensureIsMutable();
        this.list.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object r3) {
        return super.equals(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return get(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public byte[] getByteArray(int r3) {
        Object r4 = this.list.get(r3);
        byte[] r5 = asByteArray(r4);
        if (r5 == r4) goto L5;
        this.list.set(r3, r5);
    L5:
        return r5;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public ByteString getByteString(int r3) {
        Object r4 = this.list.get(r3);
        ByteString r5 = asByteString(r4);
        if (r5 == r4) goto L5;
        this.list.set(r3, r5);
    L5:
        return r5;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public Object getRaw(int r3) {
        return this.list.get(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.list);
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
        if (isModifiable() == true) goto L5;
        return this;
    L5:
        return new UnmodifiableLazyStringList(this);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public void mergeFrom(LazyStringList r4) {
        ensureIsMutable();
        Iterator<?> r5 = r4.getUnderlyingElements().iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        Object r3 = r5.next();
        if ((r3 instanceof byte[]) == true) goto L7;
        this.list.add(r3);
        goto L4
    L7:
        byte[] r6 = (byte[]) r3;
        this.list.add(Arrays.copyOf(r6, r6.length));
        goto L4
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return remove(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection r3) {
        return super.removeAll(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection r3) {
        return super.retainAll(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return set(r3, (String) r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }

    private LazyStringArrayList(boolean r3) {
        super(r3);
        this.list = Collections.EMPTY_LIST;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return add((String) r3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public boolean addAll(int r3, Collection<? extends String> r4) {
        ensureIsMutable();
        if ((r4 instanceof LazyStringList) == false) goto L5;
        r4 = ((LazyStringList) r4).getUnderlyingElements();
    L5:
        boolean r5 = this.list.addAll(r3, r4);
        ((AbstractList) this).modCount++;
        return r5;
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int r3) {
        Object r4 = this.list.get(r3);
        if ((r4 instanceof String) == false) goto L7;
        return (String) r4;
    L7:
        if ((r4 instanceof ByteString) == false) goto L12;
        ByteString r5 = (ByteString) r4;
        String r6 = r5.toStringUtf8();
        if (r5.isValidUtf8() == false) goto L11;
        this.list.set(r3, r6);
    L11:
        return r6;
    L12:
        byte[] r7 = (byte[]) r4;
        String r8 = Internal.toStringUtf8(r7);
        if (Internal.isValidUtf8(r7) == false) goto L15;
        this.list.set(r3, r8);
    L15:
        return r8;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    public LazyStringArrayList mutableCopyWithCapacity(int r3) {
        if (r3 < size()) goto L7;
        ArrayList r4 = new ArrayList(r3);
        r4.addAll(this.list);
        return new LazyStringArrayList(r4);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object r3) {
        return super.remove(r3);
    }

    public String set(int r3, String r4) {
        ensureIsMutable();
        return asString(this.list.set(r3, r4));
    }

    private Object setAndReturn(int r3, byte[] r4) {
        ensureIsMutable();
        return this.list.set(r3, r4);
    }

    public void add(int r3, String r4) {
        ensureIsMutable();
        this.list.add(r3, r4);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public String remove(int r3) {
        ensureIsMutable();
        Object r4 = this.list.remove(r3);
        ((AbstractList) this).modCount++;
        return asString(r4);
    }

    public LazyStringArrayList(int r3) {
        this(new ArrayList(r3));
    }

    public LazyStringArrayList(LazyStringList r3) {
        this.list = new ArrayList(r3.size());
        addAll(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public void set(int r3, ByteString r4) {
        setAndReturn(r3, r4);
    }

    private void add(int r3, ByteString r4) {
        ensureIsMutable();
        this.list.add(r3, r4);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public void set(int r3, byte[] r4) {
        setAndReturn(r3, r4);
    }

    public LazyStringArrayList(List<String> r3) {
        this(new ArrayList(r3));
    }

    private LazyStringArrayList(ArrayList<Object> r3) {
        this.list = r3;
    }

    private void add(int r3, byte[] r4) {
        ensureIsMutable();
        this.list.add(r3, r4);
        ((AbstractList) this).modCount++;
    }

    @CanIgnoreReturnValue
    public boolean add(String r3) {
        ensureIsMutable();
        this.list.add(r3);
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public void add(ByteString r3) {
        ensureIsMutable();
        this.list.add(r3);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.LazyStringList
    public void add(byte[] r3) {
        ensureIsMutable();
        this.list.add(r3);
        ((AbstractList) this).modCount++;
    }
}
