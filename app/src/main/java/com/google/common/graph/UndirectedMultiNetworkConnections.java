package com.google.common.graph;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class UndirectedMultiNetworkConnections<N, E> extends AbstractUndirectedNetworkConnections<N, E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Reference f37393b;

    /* JADX INFO: renamed from: com.google.common.graph.UndirectedMultiNetworkConnections$1, reason: invalid class name */
    class AnonymousClass1 extends MultiEdgesConnecting<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f37394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ UndirectedMultiNetworkConnections f37395d;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return UndirectedMultiNetworkConnections.e(this.f37395d).count(this.f37394c);
        }
    }

    static /* synthetic */ Multiset e(UndirectedMultiNetworkConnections r3) {
        return r3.f();
    }

    private Multiset f() {
        Multiset r3 = (Multiset) g(this.f37393b);
        if (r3 != null) goto L6;
        HashMultiset r4 = HashMultiset.u(this.f37294a.values());
        this.f37393b = new SoftReference(r4);
        return r4;
    L6:
        return r3;
    }

    private static Object g(Reference r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.get();
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set a() {
        return Collections.unmodifiableSet(f().elementSet());
    }
}
