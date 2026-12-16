package org.objectweb.asm.tree.analysis;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class SmallSet<T> extends AbstractSet<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f99652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f99653b;

    static class IteratorImpl<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f99654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f99655b;

        IteratorImpl(Object r3, Object r4) {
            this.f99654a = r3;
            this.f99655b = r4;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f99654a == null) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            Object r3 = this.f99654a;
            if (r3 == null) goto L7;
            this.f99654a = this.f99655b;
            this.f99655b = null;
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new IteratorImpl(this.f99652a, this.f99653b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        if (this.f99652a != null) goto L7;
        return 0;
    L7:
        if (this.f99653b != null) goto L10;
        return 1;
    L10:
        return 2;
    }
}
