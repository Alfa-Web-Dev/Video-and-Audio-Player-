package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {
    private static final ProtobufArrayList<Object> EMPTY_LIST = null;
    private E[] array;
    private int size;

    static {
        EMPTY_LIST = new ProtobufArrayList(new Object[0], 0, false);
    }

    ProtobufArrayList() {
        this(new Object[10], 0, true);
    }

    private static <E> E[] createArray(int r3) {
        return (E[]) new Object[r3];
    }

    public static <E> ProtobufArrayList<E> emptyList() {
        return (ProtobufArrayList<E>) EMPTY_LIST;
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

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r5) {
        ensureIsMutable();
        int r3 = this.size;
        E[] r4 = this.array;
        if (r3 != r4.length) goto L5;
        this.array = (E[]) Arrays.copyOf(r4, ((r3 * 3) / 2) + 1);
    L5:
        E[] r6 = this.array;
        int r7 = this.size;
        this.size = r7 + 1;
        r6[r7] = r5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int r3) {
        ensureIndexInRange(r3);
        return this.array[r3];
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E remove(int r5) {
        ensureIsMutable();
        ensureIndexInRange(r5);
        E[] r3 = this.array;
        E r4 = r3[r5];
        int r6 = this.size;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.size--;
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E set(int r3, E r4) {
        ensureIsMutable();
        ensureIndexInRange(r3);
        E[] r5 = this.array;
        E r6 = r5[r3];
        r5[r3] = r4;
        ((AbstractList) this).modCount++;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private ProtobufArrayList(E[] r3, int r4, boolean r5) {
        super(r5);
        this.array = r3;
        this.size = r4;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    public ProtobufArrayList<E> mutableCopyWithCapacity(int r4) {
        if (r4 < this.size) goto L7;
        return new ProtobufArrayList(Arrays.copyOf(this.array, r4), this.size, true);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int r5, E r6) {
        ensureIsMutable();
        if (r5 < 0) goto L13;
        int r3 = this.size;
        if (r5 > r3) goto L13;
        E[] r4 = this.array;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.array[r5] = r6;
        this.size++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        E[] r7 = (E[]) createArray(((r3 * 3) / 2) + 1);
        System.arraycopy(this.array, 0, r7, 0, r5);
        System.arraycopy(this.array, r5, r7, r5 + 1, this.size - r5);
        this.array = r7;
    L13:
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(r5));
    }
}
