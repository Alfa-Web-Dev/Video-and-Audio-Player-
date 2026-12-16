package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Collection;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E> {

    protected class StandardDescendingSet extends Sets.DescendingSet<E> {
    }

    protected ForwardingNavigableSet() {
    }

    @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet
    protected /* bridge */ /* synthetic */ Set Y0() {
        return b1();
    }

    @Override // com.google.common.collect.ForwardingSortedSet
    protected /* bridge */ /* synthetic */ SortedSet a1() {
        return b1();
    }

    protected abstract NavigableSet b1();

    protected SortedSet c1(Object r3) {
        return headSet(r3, false);
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object r3) {
        return b1().ceiling(r3);
    }

    protected SortedSet d1(Object r3, Object r4) {
        return subSet(r3, true, r4, false);
    }

    @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return b1();
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return b1().descendingIterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        return b1().descendingSet();
    }

    protected SortedSet e1(Object r3) {
        return tailSet(r3, true);
    }

    @Override // java.util.NavigableSet
    public Object floor(Object r3) {
        return b1().floor(r3);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object r3, boolean r4) {
        return b1().headSet(r3, r4);
    }

    @Override // java.util.NavigableSet
    public Object higher(Object r3) {
        return b1().higher(r3);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object r3) {
        return b1().lower(r3);
    }

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        return b1().pollFirst();
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        return b1().pollLast();
    }

    @Override // java.util.NavigableSet
    public NavigableSet subSet(Object r3, boolean r4, Object r5, boolean r6) {
        return b1().subSet(r3, r4, r5, r6);
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object r3, boolean r4) {
        return b1().tailSet(r3, r4);
    }

    @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return b1();
    }
}
