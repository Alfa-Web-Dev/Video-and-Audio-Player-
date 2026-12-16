package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public abstract class AbstractValueGraph<N, V> extends AbstractBaseGraph<N> implements ValueGraph<N, V> {

    /* JADX INFO: renamed from: com.google.common.graph.AbstractValueGraph$1, reason: invalid class name */
    class AnonymousClass1 extends AbstractGraph<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractValueGraph f37295a;

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        public /* bridge */ /* synthetic */ Iterable a(Object r3) {
            return a(r3);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public boolean b() {
            return this.f37295a.b();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public Set c() {
            return this.f37295a.c();
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public Set d() {
            return this.f37295a.d();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public Set e(Object r3) {
            return this.f37295a.e(r3);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public boolean f() {
            return this.f37295a.f();
        }

        @Override // com.google.common.graph.BaseGraph
        public Set g(Object r3) {
            return this.f37295a.g(r3);
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public int h(Object r3) {
            return this.f37295a.h(r3);
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public int i(Object r3) {
            return this.f37295a.i(r3);
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public int j(Object r3) {
            return this.f37295a.j(r3);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        public Set a(Object r3) {
            return this.f37295a.a(r3);
        }
    }

    public static /* synthetic */ Object q(ValueGraph r3, EndpointPair r4) {
        Object r5 = r3.m(r4.f(), r4.g(), null);
        Objects.requireNonNull(r5);
        return r5;
    }

    private static Map r(final ValueGraph r3) {
        return Maps.h(r3.d(), new f(r3));
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public /* bridge */ /* synthetic */ Set d() {
        return super.d();
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ValueGraph) == true) goto L8;
        return false;
    L8:
        ValueGraph r6 = (ValueGraph) r5;
        if (b() == r6.b()) goto L11;
    L15:
        return false;
    L11:
        if (c().equals(r6.c()) == false) goto L15;
        if (r(this).equals(r(r6)) == false) goto L15;
        return true;
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public /* bridge */ /* synthetic */ int h(Object r3) {
        return super.h(r3);
    }

    public final int hashCode() {
        return r(this).hashCode();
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
        return "isDirected: " + b() + ", allowsSelfLoops: " + f() + ", nodes: " + c() + ", edges: " + r(this);
    }
}
