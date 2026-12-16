package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f40625d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ProtobufArrayList f40626e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f40627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40628c;

    static {
        Object[] r3 = new Object[0];
        f40625d = r3;
        f40626e = new ProtobufArrayList(r3, 0, false);
    }

    private ProtobufArrayList(Object[] r3, int r4, boolean r5) {
        super(r5);
        this.f40627b = r3;
        this.f40628c = r4;
    }

    private static Object[] e(int r3) {
        return new Object[r3];
    }

    public static ProtobufArrayList f() {
        return f40626e;
    }

    private void g(int r3) {
        if (r3 < 0) goto L7;
        if (r3 >= this.f40628c) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(i(r3));
    }

    private static int h(int r3) {
        return Math.max(((r3 * 3) / 2) + 1, 10);
    }

    private String i(int r4) {
        return "Index:" + r4 + ", Size:" + this.f40628c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r4) {
        d();
        int r3 = this.f40628c;
        Object[] r5 = this.f40627b;
        if (r3 != r5.length) goto L5;
        this.f40627b = Arrays.copyOf(this.f40627b, h(r5.length));
    L5:
        Object[] r6 = this.f40627b;
        int r7 = this.f40628c;
        this.f40628c = r7 + 1;
        r6[r7] = r4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int r3) {
        g(r3);
        return this.f40627b[r3];
    }

    public ProtobufArrayList k(int r4) {
        if (r4 < this.f40628c) goto L10;
        if (r4 != 0) goto L6;
        Object[] r5 = f40625d;
    L8:
        return new ProtobufArrayList(r5, this.f40628c, true);
    L6:
        r5 = Arrays.copyOf(this.f40627b, r4);
        goto L8
    L10:
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    public /* bridge */ /* synthetic */ Internal.ProtobufList mutableCopyWithCapacity(int r3) {
        return k(r3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object remove(int r5) {
        d();
        g(r5);
        Object[] r3 = this.f40627b;
        Object r4 = r3[r5];
        int r6 = this.f40628c;
        if (r5 >= (r6 - 1)) goto L5;
        System.arraycopy(r3, r5 + 1, r3, r5, (r6 - r5) - 1);
    L5:
        this.f40628c--;
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object set(int r3, Object r4) {
        d();
        g(r3);
        Object[] r5 = this.f40627b;
        Object r6 = r5[r3];
        r5[r3] = r4;
        ((AbstractList) this).modCount++;
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f40628c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int r5, Object r6) {
        d();
        if (r5 < 0) goto L13;
        int r3 = this.f40628c;
        if (r5 > r3) goto L13;
        Object[] r4 = this.f40627b;
        if (r3 >= r4.length) goto L9;
        System.arraycopy(r4, r5, r4, r5 + 1, r3 - r5);
    L10:
        this.f40627b[r5] = r6;
        this.f40628c++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        Object[] r7 = e(h(r4.length));
        System.arraycopy(this.f40627b, 0, r7, 0, r5);
        System.arraycopy(this.f40627b, r5, r7, r5 + 1, this.f40628c - r5);
        this.f40627b = r7;
    L13:
        throw new IndexOutOfBoundsException(i(r5));
    }
}
