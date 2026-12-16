package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class ForwardingNetwork<N, E> extends AbstractNetwork<N, E> {
    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public /* bridge */ /* synthetic */ Iterable a(Object r3) {
        return a(r3);
    }

    @Override // com.google.common.graph.Network
    public boolean b() {
        return p().b();
    }

    @Override // com.google.common.graph.Network
    public Set c() {
        return p().c();
    }

    @Override // com.google.common.graph.Network
    public Set d() {
        return p().d();
    }

    @Override // com.google.common.graph.Network
    public Set e(Object r3) {
        return p().e(r3);
    }

    @Override // com.google.common.graph.Network
    public boolean f() {
        return p().f();
    }

    @Override // com.google.common.graph.Network
    public Set g(Object r3) {
        return p().g(r3);
    }

    @Override // com.google.common.graph.Network
    public boolean l() {
        return p().l();
    }

    @Override // com.google.common.graph.Network
    public EndpointPair n(Object r3) {
        return p().n(r3);
    }

    abstract Network p();

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    public Set a(Object r3) {
        return p().a(r3);
    }
}
