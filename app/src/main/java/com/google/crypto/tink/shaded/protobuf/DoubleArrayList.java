package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class DoubleArrayList extends AbstractProtobufList<Double> implements Internal.DoubleList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final double[] f40334d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final DoubleArrayList f40335e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f40336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40337c;

    static {
        double[] r3 = new double[0];
        f40334d = r3;
        f40335e = new DoubleArrayList(r3, 0, false);
    }

    DoubleArrayList() {
        this(f40334d, 0, true);
    }

    private void g(int r5, double r6) {
        d();
        if (r5 < 0) goto L13;
        int r3 = this.f40337c;
        if (r5 > r3) goto L13;
        double[] r4 = this.f40336b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f40336b[r5] = r6;
        this.f40337c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        double[] r7 = new double[l(r4.length)];
        System.arraycopy(this.f40336b, 0, r7, 0, r5);
        System.arraycopy(this.f40336b, r5, r7, r5 + 1, this.f40337c - r5);
        this.f40336b = r7;
    L13:
        throw new IndexOutOfBoundsException(o(r5));
    }

    private void i(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f40337c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(o(r3));
    }

    private static int l(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private String o(int r4) {
        return "Index:" + r4 + ", Size:" + this.f40337c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        e(r3, (Double) r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r6) {
        d();
        Internal.a(r6);
        if ((r6 instanceof DoubleArrayList) == false) goto L5;
        DoubleArrayList r7 = (DoubleArrayList) r6;
        int r3 = r7.f40337c;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f40337c;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        double[] r8 = this.f40336b;
        if (r5 <= r8.length) goto L14;
        this.f40336b = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.f40336b, 0, this.f40336b, this.f40337c, r7.f40337c);
        this.f40337c = r5;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    public void addDouble(double r5) {
        d();
        int r3 = this.f40337c;
        double[] r4 = this.f40336b;
        if (r3 != r4.length) goto L5;
        double[] r6 = new double[l(r4.length)];
        System.arraycopy(this.f40336b, 0, r6, 0, this.f40337c);
        this.f40336b = r6;
    L5:
        double[] r7 = this.f40336b;
        int r8 = this.f40337c;
        this.f40337c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public void e(int r3, Double r4) {
        g(r3, r4.doubleValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof DoubleArrayList) == false) goto L8;
        DoubleArrayList r10 = (DoubleArrayList) r9;
        if (this.f40337c == r10.f40337c) goto L12;
        return false;
    L12:
        double[] r11 = r10.f40336b;
        int r3 = 0;
    L14:
        if (r3 >= this.f40337c) goto L19;
        if (Double.doubleToLongBits(this.f40336b[r3]) != Double.doubleToLongBits(r11[r3])) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    public boolean f(Double r3) {
        addDouble(r3.doubleValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return k(r3);
    }

    public double getDouble(int r4) {
        i(r4);
        return this.f40336b[r4];
    }

    void h(int r3) {
        double[] r4 = this.f40336b;
        if (r3 > r4.length) goto L6;
        return;
    L6:
        if (r4.length != 0) goto L9;
        this.f40336b = new double[Math.max(r3, 10)];
        return;
    L9:
        int r5 = r4.length;
    L10:
        if (r5 >= r3) goto L12;
        r5 = l(r5);
        goto L10
    L12:
        this.f40336b = Arrays.copyOf(this.f40336b, r5);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f40337c) goto L6;
        r3 = (r3 * 31) + Internal.f(Double.doubleToLongBits(this.f40336b[r4]));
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
        if (this.f40336b[r4] == r3) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    public Double k(int r3) {
        return Double.valueOf(getDouble(r3));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    public Double p(int r6) {
        d();
        i(r6);
        double[] r3 = this.f40336b;
        double r4 = r3[r6];
        int r5 = this.f40337c;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.f40337c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return p(r3);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        d();
        if (r4 < r3) goto L7;
        double[] r5 = this.f40336b;
        System.arraycopy(r5, r4, r5, r3, this.f40337c - r4);
        this.f40337c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Double s(int r3, Double r4) {
        return Double.valueOf(setDouble(r3, r4.doubleValue()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return s(r3, (Double) r4);
    }

    public double setDouble(int r4, double r5) {
        d();
        i(r4);
        double[] r3 = this.f40336b;
        double r6 = r3[r4];
        r3[r4] = r5;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f40337c;
    }

    private DoubleArrayList(double[] r3, int r4, boolean r5) {
        super(r5);
        this.f40336b = r3;
        this.f40337c = r4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return f((Double) r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public Internal.DoubleList mutableCopyWithCapacity(int r4) {
        if (r4 < this.f40337c) goto L10;
        if (r4 != 0) goto L6;
        double[] r5 = f40334d;
    L8:
        return new DoubleArrayList(r5, this.f40337c, true);
    L6:
        r5 = Arrays.copyOf(this.f40336b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }
}
