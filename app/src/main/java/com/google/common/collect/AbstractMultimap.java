package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMultimap<K, V> implements Multimap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Collection f36141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f36142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Multiset f36143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Collection f36144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Map f36145e;

    class Entries extends Multimaps.Entries<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractMultimap f36146a;

        Entries(AbstractMultimap r3) {
            this.f36146a = r3;
        }

        @Override // com.google.common.collect.Multimaps.Entries
        Multimap d() {
            return this.f36146a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.f36146a.n();
        }
    }

    class EntrySet extends AbstractMultimap<K, V>.Entries implements Set<Map.Entry<K, V>> {
        EntrySet(AbstractMultimap r3) {
            super(r3);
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

    class Values extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractMultimap f36147a;

        Values(AbstractMultimap r3) {
            this.f36147a = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f36147a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r3) {
            return this.f36147a.containsValue(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.f36147a.p();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f36147a.size();
        }
    }

    AbstractMultimap() {
    }

    @Override // com.google.common.collect.Multimap
    public Multiset I() {
        Multiset r3 = this.f36143c;
        if (r3 != null) goto L6;
        Multiset r4 = k();
        this.f36143c = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.Multimap
    public Map P0() {
        Map r3 = this.f36145e;
        if (r3 != null) goto L6;
        Map r4 = g();
        this.f36145e = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.Multimap
    public boolean R0(Object r3, Object r4) {
        Collection r5 = (Collection) P0().get(r3);
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.contains(r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsValue(Object r3) {
        Iterator<V> r4 = P0().values().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (((Collection) r4.next()).contains(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // com.google.common.collect.Multimap
    public Collection d() {
        Collection r3 = this.f36141a;
        if (r3 != null) goto L6;
        Collection r4 = i();
        this.f36141a = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.Multimap
    public boolean equals(Object r3) {
        return Multimaps.c(this, r3);
    }

    abstract Map g();

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return P0().hashCode();
    }

    abstract Collection i();

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    abstract Set j();

    abstract Multiset k();

    @Override // com.google.common.collect.Multimap
    public Set keySet() {
        Set r3 = this.f36142b;
        if (r3 != null) goto L6;
        Set r4 = j();
        this.f36142b = r4;
        return r4;
    L6:
        return r3;
    }

    abstract Collection m();

    abstract Iterator n();

    public boolean o(Object r4, Iterable r5) {
        Preconditions.t(r5);
        if ((r5 instanceof Collection) == false) goto L10;
        Collection r6 = (Collection) r5;
        if (r6.isEmpty() == false) goto L7;
    L9:
        return false;
    L7:
        if (get(r4).addAll(r6) == false) goto L9;
        return true;
    L10:
        Iterator r7 = r5.iterator();
        if (r7.hasNext() == true) goto L13;
    L15:
        return false;
    L13:
        if (Iterators.a(get(r4), r7) == false) goto L15;
        return true;
    }

    Iterator p() {
        return Maps.c0(d().iterator());
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(Object r3, Object r4) {
        return get(r3).add(r4);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object r3, Object r4) {
        Collection r5 = (Collection) P0().get(r3);
        if (r5 != null) goto L5;
        return false;
    L5:
        if (r5.remove(r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public String toString() {
        return P0().toString();
    }

    @Override // com.google.common.collect.Multimap
    public Collection values() {
        Collection r3 = this.f36144d;
        if (r3 != null) goto L6;
        Collection r4 = m();
        this.f36144d = r4;
        return r4;
    L6:
        return r3;
    }
}
