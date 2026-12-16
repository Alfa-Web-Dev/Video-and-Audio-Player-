package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.Immutable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@Beta
@ElementTypesAreNonnullByDefault
public abstract class EndpointPair<N> implements Iterable<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f37329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f37330b;

    /* JADX INFO: renamed from: com.google.common.graph.EndpointPair$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class Ordered<N> extends EndpointPair<N> {
        /* synthetic */ Ordered(Object r3, Object r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean d() {
            return true;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof EndpointPair) == true) goto L8;
            return false;
        L8:
            EndpointPair r6 = (EndpointPair) r5;
            if (d() == r6.d()) goto L12;
            return false;
        L12:
            if (l().equals(r6.l()) == true) goto L14;
        L16:
            return false;
        L14:
            if (o().equals(r6.o()) == false) goto L16;
            return true;
        }

        public int hashCode() {
            return Objects.b(new Object[]{l(), o()});
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.e();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object l() {
            return f();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object o() {
            return g();
        }

        public String toString() {
            return "<" + l() + " -> " + o() + ">";
        }

        private Ordered(Object r3, Object r4) {
            super(r3, r4, null);
        }
    }

    private static final class Unordered<N> extends EndpointPair<N> {
        /* synthetic */ Unordered(Object r3, Object r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean d() {
            return false;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof EndpointPair) == true) goto L8;
            return false;
        L8:
            EndpointPair r6 = (EndpointPair) r5;
            if (d() == r6.d()) goto L12;
            return false;
        L12:
            if (f().equals(r6.f()) == false) goto L16;
            return g().equals(r6.g());
        L16:
            if (f().equals(r6.g()) == true) goto L18;
        L20:
            return false;
        L18:
            if (g().equals(r6.f()) == false) goto L20;
            return true;
        }

        public int hashCode() {
            return f().hashCode() + g().hashCode();
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.e();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object l() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair
        public Object o() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        public String toString() {
            return "[" + f() + ", " + g() + "]";
        }

        private Unordered(Object r3, Object r4) {
            super(r3, r4, null);
        }
    }

    /* synthetic */ EndpointPair(Object r3, Object r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    static EndpointPair h(Graph r3, Object r4, Object r5) {
        if (r3.b() == false) goto L7;
        return k(r4, r5);
    L7:
        return p(r4, r5);
    }

    static EndpointPair i(Network r3, Object r4, Object r5) {
        if (r3.b() == false) goto L7;
        return k(r4, r5);
    L7:
        return p(r4, r5);
    }

    public static EndpointPair k(Object r3, Object r4) {
        return new Ordered(r3, r4, null);
    }

    public static EndpointPair p(Object r3, Object r4) {
        return new Unordered(r4, r3, null);
    }

    public final Object a(Object r4) {
        if (r4.equals(this.f37329a) == false) goto L7;
        return this.f37330b;
    L7:
        if (r4.equals(this.f37330b) == false) goto L11;
        return this.f37329a;
    L11:
        throw new IllegalArgumentException("EndpointPair " + this + " does not contain node " + r4);
    }

    public abstract boolean d();

    public final UnmodifiableIterator e() {
        return Iterators.s(new Object[]{this.f37329a, this.f37330b});
    }

    public final Object f() {
        return this.f37329a;
    }

    public final Object g() {
        return this.f37330b;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return e();
    }

    public abstract Object l();

    public abstract Object o();

    private EndpointPair(Object r3, Object r4) {
        this.f37329a = Preconditions.t(r3);
        this.f37330b = Preconditions.t(r4);
    }
}
