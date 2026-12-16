package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class IntArrayList extends AbstractProtobufList<Integer> implements Internal.IntList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f40480d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final IntArrayList f40481e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f40482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40483c;

    static {
        int[] r3 = new int[0];
        f40480d = r3;
        f40481e = new IntArrayList(r3, 0, false);
    }

    IntArrayList() {
        this(f40480d, 0, true);
    }

    private void g(int r5, int r6) {
        d();
        if (r5 < 0) goto L13;
        int r3 = this.f40483c;
        if (r5 > r3) goto L13;
        int[] r4 = this.f40482b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f40482b[r5] = r6;
        this.f40483c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        int[] r7 = new int[o(r4.length)];
        System.arraycopy(this.f40482b, 0, r7, 0, r5);
        System.arraycopy(this.f40482b, r5, r7, r5 + 1, this.f40483c - r5);
        this.f40482b = r7;
    L13:
        throw new IndexOutOfBoundsException(p(r5));
    }

    public static IntArrayList h() {
        return f40481e;
    }

    private void k(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f40483c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(p(r3));
    }

    private static int o(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private String p(int r4) {
        return "Index:" + r4 + ", Size:" + this.f40483c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        e(r3, (Integer) r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r6) {
        d();
        Internal.a(r6);
        if ((r6 instanceof IntArrayList) == false) goto L5;
        IntArrayList r7 = (IntArrayList) r6;
        int r3 = r7.f40483c;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f40483c;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        int[] r8 = this.f40482b;
        if (r5 <= r8.length) goto L14;
        this.f40482b = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.f40482b, 0, this.f40482b, this.f40483c, r7.f40483c);
        this.f40483c = r5;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    public void addInt(int r5) {
        d();
        int r3 = this.f40483c;
        int[] r4 = this.f40482b;
        if (r3 != r4.length) goto L5;
        int[] r6 = new int[o(r4.length)];
        System.arraycopy(this.f40482b, 0, r6, 0, this.f40483c);
        this.f40482b = r6;
    L5:
        int[] r7 = this.f40482b;
        int r8 = this.f40483c;
        this.f40483c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public void e(int r3, Integer r4) {
        g(r3, r4.intValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof IntArrayList) == false) goto L8;
        IntArrayList r7 = (IntArrayList) r6;
        if (this.f40483c == r7.f40483c) goto L12;
        return false;
    L12:
        int[] r8 = r7.f40482b;
        int r3 = 0;
    L14:
        if (r3 >= this.f40483c) goto L19;
        if (this.f40482b[r3] != r8[r3]) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    public boolean f(Integer r3) {
        addInt(r3.intValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return l(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.IntList
    public int getInt(int r3) {
        k(r3);
        return this.f40482b[r3];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f40483c) goto L6;
        r3 = (r3 * 31) + this.f40482b[r4];
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    void i(int r3) {
        int[] r4 = this.f40482b;
        if (r3 > r4.length) goto L6;
        return;
    L6:
        if (r4.length != 0) goto L9;
        this.f40482b = new int[Math.max(r3, 10)];
        return;
    L9:
        int r5 = r4.length;
    L10:
        if (r5 >= r3) goto L12;
        r5 = o(r5);
        goto L10
    L12:
        this.f40482b = Arrays.copyOf(this.f40482b, r5);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r5) {
        if ((r5 instanceof Integer) == true) goto L5;
        return -1;
    L5:
        int r6 = ((Integer) r5).intValue();
        int r3 = size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.f40482b[r4] == r6) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    public Integer l(int r3) {
        return Integer.valueOf(getInt(r3));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return s(r3);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        d();
        if (r4 < r3) goto L7;
        int[] r5 = this.f40482b;
        System.arraycopy(r5, r4, r5, r3, this.f40483c - r4);
        this.f40483c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Integer s(int r5) {
        d();
        k(r5);
        int[] r3 = this.f40482b;
        int r4 = r3[r5];
        int r6 = this.f40483c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f40483c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return u(r3, (Integer) r4);
    }

    public int setInt(int r3, int r4) {
        d();
        k(r3);
        int[] r5 = this.f40482b;
        int r6 = r5[r3];
        r5[r3] = r4;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f40483c;
    }

    public Integer u(int r3, Integer r4) {
        return Integer.valueOf(setInt(r3, r4.intValue()));
    }

    private IntArrayList(int[] r3, int r4, boolean r5) {
        super(r5);
        this.f40482b = r3;
        this.f40483c = r4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return f((Integer) r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public Internal.IntList mutableCopyWithCapacity(int r4) {
        if (r4 < this.f40483c) goto L10;
        if (r4 != 0) goto L6;
        int[] r5 = f40480d;
    L8:
        return new IntArrayList(r5, this.f40483c, true);
    L6:
        r5 = Arrays.copyOf(this.f40482b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }
}
