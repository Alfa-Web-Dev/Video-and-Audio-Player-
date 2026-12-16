package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Multisets {

    /* JADX INFO: renamed from: com.google.common.collect.Multisets$1, reason: invalid class name */
    class AnonymousClass1 extends ViewMultiset<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Multiset f36871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Multiset f36872d;

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object r3) {
            if (this.f36871c.contains(r3) == false) goto L5;
            return true;
        L5:
            if (this.f36872d.contains(r3) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // com.google.common.collect.Multiset
        public int count(Object r3) {
            return Math.max(this.f36871c.count(r3), this.f36872d.count(r3));
        }

        @Override // com.google.common.collect.AbstractMultiset
        Set d() {
            return Sets.p(this.f36871c.elementSet(), this.f36872d.elementSet());
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator i() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            if (this.f36871c.isEmpty() == true) goto L5;
            return false;
        L5:
            if (this.f36872d.isEmpty() == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator k() {
            final Iterator r3 = this.f36871c.entrySet().iterator();
            final Iterator r4 = this.f36872d.entrySet().iterator();
            return new C01781(this, r3, r4);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Multisets$2, reason: invalid class name */
    class AnonymousClass2 extends ViewMultiset<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Multiset f36876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Multiset f36877d;

        @Override // com.google.common.collect.Multiset
        public int count(Object r3) {
            int r4 = this.f36876c.count(r3);
            if (r4 != 0) goto L7;
            return 0;
        L7:
            return Math.min(r4, this.f36877d.count(r3));
        }

        @Override // com.google.common.collect.AbstractMultiset
        Set d() {
            return Sets.g(this.f36876c.elementSet(), this.f36877d.elementSet());
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator i() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator k() {
            final Iterator r3 = this.f36876c.entrySet().iterator();
            return new AnonymousClass1(this, r3);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Multisets$3, reason: invalid class name */
    class AnonymousClass3 extends ViewMultiset<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Multiset f36880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Multiset f36881d;

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object r3) {
            if (this.f36880c.contains(r3) == false) goto L5;
            return true;
        L5:
            if (this.f36881d.contains(r3) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // com.google.common.collect.Multiset
        public int count(Object r3) {
            return this.f36880c.count(r3) + this.f36881d.count(r3);
        }

        @Override // com.google.common.collect.AbstractMultiset
        Set d() {
            return Sets.p(this.f36880c.elementSet(), this.f36881d.elementSet());
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator i() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            if (this.f36880c.isEmpty() == true) goto L5;
            return false;
        L5:
            if (this.f36881d.isEmpty() == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator k() {
            final Iterator r3 = this.f36880c.entrySet().iterator();
            final Iterator r4 = this.f36881d.entrySet().iterator();
            return new AnonymousClass1(this, r3, r4);
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return IntMath.i(this.f36880c.size(), this.f36881d.size());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Multisets$4, reason: invalid class name */
    class AnonymousClass4 extends ViewMultiset<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Multiset f36885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Multiset f36886d;

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multiset
        public int count(Object r4) {
            int r3 = this.f36885c.count(r4);
            if (r3 != 0) goto L6;
            return 0;
        L6:
            return Math.max(0, r3 - this.f36886d.count(r4));
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, com.google.common.collect.AbstractMultiset
        int h() {
            return Iterators.K(k());
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator i() {
            final Iterator r3 = this.f36885c.entrySet().iterator();
            return new AnonymousClass1(this, r3);
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator k() {
            final Iterator r3 = this.f36885c.entrySet().iterator();
            return new AnonymousClass2(this, r3);
        }
    }

    static abstract class AbstractEntry<E> implements Multiset.Entry<E> {
        AbstractEntry() {
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof Multiset.Entry) == false) goto L10;
            Multiset.Entry r5 = (Multiset.Entry) r4;
            if (getCount() != r5.getCount()) goto L10;
            if (Objects.a(i(), r5.i()) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            Object r3 = i();
            if (r3 != null) goto L5;
            int r4 = 0;
        L7:
            return r4 ^ getCount();
        L5:
            r4 = r3.hashCode();
            goto L7
        }

        @Override // com.google.common.collect.Multiset.Entry
        public String toString() {
            String r3 = String.valueOf(i());
            int r4 = getCount();
            if (r4 != 1) goto L6;
            return r3;
        L6:
            return r3 + " x " + r4;
        }
    }

    private static final class DecreasingCount implements Comparator<Multiset.Entry<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final DecreasingCount f36891a = null;

        static {
            f36891a = new DecreasingCount();
        }

        private DecreasingCount() {
        }

        public int a(Multiset.Entry r3, Multiset.Entry r4) {
            return r4.getCount() - r3.getCount();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Multiset.Entry<?> r3, Multiset.Entry<?> r4) {
            return a(r3, r4);
        }
    }

    static abstract class ElementSet<E> extends Sets.ImprovedAbstractSet<E> {
        ElementSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            e().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            return e().contains(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection r3) {
            return e().containsAll(r3);
        }

        abstract Multiset e();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return e().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            if (e().E0(r3, Integer.MAX_VALUE) <= 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return e().entrySet().size();
        }
    }

    static abstract class EntrySet<E> extends Sets.ImprovedAbstractSet<Multiset.Entry<E>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            e().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r4) {
            if ((r4 instanceof Multiset.Entry) == false) goto L11;
            Multiset.Entry r5 = (Multiset.Entry) r4;
            if (r5.getCount() > 0) goto L8;
            return false;
        L8:
            if (e().count(r5.i()) != r5.getCount()) goto L11;
            return true;
        L11:
            return false;
        }

        abstract Multiset e();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r4) {
            if ((r4 instanceof Multiset.Entry) == false) goto L8;
            Multiset.Entry r5 = (Multiset.Entry) r4;
            Object r3 = r5.i();
            int r6 = r5.getCount();
            if (r6 == 0) goto L8;
            return e().K(r3, r6, 0);
        L8:
            return false;
        }
    }

    private static final class FilteredMultiset<E> extends ViewMultiset<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Multiset f36892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Predicate f36893d;

        FilteredMultiset(Multiset r3, Predicate r4) {
            super(null);
            this.f36892c = (Multiset) Preconditions.t(r3);
            this.f36893d = (Predicate) Preconditions.t(r4);
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int E0(Object r3, int r4) {
            CollectPreconditions.b(r4, "occurrences");
            if (r4 != 0) goto L7;
            return count(r3);
        L7:
            if (contains(r3) == true) goto L9;
            return 0;
        L9:
            return this.f36892c.E0(r3, r4);
        }

        @Override // com.google.common.collect.Multiset
        public int count(Object r4) {
            int r3 = this.f36892c.count(r4);
            if (r3 > 0) goto L5;
        L7:
            return 0;
        L5:
            if (this.f36893d.apply(r4) == false) goto L7;
            return r3;
        }

        @Override // com.google.common.collect.AbstractMultiset
        Set d() {
            return Sets.d(this.f36892c.elementSet(), this.f36893d);
        }

        @Override // com.google.common.collect.AbstractMultiset
        Set g() {
            return Sets.d(this.f36892c.entrySet(), new AnonymousClass1(this));
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator i() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return o();
        }

        @Override // com.google.common.collect.AbstractMultiset
        Iterator k() {
            throw new AssertionError("should never be called");
        }

        public UnmodifiableIterator o() {
            return Iterators.p(this.f36892c.iterator(), this.f36893d);
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int t(Object r4, int r5) {
            Preconditions.n(this.f36893d.apply(r4), "Element %s does not match predicate %s", r4, this.f36893d);
            return this.f36892c.t(r4, r5);
        }
    }

    static class ImmutableEntry<E> extends AbstractEntry<E> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f36895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f36896b;

        ImmutableEntry(Object r3, int r4) {
            this.f36895a = r3;
            this.f36896b = r4;
            CollectPreconditions.b(r4, "count");
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final int getCount() {
            return this.f36896b;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final Object i() {
            return this.f36895a;
        }
    }

    static final class MultisetIteratorImpl<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Multiset f36897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator f36898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Multiset.Entry f36899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f36900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f36901e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f36902f;

        MultisetIteratorImpl(Multiset r3, Iterator r4) {
            this.f36897a = r3;
            this.f36898b = r4;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f36900d <= 0) goto L5;
            return true;
        L5:
            if (this.f36898b.hasNext() == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext() == false) goto L10;
            if (this.f36900d != 0) goto L7;
            Multiset.Entry r3 = (Multiset.Entry) this.f36898b.next();
            this.f36899c = r3;
            int r4 = r3.getCount();
            this.f36900d = r4;
            this.f36901e = r4;
        L7:
            this.f36900d--;
            this.f36902f = true;
            Multiset.Entry r5 = this.f36899c;
            java.util.Objects.requireNonNull(r5);
            return r5.i();
        L10:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.e(this.f36902f);
            if (this.f36901e != 1) goto L5;
            this.f36898b.remove();
        L6:
            this.f36901e--;
            this.f36902f = false;
            return;
        L5:
            Multiset r3 = this.f36897a;
            Multiset.Entry r4 = this.f36899c;
            java.util.Objects.requireNonNull(r4);
            r3.remove(r4.i());
            goto L6
        }
    }

    static class UnmodifiableMultiset<E> extends ForwardingMultiset<E> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Multiset f36903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        transient Set f36904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        transient Set f36905e;

        UnmodifiableMultiset(Multiset r3) {
            this.f36903c = r3;
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int E0(Object r3, int r4) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public boolean K(Object r3, int r4, int r5) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset
        protected Multiset Y0() {
            return this.f36903c;
        }

        Set Z0() {
            return Collections.unmodifiableSet(this.f36903c.elementSet());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(Object r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public Set elementSet() {
            Set r3 = this.f36904d;
            if (r3 != null) goto L6;
            Set r4 = Z0();
            this.f36904d = r4;
            return r4;
        L6:
            return r3;
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public Set entrySet() {
            Set r3 = this.f36905e;
            if (r3 != null) goto L6;
            Set r4 = Collections.unmodifiableSet(this.f36903c.entrySet());
            this.f36905e = r4;
            return r4;
        L6:
            return r3;
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int i0(Object r3, int r4) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Iterators.N(this.f36903c.iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean remove(Object r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection r3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int t(Object r3, int r4) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }
    }

    private static abstract class ViewMultiset<E> extends AbstractMultiset<E> {
        private ViewMultiset() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            elementSet().clear();
        }

        @Override // com.google.common.collect.AbstractMultiset
        int h() {
            return elementSet().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public Iterator iterator() {
            return Multisets.j(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return Multisets.k(this);
        }

        /* synthetic */ ViewMultiset(AnonymousClass1 r3) {
            this();
        }
    }

    private static boolean a(Multiset r3, AbstractMapBasedMultiset r4) {
        if (r4.isEmpty() == false) goto L6;
        return false;
    L6:
        r4.o(r3);
        return true;
    }

    private static boolean b(Multiset r3, Multiset r4) {
        if ((r4 instanceof AbstractMapBasedMultiset) == false) goto L7;
        return a(r3, (AbstractMapBasedMultiset) r4);
    L7:
        if (r4.isEmpty() == false) goto L10;
        return false;
    L10:
        Iterator r5 = r4.entrySet().iterator();
    L12:
        if (r5.hasNext() == false) goto L14;
        Multiset.Entry r6 = (Multiset.Entry) r5.next();
        r3.t(r6.i(), r6.getCount());
        goto L12
    L14:
        return true;
    }

    static boolean c(Multiset r3, Collection r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        if ((r4 instanceof Multiset) == false) goto L7;
        return b(r3, d(r4));
    L7:
        if (r4.isEmpty() == false) goto L11;
        return false;
    L11:
        return Iterators.a(r3, r4.iterator());
    }

    static Multiset d(Iterable r3) {
        return (Multiset) r3;
    }

    static Iterator e(final Iterator r3) {
        return new AnonymousClass5(r3);
    }

    static boolean f(Multiset r4, Object r5) {
        if (r5 != r4) goto L6;
        return true;
    L6:
        if ((r5 instanceof Multiset) == false) goto L19;
        Multiset r6 = (Multiset) r5;
        if (r4.size() != r6.size()) goto L19;
        if (r4.entrySet().size() != r6.entrySet().size()) goto L19;
        Iterator r7 = r6.entrySet().iterator();
    L14:
        if (r7.hasNext() == false) goto L18;
        Multiset.Entry r3 = (Multiset.Entry) r7.next();
        if (r4.count(r3.i()) == r3.getCount()) goto L14;
        return false;
    L18:
        return true;
    L19:
        return false;
    }

    public static Multiset g(Multiset r3, Predicate r4) {
        if ((r3 instanceof FilteredMultiset) == false) goto L7;
        FilteredMultiset r5 = (FilteredMultiset) r3;
        Predicate r6 = Predicates.c(r5.f36893d, r4);
        return new FilteredMultiset(r5.f36892c, r6);
    L7:
        return new FilteredMultiset(r3, r4);
    }

    public static Multiset.Entry h(Object r3, int r4) {
        return new ImmutableEntry(r3, r4);
    }

    static int i(Iterable r3) {
        if ((r3 instanceof Multiset) == true) goto L5;
        return 11;
    L5:
        return ((Multiset) r3).elementSet().size();
    }

    static Iterator j(Multiset r3) {
        return new MultisetIteratorImpl(r3, r3.entrySet().iterator());
    }

    static int k(Multiset r4) {
        Iterator r5 = r4.entrySet().iterator();
        long r3 = 0;
    L4:
        if (r5.hasNext() == false) goto L7;
        r3 = r3 + ((long) ((Multiset.Entry) r5.next()).getCount());
        goto L4
    L7:
        return Ints.o(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean l(Multiset r3, Collection r4) {
        if ((r4 instanceof Multiset) == false) goto L6;
        r4 = ((Multiset) r4).elementSet();
    L6:
        return r3.elementSet().removeAll(r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean m(Multiset r3, Collection r4) {
        Preconditions.t(r4);
        if ((r4 instanceof Multiset) == false) goto L6;
        r4 = ((Multiset) r4).elementSet();
    L6:
        return r3.elementSet().retainAll(r4);
    }

    static int n(Multiset r3, Object r4, int r5) {
        CollectPreconditions.b(r5, "count");
        int r6 = r3.count(r4);
        int r7 = r5 - r6;
        if (r7 <= 0) goto L6;
        r3.t(r4, r7);
        return r6;
    L6:
        if (r7 >= 0) goto L8;
        r3.E0(r4, -r7);
    L8:
        return r6;
    }

    static boolean o(Multiset r3, Object r4, int r5, int r6) {
        CollectPreconditions.b(r5, "oldCount");
        CollectPreconditions.b(r6, "newCount");
        if (r3.count(r4) != r5) goto L6;
        r3.i0(r4, r6);
        return true;
    L6:
        return false;
    }

    public static Multiset p(Multiset r3) {
        if ((r3 instanceof UnmodifiableMultiset) == false) goto L5;
        return r3;
    L5:
        if ((r3 instanceof ImmutableMultiset) == false) goto L8;
        return r3;
    L8:
        return new UnmodifiableMultiset((Multiset) Preconditions.t(r3));
    }

    public static SortedMultiset q(SortedMultiset r3) {
        return new UnmodifiableSortedMultiset((SortedMultiset) Preconditions.t(r3));
    }
}
