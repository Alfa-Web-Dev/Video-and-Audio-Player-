package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
interface BaseGraph<N> extends SuccessorsFunction<N>, PredecessorsFunction<N> {
    @Override // com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* bridge */ /* synthetic */ default Iterable a(Object r3) {
        return a(r3);
    }

    @Override // com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    Set a(Object r3);

    boolean b();

    Set c();

    Set d();

    Set e(Object r3);

    boolean f();

    Set g(Object r3);

    int h(Object r3);

    int i(Object r3);

    int j(Object r3);

    Set k(Object r3);
}
