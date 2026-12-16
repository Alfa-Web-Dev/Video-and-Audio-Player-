package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class BooleanArrayList extends AbstractProtobufList<Boolean> implements Internal.BooleanList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean[] f40044d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BooleanArrayList f40045e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f40046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40047c;

    static {
        boolean[] r3 = new boolean[0];
        f40044d = r3;
        f40045e = new BooleanArrayList(r3, 0, false);
    }

    BooleanArrayList() {
        this(f40044d, 0, true);
    }

    private void g(int r5, boolean r6) {
        d();
        if (r5 < 0) goto L13;
        int r3 = this.f40047c;
        if (r5 > r3) goto L13;
        boolean[] r4 = this.f40046b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f40046b[r5] = r6;
        this.f40047c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        boolean[] r7 = new boolean[k(r4.length)];
        System.arraycopy(this.f40046b, 0, r7, 0, r5);
        System.arraycopy(this.f40046b, r5, r7, r5 + 1, this.f40047c - r5);
        this.f40046b = r7;
    L13:
        throw new IndexOutOfBoundsException(l(r5));
    }

    private void h(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f40047c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(l(r3));
    }

    private static int k(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private String l(int r4) {
        return "Index:" + r4 + ", Size:" + this.f40047c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        e(r3, (Boolean) r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r6) {
        d();
        Internal.a(r6);
        if ((r6 instanceof BooleanArrayList) == false) goto L5;
        BooleanArrayList r7 = (BooleanArrayList) r6;
        int r3 = r7.f40047c;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f40047c;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        boolean[] r8 = this.f40046b;
        if (r5 <= r8.length) goto L14;
        this.f40046b = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.f40046b, 0, this.f40046b, this.f40047c, r7.f40047c);
        this.f40047c = r5;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    public void addBoolean(boolean r5) {
        d();
        int r3 = this.f40047c;
        boolean[] r4 = this.f40046b;
        if (r3 != r4.length) goto L5;
        boolean[] r6 = new boolean[k(r4.length)];
        System.arraycopy(this.f40046b, 0, r6, 0, this.f40047c);
        this.f40046b = r6;
    L5:
        boolean[] r7 = this.f40046b;
        int r8 = this.f40047c;
        this.f40047c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public void e(int r3, Boolean r4) {
        g(r3, r4.booleanValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof BooleanArrayList) == false) goto L8;
        BooleanArrayList r7 = (BooleanArrayList) r6;
        if (this.f40047c == r7.f40047c) goto L12;
        return false;
    L12:
        boolean[] r8 = r7.f40046b;
        int r3 = 0;
    L14:
        if (r3 >= this.f40047c) goto L19;
        if (this.f40046b[r3] != r8[r3]) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    public boolean f(Boolean r3) {
        addBoolean(r3.booleanValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return i(r3);
    }

    public boolean getBoolean(int r3) {
        h(r3);
        return this.f40046b[r3];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f40047c) goto L6;
        r3 = (r3 * 31) + Internal.c(this.f40046b[r4]);
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    public Boolean i(int r3) {
        return Boolean.valueOf(getBoolean(r3));
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r5) {
        if ((r5 instanceof Boolean) == true) goto L5;
        return -1;
    L5:
        boolean r6 = ((Boolean) r5).booleanValue();
        int r3 = size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (this.f40046b[r4] == r6) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    public Boolean o(int r5) {
        d();
        h(r5);
        boolean[] r3 = this.f40046b;
        boolean r4 = r3[r5];
        int r6 = this.f40047c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f40047c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(r4);
    }

    public Boolean p(int r3, Boolean r4) {
        return Boolean.valueOf(setBoolean(r3, r4.booleanValue()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return o(r3);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        d();
        if (r4 < r3) goto L7;
        boolean[] r5 = this.f40046b;
        System.arraycopy(r5, r4, r5, r3, this.f40047c - r4);
        this.f40047c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return p(r3, (Boolean) r4);
    }

    public boolean setBoolean(int r3, boolean r4) {
        d();
        h(r3);
        boolean[] r5 = this.f40046b;
        boolean r6 = r5[r3];
        r5[r3] = r4;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f40047c;
    }

    private BooleanArrayList(boolean[] r3, int r4, boolean r5) {
        super(r5);
        this.f40046b = r3;
        this.f40047c = r4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return f((Boolean) r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public Internal.BooleanList mutableCopyWithCapacity(int r4) {
        if (r4 < this.f40047c) goto L10;
        if (r4 != 0) goto L6;
        boolean[] r5 = f40044d;
    L8:
        return new BooleanArrayList(r5, this.f40047c, true);
    L6:
        r5 = Arrays.copyOf(this.f40046b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }
}
