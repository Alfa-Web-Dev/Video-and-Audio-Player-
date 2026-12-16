package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public abstract class AbstractNetwork<N, E> implements Network<N, E> {

    /* JADX INFO: renamed from: com.google.common.graph.AbstractNetwork$1, reason: invalid class name */
    class AnonymousClass1 extends AbstractGraph<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractNetwork f37289a;

        /* JADX INFO: renamed from: com.google.common.graph.AbstractNetwork$1$1, reason: invalid class name and collision with other inner class name */
        class C01841 extends AbstractSet<EndpointPair<Object>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AnonymousClass1 f37290a;

            C01841(AnonymousClass1 r3) {
                this.f37290a = r3;
            }

            public static /* synthetic */ EndpointPair a(C01841 r3, Object r4) {
                return r3.f37290a.f37289a.n(r4);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object r4) {
                if ((r4 instanceof EndpointPair) == true) goto L5;
                return false;
            L5:
                EndpointPair r5 = (EndpointPair) r4;
                if (this.f37290a.p(r5) == true) goto L8;
            L13:
                return false;
            L8:
                if (this.f37290a.c().contains(r5.f()) == false) goto L13;
                if (this.f37290a.a(r5.f()).contains(r5.g()) == false) goto L13;
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Iterators.M(this.f37290a.f37289a.d().iterator(), new e(this));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f37290a.f37289a.d().size();
            }
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        public /* bridge */ /* synthetic */ Iterable a(Object r3) {
            return a(r3);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public boolean b() {
            return this.f37289a.b();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public Set c() {
            return this.f37289a.c();
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public Set d() {
            if (this.f37289a.l() == false) goto L7;
            return super.d();
        L7:
            return new C01841(this);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public Set e(Object r3) {
            return this.f37289a.e(r3);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public boolean f() {
            return this.f37289a.f();
        }

        @Override // com.google.common.graph.BaseGraph
        public Set g(Object r3) {
            return this.f37289a.g(r3);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        public Set a(Object r3) {
            return this.f37289a.a(r3);
        }
    }

    /* JADX INFO: renamed from: com.google.common.graph.AbstractNetwork$2, reason: invalid class name */
    class AnonymousClass2 implements Predicate<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f37291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f37292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractNetwork f37293c;

        @Override // com.google.common.base.Predicate
        public boolean apply(Object r3) {
            return this.f37293c.n(r3).a(this.f37291a).equals(this.f37292b);
        }
    }

    private static Map o(final Network r3) {
        return Maps.h(r3.d(), new d(r3));
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Network) == true) goto L8;
        return false;
    L8:
        Network r6 = (Network) r5;
        if (b() == r6.b()) goto L11;
    L15:
        return false;
    L11:
        if (c().equals(r6.c()) == false) goto L15;
        if (o(this).equals(o(r6)) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return o(this).hashCode();
    }

    public String toString() {
        return "isDirected: " + b() + ", allowsParallelEdges: " + l() + ", allowsSelfLoops: " + f() + ", nodes: " + c() + ", edges: " + o(this);
    }
}
