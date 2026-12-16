package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractProtobufList<E> extends AbstractList<E> implements Internal.ProtobufList<E> {
    protected static final int DEFAULT_CAPACITY = 10;
    private boolean isMutable;

    AbstractProtobufList() {
        this(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r3) {
        ensureIsMutable();
        return super.add(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r3) {
        ensureIsMutable();
        return super.addAll(r3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ensureIsMutable();
        super.clear();
    }

    protected void ensureIsMutable() {
        if (this.isMutable == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L9;
        return false;
    L9:
        if ((r7 instanceof RandomAccess) == false) goto L11;
        List r8 = (List) r7;
        int r3 = size();
        if (r3 == r8.size()) goto L15;
        return false;
    L15:
        int r4 = 0;
    L16:
        if (r4 >= r3) goto L21;
        if (get(r4).equals(r8.get(r4)) == false) goto L19;
        r4 = r4 + 1;
        goto L16
    L19:
        return false;
    L21:
        return true;
    L11:
        return super.equals(r7);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = size();
        int r4 = 1;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4 = (r4 * 31) + get(r5).hashCode();
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    public boolean isModifiable() {
        return this.isMutable;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    public final void makeImmutable() {
        if (this.isMutable == false) goto L6;
        this.isMutable = false;
        return;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int r3) {
        ensureIsMutable();
        return super.remove(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection r3) {
        ensureIsMutable();
        return super.removeAll(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection r3) {
        ensureIsMutable();
        return super.retainAll(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.List
    public Object set(int r3, Object r4) {
        ensureIsMutable();
        return super.set(r3, r4);
    }

    AbstractProtobufList(boolean r3) {
        this.isMutable = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.List
    public void add(int r3, Object r4) {
        ensureIsMutable();
        super.add(r3, r4);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r3, Collection r4) {
        ensureIsMutable();
        return super.addAll(r3, r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r3) {
        ensureIsMutable();
        int r4 = indexOf(r3);
        if (r4 != (-1)) goto L6;
        return false;
    L6:
        remove(r4);
        return true;
    }
}
