package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ProtobufArrayList f45360c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f45361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45362b;

    static {
        f45360c = new ProtobufArrayList(new Object[0], 0, false);
    }

    private ProtobufArrayList(Object[] r3, int r4, boolean r5) {
        super(r5);
        this.f45361a = r3;
        this.f45362b = r4;
    }

    private static Object[] d(int r3) {
        return new Object[r3];
    }

    public static ProtobufArrayList e() {
        return f45360c;
    }

    private void f(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f45362b) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(g(r3));
    }

    private String g(int r3) {
        return "Index:" + r3 + ", Size:" + this.f45362b;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r5) {
        ensureIsMutable();
        int r3 = this.f45362b;
        Object[] r4 = this.f45361a;
        if (r3 != r4.length) goto L5;
        this.f45361a = Arrays.copyOf(r4, ((r3 * 3) / 2) + 1);
    L5:
        Object[] r6 = this.f45361a;
        int r7 = this.f45362b;
        this.f45362b = r7 + 1;
        r6[r7] = r5;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int r3) {
        f(r3);
        return this.f45361a[r3];
    }

    public ProtobufArrayList h(int r4) {
        if (r4 < this.f45362b) goto L7;
        return new ProtobufArrayList(Arrays.copyOf(this.f45361a, r4), this.f45362b, true);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return h(r3);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object remove(int r5) {
        ensureIsMutable();
        f(r5);
        Object[] r3 = this.f45361a;
        Object r4 = r3[r5];
        int r6 = this.f45362b;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f45362b--;
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object set(int r3, Object r4) {
        ensureIsMutable();
        f(r3);
        Object[] r5 = this.f45361a;
        Object r6 = r5[r3];
        r5[r3] = r4;
        ((AbstractList) this).modCount++;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45362b;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int r5, Object r6) {
        ensureIsMutable();
        if (r5 < 0) goto L13;
        int r3 = this.f45362b;
        if (r5 > r3) goto L13;
        Object[] r4 = this.f45361a;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f45361a[r5] = r6;
        this.f45362b++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r7 = d(((r3 * 3) / 2) + 1);
        System.arraycopy(this.f45361a, 0, r7, 0, r5);
        System.arraycopy(this.f45361a, r5, r7, r5 + 1, this.f45362b - r5);
        this.f45361a = r7;
    L13:
        throw new IndexOutOfBoundsException(g(r5));
    }
}
