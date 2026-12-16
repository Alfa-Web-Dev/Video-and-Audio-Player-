package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMapBasedMultiset<E> extends AbstractMultiset<E> implements Serializable {

    @J2ktIncompatible
    @GwtIncompatible
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient ObjectCountHashMap f36133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient long f36134d;

    abstract class Itr<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultiset f36140d;

        Itr(AbstractMapBasedMultiset r3) {
            this.f36140d = r3;
            this.f36137a = r3.f36133c.e();
            this.f36138b = -1;
            this.f36139c = r3.f36133c.f36918d;
        }

        private void b() {
            if (this.f36140d.f36133c.f36918d != this.f36139c) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        abstract Object c(int r3);

        @Override // java.util.Iterator
        public boolean hasNext() {
            b();
            if (this.f36137a < 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext() == false) goto L7;
            Object r3 = c(this.f36137a);
            int r4 = this.f36137a;
            this.f36138b = r4;
            this.f36137a = this.f36140d.f36133c.s(r4);
            return r3;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            b();
            if (this.f36138b == (-1)) goto L5;
            boolean r3 = true;
        L6:
            CollectPreconditions.e(r3);
            AbstractMapBasedMultiset r4 = this.f36140d;
            r4.f36134d -= (long) r4.f36133c.x(this.f36138b);
            this.f36137a = this.f36140d.f36133c.t(this.f36137a, this.f36138b);
            this.f36138b = -1;
            this.f36139c = this.f36140d.f36133c.f36918d;
            return;
        L5:
            r3 = false;
            goto L6
        }
    }

    AbstractMapBasedMultiset(int r3) {
        this.f36133c = p(r3);
    }

    @J2ktIncompatible
    @GwtIncompatible
    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        int r4 = Serialization.h(r3);
        this.f36133c = p(3);
        Serialization.g(this, r3, r4);
    }

    @J2ktIncompatible
    @GwtIncompatible
    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        Serialization.k(this, r3);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int E0(Object r4, int r5) {
        if (r5 != 0) goto L6;
        return count(r4);
    L6:
        if (r5 <= 0) goto L8;
        boolean r3 = true;
    L9:
        Preconditions.g(r3, "occurrences cannot be negative: %s", r5);
        int r6 = this.f36133c.m(r4);
        if (r6 != (-1)) goto L12;
        return 0;
    L12:
        int r7 = this.f36133c.k(r6);
        if (r7 <= r5) goto L15;
        this.f36133c.B(r6, r7 - r5);
    L16:
        this.f36134d -= (long) r5;
        return r7;
    L15:
        this.f36133c.x(r6);
        r5 = r7;
        goto L16
    L8:
        r3 = false;
        goto L9
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final boolean K(Object r5, int r6, int r7) {
        CollectPreconditions.b(r6, "oldCount");
        CollectPreconditions.b(r7, "newCount");
        int r3 = this.f36133c.m(r5);
        if (r3 != (-1)) goto L10;
        if (r6 == 0) goto L6;
        return false;
    L6:
        if (r7 <= 0) goto L8;
        this.f36133c.u(r5, r7);
        this.f36134d += (long) r7;
    L8:
        return true;
    L10:
        if (this.f36133c.k(r3) == r6) goto L12;
        return false;
    L12:
        if (r7 != 0) goto L14;
        this.f36133c.x(r3);
        this.f36134d -= (long) r6;
    L15:
        return true;
    L14:
        this.f36133c.B(r3, r7);
        this.f36134d += (long) (r7 - r6);
        goto L15
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f36133c.a();
        this.f36134d = 0;
    }

    @Override // com.google.common.collect.Multiset
    public final int count(Object r3) {
        return this.f36133c.f(r3);
    }

    @Override // com.google.common.collect.AbstractMultiset
    final int h() {
        return this.f36133c.C();
    }

    @Override // com.google.common.collect.AbstractMultiset
    final Iterator i() {
        return new AnonymousClass1(this);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int i0(Object r5, int r6) {
        CollectPreconditions.b(r6, "count");
        ObjectCountHashMap r3 = this.f36133c;
        if (r6 != 0) goto L5;
        int r7 = r3.v(r5);
    L6:
        this.f36134d += (long) (r6 - r7);
        return r7;
    L5:
        r7 = r3.u(r5, r6);
        goto L6
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public final Iterator iterator() {
        return Multisets.j(this);
    }

    @Override // com.google.common.collect.AbstractMultiset
    final Iterator k() {
        return new AnonymousClass2(this);
    }

    void o(Multiset r4) {
        Preconditions.t(r4);
        int r3 = this.f36133c.e();
    L3:
        if (r3 < 0) goto L5;
        r4.t(this.f36133c.i(r3), this.f36133c.k(r3));
        r3 = this.f36133c.s(r3);
        goto L3
    }

    abstract ObjectCountHashMap p(int r3);

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public final int size() {
        return Ints.o(this.f36134d);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int t(Object r10, int r11) {
        if (r11 == 0) goto L4;
        boolean r3 = true;
        if (r11 <= 0) goto L8;
        boolean r4 = true;
    L9:
        Preconditions.g(r4, "occurrences cannot be negative: %s", r11);
        int r5 = this.f36133c.m(r10);
        if (r5 != (-1)) goto L13;
        this.f36133c.u(r10, r11);
        this.f36134d += (long) r11;
        return 0;
    L13:
        int r12 = this.f36133c.k(r5);
        long r6 = r11;
        long r7 = ((long) r12) + r6;
        if (r7 <= 2147483647L) goto L17;
        r3 = false;
    L17:
        Preconditions.i(r3, "too many occurrences: %s", r7);
        this.f36133c.B(r5, (int) r7);
        this.f36134d += r6;
        return r12;
    L8:
        r4 = false;
        goto L9
    L4:
        return count(r10);
    }
}
