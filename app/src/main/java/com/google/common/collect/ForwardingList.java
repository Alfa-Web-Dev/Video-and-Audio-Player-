package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingList<E> extends ForwardingCollection<E> implements List<E> {
    protected ForwardingList() {
    }

    protected abstract List Y0();

    public void add(int r3, Object r4) {
        Y0().add(r3, r4);
    }

    public boolean addAll(int r3, Collection r4) {
        return Y0().addAll(r3, r4);
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Y0();
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object r3) {
        if (r3 != this) goto L4;
        return true;
    L4:
        if (Y0().equals(r3) == true) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // java.util.List
    public Object get(int r3) {
        return Y0().get(r3);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return Y0().hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object r3) {
        return Y0().indexOf(r3);
    }

    @Override // java.util.List
    public int lastIndexOf(Object r3) {
        return Y0().lastIndexOf(r3);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return Y0().listIterator();
    }

    @Override // java.util.List
    public Object remove(int r3) {
        return Y0().remove(r3);
    }

    @Override // java.util.List
    public Object set(int r3, Object r4) {
        return Y0().set(r3, r4);
    }

    @Override // java.util.List
    public List subList(int r3, int r4) {
        return Y0().subList(r3, r4);
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return Y0();
    }

    @Override // java.util.List
    public ListIterator listIterator(int r3) {
        return Y0().listIterator(r3);
    }
}
