package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class FloatArrayList extends AbstractProtobufList<Float> implements Internal.FloatList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float[] f40448d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FloatArrayList f40449e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f40450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40451c;

    static {
        float[] r3 = new float[0];
        f40448d = r3;
        f40449e = new FloatArrayList(r3, 0, false);
    }

    FloatArrayList() {
        this(f40448d, 0, true);
    }

    private void g(int r5, float r6) {
        d();
        if (r5 < 0) goto L13;
        int r3 = this.f40451c;
        if (r5 > r3) goto L13;
        float[] r4 = this.f40450b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f40450b[r5] = r6;
        this.f40451c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        float[] r7 = new float[l(r4.length)];
        System.arraycopy(this.f40450b, 0, r7, 0, r5);
        System.arraycopy(this.f40450b, r5, r7, r5 + 1, this.f40451c - r5);
        this.f40450b = r7;
    L13:
        throw new IndexOutOfBoundsException(o(r5));
    }

    private void i(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f40451c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(o(r3));
    }

    private static int l(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private String o(int r4) {
        return "Index:" + r4 + ", Size:" + this.f40451c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        e(r3, (Float) r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r6) {
        d();
        Internal.a(r6);
        if ((r6 instanceof FloatArrayList) == false) goto L5;
        FloatArrayList r7 = (FloatArrayList) r6;
        int r3 = r7.f40451c;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f40451c;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        float[] r8 = this.f40450b;
        if (r5 <= r8.length) goto L14;
        this.f40450b = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.f40450b, 0, this.f40450b, this.f40451c, r7.f40451c);
        this.f40451c = r5;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    public void addFloat(float r5) {
        d();
        int r3 = this.f40451c;
        float[] r4 = this.f40450b;
        if (r3 != r4.length) goto L5;
        float[] r6 = new float[l(r4.length)];
        System.arraycopy(this.f40450b, 0, r6, 0, this.f40451c);
        this.f40450b = r6;
    L5:
        float[] r7 = this.f40450b;
        int r8 = this.f40451c;
        this.f40451c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public void e(int r3, Float r4) {
        g(r3, r4.floatValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof FloatArrayList) == false) goto L8;
        FloatArrayList r7 = (FloatArrayList) r6;
        if (this.f40451c == r7.f40451c) goto L12;
        return false;
    L12:
        float[] r8 = r7.f40450b;
        int r3 = 0;
    L14:
        if (r3 >= this.f40451c) goto L19;
        if (Float.floatToIntBits(this.f40450b[r3]) != Float.floatToIntBits(r8[r3])) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    public boolean f(Float r3) {
        addFloat(r3.floatValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return k(r3);
    }

    public float getFloat(int r3) {
        i(r3);
        return this.f40450b[r3];
    }

    void h(int r3) {
        float[] r4 = this.f40450b;
        if (r3 > r4.length) goto L6;
        return;
    L6:
        if (r4.length != 0) goto L9;
        this.f40450b = new float[Math.max(r3, 10)];
        return;
    L9:
        int r5 = r4.length;
    L10:
        if (r5 >= r3) goto L12;
        r5 = l(r5);
        goto L10
    L12:
        this.f40450b = Arrays.copyOf(this.f40450b, r5);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f40451c) goto L6;
        r3 = (r3 * 31) + Float.floatToIntBits(this.f40450b[r4]);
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
        if (this.f40450b[r4] == r6) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    public Float k(int r3) {
        return Float.valueOf(getFloat(r3));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    public Float p(int r5) {
        d();
        i(r5);
        float[] r3 = this.f40450b;
        float r4 = r3[r5];
        int r6 = this.f40451c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f40451c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return p(r3);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        d();
        if (r4 < r3) goto L7;
        float[] r5 = this.f40450b;
        System.arraycopy(r5, r4, r5, r3, this.f40451c - r4);
        this.f40451c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Float s(int r3, Float r4) {
        return Float.valueOf(setFloat(r3, r4.floatValue()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return s(r3, (Float) r4);
    }

    public float setFloat(int r3, float r4) {
        d();
        i(r3);
        float[] r5 = this.f40450b;
        float r6 = r5[r3];
        r5[r3] = r4;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f40451c;
    }

    private FloatArrayList(float[] r3, int r4, boolean r5) {
        super(r5);
        this.f40450b = r3;
        this.f40451c = r4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return f((Float) r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public Internal.FloatList mutableCopyWithCapacity(int r4) {
        if (r4 < this.f40451c) goto L10;
        if (r4 != 0) goto L6;
        float[] r5 = f40448d;
    L8:
        return new FloatArrayList(r5, this.f40451c, true);
    L6:
        r5 = Arrays.copyOf(this.f40450b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }
}
