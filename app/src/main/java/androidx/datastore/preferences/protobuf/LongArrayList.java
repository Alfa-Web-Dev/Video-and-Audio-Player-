package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class LongArrayList extends AbstractProtobufList<Long> implements Internal.LongList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final LongArrayList EMPTY_LIST = null;
    private long[] array;
    private int size;

    static {
        EMPTY_LIST = new LongArrayList(new long[0], 0, false);
    }

    LongArrayList() {
        this(new long[10], 0, true);
    }

    public static LongArrayList emptyList() {
        return EMPTY_LIST;
    }

    private void ensureIndexInRange(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.size) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(r3));
    }

    private String makeOutOfBoundsExceptionMessage(int r3) {
        return "Index:" + r3 + ", Size:" + this.size;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        add(r3, (Long) r4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> r6) {
        ensureIsMutable();
        Internal.checkNotNull(r6);
        if ((r6 instanceof LongArrayList) == false) goto L5;
        LongArrayList r7 = (LongArrayList) r6;
        int r3 = r7.size;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.size;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        long[] r8 = this.array;
        if (r5 <= r8.length) goto L14;
        this.array = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.array, 0, this.array, this.size, r7.size);
        this.size = r5;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.LongList
    public void addLong(long r5) {
        ensureIsMutable();
        int r3 = this.size;
        long[] r4 = this.array;
        if (r3 != r4.length) goto L5;
        long[] r6 = new long[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r6, 0, r3);
        this.array = r6;
    L5:
        long[] r7 = this.array;
        int r8 = this.size;
        this.size = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof LongArrayList) == false) goto L8;
        LongArrayList r10 = (LongArrayList) r9;
        if (this.size == r10.size) goto L12;
        return false;
    L12:
        long[] r11 = r10.array;
        int r3 = 0;
    L14:
        if (r3 >= this.size) goto L19;
        if (this.array[r3] != r11[r3]) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return get(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.LongList
    public long getLong(int r4) {
        ensureIndexInRange(r4);
        return this.array[r4];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.size) goto L6;
        r3 = (r3 * 31) + Internal.hashLong(this.array[r4]);
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r8) {
        if ((r8 instanceof Long) == true) goto L5;
        return -1;
    L5:
        long r3 = ((Long) r8).longValue();
        int r9 = size();
        int r4 = 0;
    L6:
        if (r4 >= r9) goto L11;
        if (this.array[r4] == r3) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ Internal.ProtobufList<Long> mutableCopyWithCapacity2(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return remove(r3);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        ensureIsMutable();
        if (r4 < r3) goto L7;
        long[] r5 = this.array;
        System.arraycopy(r5, r4, r5, r3, this.size - r4);
        this.size -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return set(r3, (Long) r4);
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.LongList
    public long setLong(int r4, long r5) {
        ensureIsMutable();
        ensureIndexInRange(r4);
        long[] r3 = this.array;
        long r6 = r3[r4];
        r3[r4] = r5;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private LongArrayList(long[] r3, int r4, boolean r5) {
        super(r5);
        this.array = r3;
        this.size = r4;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return add((Long) r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int r3) {
        return Long.valueOf(getLong(r3));
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    public Internal.ProtobufList<Long> mutableCopyWithCapacity(int r4) {
        if (r4 < this.size) goto L7;
        return new LongArrayList(Arrays.copyOf(this.array, r4), this.size, true);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Long remove(int r6) {
        ensureIsMutable();
        ensureIndexInRange(r6);
        long[] r3 = this.array;
        long r4 = r3[r6];
        int r5 = this.size;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.size--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(r4);
    }

    public Long set(int r3, Long r4) {
        return Long.valueOf(setLong(r3, r4.longValue()));
    }

    public boolean add(Long r3) {
        addLong(r3.longValue());
        return true;
    }

    public void add(int r3, Long r4) {
        addLong(r3, r4.longValue());
    }

    private void addLong(int r5, long r6) {
        ensureIsMutable();
        if (r5 < 0) goto L13;
        int r3 = this.size;
        if (r5 > r3) goto L13;
        long[] r4 = this.array;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.array[r5] = r6;
        this.size++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r7 = new long[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r7, 0, r5);
        System.arraycopy(this.array, r5, r7, r5 + 1, this.size - r5);
        this.array = r7;
    L13:
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(r5));
    }
}
