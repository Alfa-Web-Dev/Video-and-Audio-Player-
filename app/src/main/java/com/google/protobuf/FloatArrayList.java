package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
final class FloatArrayList extends AbstractProtobufList<Float> implements Internal.FloatList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FloatArrayList f45266c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f45267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45268b;

    static {
        f45266c = new FloatArrayList(new float[0], 0, false);
    }

    FloatArrayList() {
        this(new float[10], 0, true);
    }

    private void e(int r5, float r6) {
        ensureIsMutable();
        if (r5 < 0) goto L13;
        int r3 = this.f45268b;
        if (r5 > r3) goto L13;
        float[] r4 = this.f45267a;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f45267a[r5] = r6;
        this.f45268b++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        float[] r7 = new float[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r7, 0, r5);
        System.arraycopy(this.f45267a, r5, r7, r5 + 1, this.f45268b - r5);
        this.f45267a = r7;
    L13:
        throw new IndexOutOfBoundsException(i(r5));
    }

    public static FloatArrayList f() {
        return f45266c;
    }

    private void g(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f45268b) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(i(r3));
    }

    private String i(int r3) {
        return "Index:" + r3 + ", Size:" + this.f45268b;
    }

    public void a(int r3, Float r4) {
        e(r3, r4.floatValue());
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        a(r3, (Float) r4);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r6) {
        ensureIsMutable();
        Internal.checkNotNull(r6);
        if ((r6 instanceof FloatArrayList) == false) goto L5;
        FloatArrayList r7 = (FloatArrayList) r6;
        int r3 = r7.f45268b;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f45268b;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        float[] r8 = this.f45267a;
        if (r5 <= r8.length) goto L14;
        this.f45267a = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.f45267a, 0, this.f45267a, this.f45268b, r7.f45268b);
        this.f45268b = r5;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // com.google.protobuf.Internal.FloatList
    public void addFloat(float r5) {
        ensureIsMutable();
        int r3 = this.f45268b;
        float[] r4 = this.f45267a;
        if (r3 != r4.length) goto L5;
        float[] r6 = new float[((r3 * 3) / 2) + 1];
        System.arraycopy(r4, 0, r6, 0, r3);
        this.f45267a = r6;
    L5:
        float[] r7 = this.f45267a;
        int r8 = this.f45268b;
        this.f45268b = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean d(Float r3) {
        addFloat(r3.floatValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof FloatArrayList) == false) goto L8;
        FloatArrayList r7 = (FloatArrayList) r6;
        if (this.f45268b == r7.f45268b) goto L12;
        return false;
    L12:
        float[] r8 = r7.f45267a;
        int r3 = 0;
    L14:
        if (r3 >= this.f45268b) goto L19;
        if (Float.floatToIntBits(this.f45267a[r3]) != Float.floatToIntBits(r8[r3])) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return h(r3);
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float getFloat(int r3) {
        g(r3);
        return this.f45267a[r3];
    }

    public Float h(int r3) {
        return Float.valueOf(getFloat(r3));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f45268b) goto L6;
        r3 = (r3 * 31) + Float.floatToIntBits(this.f45267a[r4]);
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r5) {
        if ((r5 instanceof Float) == true) goto L5;
        return -1;
    L5:
        float r6 = ((Float) r5).floatValue();
        int r3 = size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.f45267a[r4] == r6) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    public Float k(int r5) {
        ensureIsMutable();
        g(r5);
        float[] r3 = this.f45267a;
        float r4 = r3[r5];
        int r6 = this.f45268b;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f45268b--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(r4);
    }

    public Float l(int r3, Float r4) {
        return Float.valueOf(setFloat(r3, r4.floatValue()));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* JADX INFO: renamed from: mutableCopyWithCapacity, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ Internal.ProtobufList<Float> mutableCopyWithCapacity2(int r3) {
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
        float[] r5 = this.f45267a;
        System.arraycopy(r5, r4, r5, r3, this.f45268b - r4);
        this.f45268b -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return l(r3, (Float) r4);
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float setFloat(int r3, float r4) {
        ensureIsMutable();
        g(r3);
        float[] r5 = this.f45267a;
        float r6 = r5[r3];
        r5[r3] = r4;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45268b;
    }

    private FloatArrayList(float[] r3, int r4, boolean r5) {
        super(r5);
        this.f45267a = r3;
        this.f45268b = r4;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return d((Float) r3);
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    public Internal.ProtobufList<Float> mutableCopyWithCapacity(int r4) {
        if (r4 < this.f45268b) goto L7;
        return new FloatArrayList(Arrays.copyOf(this.f45267a, r4), this.f45268b, true);
    L7:
        throw new IllegalArgumentException();
    }
}
