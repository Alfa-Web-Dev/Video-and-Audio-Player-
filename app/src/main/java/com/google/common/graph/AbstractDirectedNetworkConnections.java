package com.google.common.graph;

import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractDirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f37285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f37286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37287c;

    /* JADX INFO: renamed from: com.google.common.graph.AbstractDirectedNetworkConnections$1, reason: invalid class name */
    class AnonymousClass1 extends AbstractSet<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractDirectedNetworkConnections f37288a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r3) {
            if (this.f37288a.f37285a.containsKey(r3) == false) goto L5;
            return true;
        L5:
            if (this.f37288a.f37286b.containsKey(r3) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public UnmodifiableIterator d() {
            if (AbstractDirectedNetworkConnections.e(this.f37288a) != 0) goto L5;
            Iterable r3 = Iterables.e(this.f37288a.f37285a.keySet(), this.f37288a.f37286b.keySet());
        L7:
            return Iterators.N(r3.iterator());
        L5:
            r3 = Sets.p(this.f37288a.f37285a.keySet(), this.f37288a.f37286b.keySet());
            goto L7
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.i(this.f37288a.f37285a.size(), this.f37288a.f37286b.size() - AbstractDirectedNetworkConnections.e(this.f37288a));
        }
    }

    static /* synthetic */ int e(AbstractDirectedNetworkConnections r3) {
        return r3.f37287c;
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set a() {
        return Sets.p(c(), b());
    }

    @Override // com.google.common.graph.NetworkConnections
    public Object d(Object r3) {
        Object r4 = this.f37286b.get(r3);
        Objects.requireNonNull(r4);
        return r4;
    }
}
