package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient ImmutableList f36506b;

    public static class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f36507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f36508e;

        public Builder() {
            super(4);
        }

        private void m(Object r6) {
            Objects.requireNonNull(this.f36507d);
            int r3 = this.f36507d.length - 1;
            int r4 = r6.hashCode();
            int r5 = Hashing.c(r4);
        L3:
            int r7 = r5 & r3;
            Object[] r8 = this.f36507d;
            Object r9 = r8[r7];
            if (r9 == null) goto L5;
            if (r9.equals(r6) == true) goto L9;
            r5 = r7 + 1;
            goto L3
        L9:
            return;
        L5:
            r8[r7] = r6;
            this.f36508e += r4;
            super.e(r6);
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
            Preconditions.t(r3);
            if (this.f36507d != null) goto L5;
        L8:
            this.f36507d = null;
            super.e(r3);
            return this;
        L5:
            if (ImmutableSet.v(this.f36401b) > this.f36507d.length) goto L8;
            m(r3);
            return this;
        }

        public Builder j(Object... r4) {
            if (this.f36507d == null) goto L8;
            int r3 = r4.length;
            int r5 = 0;
        L5:
            if (r5 >= r3) goto L7;
            i(r4[r5]);
            r5 = r5 + 1;
            goto L5
        L7:
            return this;
        L8:
            super.f(r4);
            return this;
        }

        public Builder k(Iterable r3) {
            Preconditions.t(r3);
            if (this.f36507d == null) goto L9;
            Iterator r4 = r3.iterator();
        L6:
            if (r4.hasNext() == false) goto L8;
            i(r4.next());
            goto L6
        L8:
            return this;
        L9:
            super.b(r3);
            return this;
        }

        public Builder l(Iterator r3) {
            Preconditions.t(r3);
        L4:
            if (r3.hasNext() == false) goto L6;
            i(r3.next());
            goto L4
        L6:
            return this;
        }

        public ImmutableSet n() {
            int r3 = this.f36401b;
            if (r3 == 0) goto L22;
            if (r3 != 1) goto L7;
            Object r4 = this.f36400a[0];
            Objects.requireNonNull(r4);
            return ImmutableSet.G(r4);
        L7:
            if (this.f36507d != null) goto L9;
        L16:
            ImmutableSet r5 = ImmutableSet.s(this.f36401b, this.f36400a);
            this.f36401b = r5.size();
        L17:
            this.f36402c = true;
            this.f36507d = null;
            return r5;
        L9:
            if (ImmutableSet.v(r3) != this.f36507d.length) goto L16;
            if (ImmutableSet.p(this.f36401b, this.f36400a.length) == false) goto L14;
            Object[] r6 = Arrays.copyOf(this.f36400a, this.f36401b);
        L13:
            Object[] r7 = r6;
            int r8 = this.f36508e;
            Object[] r9 = this.f36507d;
            r5 = new RegularImmutableSet(r7, r8, r9, r9.length - 1, this.f36401b);
            goto L17
        L14:
            r6 = this.f36400a;
            goto L13
        L22:
            return ImmutableSet.F();
        }
    }

    @J2ktIncompatible
    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object[] f36509a;

        SerializedForm(Object[] r3) {
            this.f36509a = r3;
        }

        Object readResolve() {
            return ImmutableSet.A(this.f36509a);
        }
    }

    ImmutableSet() {
    }

    public static ImmutableSet A(Object[] r3) {
        int r4 = r3.length;
        if (r4 == 0) goto L11;
        if (r4 == 1) goto L9;
        return w(r3.length, (Object[]) r3.clone());
    L9:
        return G(r3[0]);
    L11:
        return F();
    }

    public static ImmutableSet F() {
        return RegularImmutableSet.f36981i;
    }

    public static ImmutableSet G(Object r3) {
        return new SingletonImmutableSet(r3);
    }

    public static ImmutableSet H(Object r3, Object r4) {
        return w(2, new Object[]{r3, r4});
    }

    public static ImmutableSet I(Object r3, Object r4, Object r5) {
        return w(3, new Object[]{r3, r4, r5});
    }

    public static ImmutableSet J(Object r3, Object r4, Object r5, Object r6, Object r7) {
        return w(5, new Object[]{r3, r4, r5, r6, r7});
    }

    public static ImmutableSet L(Object r5, Object r6, Object r7, Object r8, Object r9, Object r10, Object... r11) {
        if (r11.length > 2147483641) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "the total number of elements must fit in an int");
        int r4 = r11.length + 6;
        Object[] r12 = new Object[r4];
        r12[0] = r5;
        r12[1] = r6;
        r12[2] = r7;
        r12[3] = r8;
        r12[4] = r9;
        r12[5] = r10;
        System.arraycopy(r11, 0, r12, 6, r11.length);
        return w(r4, r12);
    L5:
        r3 = false;
        goto L6
    }

    private static boolean N(int r3, int r4) {
        if (r3 >= ((r4 >> 1) + (r4 >> 2))) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ boolean p(int r3, int r4) {
        return N(r3, r4);
    }

    @J2ktIncompatible
    private void readObject(ObjectInputStream r3) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    static /* synthetic */ ImmutableSet s(int r3, Object[] r4) {
        return w(r3, r4);
    }

    public static Builder u() {
        return new Builder();
    }

    static int v(int r5) {
        int r6 = Math.max(r5, 2);
        boolean r3 = true;
        if (r6 >= 751619276) goto L10;
        int r4 = Integer.highestOneBit(r6 - 1) << 1;
    L6:
        if ((((double) r4) * 0.7d) >= r6) goto L8;
        r4 = r4 << 1;
        goto L6
    L8:
        return r4;
    L10:
        if (r6 < 1073741824) goto L13;
        r3 = false;
    L13:
        Preconditions.e(r3, "collection too large");
        return 1073741824;
    }

    private static ImmutableSet w(int r13, Object... r14) {
        if (r13 == 0) goto L31;
        if (r13 == 1) goto L28;
        int r3 = v(r13);
        Object[] r6 = new Object[r3];
        int r7 = r3 - 1;
        int r4 = 0;
        int r5 = 0;
        int r8 = 0;
    L6:
        if (r4 >= r13) goto L15;
        Object r9 = ObjectArrays.a(r14[r4], r4);
        int r10 = r9.hashCode();
        int r11 = Hashing.c(r10);
    L8:
        int r12 = r11 & r7;
        Object r15 = r6[r12];
        if (r15 == null) goto L10;
        if (r15.equals(r9) == true) goto L13;
        r11 = r11 + 1;
    L13:
        r4 = r4 + 1;
        goto L6
    L10:
        r14[r8] = r9;
        r6[r12] = r9;
        r5 = r5 + r10;
        r8 = r8 + 1;
        goto L13
    L15:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L20;
        Object r16 = r14[0];
        Objects.requireNonNull(r16);
        return new SingletonImmutableSet(r16);
    L20:
        if (v(r8) >= (r3 / 2)) goto L24;
        return w(r8, r14);
    L24:
        if (N(r8, r14.length) == false) goto L27;
        r14 = Arrays.copyOf(r14, r8);
    L27:
        return new RegularImmutableSet(r14, r5, r6, r7, r8);
    L28:
        Object r17 = r14[0];
        Objects.requireNonNull(r17);
        return G(r17);
    L31:
        return F();
    }

    public static ImmutableSet x(Iterable r3) {
        if ((r3 instanceof Collection) == false) goto L7;
        return y((Collection) r3);
    L7:
        return z(r3.iterator());
    }

    public static ImmutableSet y(Collection r3) {
        if ((r3 instanceof ImmutableSet) == true) goto L5;
    L9:
        Object[] r4 = r3.toArray();
        return w(r4.length, r4);
    L5:
        if ((r3 instanceof SortedSet) == true) goto L9;
        ImmutableSet r5 = (ImmutableSet) r3;
        if (r5.k() == true) goto L9;
        return r5;
    }

    public static ImmutableSet z(Iterator r3) {
        if (r3.hasNext() == false) goto L5;
        Object r4 = r3.next();
        if (r3.hasNext() == true) goto L11;
        return G(r4);
    L11:
        return new Builder().i(r4).l(r3).n();
    L5:
        return F();
    }

    ImmutableList C() {
        return ImmutableList.p(toArray());
    }

    boolean E() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList d() {
        ImmutableList r3 = this.f36506b;
        if (r3 != null) goto L6;
        ImmutableList r4 = C();
        this.f36506b = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof ImmutableSet) == false) goto L16;
        if (E() == false) goto L16;
        if (((ImmutableSet) r3).E() == false) goto L16;
        if (hashCode() == r3.hashCode()) goto L16;
        return false;
    L16:
        return Sets.b(this, r3);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.f(this);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return o();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public abstract UnmodifiableIterator o();

    @Override // com.google.common.collect.ImmutableCollection
    @J2ktIncompatible
    Object writeReplace() {
        return new SerializedForm(toArray());
    }
}
