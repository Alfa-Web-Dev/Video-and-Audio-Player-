package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class LongArrayList extends AbstractProtobufList<Long> implements Internal.LongList, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f40561d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final LongArrayList f40562e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f40563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40564c;

    static {
        long[] r3 = new long[0];
        f40561d = r3;
        f40562e = new LongArrayList(r3, 0, false);
    }

    LongArrayList() {
        this(f40561d, 0, true);
    }

    private void g(int r5, long r6) {
        d();
        if (r5 < 0) goto L13;
        int r3 = this.f40564c;
        if (r5 > r3) goto L13;
        long[] r4 = this.f40563b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f40563b[r5] = r6;
        this.f40564c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r7 = new long[l(r4.length)];
        System.arraycopy(this.f40563b, 0, r7, 0, r5);
        System.arraycopy(this.f40563b, r5, r7, r5 + 1, this.f40564c - r5);
        this.f40563b = r7;
    L13:
        throw new IndexOutOfBoundsException(o(r5));
    }

    private void i(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f40564c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(o(r3));
    }

    private static int l(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private String o(int r4) {
        return "Index:" + r4 + ", Size:" + this.f40564c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r3, Object r4) {
        e(r3, (Long) r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r6) {
        d();
        Internal.a(r6);
        if ((r6 instanceof LongArrayList) == false) goto L5;
        LongArrayList r7 = (LongArrayList) r6;
        int r3 = r7.f40564c;
        if (r3 != 0) goto L9;
        return false;
    L9:
        int r4 = this.f40564c;
        if ((Integer.MAX_VALUE - r4) < r3) goto L17;
        int r5 = r4 + r3;
        long[] r8 = this.f40563b;
        if (r5 <= r8.length) goto L14;
        this.f40563b = Arrays.copyOf(r8, r5);
    L14:
        System.arraycopy(r7.f40563b, 0, this.f40563b, this.f40564c, r7.f40564c);
        this.f40564c = r5;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    public void addLong(long r5) {
        d();
        int r3 = this.f40564c;
        long[] r4 = this.f40563b;
        if (r3 != r4.length) goto L5;
        long[] r6 = new long[l(r4.length)];
        System.arraycopy(this.f40563b, 0, r6, 0, this.f40564c);
        this.f40563b = r6;
    L5:
        long[] r7 = this.f40563b;
        int r8 = this.f40564c;
        this.f40564c = r8 + 1;
        r7[r8] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        if (indexOf(r3) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public void e(int r3, Long r4) {
        g(r3, r4.longValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof LongArrayList) == false) goto L8;
        LongArrayList r10 = (LongArrayList) r9;
        if (this.f40564c == r10.f40564c) goto L12;
        return false;
    L12:
        long[] r11 = r10.f40563b;
        int r3 = 0;
    L14:
        if (r3 >= this.f40564c) goto L19;
        if (this.f40563b[r3] != r11[r3]) goto L17;
        r3 = r3 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    public boolean f(Long r3) {
        addLong(r3.longValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return k(r3);
    }

    public long getLong(int r4) {
        i(r4);
        return this.f40563b[r4];
    }

    void h(int r3) {
        long[] r4 = this.f40563b;
        if (r3 > r4.length) goto L6;
        return;
    L6:
        if (r4.length != 0) goto L9;
        this.f40563b = new long[Math.max(r3, 10)];
        return;
    L9:
        int r5 = r4.length;
    L10:
        if (r5 >= r3) goto L12;
        r5 = l(r5);
        goto L10
    L12:
        this.f40563b = Arrays.copyOf(this.f40563b, r5);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = 1;
        int r4 = 0;
    L4:
        if (r4 >= this.f40564c) goto L6;
        r3 = (r3 * 31) + Internal.f(this.f40563b[r4]);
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
        if (this.f40563b[r4] == r3) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return -1;
    }

    public Long k(int r3) {
        return Long.valueOf(getLong(r3));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return mutableCopyWithCapacity(r3);
    }

    public Long p(int r6) {
        d();
        i(r6);
        long[] r3 = this.f40563b;
        long r4 = r3[r6];
        int r5 = this.f40564c;
        if (r6 >= (r5 - 1)) goto L5;
        System.arraycopy(r3, r6 + 1, r3, r6, (r5 - r6) - 1);
    L5:
        this.f40564c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return p(r3);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        d();
        if (r4 < r3) goto L7;
        long[] r5 = this.f40563b;
        System.arraycopy(r5, r4, r5, r3, this.f40564c - r4);
        this.f40564c -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Long s(int r3, Long r4) {
        return Long.valueOf(setLong(r3, r4.longValue()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        return s(r3, (Long) r4);
    }

    public long setLong(int r4, long r5) {
        d();
        i(r4);
        long[] r3 = this.f40563b;
        long r6 = r3[r4];
        r3[r4] = r5;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f40564c;
    }

    private LongArrayList(long[] r3, int r4, boolean r5) {
        super(r5);
        this.f40563b = r3;
        this.f40564c = r4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r3) {
        return f((Long) r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public Internal.LongList mutableCopyWithCapacity(int r4) {
        if (r4 < this.f40564c) goto L10;
        if (r4 != 0) goto L6;
        long[] r5 = f40561d;
    L8:
        return new LongArrayList(r5, this.f40564c, true);
    L6:
        r5 = Arrays.copyOf(this.f40563b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }
}
