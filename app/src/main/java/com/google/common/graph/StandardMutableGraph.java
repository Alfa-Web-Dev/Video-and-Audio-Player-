package com.google.common.graph;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class StandardMutableGraph<N> extends ForwardingGraph<N> implements MutableGraph<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableValueGraph f37361a;

    @Override // com.google.common.graph.ForwardingGraph
    BaseGraph q() {
        return this.f37361a;
    }
}
