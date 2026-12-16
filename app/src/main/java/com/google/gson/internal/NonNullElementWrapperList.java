package com.google.gson.internal;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class NonNullElementWrapperList<E> extends AbstractList<E> implements RandomAccess {
    private final ArrayList<E> delegate;

    public NonNullElementWrapperList(ArrayList<E> r3) {
        Objects.requireNonNull(r3);
        this.delegate = r3;
    }

    private E nonNull(E r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("Element must be non-null");
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r3, E r4) {
        this.delegate.add(r3, nonNull(r4));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.delegate.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        return this.delegate.contains(r3);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r3) {
        return this.delegate.equals(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int r3) {
        return this.delegate.get(r3);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return this.delegate.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r3) {
        return this.delegate.indexOf(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object r3) {
        return this.delegate.lastIndexOf(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int r3) {
        return this.delegate.remove(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> r3) {
        return this.delegate.removeAll(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> r3) {
        return this.delegate.retainAll(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int r3, E r4) {
        return this.delegate.set(r3, nonNull(r4));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.delegate.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return this.delegate.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r3) {
        return this.delegate.remove(r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] r3) {
        return (T[]) this.delegate.toArray(r3);
    }
}
