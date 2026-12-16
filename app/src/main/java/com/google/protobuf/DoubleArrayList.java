package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
final class DoubleArrayList extends AbstractProtobufList<Double> implements Internal.DoubleList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final DoubleArrayList f45219c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f45220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45221b;

    static {
        f45219c = new DoubleArrayList(new double[0], 0, false);
    }

    DoubleArrayList() {
        this(new double[10], 0, true);
    }

    private void e(int r5, double r6) {
        ensureIsMutable();
        if (r5 < 0) goto L13;
        int r3 = this.f45221b;
        if (r5 > r3) goto L13;
        double[] r4 = this.f45220a;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f45220a[r5] = r6;
        this.f45221b++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        double[] r7 = new double[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r7, 0, r5);
        System.arraycopy(this.f45220a, r5, r7, r5 + 1, this.f45221b - r5);
        this.f45220a = r7;
    L13:
        throw new IndexOutOfBoundsException(i(r5));
    }

    public static DoubleArrayList f() {
        return f45219c;
    }

    private void g(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f45221b) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(i(r3));
    }

    private String i(int r3) {
        return "Index:" + r3 + ", Size:" + this.f45221b;
    }

    public void a(int r3, Double r4) {
        e(r3, r4.doubleValue());
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        a(r3, (Double) r4);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r6) {
        ensureIsMutable();
        Internal.checkNotNull(r6);
        if ((r6 instanceof DoubleArrayList) == false) goto L5;
        DoubleArrayList r7 = (DoubleArrayList) r6;
        int r3 = r7.f45221b;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f45221b;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        double[] r8 = this.f45220a;
        if (r5 <= r8.length) goto L14;
        this.f45220a = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.f45220a, 0, this.f45220a, this.f45221b, r7.f45221b);
        this.f45221b = r5;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public void addDouble(double r5) {
        ensureIsMutable();
        int r3 = this.f45221b;
        double[] r4 = this.f45220a;
        if (r3 != r4.length) goto L5;
        double[] r6 = new double[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r6, 0, r3);
        this.f45220a = r6;
    L5:
        double[] r7 = this.f45220a;
        int r8 = this.f45221b;
        this.f45221b = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean d(Double r3) {
        addDouble(r3.doubleValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof DoubleArrayList) == false) goto L8;
        DoubleArrayList r10 = (DoubleArrayList) r9;
        if (this.f45221b == r10.f45221b) goto L12;
        return false;
    L12:
        double[] r11 = r10.f45220a;
        int r3 = 0;
    L14:
        if (r3 >= this.f45221b) goto L19;
        if (Double.doubleToLongBits(this.f45220a[r3]) != Double.doubleToLongBits(r11[r3])) goto L17;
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
        return h(r3);
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public double getDouble(int r4) {
        g(r4);
        return this.f45220a[r4];
    }

    public Double h(int r3) {
        return Double.valueOf(getDouble(r3));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f45221b) goto L6;
        r3 = (r3 * 31) + Internal.hashLong(Double.doubleToLongBits(this.f45220a[r4]));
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
        if (this.f45220a[r4] == r3) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    public Double k(int r6) {
        ensureIsMutable();
        g(r6);
        double[] r3 = this.f45220a;
        double r4 = r3[r6];
        int r5 = this.f45221b;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.f45221b--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(r4);
    }

    public Double l(int r3, Double r4) {
        return Double.valueOf(setDouble(r3, r4.doubleValue()));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ Internal.ProtobufList<Double> mutableCopyWithCapacity2(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return k(r3);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        ensureIsMutable();
        if (r4 < r3) goto L7;
        double[] r5 = this.f45220a;
        System.arraycopy(r5, r4, r5, r3, this.f45221b - r4);
        this.f45221b -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return l(r3, (Double) r4);
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public double setDouble(int r4, double r5) {
        ensureIsMutable();
        g(r4);
        double[] r3 = this.f45220a;
        double r6 = r3[r4];
        r3[r4] = r5;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45221b;
    }

    private DoubleArrayList(double[] r3, int r4, boolean r5) {
        super(r5);
        this.f45220a = r3;
        this.f45221b = r4;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return d((Double) r3);
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    public Internal.ProtobufList<Double> mutableCopyWithCapacity(int r4) {
        if (r4 < this.f45221b) goto L7;
        return new DoubleArrayList(Arrays.copyOf(this.f45220a, r4), this.f45221b, true);
    L7:
        throw new IllegalArgumentException();
    }
}
