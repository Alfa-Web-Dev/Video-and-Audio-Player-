package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {

    @J2ktIncompatible
    @GwtIncompatible
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Map f36073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient AbstractBiMap f36074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Set f36075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient Set f36076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient Set f36077g;

    class BiMapEntry extends ForwardingMapEntry<K, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map.Entry f36081c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractBiMap f36082d;

        BiMapEntry(AbstractBiMap r3, Map.Entry r4) {
            this.f36082d = r3;
            this.f36081c = r4;
        }

        @Override // com.google.common.collect.ForwardingMapEntry
        protected Map.Entry Y0() {
            return this.f36081c;
        }

        @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
        public Object setValue(Object r6) {
            this.f36082d.d1(r6);
            Preconditions.A(this.f36082d.entrySet().contains(this), "entry no longer in map");
            if (Objects.a(r6, getValue()) == false) goto L5;
            return r6;
        L5:
            Preconditions.l(!this.f36082d.containsValue(r6), "value already present: %s", r6);
            Object r3 = this.f36081c.setValue(r6);
            Preconditions.A(Objects.a(r6, this.f36082d.get(getKey())), "entry no longer in map");
            AbstractBiMap.a1(this.f36082d, getKey(), true, r3, r6);
            return r3;
        }
    }

    private class EntrySet extends ForwardingSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Set f36083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractBiMap f36084d;

        private EntrySet(AbstractBiMap r3) {
            this.f36084d = r3;
            this.f36083c = AbstractBiMap.Y0(r3).entrySet();
        }

        @Override // com.google.common.collect.ForwardingSet
        protected Set Y0() {
            return this.f36083c;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f36084d.clear();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean contains(Object r3) {
            return Maps.n(Y0(), r3);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection r3) {
            return standardContainsAll(r3);
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return this.f36084d.e1();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean remove(Object r3) {
            if (this.f36083c.contains(r3) == true) goto L5;
            return false;
        L5:
            if ((r3 instanceof Map.Entry) == false) goto L11;
            Map.Entry r4 = (Map.Entry) r3;
            AbstractBiMap.Y0(this.f36084d.f36074d).remove(r4.getValue());
            this.f36083c.remove(r4);
            return true;
        L11:
            return false;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection r3) {
            return Z0(r3);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection r3) {
            return standardRetainAll(r3);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] r3) {
            return standardToArray(r3);
        }

        /* synthetic */ EntrySet(AbstractBiMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    static class Inverse<K, V> extends AbstractBiMap<K, V> {

        @J2ktIncompatible
        @GwtIncompatible
        private static final long serialVersionUID = 0;

        Inverse(Map r3, AbstractBiMap r4) {
            super(r3, r4, null);
        }

        @J2ktIncompatible
        @GwtIncompatible
        private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
            r3.defaultReadObject();
            Object r4 = r3.readObject();
            java.util.Objects.requireNonNull(r4);
            k1((AbstractBiMap) r4);
        }

        @J2ktIncompatible
        @GwtIncompatible
        private void writeObject(ObjectOutputStream r3) throws IOException {
            r3.defaultWriteObject();
            r3.writeObject(X());
        }

        @Override // com.google.common.collect.AbstractBiMap
        Object c1(Object r3) {
            return this.f36074d.d1(r3);
        }

        @Override // com.google.common.collect.AbstractBiMap
        Object d1(Object r3) {
            return this.f36074d.c1(r3);
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return super.delegate();
        }

        @J2ktIncompatible
        @GwtIncompatible
        Object readResolve() {
            return X().X();
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    private class KeySet extends ForwardingSet<K> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractBiMap f36085c;

        private KeySet(AbstractBiMap r3) {
            this.f36085c = r3;
        }

        @Override // com.google.common.collect.ForwardingSet
        protected Set Y0() {
            return AbstractBiMap.Y0(this.f36085c).keySet();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f36085c.clear();
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.y(this.f36085c.entrySet().iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean remove(Object r3) {
            if (contains(r3) == true) goto L6;
            return false;
        L6:
            AbstractBiMap.Z0(this.f36085c, r3);
            return true;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection r3) {
            return Z0(r3);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection r3) {
            return standardRetainAll(r3);
        }

        /* synthetic */ KeySet(AbstractBiMap r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }
    }

    private class ValueSet extends ForwardingSet<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Set f36086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractBiMap f36087d;

        private ValueSet(AbstractBiMap r3) {
            this.f36087d = r3;
            this.f36086c = r3.f36074d.keySet();
        }

        @Override // com.google.common.collect.ForwardingSet
        protected Set Y0() {
            return this.f36086c;
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.c0(this.f36087d.entrySet().iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.ForwardingObject
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return Y0();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] r3) {
            return standardToArray(r3);
        }

        /* synthetic */ ValueSet(AbstractBiMap r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    /* synthetic */ AbstractBiMap(Map r3, AbstractBiMap r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    static /* synthetic */ Map Y0(AbstractBiMap r3) {
        return r3.f36073c;
    }

    static /* synthetic */ Object Z0(AbstractBiMap r3, Object r4) {
        return r3.h1(r4);
    }

    static /* synthetic */ void a1(AbstractBiMap r3, Object r4, boolean r5, Object r6, Object r7) {
        r3.l1(r4, r5, r6, r7);
    }

    static /* synthetic */ void b1(AbstractBiMap r3, Object r4) {
        r3.i1(r4);
    }

    private Object g1(Object r3, Object r4, boolean r5) {
        c1(r3);
        d1(r4);
        boolean r6 = containsKey(r3);
        if (r6 == true) goto L5;
    L7:
        if (r5 == false) goto L9;
        X().remove(r4);
    L10:
        Object r7 = this.f36073c.put(r3, r4);
        l1(r3, r6, r7, r4);
        return r7;
    L9:
        Preconditions.l(!containsValue(r4), "value already present: %s", r4);
        goto L10
    L5:
        if (Objects.a(r4, get(r3)) == false) goto L7;
        return r4;
    }

    private Object h1(Object r3) {
        Object r4 = NullnessCasts.a(this.f36073c.remove(r3));
        i1(r4);
        return r4;
    }

    private void i1(Object r3) {
        this.f36074d.f36073c.remove(r3);
    }

    private void l1(Object r3, boolean r4, Object r5, Object r6) {
        if (r4 == false) goto L4;
        i1(NullnessCasts.a(r5));
    L4:
        this.f36074d.f36073c.put(r6, r3);
    }

    @Override // com.google.common.collect.BiMap
    public BiMap X() {
        return this.f36074d;
    }

    Object c1(Object r3) {
        return r3;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public void clear() {
        this.f36073c.clear();
        this.f36074d.f36073c.clear();
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public boolean containsValue(Object r3) {
        return this.f36074d.containsKey(r3);
    }

    Object d1(Object r3) {
        return r3;
    }

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    Iterator e1() {
        final Iterator<Map.Entry<K, V>> r3 = this.f36073c.entrySet().iterator();
        return new AnonymousClass1(this, r3);
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Set entrySet() {
        Set r3 = this.f36077g;
        if (r3 != null) goto L6;
        EntrySet r4 = new EntrySet(this, null);
        this.f36077g = r4;
        return r4;
    L6:
        return r3;
    }

    AbstractBiMap f1(Map r3) {
        return new Inverse(r3, this);
    }

    void j1(Map r4, Map r5) {
        boolean r3 = false;
        if (this.f36073c != null) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.z(r6);
        if (this.f36074d != null) goto L9;
        boolean r7 = true;
    L10:
        Preconditions.z(r7);
        Preconditions.d(r4.isEmpty());
        Preconditions.d(r5.isEmpty());
        if (r4 == r5) goto L13;
        r3 = true;
    L13:
        Preconditions.d(r3);
        this.f36073c = r4;
        this.f36074d = f1(r5);
        return;
    L9:
        r7 = false;
        goto L10
    L5:
        r6 = false;
        goto L6
    }

    void k1(AbstractBiMap r3) {
        this.f36074d = r3;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Set keySet() {
        Set r3 = this.f36075e;
        if (r3 != null) goto L6;
        KeySet r4 = new KeySet(this, null);
        this.f36075e = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Object put(Object r3, Object r4) {
        return g1(r3, r4, false);
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public void putAll(Map r3) {
        Iterator<Map.Entry<K, V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<K, V> r5 = r4.next();
        put(r5.getKey(), r5.getValue());
        goto L4
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Object remove(Object r3) {
        if (containsKey(r3) == true) goto L5;
        return null;
    L5:
        return h1(r3);
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    private AbstractBiMap(Map r3, AbstractBiMap r4) {
        this.f36073c = r3;
        this.f36074d = r4;
    }

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    protected Map delegate() {
        return this.f36073c;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    public Set values() {
        Set r3 = this.f36076f;
        if (r3 != null) goto L6;
        ValueSet r4 = new ValueSet(this, null);
        this.f36076f = r4;
        return r4;
    L6:
        return r3;
    }
}
