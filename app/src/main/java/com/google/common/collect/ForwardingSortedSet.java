package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedSet<E> extends ForwardingSet<E> implements SortedSet<E> {
    protected ForwardingSortedSet() {
    }

    @Override // com.google.common.collect.ForwardingSet
    protected /* bridge */ /* synthetic */ Set Y0() {
        return a1();
    }

    protected abstract SortedSet a1();

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return a1().comparator();
    }

    @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return a1();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return a1().first();
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object r3) {
        return a1().headSet(r3);
    }

    @Override // java.util.SortedSet
    public Object last() {
        return a1().last();
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object r3, Object r4) {
        return a1().subSet(r3, r4);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object r3) {
        return a1().tailSet(r3);
    }

    @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return a1();
    }
}
