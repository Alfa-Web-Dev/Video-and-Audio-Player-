package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMultiset<E> extends AbstractCollection<E> implements Multiset<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f36148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f36149b;

    class ElementSet extends Multisets.ElementSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractMultiset f36150a;

        ElementSet(AbstractMultiset r3) {
            this.f36150a = r3;
        }

        @Override // com.google.common.collect.Multisets.ElementSet
        Multiset e() {
            return this.f36150a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.f36150a.i();
        }
    }

    class EntrySet extends Multisets.EntrySet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractMultiset f36151a;

        EntrySet(AbstractMultiset r3) {
            this.f36151a = r3;
        }

        @Override // com.google.common.collect.Multisets.EntrySet
        Multiset e() {
            return this.f36151a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.f36151a.k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f36151a.h();
        }
    }

    AbstractMultiset() {
    }

    public int E0(Object r3, int r4) {
        throw new UnsupportedOperationException();
    }

    public boolean K(Object r3, int r4, int r5) {
        return Multisets.o(this, r3, r4, r5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object r3) {
        t(r3, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection r3) {
        return Multisets.c(this, r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public boolean contains(Object r3) {
        if (count(r3) <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    Set d() {
        return new ElementSet(this);
    }

    @Override // com.google.common.collect.Multiset
    public Set elementSet() {
        Set r3 = this.f36148a;
        if (r3 != null) goto L6;
        Set r4 = d();
        this.f36148a = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.Multiset
    public Set entrySet() {
        Set r3 = this.f36149b;
        if (r3 != null) goto L6;
        Set r4 = g();
        this.f36149b = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final boolean equals(Object r3) {
        return Multisets.f(this, r3);
    }

    Set g() {
        return new EntrySet(this);
    }

    abstract int h();

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final int hashCode() {
        return entrySet().hashCode();
    }

    abstract Iterator i();

    public int i0(Object r3, int r4) {
        return Multisets.n(this, r3, r4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    abstract Iterator k();

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public final boolean remove(Object r3) {
        if (E0(r3, 1) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection r3) {
        return Multisets.l(this, r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection r3) {
        return Multisets.m(this, r3);
    }

    public int t(Object r3, int r4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
