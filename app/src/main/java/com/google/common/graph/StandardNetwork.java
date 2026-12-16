package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
class StandardNetwork<N, E> extends AbstractNetwork<N, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final MapIteratorCache f37365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final MapIteratorCache f37366e;

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public /* bridge */ /* synthetic */ Iterable a(Object r3) {
        return a(r3);
    }

    @Override // com.google.common.graph.Network
    public boolean b() {
        return this.f37362a;
    }

    @Override // com.google.common.graph.Network
    public Set c() {
        return this.f37365d.g();
    }

    @Override // com.google.common.graph.Network
    public Set d() {
        return this.f37366e.g();
    }

    @Override // com.google.common.graph.Network
    public Set e(Object r3) {
        return p(r3).c();
    }

    @Override // com.google.common.graph.Network
    public boolean f() {
        return this.f37364c;
    }

    @Override // com.google.common.graph.Network
    public Set g(Object r3) {
        return p(r3).a();
    }

    @Override // com.google.common.graph.Network
    public boolean l() {
        return this.f37363b;
    }

    @Override // com.google.common.graph.Network
    public EndpointPair n(Object r3) {
        Object r4 = q(r3);
        NetworkConnections r5 = (NetworkConnections) this.f37365d.d(r4);
        Objects.requireNonNull(r5);
        return EndpointPair.i(this, r4, r5.d(r3));
    }

    final NetworkConnections p(Object r3) {
        NetworkConnections r4 = (NetworkConnections) this.f37365d.d(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        Preconditions.t(r3);
        throw new IllegalArgumentException(String.format("Node %s is not an element of this graph.", new Object[]{r3}));
    }

    final Object q(Object r3) {
        Object r4 = this.f37366e.d(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        Preconditions.t(r3);
        throw new IllegalArgumentException(String.format("Edge %s is not an element of this graph.", new Object[]{r3}));
    }

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public Set a(Object r3) {
        return p(r3).b();
    }
}
