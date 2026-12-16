package com.bytedance.adsdk.nf;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
abstract class qi<K, V> {
    qi<K, V>.nf nf;

    final class nf implements Set<K> {
        final /* synthetic */ qi qam;

        nf(qi r3) {
            this.qam = r3;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            this.qam.lej();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object r3) {
            if (this.qam.qam(r3) < 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> r3) {
            return qi.qam(this.qam.nf(), r3);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object r3) {
            return qi.qam(this, r3);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int r3 = this.qam.qam() - 1;
            int r4 = 0;
        L3:
            if (r3 < 0) goto L9;
            Object r5 = this.qam.qam(r3, 0);
            if (r5 != null) goto L7;
            int r6 = 0;
        L8:
            r4 = r4 + r6;
            r3 = r3 - 1;
            goto L3
        L7:
            r6 = r5.hashCode();
            goto L8
        L9:
            return r4;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            if (this.qam.qam() != 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new qam(this.qam, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object r3) {
            int r4 = this.qam.qam(r3);
            if (r4 < 0) goto L6;
            this.qam.qam(r4);
            return true;
        L6:
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> r3) {
            return qi.nf(this.qam.nf(), r3);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> r3) {
            return qi.lej(this.qam.nf(), r3);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return this.qam.qam();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return this.qam.nf(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] r3) {
            return (T[]) this.qam.qam(r3, 0);
        }
    }

    final class qam<T> implements Iterator<T> {
        final /* synthetic */ qi jdl;
        int lej;
        int nf;
        final int qam;
        boolean sh;

        qam(qi r3, int r4) {
            this.jdl = r3;
            this.sh = false;
            this.qam = r4;
            this.nf = r3.qam();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.lej >= this.nf) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext() == false) goto L7;
            T r3 = (T) this.jdl.qam(this.lej, this.qam);
            this.lej++;
            this.sh = true;
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.sh == false) goto L7;
            int r3 = this.lej - 1;
            this.lej = r3;
            this.nf--;
            this.sh = false;
            this.jdl.qam(r3);
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    qi() {
    }

    public static <K, V> boolean lej(Map<K, V> r3, Collection<?> r4) {
        int r5 = r3.size();
        Iterator<K> r6 = r3.keySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        if (r4.contains(r6.next()) == true) goto L4;
        r6.remove();
        goto L4
    L9:
        if (r5 == r3.size()) goto L12;
        return true;
    L12:
        return false;
    }

    public static <K, V> boolean nf(Map<K, V> r3, Collection<?> r4) {
        int r5 = r3.size();
        Iterator<?> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L7;
        r3.remove(r6.next());
        goto L4
    L7:
        if (r5 == r3.size()) goto L10;
        return true;
    L10:
        return false;
    }

    public static <K, V> boolean qam(Map<K, V> r3, Collection<?> r4) {
        Iterator<?> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        if (r3.containsKey(r5.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    protected abstract void lej();

    protected abstract Map<K, V> nf();

    protected abstract int qam();

    protected abstract int qam(Object r3);

    protected abstract Object qam(int r3, int r4);

    protected abstract void qam(int r3);

    public Set<K> sh() {
        if (this.nf != null) goto L6;
        this.nf = new nf(this);
    L6:
        return this.nf;
    }

    public <T> T[] qam(T[] r4, int r5) {
        int r3 = qam();
        if (r4.length >= r3) goto L5;
        r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), r3));
    L5:
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L9;
        T[] r7 = r4;
        r7[r6] = qam(r6, r5);
        r6 = r6 + 1;
        goto L6
    L9:
        if (r4.length <= r3) goto L11;
        r4[r3] = null;
    L11:
        return r4;
    }

    public Object[] nf(int r5) {
        int r3 = qam();
        Object[] r4 = new Object[r3];
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4[r6] = qam(r6, r5);
        r6 = r6 + 1;
        goto L3
    L5:
        return r4;
    }

    public static <T> boolean qam(Set<T> r4, Object r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L13;
        Set r6 = (Set) r5;
        if (r4.size() != r6.size()) goto L13;
        if (r4.containsAll(r6) == false) goto L13;
        return true;
    L13:
        return false;
    }
}
