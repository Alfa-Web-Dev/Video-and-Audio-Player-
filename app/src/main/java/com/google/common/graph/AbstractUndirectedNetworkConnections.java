package com.google.common.graph;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractUndirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f37294a;

    @Override // com.google.common.graph.NetworkConnections
    public Set b() {
        return a();
    }

    @Override // com.google.common.graph.NetworkConnections
    public Set c() {
        return a();
    }

    @Override // com.google.common.graph.NetworkConnections
    public Object d(Object r3) {
        Object r4 = this.f37294a.get(r3);
        Objects.requireNonNull(r4);
        return r4;
    }
}
