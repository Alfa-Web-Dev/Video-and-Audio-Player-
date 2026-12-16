package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Sets {

    /* JADX INFO: renamed from: com.google.common.collect.Sets$4, reason: invalid class name */
    class AnonymousClass4 extends SetView<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f37013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f37014b;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            boolean r4 = this.f37013a.contains(r3);
            return this.f37014b.contains(r3) ^ r4;
        }

        @Override // com.google.common.collect.Sets.SetView
        public UnmodifiableIterator e() {
            final Iterator r3 = this.f37013a.iterator();
            final Iterator r4 = this.f37014b.iterator();
            return new AnonymousClass1(this, r3, r4);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f37013a.equals(this.f37014b);
        }

        @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator r3 = this.f37013a.iterator();
            int r4 = 0;
        L4:
            if (r3.hasNext() == false) goto L8;
            Object r5 = r3.next();
            if (this.f37014b.contains(r5) == true) goto L4;
            r4 = r4 + 1;
            goto L4
        L8:
            Iterator r6 = this.f37014b.iterator();
        L10:
            if (r6.hasNext() == false) goto L14;
            Object r7 = r6.next();
            if (this.f37013a.contains(r7) == true) goto L10;
            r4 = r4 + 1;
            goto L10
        L14:
            return r4;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Sets$5, reason: invalid class name */
    class AnonymousClass5 extends AbstractSet<Set<Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f37018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImmutableMap f37019b;

        /* JADX INFO: renamed from: com.google.common.collect.Sets$5$1, reason: invalid class name */
        class AnonymousClass1 extends AbstractIterator<Set<Object>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final BitSet f37020c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AnonymousClass5 f37021d;

            AnonymousClass1(AnonymousClass5 r3) {
                this.f37021d = r3;
                this.f37020c = new BitSet(r3.f37019b.size());
            }

            @Override // com.google.common.collect.AbstractIterator
            protected /* bridge */ /* synthetic */ Object b() {
                return e();
            }

            protected Set e() {
                if (this.f37020c.isEmpty() == false) goto L5;
                this.f37020c.set(0, this.f37021d.f37018a);
            L10:
                final BitSet r3 = (BitSet) this.f37020c.clone();
                return new C01801(this, r3);
            L5:
                int r4 = this.f37020c.nextSetBit(0);
                int r5 = this.f37020c.nextClearBit(r4);
                if (r5 == this.f37021d.f37019b.size()) goto L8;
                int r6 = (r5 - r4) - 1;
                this.f37020c.set(0, r6);
                this.f37020c.clear(r6, r5);
                this.f37020c.set(r5);
                goto L10
            L8:
                return (Set) c();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r4) {
            if ((r4 instanceof Set) == false) goto L10;
            Set r5 = (Set) r4;
            if (r5.size() != this.f37018a) goto L10;
            if (this.f37019b.s().containsAll(r5) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.a(this.f37019b.size(), this.f37018a);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "Sets.combinations(" + this.f37019b.s() + ", " + this.f37018a + ")";
        }
    }

    private static final class CartesianSet<E> extends ForwardingCollection<List<E>> implements Set<List<E>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient ImmutableList f37026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient CartesianList f37027d;

        /* JADX INFO: renamed from: com.google.common.collect.Sets$CartesianSet$1, reason: invalid class name */
        class AnonymousClass1 extends ImmutableList<List<Object>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ImmutableList f37028c;

            public List Z(int r3) {
                return ((ImmutableSet) this.f37028c.get(r3)).d();
            }

            @Override // java.util.List
            public /* bridge */ /* synthetic */ Object get(int r3) {
                return Z(r3);
            }

            @Override // com.google.common.collect.ImmutableCollection
            boolean k() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return this.f37028c.size();
            }
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean contains(Object r5) {
            if ((r5 instanceof List) == true) goto L5;
            return false;
        L5:
            List r6 = (List) r5;
            if (r6.size() == this.f37026c.size()) goto L8;
            return false;
        L8:
            Iterator<E> r7 = r6.iterator();
            int r3 = 0;
        L10:
            if (r7.hasNext() == false) goto L15;
            if (((ImmutableSet) this.f37026c.get(r3)).contains(r7.next()) == false) goto L13;
            r3 = r3 + 1;
            goto L10
        L13:
            return false;
        L15:
            return true;
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object r3) {
            if ((r3 instanceof CartesianSet) == false) goto L7;
            return this.f37026c.equals(((CartesianSet) r3).f37026c);
        L7:
            return super.equals(r3);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int r3 = 1;
            int r4 = size() - 1;
            int r5 = 0;
        L4:
            if (r5 >= this.f37026c.size()) goto L6;
            r4 = ~(~(r4 * 31));
            r5 = r5 + 1;
            goto L4
        L6:
            UnmodifiableIterator r6 = this.f37026c.o();
        L8:
            if (r6.hasNext() == false) goto L11;
            Set r7 = (Set) r6.next();
            r3 = ~(~((r3 * 31) + ((size() / r7.size()) * r7.hashCode())));
            goto L8
        L11:
            return ~(~(r3 + r4));
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected Collection delegate() {
            return this.f37027d;
        }
    }

    @GwtIncompatible
    static class DescendingSet<E> extends ForwardingNavigableSet<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final NavigableSet f37029c;

        private static Ordering f1(Comparator r3) {
            return Ordering.b(r3).m();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet
        protected /* bridge */ /* synthetic */ Set Y0() {
            return b1();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet
        protected /* bridge */ /* synthetic */ SortedSet a1() {
            return b1();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet
        protected NavigableSet b1() {
            return this.f37029c;
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object ceiling(Object r3) {
            return this.f37029c.floor(r3);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public Comparator comparator() {
            Comparator<? super E> r3 = this.f37029c.comparator();
            if (r3 != null) goto L7;
            return Ordering.g().m();
        L7:
            return f1(r3);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return b1();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Iterator descendingIterator() {
            return this.f37029c.iterator();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet descendingSet() {
            return this.f37029c;
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public Object first() {
            return this.f37029c.last();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object floor(Object r3) {
            return this.f37029c.ceiling(r3);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet headSet(Object r3, boolean r4) {
            return this.f37029c.tailSet(r3, r4).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object higher(Object r3) {
            return this.f37029c.lower(r3);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.f37029c.descendingIterator();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public Object last() {
            return this.f37029c.first();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object lower(Object r3) {
            return this.f37029c.higher(r3);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object pollFirst() {
            return this.f37029c.pollLast();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public Object pollLast() {
            return this.f37029c.pollFirst();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet subSet(Object r3, boolean r4, Object r5, boolean r6) {
            return this.f37029c.subSet(r5, r6, r3, r4).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public NavigableSet tailSet(Object r3, boolean r4) {
            return this.f37029c.headSet(r3, r4).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.ForwardingObject
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return b1();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet headSet(Object r3) {
            return c1(r3);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet subSet(Object r3, Object r4) {
            return d1(r3, r4);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public SortedSet tailSet(Object r3) {
            return e1(r3);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] r3) {
            return standardToArray(r3);
        }
    }

    @GwtIncompatible
    private static class FilteredNavigableSet<E> extends FilteredSortedSet<E> implements NavigableSet<E> {
        FilteredNavigableSet(NavigableSet r3, Predicate r4) {
            super(r3, r4);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object r3) {
            return Iterables.h(d().tailSet(r3, true), this.f36197b, null);
        }

        NavigableSet d() {
            return (NavigableSet) this.f36196a;
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return Iterators.p(d().descendingIterator(), this.f36197b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return Sets.c(d().descendingSet(), this.f36197b);
        }

        @Override // java.util.NavigableSet
        public Object floor(Object r3) {
            return Iterators.r(d().headSet(r3, true).descendingIterator(), this.f36197b, null);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object r3, boolean r4) {
            return Sets.c(d().headSet(r3, r4), this.f36197b);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object r3) {
            return Iterables.h(d().tailSet(r3, false), this.f36197b, null);
        }

        @Override // com.google.common.collect.Sets.FilteredSortedSet, java.util.SortedSet
        public Object last() {
            return Iterators.q(d().descendingIterator(), this.f36197b);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object r3) {
            return Iterators.r(d().headSet(r3, false).descendingIterator(), this.f36197b, null);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterables.n(d(), this.f36197b);
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterables.n(d().descendingSet(), this.f36197b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object r3, boolean r4, Object r5, boolean r6) {
            return Sets.c(d().subSet(r3, r4, r5, r6), this.f36197b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object r3, boolean r4) {
            return Sets.c(d().tailSet(r3, r4), this.f36197b);
        }
    }

    private static class FilteredSet<E> extends Collections2.FilteredCollection<E> implements Set<E> {
        FilteredSet(Set r3, Predicate r4) {
            super(r3, r4);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object r3) {
            return Sets.b(this, r3);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.f(this);
        }
    }

    private static class FilteredSortedSet<E> extends FilteredSet<E> implements SortedSet<E> {
        FilteredSortedSet(SortedSet r3, Predicate r4) {
            super(r3, r4);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return ((SortedSet) this.f36196a).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return Iterators.q(this.f36196a.iterator(), this.f36197b);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object r3) {
            return new FilteredSortedSet(((SortedSet) this.f36196a).headSet(r3), this.f36197b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.SortedSet] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public Object last() {
            ?? r3 = (SortedSet) this.f36196a;
        L3:
            Object r4 = r3.last();
            if (this.f36197b.apply(r4) == true) goto L5;
            r3 = r3.headSet(r4);
            goto L3
        L5:
            return r4;
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object r3, Object r4) {
            return new FilteredSortedSet(((SortedSet) this.f36196a).subSet(r3, r4), this.f36197b);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object r3) {
            return new FilteredSortedSet(((SortedSet) this.f36196a).tailSet(r3), this.f36197b);
        }
    }

    static abstract class ImprovedAbstractSet<E> extends AbstractSet<E> {
        ImprovedAbstractSet() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection r3) {
            return Sets.n(this, r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection r3) {
            return super.retainAll((Collection) Preconditions.t(r3));
        }
    }

    private static final class PowerSet<E> extends AbstractSet<Set<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ImmutableMap f37030a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            if ((r3 instanceof Set) == false) goto L6;
            ImmutableSet r4 = this.f37030a.s();
            return r4.containsAll((Set) r3);
        L6:
            return false;
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object r3) {
            if ((r3 instanceof PowerSet) == false) goto L7;
            return this.f37030a.s().equals(((PowerSet) r3).f37030a.s());
        L7:
            return super.equals(r3);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.f37030a.s().hashCode() << (this.f37030a.size() - 1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            final int r3 = size();
            return new AnonymousClass1(this, r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return 1 << this.f37030a.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "powerSet(" + this.f37030a + ")";
        }
    }

    public static abstract class SetView<E> extends AbstractSet<E> {
        /* synthetic */ SetView(AnonymousClass1 r3) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        public ImmutableSet d() {
            return ImmutableSet.y(this);
        }

        public abstract UnmodifiableIterator e();

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection r3) {
            throw new UnsupportedOperationException();
        }

        private SetView() {
        }
    }

    private static final class SubSet<E> extends AbstractSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap f37032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f37033b;

        SubSet(ImmutableMap r3, int r4) {
            this.f37032a = r3;
            this.f37033b = r4;
        }

        static /* synthetic */ ImmutableMap a(SubSet r3) {
            return r3.f37032a;
        }

        static /* synthetic */ int d(SubSet r3) {
            return r3.f37033b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            Integer r4 = (Integer) this.f37032a.get(r3);
            if (r4 == null) goto L7;
            int r5 = this.f37033b;
            if (((1 << r4.intValue()) & r5) == 0) goto L9;
            return true;
        L9:
            return false;
        L7:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new AnonymousClass1(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Integer.bitCount(this.f37033b);
        }
    }

    static final class UnmodifiableNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final NavigableSet f37037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SortedSet f37038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private transient UnmodifiableNavigableSet f37039e;

        UnmodifiableNavigableSet(NavigableSet r3) {
            this.f37037c = (NavigableSet) Preconditions.t(r3);
            this.f37038d = Collections.unmodifiableSortedSet(r3);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet
        protected /* bridge */ /* synthetic */ Set Y0() {
            return a1();
        }

        @Override // com.google.common.collect.ForwardingSortedSet
        protected SortedSet a1() {
            return this.f37038d;
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object r3) {
            return this.f37037c.ceiling(r3);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return a1();
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return Iterators.N(this.f37037c.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            UnmodifiableNavigableSet r3 = this.f37039e;
            if (r3 != null) goto L6;
            UnmodifiableNavigableSet r4 = new UnmodifiableNavigableSet(this.f37037c.descendingSet());
            this.f37039e = r4;
            r4.f37039e = this;
            return r4;
        L6:
            return r3;
        }

        @Override // java.util.NavigableSet
        public Object floor(Object r3) {
            return this.f37037c.floor(r3);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object r3, boolean r4) {
            return Sets.q(this.f37037c.headSet(r3, r4));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object r3) {
            return this.f37037c.higher(r3);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object r3) {
            return this.f37037c.lower(r3);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object r3, boolean r4, Object r5, boolean r6) {
            return Sets.q(this.f37037c.subSet(r3, r4, r5, r6));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object r3, boolean r4) {
            return Sets.q(this.f37037c.tailSet(r3, r4));
        }

        @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return a1();
        }
    }

    public static SetView a(final Set r3, final Set r4) {
        Preconditions.u(r3, "set1");
        Preconditions.u(r4, "set2");
        return new AnonymousClass3(r3, r4);
    }

    static boolean b(Set r4, Object r5) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static NavigableSet c(NavigableSet r3, Predicate r4) {
        if ((r3 instanceof FilteredSet) == false) goto L7;
        FilteredSet r5 = (FilteredSet) r3;
        Predicate r6 = Predicates.c(r5.f36197b, r4);
        return new FilteredNavigableSet((NavigableSet) r5.f36196a, r6);
    L7:
        return new FilteredNavigableSet((NavigableSet) Preconditions.t(r3), (Predicate) Preconditions.t(r4));
    }

    public static Set d(Set r3, Predicate r4) {
        if ((r3 instanceof SortedSet) == false) goto L7;
        return e((SortedSet) r3, r4);
    L7:
        if ((r3 instanceof FilteredSet) == false) goto L11;
        FilteredSet r5 = (FilteredSet) r3;
        Predicate r6 = Predicates.c(r5.f36197b, r4);
        return new FilteredSet((Set) r5.f36196a, r6);
    L11:
        return new FilteredSet((Set) Preconditions.t(r3), (Predicate) Preconditions.t(r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SortedSet e(SortedSet r3, Predicate r4) {
        if ((r3 instanceof FilteredSet) == false) goto L7;
        FilteredSet r5 = (FilteredSet) r3;
        Predicate r6 = Predicates.c(r5.f36197b, r4);
        return new FilteredSortedSet((SortedSet) r5.f36196a, r6);
    L7:
        return new FilteredSortedSet((SortedSet) Preconditions.t(r3), (Predicate) Preconditions.t(r4));
    }

    static int f(Set r3) {
        Iterator r4 = r3.iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r6 = r4.next();
        if (r6 == null) goto L8;
        int r7 = r6.hashCode();
    L9:
        r5 = ~(~(r5 + r7));
        goto L4
    L8:
        r7 = 0;
        goto L9
    L10:
        return r5;
    }

    public static SetView g(final Set r3, final Set r4) {
        Preconditions.u(r3, "set1");
        Preconditions.u(r4, "set2");
        return new AnonymousClass2(r3, r4);
    }

    public static Set h() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static HashSet i() {
        return new HashSet();
    }

    public static HashSet j(int r3) {
        return new HashSet(Maps.m(r3));
    }

    public static Set k() {
        return Collections.newSetFromMap(Maps.D());
    }

    public static LinkedHashSet l() {
        return new LinkedHashSet();
    }

    public static LinkedHashSet m(Iterable r3) {
        if ((r3 instanceof Collection) == true) goto L5;
        LinkedHashSet r4 = l();
        Iterables.a(r4, r3);
        return r4;
    L5:
        return new LinkedHashSet((Collection) r3);
    }

    static boolean n(Set r3, Collection r4) {
        Preconditions.t(r4);
        if ((r4 instanceof Multiset) == false) goto L6;
        r4 = ((Multiset) r4).elementSet();
    L6:
        if ((r4 instanceof Set) == false) goto L12;
        if (r4.size() <= r3.size()) goto L12;
        return Iterators.G(r3.iterator(), r4);
    L12:
        return o(r3, r4.iterator());
    }

    static boolean o(Set r3, Iterator r4) {
        boolean r5 = false;
    L4:
        if (r4.hasNext() == false) goto L6;
        r5 = r5 | r3.remove(r4.next());
        goto L4
    L6:
        return r5;
    }

    public static SetView p(final Set r3, final Set r4) {
        Preconditions.u(r3, "set1");
        Preconditions.u(r4, "set2");
        return new AnonymousClass1(r3, r4);
    }

    public static NavigableSet q(NavigableSet r3) {
        if ((r3 instanceof ImmutableCollection) == false) goto L5;
        return r3;
    L5:
        if ((r3 instanceof UnmodifiableNavigableSet) == false) goto L8;
        return r3;
    L8:
        return new UnmodifiableNavigableSet(r3);
    }
}
