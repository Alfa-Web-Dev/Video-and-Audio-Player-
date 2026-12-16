package com.google.common.graph;

import com.google.common.annotations.Beta;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public abstract class AbstractGraph<N> extends AbstractBaseGraph<N> implements Graph<N> {
    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public /* bridge */ /* synthetic */ Set d() {
        return super.d();
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Graph) == true) goto L8;
        return false;
    L8:
        Graph r6 = (Graph) r5;
        if (b() == r6.b()) goto L11;
    L15:
        return false;
    L11:
        if (c().equals(r6.c()) == false) goto L15;
        if (d().equals(r6.d()) == false) goto L15;
        return true;
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public /* bridge */ /* synthetic */ int h(Object r3) {
        return super.h(r3);
    }

    public final int hashCode() {
        return d().hashCode();
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public /* bridge */ /* synthetic */ int i(Object r3) {
        return super.i(r3);
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public /* bridge */ /* synthetic */ int j(Object r3) {
        return super.j(r3);
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public /* bridge */ /* synthetic */ Set k(Object r3) {
        return super.k(r3);
    }

    public String toString() {
        return "isDirected: " + b() + ", allowsSelfLoops: " + f() + ", nodes: " + c() + ", edges: " + d();
    }
}
