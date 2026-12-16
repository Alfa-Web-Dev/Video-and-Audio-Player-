package com.google.firebase.database.collection;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ImmutableSortedSet<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableSortedMap f42960a;

    private static class WrappedEntryIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f42961a;

        public WrappedEntryIterator(Iterator r3) {
            this.f42961a = r3;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f42961a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return ((Map.Entry) this.f42961a.next()).getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f42961a.remove();
        }
    }

    public ImmutableSortedSet(List r3, Comparator r4) {
        this.f42960a = ImmutableSortedMap.Builder.b(r3, Collections.EMPTY_MAP, ImmutableSortedMap.Builder.e(), r4);
    }

    public Iterator a0() {
        return new WrappedEntryIterator(this.f42960a.a0());
    }

    public Object d() {
        return this.f42960a.f();
    }

    public Object e() {
        return this.f42960a.g();
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof ImmutableSortedSet) == true) goto L10;
        return false;
    L10:
        return this.f42960a.equals(((ImmutableSortedSet) r3).f42960a);
    }

    public Object f(Object r3) {
        return this.f42960a.h(r3);
    }

    public ImmutableSortedSet g(Object r4) {
        return new ImmutableSortedSet(this.f42960a.k(r4, null));
    }

    public ImmutableSortedSet h(Object r3) {
        ImmutableSortedMap r4 = this.f42960a.l(r3);
        if (r4 != this.f42960a) goto L6;
        return this;
    L6:
        return new ImmutableSortedSet(r4);
    }

    public int hashCode() {
        return this.f42960a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new WrappedEntryIterator(this.f42960a.iterator());
    }

    private ImmutableSortedSet(ImmutableSortedMap r3) {
        this.f42960a = r3;
    }
}
