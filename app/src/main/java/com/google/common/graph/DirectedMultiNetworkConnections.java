package com.google.common.graph;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class DirectedMultiNetworkConnections<N, E> extends AbstractDirectedNetworkConnections<N, E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Reference f37315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Reference f37316e;

    /* JADX INFO: renamed from: com.google.common.graph.DirectedMultiNetworkConnections$1, reason: invalid class name */
    class AnonymousClass1 extends MultiEdgesConnecting<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f37317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DirectedMultiNetworkConnections f37318d;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return DirectedMultiNetworkConnections.f(this.f37318d).count(this.f37317c);
        }
    }

    static /* synthetic */ Multiset f(DirectedMultiNetworkConnections r3) {
        return r3.i();
    }

    private static Object g(Reference r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.get();
    }

    private Multiset h() {
        Multiset r3 = (Multiset) g(this.f37315d);
        if (r3 != null) goto L6;
        HashMultiset r4 = HashMultiset.u(this.f37285a.values());
        this.f37315d = new SoftReference(r4);
        return r4;
    L6:
        return r3;
    }

    private Multiset i() {
        Multiset r3 = (Multiset) g(this.f37316e);
        if (r3 != null) goto L6;
        HashMultiset r4 = HashMultiset.u(this.f37286b.values());
        this.f37316e = new SoftReference(r4);
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set b() {
        return Collections.unmodifiableSet(i().elementSet());
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set c() {
        return Collections.unmodifiableSet(h().elementSet());
    }
}
