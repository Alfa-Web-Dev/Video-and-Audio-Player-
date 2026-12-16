package com.google.common.graph;

import com.google.common.annotations.Beta;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public interface ValueGraph<N, V> extends BaseGraph<N> {
    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* bridge */ /* synthetic */ default Iterable a(Object r3) {
        return a(r3);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    Set a(Object r3);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    boolean b();

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    Set c();

    @Override // com.google.common.graph.BaseGraph
    Set d();

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    Set e(Object r3);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    boolean f();

    @Override // com.google.common.graph.BaseGraph
    Set g(Object r3);

    @Override // com.google.common.graph.BaseGraph
    int h(Object r3);

    @Override // com.google.common.graph.BaseGraph
    int i(Object r3);

    @Override // com.google.common.graph.BaseGraph
    int j(Object r3);

    Object m(Object r3, Object r4, Object r5);
}
