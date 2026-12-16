package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class DoubleArrayList extends AbstractProtobufList<Double> implements Internal.DoubleList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final DoubleArrayList EMPTY_LIST = null;
    private double[] array;
    private int size;

    static {
        EMPTY_LIST = new DoubleArrayList(new double[0], 0, false);
    }

    DoubleArrayList() {
        this(new double[10], 0, true);
    }

    public static DoubleArrayList emptyList() {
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
        add(r3, (Double) r4);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> r6) {
        ensureIsMutable();
        Internal.checkNotNull(r6);
        if ((r6 instanceof DoubleArrayList) == false) goto L5;
        DoubleArrayList r7 = (DoubleArrayList) r6;
        int r3 = r7.size;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.size;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        double[] r8 = this.array;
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

    @Override // androidx.datastore.preferences.protobuf.Internal.DoubleList
    public void addDouble(double r5) {
        ensureIsMutable();
        int r3 = this.size;
        double[] r4 = this.array;
        if (r3 != r4.length) goto L5;
        double[] r6 = new double[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r6, 0, r3);
        this.array = r6;
    L5:
        double[] r7 = this.array;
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
        if ((r9 instanceof DoubleArrayList) == false) goto L8;
        DoubleArrayList r10 = (DoubleArrayList) r9;
        if (this.size == r10.size) goto L12;
        return false;
    L12:
        double[] r11 = r10.array;
        int r3 = 0;
    L14:
        if (r3 >= this.size) goto L19;
        if (Double.doubleToLongBits(this.array[r3]) != Double.doubleToLongBits(r11[r3])) goto L17;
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

    @Override // androidx.datastore.preferences.protobuf.Internal.DoubleList
    public double getDouble(int r4) {
        ensureIndexInRange(r4);
        return this.array[r4];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.size) goto L6;
        r3 = (r3 * 31) + Internal.hashLong(Double.doubleToLongBits(this.array[r4]));
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r8) {
        if ((r8 instanceof Double) == true) goto L5;
        return -1;
    L5:
        double r3 = ((Double) r8).doubleValue();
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
    public /* bridge */ /* synthetic */ Internal.ProtobufList<Double> mutableCopyWithCapacity2(int r3) {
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
        double[] r5 = this.array;
        System.arraycopy(r5, r4, r5, r3, this.size - r4);
        this.size -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return set(r3, (Double) r4);
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.DoubleList
    public double setDouble(int r4, double r5) {
        ensureIsMutable();
        ensureIndexInRange(r4);
        double[] r3 = this.array;
        double r6 = r3[r4];
        r3[r4] = r5;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private DoubleArrayList(double[] r3, int r4, boolean r5) {
        super(r5);
        this.array = r3;
        this.size = r4;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return add((Double) r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int r3) {
        return Double.valueOf(getDouble(r3));
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList, androidx.datastore.preferences.protobuf.Internal.BooleanList
    public Internal.ProtobufList<Double> mutableCopyWithCapacity(int r4) {
        if (r4 < this.size) goto L7;
        return new DoubleArrayList(Arrays.copyOf(this.array, r4), this.size, true);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Double remove(int r6) {
        ensureIsMutable();
        ensureIndexInRange(r6);
        double[] r3 = this.array;
        double r4 = r3[r6];
        int r5 = this.size;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.size--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(r4);
    }

    public Double set(int r3, Double r4) {
        return Double.valueOf(setDouble(r3, r4.doubleValue()));
    }

    public boolean add(Double r3) {
        addDouble(r3.doubleValue());
        return true;
    }

    public void add(int r3, Double r4) {
        addDouble(r3, r4.doubleValue());
    }

    private void addDouble(int r5, double r6) {
        ensureIsMutable();
        if (r5 < 0) goto L13;
        int r3 = this.size;
        if (r5 > r3) goto L13;
        double[] r4 = this.array;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.array[r5] = r6;
        this.size++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        double[] r7 = new double[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r7, 0, r5);
        System.arraycopy(this.array, r5, r7, r5 + 1, this.size - r5);
        this.array = r7;
    L13:
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(r5));
    }
}
