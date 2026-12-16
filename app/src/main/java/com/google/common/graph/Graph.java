package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
@Beta
@ElementTypesAreNonnullByDefault
public interface Graph<N> extends BaseGraph<N> {
    /* bridge */ /* synthetic */ default Iterable a(Object r3) {
        return a(r3);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    Set a(Object r3);

    boolean b();

    Set c();

    @Override // com.google.common.graph.BaseGraph
    Set d();

    Set e(Object r3);

    boolean f();

    @Override // com.google.common.graph.BaseGraph
    int h(Object r3);

    @Override // com.google.common.graph.BaseGraph
    int i(Object r3);

    @Override // com.google.common.graph.BaseGraph
    Set k(Object r3);
}
