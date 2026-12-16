package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class FilteredKeyMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Multimap f36336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Predicate f36337g;

    static class AddRejectingList<K, V> extends ForwardingList<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f36338c;

        AddRejectingList(Object r3) {
            this.f36338c = r3;
        }

        @Override // com.google.common.collect.ForwardingList
        protected List Y0() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(Object r3) {
            add(0, r3);
            return true;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection r3) {
            addAll(0, r3);
            return true;
        }

        @Override // com.google.common.collect.ForwardingList, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingList, java.util.List
        public void add(int r3, Object r4) {
            Preconditions.w(r3, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f36338c);
        }

        @Override // com.google.common.collect.ForwardingList, java.util.List
        public boolean addAll(int r3, Collection r4) {
            Preconditions.t(r4);
            Preconditions.w(r3, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f36338c);
        }

        @Override // com.google.common.collect.ForwardingList, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }
    }

    static class AddRejectingSet<K, V> extends ForwardingSet<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f36339c;

        AddRejectingSet(Object r3) {
            this.f36339c = r3;
        }

        @Override // com.google.common.collect.ForwardingSet
        protected Set Y0() {
            return Collections.EMPTY_SET;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(Object r3) {
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f36339c);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection r3) {
            Preconditions.t(r3);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f36339c);
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }
    }

    class Entries extends ForwardingCollection<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ FilteredKeyMultimap f36340c;

        Entries(FilteredKeyMultimap r3) {
            this.f36340c = r3;
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean remove(Object r3) {
            if ((r3 instanceof Map.Entry) == false) goto L10;
            Map.Entry r4 = (Map.Entry) r3;
            if (this.f36340c.f36336f.containsKey(r4.getKey()) == true) goto L7;
            return false;
        L7:
            if (this.f36340c.f36337g.apply(r4.getKey()) == true) goto L9;
            return false;
        L9:
            return this.f36340c.f36336f.remove(r4.getKey(), r4.getValue());
        L10:
            return false;
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected Collection delegate() {
            return Collections2.d(this.f36340c.f36336f.d(), this.f36340c.H());
        }
    }

    @Override // com.google.common.collect.FilteredMultimap
    public Predicate H() {
        return Maps.A(this.f36337g);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection a(Object r3) {
        if (containsKey(r3) == false) goto L7;
        return this.f36336f.a(r3);
    L7:
        return q();
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        keySet().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object r3) {
        if (this.f36336f.containsKey(r3) == true) goto L5;
        return false;
    L5:
        return this.f36337g.apply(r3);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Map g() {
        return Maps.u(this.f36336f.P0(), this.f36337g);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection get(Object r3) {
        if (this.f36337g.apply(r3) == false) goto L7;
        return this.f36336f.get(r3);
    L7:
        if ((this.f36336f instanceof SetMultimap) == false) goto L11;
        return new AddRejectingSet(r3);
    L11:
        return new AddRejectingList(r3);
    }

    public Multimap h() {
        return this.f36336f;
    }

    @Override // com.google.common.collect.AbstractMultimap
    Collection i() {
        return new Entries(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Set j() {
        return Sets.d(this.f36336f.keySet(), this.f36337g);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Multiset k() {
        return Multisets.g(this.f36336f.I(), this.f36337g);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Collection m() {
        return new FilteredMultimapValues(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    Iterator n() {
        throw new AssertionError("should never be called");
    }

    Collection q() {
        if ((this.f36336f instanceof SetMultimap) == false) goto L7;
        return Collections.EMPTY_SET;
    L7:
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        Iterator<V> r3 = P0().values().iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + ((Collection) r3.next()).size();
        goto L4
    L6:
        return r4;
    }
}
