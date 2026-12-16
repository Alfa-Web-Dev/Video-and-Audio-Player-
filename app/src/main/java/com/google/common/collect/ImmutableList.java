package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final UnmodifiableListIterator f36410b = null;

    public static final class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {
        public Builder() {
            this(4);
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ ImmutableCollection.Builder a(Object r3) {
            return i(r3);
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder
        public /* bridge */ /* synthetic */ ImmutableCollection.ArrayBasedBuilder e(Object r3) {
            return i(r3);
        }

        public Builder i(Object r3) {
            super.e(r3);
            return this;
        }

        public Builder j(Object... r3) {
            super.f(r3);
            return this;
        }

        public Builder k(Iterable r3) {
            super.b(r3);
            return this;
        }

        public Builder l(Iterator r3) {
            super.c(r3);
            return this;
        }

        public ImmutableList m() {
            this.f36402c = true;
            return ImmutableList.s(this.f36400a, this.f36401b);
        }

        Builder(int r3) {
            super(r3);
        }
    }

    static class Itr<E> extends AbstractIndexedListIterator<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImmutableList f36411c;

        Itr(ImmutableList r3, int r4) {
            super(r3.size(), r4);
            this.f36411c = r3;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        protected Object a(int r3) {
            return this.f36411c.get(r3);
        }
    }

    private static class ReverseImmutableList<E> extends ImmutableList<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient ImmutableList f36412c;

        ReverseImmutableList(ImmutableList r3) {
            this.f36412c = r3;
        }

        private int Z(int r3) {
            return (size() - 1) - r3;
        }

        private int b0(int r3) {
            return size() - r3;
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList T() {
            return this.f36412c;
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList X(int r3, int r4) {
            Preconditions.y(r3, r4, size());
            return this.f36412c.X(b0(r4), b0(r3)).T();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            return this.f36412c.contains(r3);
        }

        @Override // java.util.List
        public Object get(int r3) {
            Preconditions.r(r3, size());
            return this.f36412c.get(Z(r3));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object r3) {
            int r4 = this.f36412c.lastIndexOf(r3);
            if (r4 >= 0) goto L5;
            return -1;
        L5:
            return Z(r4);
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.o();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean k() {
            return this.f36412c.k();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object r3) {
            int r4 = this.f36412c.indexOf(r3);
            if (r4 >= 0) goto L5;
            return -1;
        L5:
            return Z(r4);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36412c.size();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ List subList(int r3, int r4) {
            return X(r3, r4);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int r3) {
            return super.E(r3);
        }
    }

    @J2ktIncompatible
    static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object[] f36413a;

        SerializedForm(Object[] r3) {
            this.f36413a = r3;
        }

        Object readResolve() {
            return ImmutableList.A(this.f36413a);
        }
    }

    class SubList extends ImmutableList<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final transient int f36414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final transient int f36415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ImmutableList f36416e;

        SubList(ImmutableList r3, int r4, int r5) {
            this.f36416e = r3;
            this.f36414c = r4;
            this.f36415d = r5;
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList X(int r3, int r4) {
            Preconditions.y(r3, r4, this.f36415d);
            ImmutableList r5 = this.f36416e;
            int r6 = this.f36414c;
            return r5.X(r3 + r6, r4 + r6);
        }

        @Override // com.google.common.collect.ImmutableCollection
        Object[] g() {
            return this.f36416e.g();
        }

        @Override // java.util.List
        public Object get(int r3) {
            Preconditions.r(r3, this.f36415d);
            return this.f36416e.get(r3 + this.f36414c);
        }

        @Override // com.google.common.collect.ImmutableCollection
        int h() {
            return (this.f36416e.i() + this.f36414c) + this.f36415d;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int i() {
            return this.f36416e.i() + this.f36414c;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.o();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean k() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36415d;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ List subList(int r3, int r4) {
            return X(r3, r4);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int r3) {
            return super.E(r3);
        }
    }

    static {
        f36410b = new Itr(RegularImmutableList.f36956e, 0);
    }

    ImmutableList() {
    }

    public static ImmutableList A(Object[] r3) {
        if (r3.length != 0) goto L7;
        return F();
    L7:
        return w((Object[]) r3.clone());
    }

    public static ImmutableList F() {
        return RegularImmutableList.f36956e;
    }

    public static ImmutableList G(Object r3) {
        return w(new Object[]{r3});
    }

    public static ImmutableList H(Object r3, Object r4) {
        return w(new Object[]{r3, r4});
    }

    public static ImmutableList I(Object r3, Object r4, Object r5) {
        return w(new Object[]{r3, r4, r5});
    }

    public static ImmutableList J(Object r3, Object r4, Object r5, Object r6) {
        return w(new Object[]{r3, r4, r5, r6});
    }

    public static ImmutableList L(Object r3, Object r4, Object r5, Object r6, Object r7) {
        return w(new Object[]{r3, r4, r5, r6, r7});
    }

    public static ImmutableList N(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8) {
        return w(new Object[]{r3, r4, r5, r6, r7, r8});
    }

    public static ImmutableList P(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9) {
        return w(new Object[]{r3, r4, r5, r6, r7, r8, r9});
    }

    public static ImmutableList Q(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10) {
        return w(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10});
    }

    public static ImmutableList R(Object r3, Object r4, Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11) {
        return w(new Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public static ImmutableList S(Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object r11, Object r12, Object r13, Object r14, Object r15, Object r16, Object... r17) {
        if (r17.length > 2147483635) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "the total number of elements must fit in an int");
        Object[] r4 = new Object[r17.length + 12];
        r4[0] = r5;
        r4[1] = r6;
        r4[2] = r7;
        r4[3] = r8;
        r4[4] = r9;
        r4[5] = r10;
        r4[6] = r11;
        r4[7] = r12;
        r4[8] = r13;
        r4[9] = r14;
        r4[10] = r15;
        r4[11] = r16;
        System.arraycopy(r17, 0, r4, 12, r17.length);
        return w(r4);
    L5:
        r3 = false;
        goto L6
    }

    public static ImmutableList W(Comparator r3, Iterable r4) {
        Preconditions.t(r3);
        Object[] r5 = Iterables.t(r4);
        ObjectArrays.b(r5);
        Arrays.sort(r5, r3);
        return p(r5);
    }

    static ImmutableList p(Object[] r3) {
        return s(r3, r3.length);
    }

    @J2ktIncompatible
    private void readObject(ObjectInputStream r3) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    static ImmutableList s(Object[] r3, int r4) {
        if (r4 != 0) goto L6;
        return F();
    L6:
        return new RegularImmutableList(r3, r4);
    }

    public static Builder u() {
        return new Builder();
    }

    public static Builder v(int r3) {
        CollectPreconditions.b(r3, "expectedSize");
        return new Builder(r3);
    }

    private static ImmutableList w(Object... r3) {
        return p(ObjectArrays.b(r3));
    }

    public static ImmutableList x(Iterable r3) {
        Preconditions.t(r3);
        if ((r3 instanceof Collection) == false) goto L7;
        return y((Collection) r3);
    L7:
        return z(r3.iterator());
    }

    public static ImmutableList y(Collection r3) {
        if ((r3 instanceof ImmutableCollection) == false) goto L9;
        ImmutableList r4 = ((ImmutableCollection) r3).d();
        if (r4.k() == true) goto L7;
        return r4;
    L7:
        return p(r4.toArray());
    L9:
        return w(r3.toArray());
    }

    public static ImmutableList z(Iterator r3) {
        if (r3.hasNext() == false) goto L5;
        Object r4 = r3.next();
        if (r3.hasNext() == true) goto L11;
        return G(r4);
    L11:
        return new Builder().i(r4).l(r3).m();
    L5:
        return F();
    }

    public UnmodifiableListIterator C() {
        return E(0);
    }

    public UnmodifiableListIterator E(int r3) {
        Preconditions.w(r3, size());
        if (isEmpty() == false) goto L7;
        return f36410b;
    L7:
        return new Itr(this, r3);
    }

    public ImmutableList T() {
        if (size() > 1) goto L6;
        return this;
    L6:
        return new ReverseImmutableList(this);
    }

    public ImmutableList X(int r3, int r4) {
        Preconditions.y(r3, r4, size());
        int r5 = r4 - r3;
        if (r5 != size()) goto L5;
        return this;
    L5:
        if (r5 != 0) goto L9;
        return F();
    L9:
        return Y(r3, r4);
    }

    ImmutableList Y(int r3, int r4) {
        return new SubList(this, r3, r4 - r3);
    }

    @Override // java.util.List
    public final void add(int r3, Object r4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int r3, Collection r4) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r3) {
        if (indexOf(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final ImmutableList d() {
        return this;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object r3) {
        return Lists.d(this, r3);
    }

    @Override // com.google.common.collect.ImmutableCollection
    int f(Object[] r5, int r6) {
        int r3 = size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L6;
        r5[r6 + r4] = get(r4);
        r4 = r4 + 1;
        goto L3
    L6:
        return r6 + r3;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int r3 = size();
        int r4 = 1;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4 = ~(~((r4 * 31) + get(r5).hashCode()));
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    @Override // java.util.List
    public int indexOf(Object r3) {
        if (r3 != null) goto L6;
        return -1;
    L6:
        return Lists.e(this, r3);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return o();
    }

    @Override // java.util.List
    public int lastIndexOf(Object r3) {
        if (r3 != null) goto L6;
        return -1;
    L6:
        return Lists.g(this, r3);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator() {
        return C();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public UnmodifiableIterator o() {
        return C();
    }

    @Override // java.util.List
    public final Object remove(int r3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int r3, Object r4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ List subList(int r3, int r4) {
        return X(r3, r4);
    }

    @Override // com.google.common.collect.ImmutableCollection
    @J2ktIncompatible
    Object writeReplace() {
        return new SerializedForm(toArray());
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int r3) {
        return E(r3);
    }
}
