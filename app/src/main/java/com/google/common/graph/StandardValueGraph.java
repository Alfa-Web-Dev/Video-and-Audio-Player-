package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
class StandardValueGraph<N, V> extends AbstractValueGraph<N, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final MapIteratorCache f37369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f37370d;

    private final GraphConnections s(Object r4) {
        GraphConnections r3 = (GraphConnections) this.f37369c.d(r4);
        if (r3 == null) goto L5;
        return r3;
    L5:
        Preconditions.t(r4);
        throw new IllegalArgumentException("Node " + r4 + " is not an element of this graph.");
    }

    private final Object t(Object r3, Object r4, Object r5) {
        GraphConnections r6 = (GraphConnections) this.f37369c.d(r3);
        if (r6 != null) goto L5;
        Object r7 = null;
    L6:
        if (r7 != null) goto L8;
        return r5;
    L8:
        return r7;
    L5:
        r7 = r6.d(r4);
        goto L6
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public /* bridge */ /* synthetic */ Iterable a(Object r3) {
        return a(r3);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    public boolean b() {
        return this.f37367a;
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    public Set c() {
        return this.f37369c.g();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    public Set e(Object r3) {
        return s(r3).c();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    public boolean f() {
        return this.f37368b;
    }

    @Override // com.google.common.graph.BaseGraph
    public Set g(Object r3) {
        return s(r3).a();
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public Set k(final Object r3) {
        final GraphConnections r4 = s(r3);
        return new AnonymousClass1(this, this, r3, r4);
    }

    public Object m(Object r3, Object r4, Object r5) {
        return t(Preconditions.t(r3), Preconditions.t(r4), r5);
    }

    @Override // com.google.common.graph.AbstractBaseGraph
    protected long o() {
        return this.f37370d;
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public Set a(Object r3) {
        return s(r3).b();
    }
}
