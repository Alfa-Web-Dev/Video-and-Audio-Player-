package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMapBasedMultimap<K, V> extends AbstractMultimap<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient Map f36098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int f36099g;

    private class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final transient Map f36100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36101e;

        class AsMapEntries extends Maps.EntrySet<K, Collection<V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AsMap f36102a;

            AsMapEntries(AsMap r3) {
                this.f36102a = r3;
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object r3) {
                return Collections2.g(this.f36102a.f36100d.entrySet(), r3);
            }

            @Override // com.google.common.collect.Maps.EntrySet
            Map e() {
                return this.f36102a;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new AsMapIterator(this.f36102a);
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object r3) {
                if (contains(r3) == true) goto L6;
                return false;
            L6:
                Map.Entry r4 = (Map.Entry) r3;
                Objects.requireNonNull(r4);
                AbstractMapBasedMultimap.w(this.f36102a.f36101e, r4.getKey());
                return true;
            }
        }

        class AsMapIterator implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator f36103a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Collection f36104b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AsMap f36105c;

            AsMapIterator(AsMap r3) {
                this.f36105c = r3;
                this.f36103a = r3.f36100d.entrySet().iterator();
            }

            public Map.Entry b() {
                Map.Entry r3 = (Map.Entry) this.f36103a.next();
                this.f36104b = (Collection) r3.getValue();
                return this.f36105c.f(r3);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f36103a.hasNext();
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ Object next() {
                return b();
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.f36104b == null) goto L5;
                boolean r3 = true;
            L6:
                Preconditions.A(r3, "no calls to next() since the last call to remove()");
                this.f36103a.remove();
                AbstractMapBasedMultimap.v(this.f36105c.f36101e, this.f36104b.size());
                this.f36104b.clear();
                this.f36104b = null;
                return;
            L5:
                r3 = false;
                goto L6
            }
        }

        AsMap(AbstractMapBasedMultimap r3, Map r4) {
            this.f36101e = r3;
            this.f36100d = r4;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        protected Set a() {
            return new AsMapEntries(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f36100d != AbstractMapBasedMultimap.q(this.f36101e)) goto L6;
            this.f36101e.clear();
            return;
        L6:
            Iterators.e(new AsMapIterator(this));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object r3) {
            return Maps.M(this.f36100d, r3);
        }

        public Collection d(Object r3) {
            Collection r4 = (Collection) Maps.N(this.f36100d, r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return this.f36101e.J(r3, r4);
        }

        public Collection e(Object r4) {
            Collection r5 = (Collection) this.f36100d.remove(r4);
            if (r5 != null) goto L6;
            return null;
        L6:
            Collection r3 = this.f36101e.y();
            r3.addAll(r5);
            AbstractMapBasedMultimap.v(this.f36101e, r5.size());
            r5.clear();
            return r3;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object r3) {
            if (this != r3) goto L4;
            return true;
        L4:
            if (this.f36100d.equals(r3) == true) goto L10;
            return false;
        L10:
            return true;
        }

        Map.Entry f(Map.Entry r3) {
            Object r4 = r3.getKey();
            return Maps.v(r4, this.f36101e.J(r4, (Collection) r3.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object get(Object r3) {
            return d(r3);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f36100d.hashCode();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f36101e.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object remove(Object r3) {
            return e(r3);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f36100d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f36100d.toString();
        }
    }

    private abstract class Itr<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f36106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Collection f36108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Iterator f36109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36110e;

        Itr(AbstractMapBasedMultimap r3) {
            this.f36110e = r3;
            this.f36106a = AbstractMapBasedMultimap.q(r3).entrySet().iterator();
            this.f36107b = null;
            this.f36108c = null;
            this.f36109d = Iterators.o();
        }

        abstract Object a(Object r3, Object r4);

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f36106a.hasNext() == false) goto L5;
            return true;
        L5:
            if (this.f36109d.hasNext() == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f36109d.hasNext() == true) goto L6;
            Map.Entry r3 = (Map.Entry) this.f36106a.next();
            this.f36107b = r3.getKey();
            Collection r4 = (Collection) r3.getValue();
            this.f36108c = r4;
            this.f36109d = r4.iterator();
        L6:
            return a(NullnessCasts.a(this.f36107b), this.f36109d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f36109d.remove();
            Collection r3 = this.f36108c;
            Objects.requireNonNull(r3);
            if (r3.isEmpty() == false) goto L5;
            this.f36106a.remove();
        L5:
            AbstractMapBasedMultimap.t(this.f36110e);
        }
    }

    private class KeySet extends Maps.KeySet<K, Collection<V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36111b;

        KeySet(AbstractMapBasedMultimap r3, Map r4) {
            this.f36111b = r3;
            super(r4);
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterators.e(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection r3) {
            return e().keySet().containsAll(r3);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object r3) {
            if (this != r3) goto L4;
            return true;
        L4:
            if (e().keySet().equals(r3) == true) goto L10;
            return false;
        L10:
            return true;
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return e().keySet().hashCode();
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            final Iterator<Map.Entry<K, V>> r3 = e().entrySet().iterator();
            return new AnonymousClass1(this, r3);
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r3) {
            Collection r4 = (Collection) e().remove(r3);
            if (r4 == null) goto L5;
            int r5 = r4.size();
            r4.clear();
            AbstractMapBasedMultimap.v(this.f36111b, r5);
        L6:
            if (r5 <= 0) goto L9;
            return true;
        L9:
            return false;
        L5:
            r5 = 0;
            goto L6
        }
    }

    class NavigableAsMap extends AbstractMapBasedMultimap<K, V>.SortedAsMap implements NavigableMap<K, Collection<V>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36115h;

        NavigableAsMap(AbstractMapBasedMultimap r3, NavigableMap r4) {
            this.f36115h = r3;
            super(r3, r4);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, com.google.common.collect.Maps.ViewCachingAbstractMap
        /* bridge */ /* synthetic */ Set b() {
            return j();
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object r3) {
            Map.Entry<K, V> r4 = m().ceilingEntry(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return f(r4);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object r3) {
            return m().ceilingKey(r3);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return new NavigableAsMap(this.f36115h, m().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry<K, V> r3 = m().firstEntry();
            if (r3 != null) goto L7;
            return null;
        L7:
            return f(r3);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object r3) {
            Map.Entry<K, V> r4 = m().floorEntry(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return f(r4);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object r3) {
            return m().floorKey(r3);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap
        /* bridge */ /* synthetic */ SortedSet g() {
            return j();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap
        public /* bridge */ /* synthetic */ SortedSet h() {
            return keySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap headMap(Object r3) {
            return k(r3);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object r3) {
            Map.Entry<K, V> r4 = m().higherEntry(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return f(r4);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object r3) {
            return m().higherKey(r3);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap
        /* bridge */ /* synthetic */ SortedMap i() {
            return m();
        }

        NavigableSet j() {
            return new NavigableKeySet(this.f36115h, m());
        }

        public NavigableMap k(Object r3) {
            return headMap(r3, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, com.google.common.collect.AbstractMapBasedMultimap.AsMap, com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return keySet();
        }

        Map.Entry l(Iterator r4) {
            if (r4.hasNext() == true) goto L6;
            return null;
        L6:
            Map.Entry r3 = (Map.Entry) r4.next();
            Collection r5 = this.f36115h.y();
            r5.addAll((Collection) r3.getValue());
            r4.remove();
            return Maps.v(r3.getKey(), this.f36115h.G(r5));
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry<K, V> r3 = m().lastEntry();
            if (r3 != null) goto L7;
            return null;
        L7:
            return f(r3);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object r3) {
            Map.Entry<K, V> r4 = m().lowerEntry(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return f(r4);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object r3) {
            return m().lowerKey(r3);
        }

        NavigableMap m() {
            return (NavigableMap) super.i();
        }

        public NavigableMap n(Object r3, Object r4) {
            return subMap(r3, true, r4, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return keySet();
        }

        public NavigableMap o(Object r3) {
            return tailMap(r3, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return l(descendingMap().entrySet().iterator());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap subMap(Object r3, Object r4) {
            return n(r3, r4);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap tailMap(Object r3) {
            return o(r3);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object r4, boolean r5) {
            return new NavigableAsMap(this.f36115h, m().headMap(r4, r5));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, com.google.common.collect.AbstractMapBasedMultimap.AsMap, com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public NavigableSet keySet() {
            return (NavigableSet) super.h();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object r4, boolean r5, Object r6, boolean r7) {
            return new NavigableAsMap(this.f36115h, m().subMap(r4, r5, r6, r7));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object r4, boolean r5) {
            return new NavigableAsMap(this.f36115h, m().tailMap(r4, r5));
        }
    }

    class NavigableKeySet extends AbstractMapBasedMultimap<K, V>.SortedKeySet implements NavigableSet<K> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36116d;

        NavigableKeySet(AbstractMapBasedMultimap r3, NavigableMap r4) {
            this.f36116d = r3;
            super(r3, r4);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object r3) {
            return l().ceilingKey(r3);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return new NavigableKeySet(this.f36116d, l().descendingMap());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object r3) {
            return l().floorKey(r3);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet headSet(Object r3) {
            return k(r3);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object r3) {
            return l().higherKey(r3);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet
        /* bridge */ /* synthetic */ SortedMap i() {
            return l();
        }

        public NavigableSet k(Object r3) {
            return headSet(r3, false);
        }

        NavigableMap l() {
            return (NavigableMap) super.i();
        }

        @Override // java.util.NavigableSet
        public Object lower(Object r3) {
            return l().lowerKey(r3);
        }

        public NavigableSet o(Object r3, Object r4) {
            return subSet(r3, true, r4, false);
        }

        public NavigableSet p(Object r3) {
            return tailSet(r3, true);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterators.F(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterators.F(descendingIterator());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet subSet(Object r3, Object r4) {
            return o(r3, r4);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet tailSet(Object r3) {
            return p(r3);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object r4, boolean r5) {
            return new NavigableKeySet(this.f36116d, l().headMap(r4, r5));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object r4, boolean r5, Object r6, boolean r7) {
            return new NavigableKeySet(this.f36116d, l().subMap(r4, r5, r6, r7));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object r4, boolean r5) {
            return new NavigableKeySet(this.f36116d, l().tailMap(r4, r5));
        }
    }

    private class RandomAccessWrappedList extends AbstractMapBasedMultimap<K, V>.WrappedList implements RandomAccess {
        RandomAccessWrappedList(AbstractMapBasedMultimap r3, Object r4, List r5, WrappedCollection r6) {
            super(r3, r4, r5, r6);
        }
    }

    private class SortedAsMap extends AbstractMapBasedMultimap<K, V>.AsMap implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        SortedSet f36117f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36118g;

        SortedAsMap(AbstractMapBasedMultimap r3, SortedMap r4) {
            this.f36118g = r3;
            super(r3, r4);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* bridge */ /* synthetic */ Set b() {
            return g();
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return i().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return i().firstKey();
        }

        SortedSet g() {
            return new SortedKeySet(this.f36118g, i());
        }

        public SortedSet h() {
            SortedSet r3 = this.f36117f;
            if (r3 != null) goto L6;
            SortedSet r4 = g();
            this.f36117f = r4;
            return r4;
        L6:
            return r3;
        }

        public SortedMap headMap(Object r4) {
            return new SortedAsMap(this.f36118g, i().headMap(r4));
        }

        SortedMap i() {
            return (SortedMap) this.f36100d;
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.AsMap, com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return h();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return i().lastKey();
        }

        public SortedMap subMap(Object r4, Object r5) {
            return new SortedAsMap(this.f36118g, i().subMap(r4, r5));
        }

        public SortedMap tailMap(Object r4) {
            return new SortedAsMap(this.f36118g, i().tailMap(r4));
        }
    }

    private class SortedKeySet extends AbstractMapBasedMultimap<K, V>.KeySet implements SortedSet<K> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36119c;

        SortedKeySet(AbstractMapBasedMultimap r3, SortedMap r4) {
            this.f36119c = r3;
            super(r3, r4);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return i().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return i().firstKey();
        }

        public SortedSet headSet(Object r4) {
            return new SortedKeySet(this.f36119c, i().headMap(r4));
        }

        SortedMap i() {
            return (SortedMap) super.e();
        }

        @Override // java.util.SortedSet
        public Object last() {
            return i().lastKey();
        }

        public SortedSet subSet(Object r4, Object r5) {
            return new SortedKeySet(this.f36119c, i().subMap(r4, r5));
        }

        public SortedSet tailSet(Object r4) {
            return new SortedKeySet(this.f36119c, i().tailMap(r4));
        }
    }

    class WrappedCollection extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f36120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection f36121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WrappedCollection f36122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Collection f36123d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36124e;

        class WrappedIterator implements Iterator<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator f36125a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final Collection f36126b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ WrappedCollection f36127c;

            WrappedIterator(WrappedCollection r3) {
                this.f36127c = r3;
                Collection r4 = r3.f36121b;
                this.f36126b = r4;
                this.f36125a = AbstractMapBasedMultimap.r(r4);
            }

            Iterator b() {
                c();
                return this.f36125a;
            }

            void c() {
                this.f36127c.h();
                if (this.f36127c.f36121b != this.f36126b) goto L6;
                return;
            L6:
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                c();
                return this.f36125a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                c();
                return this.f36125a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f36125a.remove();
                AbstractMapBasedMultimap.t(this.f36127c.f36124e);
                this.f36127c.i();
            }

            WrappedIterator(WrappedCollection r3, Iterator r4) {
                this.f36127c = r3;
                this.f36126b = r3.f36121b;
                this.f36125a = r4;
            }
        }

        WrappedCollection(AbstractMapBasedMultimap r3, Object r4, Collection r5, WrappedCollection r6) {
            this.f36124e = r3;
            this.f36120a = r4;
            this.f36121b = r5;
            this.f36122c = r6;
            if (r6 != null) goto L5;
            Collection r7 = null;
        L6:
            this.f36123d = r7;
            return;
        L5:
            r7 = r6.f();
            goto L6
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object r3) {
            h();
            boolean r4 = this.f36121b.isEmpty();
            boolean r5 = this.f36121b.add(r3);
            if (r5 == false) goto L7;
            AbstractMapBasedMultimap.s(this.f36124e);
            if (r4 == false) goto L7;
            d();
        L7:
            return r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r3 = size();
            boolean r5 = this.f36121b.addAll(r4);
            if (r5 == false) goto L11;
            int r6 = this.f36121b.size();
            AbstractMapBasedMultimap.u(this.f36124e, r6 - r3);
            if (r3 != 0) goto L11;
            d();
        L11:
            return r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int r3 = size();
            if (r3 != 0) goto L5;
            return;
        L5:
            this.f36121b.clear();
            AbstractMapBasedMultimap.v(this.f36124e, r3);
            i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r3) {
            h();
            return this.f36121b.contains(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection r3) {
            h();
            return this.f36121b.containsAll(r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void d() {
            WrappedCollection r3 = this.f36122c;
            if (r3 == null) goto L6;
            r3.d();
            return;
        L6:
            AbstractMapBasedMultimap.q(this.f36124e).put(this.f36120a, this.f36121b);
        }

        WrappedCollection e() {
            return this.f36122c;
        }

        @Override // java.util.Collection
        public boolean equals(Object r3) {
            if (r3 != this) goto L5;
            return true;
        L5:
            h();
            return this.f36121b.equals(r3);
        }

        Collection f() {
            return this.f36121b;
        }

        Object g() {
            return this.f36120a;
        }

        void h() {
            WrappedCollection r3 = this.f36122c;
            if (r3 == null) goto L10;
            r3.h();
            if (this.f36122c.f() != this.f36123d) goto L8;
            return;
        L8:
            throw new ConcurrentModificationException();
        L10:
            if (this.f36121b.isEmpty() == false) goto L15;
            Collection r4 = (Collection) AbstractMapBasedMultimap.q(this.f36124e).get(this.f36120a);
            if (r4 == null) goto L16;
            this.f36121b = r4;
            return;
        L16:
            return;
        }

        @Override // java.util.Collection
        public int hashCode() {
            h();
            return this.f36121b.hashCode();
        }

        void i() {
            WrappedCollection r3 = this.f36122c;
            if (r3 == null) goto L7;
            r3.i();
            return;
        L7:
            if (this.f36121b.isEmpty() == false) goto L10;
            AbstractMapBasedMultimap.q(this.f36124e).remove(this.f36120a);
            return;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            h();
            return new WrappedIterator(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object r3) {
            h();
            boolean r4 = this.f36121b.remove(r3);
            if (r4 == false) goto L5;
            AbstractMapBasedMultimap.t(this.f36124e);
            i();
        L5:
            return r4;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r3 = size();
            boolean r5 = this.f36121b.removeAll(r4);
            if (r5 == false) goto L9;
            int r6 = this.f36121b.size();
            AbstractMapBasedMultimap.u(this.f36124e, r6 - r3);
            i();
        L9:
            return r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection r4) {
            Preconditions.t(r4);
            int r3 = size();
            boolean r5 = this.f36121b.retainAll(r4);
            if (r5 == false) goto L5;
            int r6 = this.f36121b.size();
            AbstractMapBasedMultimap.u(this.f36124e, r6 - r3);
            i();
        L5:
            return r5;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            h();
            return this.f36121b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            h();
            return this.f36121b.toString();
        }
    }

    class WrappedList extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements List<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36128f;

        private class WrappedListIterator extends AbstractMapBasedMultimap<K, V>.WrappedCollection.WrappedIterator implements ListIterator<V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ WrappedList f36129d;

            WrappedListIterator(WrappedList r3) {
                this.f36129d = r3;
                super(r3);
            }

            private ListIterator d() {
                return (ListIterator) b();
            }

            @Override // java.util.ListIterator
            public void add(Object r3) {
                boolean r4 = this.f36129d.isEmpty();
                d().add(r3);
                AbstractMapBasedMultimap.s(this.f36129d.f36128f);
                if (r4 == false) goto L6;
                this.f36129d.d();
                return;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return d().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return d().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return d().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return d().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object r3) {
                d().set(r3);
            }

            public WrappedListIterator(WrappedList r3, int r4) {
                this.f36129d = r3;
                super(r3, r3.k().listIterator(r4));
            }
        }

        WrappedList(AbstractMapBasedMultimap r3, Object r4, List r5, WrappedCollection r6) {
            this.f36128f = r3;
            super(r3, r4, r5, r6);
        }

        @Override // java.util.List
        public void add(int r3, Object r4) {
            h();
            boolean r5 = f().isEmpty();
            k().add(r3, r4);
            AbstractMapBasedMultimap.s(this.f36128f);
            if (r5 == false) goto L6;
            d();
            return;
        }

        @Override // java.util.List
        public boolean addAll(int r3, Collection r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r5 = size();
            boolean r6 = k().addAll(r3, r4);
            if (r6 == false) goto L11;
            int r7 = f().size();
            AbstractMapBasedMultimap.u(this.f36128f, r7 - r5);
            if (r5 != 0) goto L11;
            d();
        L11:
            return r6;
        }

        @Override // java.util.List
        public Object get(int r3) {
            h();
            return k().get(r3);
        }

        @Override // java.util.List
        public int indexOf(Object r3) {
            h();
            return k().indexOf(r3);
        }

        List k() {
            return (List) f();
        }

        @Override // java.util.List
        public int lastIndexOf(Object r3) {
            h();
            return k().lastIndexOf(r3);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            h();
            return new WrappedListIterator(this);
        }

        @Override // java.util.List
        public Object remove(int r3) {
            h();
            Object r4 = k().remove(r3);
            AbstractMapBasedMultimap.t(this.f36128f);
            i();
            return r4;
        }

        @Override // java.util.List
        public Object set(int r3, Object r4) {
            h();
            return k().set(r3, r4);
        }

        @Override // java.util.List
        public List subList(int r4, int r5) {
            h();
            AbstractMapBasedMultimap r3 = this.f36128f;
            Object r6 = g();
            List r7 = k().subList(r4, r5);
            if (e() != null) goto L5;
            WrappedCollection r8 = this;
        L7:
            return r3.K(r6, r7, r8);
        L5:
            r8 = e();
            goto L7
        }

        @Override // java.util.List
        public ListIterator listIterator(int r3) {
            h();
            return new WrappedListIterator(this, r3);
        }
    }

    class WrappedNavigableSet extends AbstractMapBasedMultimap<K, V>.WrappedSortedSet implements NavigableSet<V> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36130g;

        WrappedNavigableSet(AbstractMapBasedMultimap r3, Object r4, NavigableSet r5, WrappedCollection r6) {
            this.f36130g = r3;
            super(r3, r4, r5, r6);
        }

        private NavigableSet o(NavigableSet r5) {
            AbstractMapBasedMultimap r3 = this.f36130g;
            Object r4 = this.f36120a;
            if (e() != null) goto L5;
            WrappedCollection r6 = this;
        L7:
            return new WrappedNavigableSet(r3, r4, r5, r6);
        L5:
            r6 = e();
            goto L7
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object r3) {
            return l().ceiling(r3);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return new WrappedCollection.WrappedIterator(this, l().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return o(l().descendingSet());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object r3) {
            return l().floor(r3);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object r3, boolean r4) {
            return o(l().headSet(r3, r4));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object r3) {
            return l().higher(r3);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.WrappedSortedSet
        /* bridge */ /* synthetic */ SortedSet k() {
            return l();
        }

        NavigableSet l() {
            return (NavigableSet) super.k();
        }

        @Override // java.util.NavigableSet
        public Object lower(Object r3) {
            return l().lower(r3);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterators.F(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterators.F(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object r3, boolean r4, Object r5, boolean r6) {
            return o(l().subSet(r3, r4, r5, r6));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object r3, boolean r4) {
            return o(l().tailSet(r3, r4));
        }
    }

    class WrappedSet extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements Set<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36131f;

        WrappedSet(AbstractMapBasedMultimap r3, Object r4, Set r5) {
            this.f36131f = r3;
            super(r3, r4, r5, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.WrappedCollection, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection r4) {
            if (r4.isEmpty() == false) goto L6;
            return false;
        L6:
            int r3 = size();
            boolean r5 = Sets.n((Set) this.f36121b, r4);
            if (r5 == false) goto L9;
            int r6 = this.f36121b.size();
            AbstractMapBasedMultimap.u(this.f36131f, r6 - r3);
            i();
        L9:
            return r5;
        }
    }

    class WrappedSortedSet extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements SortedSet<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AbstractMapBasedMultimap f36132f;

        WrappedSortedSet(AbstractMapBasedMultimap r3, Object r4, SortedSet r5, WrappedCollection r6) {
            this.f36132f = r3;
            super(r3, r4, r5, r6);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return k().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            h();
            return k().first();
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object r5) {
            h();
            AbstractMapBasedMultimap r3 = this.f36132f;
            Object r4 = g();
            SortedSet r6 = k().headSet(r5);
            if (e() != null) goto L5;
            WrappedCollection r7 = this;
        L7:
            return new WrappedSortedSet(r3, r4, r6, r7);
        L5:
            r7 = e();
            goto L7
        }

        SortedSet k() {
            return (SortedSet) f();
        }

        @Override // java.util.SortedSet
        public Object last() {
            h();
            return k().last();
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object r5, Object r6) {
            h();
            AbstractMapBasedMultimap r3 = this.f36132f;
            Object r4 = g();
            SortedSet r7 = k().subSet(r5, r6);
            if (e() != null) goto L5;
            WrappedCollection r8 = this;
        L7:
            return new WrappedSortedSet(r3, r4, r7, r8);
        L5:
            r8 = e();
            goto L7
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object r5) {
            h();
            AbstractMapBasedMultimap r3 = this.f36132f;
            Object r4 = g();
            SortedSet r6 = k().tailSet(r5);
            if (e() != null) goto L5;
            WrappedCollection r7 = this;
        L7:
            return new WrappedSortedSet(r3, r4, r6, r7);
        L5:
            r7 = e();
            goto L7
        }
    }

    protected AbstractMapBasedMultimap(Map r3) {
        Preconditions.d(r3.isEmpty());
        this.f36098f = r3;
    }

    private static Iterator D(Collection r3) {
        if ((r3 instanceof List) == false) goto L7;
        return ((List) r3).listIterator();
    L7:
        return r3.iterator();
    }

    private void E(Object r3) {
        Collection r4 = (Collection) Maps.O(this.f36098f, r3);
        if (r4 == null) goto L6;
        int r5 = r4.size();
        r4.clear();
        this.f36099g -= r5;
        return;
    }

    static /* synthetic */ Map q(AbstractMapBasedMultimap r3) {
        return r3.f36098f;
    }

    static /* synthetic */ Iterator r(Collection r3) {
        return D(r3);
    }

    static /* synthetic */ int s(AbstractMapBasedMultimap r3) {
        int r4 = r3.f36099g;
        r3.f36099g = r4 + 1;
        return r4;
    }

    static /* synthetic */ int t(AbstractMapBasedMultimap r3) {
        int r4 = r3.f36099g;
        r3.f36099g = r4 - 1;
        return r4;
    }

    static /* synthetic */ int u(AbstractMapBasedMultimap r3, int r4) {
        int r5 = r3.f36099g + r4;
        r3.f36099g = r5;
        return r5;
    }

    static /* synthetic */ int v(AbstractMapBasedMultimap r3, int r4) {
        int r5 = r3.f36099g - r4;
        r3.f36099g = r5;
        return r5;
    }

    static /* synthetic */ void w(AbstractMapBasedMultimap r3, Object r4) {
        r3.E(r4);
    }

    final Map A() {
        Map r3 = this.f36098f;
        if ((r3 instanceof NavigableMap) == false) goto L7;
        return new NavigableAsMap(this, (NavigableMap) this.f36098f);
    L7:
        if ((r3 instanceof SortedMap) == false) goto L11;
        return new SortedAsMap(this, (SortedMap) this.f36098f);
    L11:
        return new AsMap(this, this.f36098f);
    }

    final Set B() {
        Map r3 = this.f36098f;
        if ((r3 instanceof NavigableMap) == false) goto L7;
        return new NavigableKeySet(this, (NavigableMap) this.f36098f);
    L7:
        if ((r3 instanceof SortedMap) == false) goto L11;
        return new SortedKeySet(this, (SortedMap) this.f36098f);
    L11:
        return new KeySet(this, this.f36098f);
    }

    Collection C() {
        return G(y());
    }

    final void F(Map r3) {
        this.f36098f = r3;
        this.f36099g = 0;
        Iterator<V> r4 = r3.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Collection r5 = (Collection) r4.next();
        Preconditions.d(!r5.isEmpty());
        this.f36099g += r5.size();
        goto L4
    }

    Collection G(Collection r3) {
        return Collections.unmodifiableCollection(r3);
    }

    Collection J(Object r3, Collection r4) {
        return new WrappedCollection(this, r3, r4, null);
    }

    final List K(Object r3, List r4, WrappedCollection r5) {
        if ((r4 instanceof RandomAccess) == false) goto L7;
        return new RandomAccessWrappedList(this, r3, r4, r5);
    L7:
        return new WrappedList(this, r3, r4, r5);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection a(Object r4) {
        Collection r5 = (Collection) this.f36098f.remove(r4);
        if (r5 == null) goto L5;
        Collection r3 = y();
        r3.addAll(r5);
        this.f36099g -= r5.size();
        r5.clear();
        return G(r3);
    L5:
        return C();
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        Iterator<V> r3 = this.f36098f.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Collection) r3.next()).clear();
        goto L4
    L6:
        this.f36098f.clear();
        this.f36099g = 0;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object r3) {
        return this.f36098f.containsKey(r3);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Collection d() {
        return super.d();
    }

    @Override // com.google.common.collect.AbstractMultimap
    Map g() {
        return new AsMap(this, this.f36098f);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection get(Object r3) {
        Collection r4 = (Collection) this.f36098f.get(r3);
        if (r4 != null) goto L6;
        r4 = z(r3);
    L6:
        return J(r3, r4);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Collection i() {
        if ((this instanceof SetMultimap) == false) goto L7;
        return new AbstractMultimap.EntrySet(this);
    L7:
        return new AbstractMultimap.Entries(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Set j() {
        return new KeySet(this, this.f36098f);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Multiset k() {
        return new Multimaps.Keys(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Collection m() {
        return new AbstractMultimap.Values(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Iterator n() {
        return new AnonymousClass2(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Iterator p() {
        return new AnonymousClass1(this);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean put(Object r3, Object r4) {
        Collection r5 = (Collection) this.f36098f.get(r3);
        if (r5 != null) goto L11;
        Collection r6 = z(r3);
        if (r6.add(r4) == false) goto L9;
        this.f36099g++;
        this.f36098f.put(r3, r6);
        return true;
    L9:
        throw new AssertionError("New Collection violated the Collection spec");
    L11:
        if (r5.add(r4) == false) goto L14;
        this.f36099g++;
        return true;
    L14:
        return false;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.f36099g;
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Collection values() {
        return super.values();
    }

    Map x() {
        return this.f36098f;
    }

    abstract Collection y();

    Collection z(Object r3) {
        return y();
    }
}
