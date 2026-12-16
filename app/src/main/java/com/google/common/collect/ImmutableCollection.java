package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.DoNotMock;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public abstract class ImmutableCollection<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[] f36399a = null;

    static abstract class ArrayBasedBuilder<E> extends Builder<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f36400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f36402c;

        ArrayBasedBuilder(int r3) {
            CollectPreconditions.b(r3, "initialCapacity");
            this.f36400a = new Object[r3];
            this.f36401b = 0;
        }

        private void h(int r4) {
            Object[] r3 = this.f36400a;
            if (r3.length >= r4) goto L7;
            this.f36400a = Arrays.copyOf(r3, Builder.d(r3.length, r4));
            this.f36402c = false;
            return;
        L7:
            if (this.f36402c == false) goto L10;
            this.f36400a = (Object[]) r3.clone();
            this.f36402c = false;
            return;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ Builder a(Object r3) {
            return e(r3);
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public Builder b(Iterable r4) {
            if ((r4 instanceof Collection) == false) goto L8;
            Collection r3 = (Collection) r4;
            h(this.f36401b + r3.size());
            if ((r3 instanceof ImmutableCollection) == false) goto L8;
            this.f36401b = ((ImmutableCollection) r3).f(this.f36400a, this.f36401b);
            return this;
        L8:
            super.b(r4);
            return this;
        }

        public ArrayBasedBuilder e(Object r4) {
            Preconditions.t(r4);
            h(this.f36401b + 1);
            Object[] r3 = this.f36400a;
            int r5 = this.f36401b;
            this.f36401b = r5 + 1;
            r3[r5] = r4;
            return this;
        }

        public Builder f(Object... r3) {
            g(r3, r3.length);
            return this;
        }

        final void g(Object[] r4, int r5) {
            ObjectArrays.c(r4, r5);
            h(this.f36401b + r5);
            System.arraycopy(r4, 0, this.f36400a, this.f36401b, r5);
            this.f36401b += r5;
        }
    }

    @DoNotMock
    public static abstract class Builder<E> {
        Builder() {
        }

        static int d(int r3, int r4) {
            if (r4 < 0) goto L10;
            int r5 = (r3 + (r3 >> 1)) + 1;
            if (r5 >= r4) goto L6;
            r5 = Integer.highestOneBit(r4 - 1) << 1;
        L6:
            if (r5 >= 0) goto L11;
            return Integer.MAX_VALUE;
        L11:
            return r5;
        L10:
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }

        public abstract Builder a(Object r3);

        public Builder b(Iterable r3) {
            Iterator r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            a(r4.next());
            goto L4
        L6:
            return this;
        }

        public Builder c(Iterator r3) {
        L3:
            if (r3.hasNext() == false) goto L5;
            a(r3.next());
            goto L3
        L5:
            return this;
        }
    }

    static {
        f36399a = new Object[0];
    }

    ImmutableCollection() {
    }

    @J2ktIncompatible
    private void readObject(ObjectInputStream r3) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object r3);

    public ImmutableList d() {
        if (isEmpty() == false) goto L7;
        return ImmutableList.F();
    L7:
        return ImmutableList.p(toArray());
    }

    int f(Object[] r4, int r5) {
        UnmodifiableIterator r3 = o();
    L4:
        if (r3.hasNext() == false) goto L6;
        r4[r5] = r3.next();
        r5 = r5 + 1;
        goto L4
    L6:
        return r5;
    }

    Object[] g() {
        return null;
    }

    int h() {
        throw new UnsupportedOperationException();
    }

    int i() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return o();
    }

    abstract boolean k();

    public abstract UnmodifiableIterator o();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f36399a);
    }

    @J2ktIncompatible
    Object writeReplace() {
        return new ImmutableList.SerializedForm(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] r4) {
        Preconditions.t(r4);
        int r3 = size();
        if (r4.length >= r3) goto L10;
        Object[] r5 = g();
        if (r5 != null) goto L7;
        r4 = ObjectArrays.g(r4, r3);
    L12:
        f(r4, 0);
        return r4;
    L7:
        return Platform.a(r5, i(), h(), r4);
    L10:
        if (r4.length <= r3) goto L12;
        r4[r3] = null;
        goto L12
    }
}
