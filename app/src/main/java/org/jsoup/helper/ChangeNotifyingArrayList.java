package org.jsoup.helper;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ChangeNotifyingArrayList<E> extends ArrayList<E> {
    public ChangeNotifyingArrayList(int r3) {
        super(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object r3) {
        g();
        return super.add(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection r3) {
        g();
        return super.addAll(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        g();
        super.clear();
    }

    public abstract void g();

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object remove(int r3) {
        g();
        return super.remove(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection r3) {
        g();
        return super.removeAll(r3);
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        g();
        super.removeRange(r3, r4);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection r3) {
        g();
        return super.retainAll(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int r3, Object r4) {
        g();
        return super.set(r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int r3, Object r4) {
        g();
        super.add(r3, r4);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int r3, Collection r4) {
        g();
        return super.addAll(r3, r4);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r3) {
        g();
        return super.remove(r3);
    }
}
