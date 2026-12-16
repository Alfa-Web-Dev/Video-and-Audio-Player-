package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
@Beta
@ElementTypesAreNonnullByDefault
public interface Network<N, E> extends SuccessorsFunction<N>, PredecessorsFunction<N> {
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

    boolean l();

    EndpointPair n(Object r3);
}
