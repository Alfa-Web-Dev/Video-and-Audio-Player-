package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements Multiset<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient ImmutableList f36464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient ImmutableSet f36465c;

    public static class Builder<E> extends ImmutableCollection.Builder<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ObjectCountHashMap f36469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f36470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f36471c;

        Builder(int r3) {
            this.f36470b = false;
            this.f36471c = false;
            this.f36469a = ObjectCountHashMap.c(r3);
        }

        static ObjectCountHashMap i(Iterable r3) {
            if ((r3 instanceof RegularImmutableMultiset) == false) goto L7;
            return ((RegularImmutableMultiset) r3).f36974d;
        L7:
            if ((r3 instanceof AbstractMapBasedMultiset) == true) goto L9;
            return null;
        L9:
            return ((AbstractMapBasedMultiset) r3).f36133c;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ ImmutableCollection.Builder a(Object r3) {
            return e(r3);
        }

        public Builder e(Object r3) {
            return g(r3, 1);
        }

        public Builder f(Iterable r4) {
            Objects.requireNonNull(this.f36469a);
            if ((r4 instanceof Multiset) == false) goto L14;
            Multiset r5 = Multisets.d(r4);
            ObjectCountHashMap r3 = i(r5);
            if (r3 == null) goto L9;
            ObjectCountHashMap r6 = this.f36469a;
            r6.d(Math.max(r6.C(), r3.C()));
            int r7 = r3.e();
        L7:
            if (r7 < 0) goto L13;
            g(r3.i(r7), r3.k(r7));
            r7 = r3.s(r7);
        L13:
            return this;
        L9:
            Set r8 = r5.entrySet();
            ObjectCountHashMap r9 = this.f36469a;
            r9.d(Math.max(r9.C(), r8.size()));
            Iterator<E> r10 = r5.entrySet().iterator();
        L11:
            if (r10.hasNext() == false) goto L13;
            Multiset.Entry r11 = (Multiset.Entry) r10.next();
            g(r11.i(), r11.getCount());
            goto L11
        L14:
            super.b(r4);
            return this;
        }

        public Builder g(Object r4, int r5) {
            Objects.requireNonNull(this.f36469a);
            if (r5 != 0) goto L6;
            return this;
        L6:
            if (this.f36470b == false) goto L8;
            this.f36469a = new ObjectCountHashMap(this.f36469a);
            this.f36471c = false;
        L8:
            this.f36470b = false;
            Preconditions.t(r4);
            ObjectCountHashMap r3 = this.f36469a;
            r3.u(r4, r5 + r3.f(r4));
            return this;
        }

        public ImmutableMultiset h() {
            Objects.requireNonNull(this.f36469a);
            if (this.f36469a.C() != 0) goto L7;
            return ImmutableMultiset.x();
        L7:
            if (this.f36471c == false) goto L9;
            this.f36469a = new ObjectCountHashMap(this.f36469a);
            this.f36471c = false;
        L9:
            this.f36470b = true;
            return new RegularImmutableMultiset(this.f36469a);
        }

        Builder(boolean r3) {
            this.f36470b = false;
            this.f36471c = false;
            this.f36469a = null;
        }
    }

    private final class EntrySet extends IndexedImmutableSet<Multiset.Entry<E>> {

        @J2ktIncompatible
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ImmutableMultiset f36472c;

        private EntrySet(ImmutableMultiset r3) {
            this.f36472c = r3;
        }

        @J2ktIncompatible
        @GwtIncompatible
        private void readObject(ObjectInputStream r3) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        Multiset.Entry P(int r3) {
            return this.f36472c.w(r3);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r4) {
            if ((r4 instanceof Multiset.Entry) == false) goto L11;
            Multiset.Entry r5 = (Multiset.Entry) r4;
            if (r5.getCount() > 0) goto L8;
            return false;
        L8:
            if (this.f36472c.count(r5.i()) != r5.getCount()) goto L11;
            return true;
        L11:
            return false;
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        /* bridge */ /* synthetic */ Object get(int r3) {
            return P(r3);
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.f36472c.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean k() {
            return this.f36472c.k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f36472c.u().size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        @J2ktIncompatible
        @GwtIncompatible
        Object writeReplace() {
            return new EntrySetSerializedForm(this.f36472c);
        }

        /* synthetic */ EntrySet(ImmutableMultiset r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    @GwtIncompatible
    @J2ktIncompatible
    static class EntrySetSerializedForm<E> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ImmutableMultiset f36473a;

        EntrySetSerializedForm(ImmutableMultiset r3) {
            this.f36473a = r3;
        }

        Object readResolve() {
            return this.f36473a.v();
        }
    }

    ImmutableMultiset() {
    }

    public static ImmutableMultiset p(Iterable r3) {
        if ((r3 instanceof ImmutableMultiset) == false) goto L7;
        ImmutableMultiset r4 = (ImmutableMultiset) r3;
        if (r4.k() == true) goto L7;
        return r4;
    L7:
        Builder r5 = new Builder(Multisets.i(r3));
        r5.f(r3);
        return r5.h();
    }

    @J2ktIncompatible
    @GwtIncompatible
    private void readObject(ObjectInputStream r3) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private ImmutableSet s() {
        if (isEmpty() == false) goto L7;
        return ImmutableSet.F();
    L7:
        return new EntrySet(this, null);
    }

    public static ImmutableMultiset x() {
        return RegularImmutableMultiset.f36973g;
    }

    @Override // com.google.common.collect.Multiset
    public final int E0(Object r3, int r4) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    public final boolean K(Object r3, int r4, int r5) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object r3) {
        if (count(r3) <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList d() {
        ImmutableList r3 = this.f36464b;
        if (r3 != null) goto L6;
        ImmutableList r4 = super.d();
        this.f36464b = r4;
        return r4;
    L6:
        return r3;
    }

    public /* bridge */ /* synthetic */ Set elementSet() {
        return u();
    }

    @Override // com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ Set entrySet() {
        return v();
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public boolean equals(Object r3) {
        return Multisets.f(this, r3);
    }

    @Override // com.google.common.collect.ImmutableCollection
    int f(Object[] r5, int r6) {
        UnmodifiableIterator r3 = v().o();
    L4:
        if (r3.hasNext() == false) goto L6;
        Multiset.Entry r4 = (Multiset.Entry) r3.next();
        Arrays.fill(r5, r6, r4.getCount() + r6, r4.i());
        r6 = r6 + r4.getCount();
        goto L4
    L6:
        return r6;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public int hashCode() {
        return Sets.f(v());
    }

    @Override // com.google.common.collect.Multiset
    public final int i0(Object r3, int r4) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return o();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public UnmodifiableIterator o() {
        final UnmodifiableIterator r3 = v().o();
        return new AnonymousClass1(this, r3);
    }

    @Override // com.google.common.collect.Multiset
    public final int t(Object r3, int r4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return v().toString();
    }

    public abstract ImmutableSet u();

    public ImmutableSet v() {
        ImmutableSet r3 = this.f36465c;
        if (r3 != null) goto L6;
        ImmutableSet r4 = s();
        this.f36465c = r4;
        return r4;
    L6:
        return r3;
    }

    abstract Multiset.Entry w(int r3);

    @Override // com.google.common.collect.ImmutableCollection
    @J2ktIncompatible
    @GwtIncompatible
    abstract Object writeReplace();
}
