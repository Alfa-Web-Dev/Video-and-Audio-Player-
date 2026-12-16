package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Range<C extends Comparable> extends RangeGwtSerializationDependencies implements Predicate<C>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Range f36933c = null;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Cut f36934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Cut f36935b;

    /* JADX INFO: renamed from: com.google.common.collect.Range$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f36936a = null;

        static {
            int[] r3 = new int[BoundType.values().length];
            f36936a = r3;
            r3[BoundType.f36186b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f36936a[BoundType.f36187c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static class LowerBoundFn implements Function<Range, Cut> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final LowerBoundFn f36937a = null;

        static {
            f36937a = new LowerBoundFn();
        }

        LowerBoundFn() {
        }

        public Cut a(Range r3) {
            return r3.f36934a;
        }

        @Override // com.google.common.base.Function
        public /* bridge */ /* synthetic */ Cut apply(Range r3) {
            return a(r3);
        }
    }

    private static class RangeLexOrdering extends Ordering<Range<?>> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Ordering f36938a = null;
        private static final long serialVersionUID = 0;

        static {
            f36938a = new RangeLexOrdering();
        }

        private RangeLexOrdering() {
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
            return o((Range) r3, (Range) r4);
        }

        public int o(Range r4, Range r5) {
            return ComparisonChain.k().f(r4.f36934a, r5.f36934a).f(r4.f36935b, r5.f36935b).j();
        }
    }

    static class UpperBoundFn implements Function<Range, Cut> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final UpperBoundFn f36939a = null;

        static {
            f36939a = new UpperBoundFn();
        }

        UpperBoundFn() {
        }

        public Cut a(Range r3) {
            return r3.f36935b;
        }

        @Override // com.google.common.base.Function
        public /* bridge */ /* synthetic */ Cut apply(Range r3) {
            return a(r3);
        }
    }

    static {
        f36933c = new Range(Cut.h(), Cut.d());
    }

    private Range(Cut r4, Cut r5) {
        this.f36934a = (Cut) Preconditions.t(r4);
        this.f36935b = (Cut) Preconditions.t(r5);
        if (r4.o(r5) > 0) goto L10;
        if (r4 == Cut.d()) goto L10;
        if (r5 == Cut.h()) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Invalid range: " + D(r4, r5));
    }

    public static Range B(Comparable r3, BoundType r4, Comparable r5, BoundType r6) {
        Preconditions.t(r4);
        Preconditions.t(r6);
        BoundType r7 = BoundType.f36186b;
        if (r4 != r7) goto L5;
        Cut r8 = Cut.f(r3);
    L6:
        if (r6 != r7) goto L8;
        Cut r9 = Cut.i(r5);
    L10:
        return o(r8, r9);
    L8:
        r9 = Cut.f(r5);
        goto L10
    L5:
        r8 = Cut.i(r3);
        goto L6
    }

    static Ordering C() {
        return RangeLexOrdering.f36938a;
    }

    private static String D(Cut r3, Cut r4) {
        StringBuilder r5 = new StringBuilder(16);
        r3.p(r5);
        r5.append("..");
        r4.s(r5);
        return r5.toString();
    }

    public static Range E(Comparable r3, BoundType r4) {
        int r5 = AnonymousClass1.f36936a[r4.ordinal()];
        if (r5 == 1) goto L11;
        if (r5 != 2) goto L9;
        return h(r3);
    L9:
        throw new AssertionError();
    L11:
        return x(r3);
    }

    static Function F() {
        return UpperBoundFn.f36939a;
    }

    public static Range d() {
        return f36933c;
    }

    public static Range g(Comparable r3) {
        return o(Cut.i(r3), Cut.d());
    }

    public static Range h(Comparable r3) {
        return o(Cut.h(), Cut.f(r3));
    }

    public static Range j(Comparable r3, Comparable r4) {
        return o(Cut.i(r3), Cut.f(r4));
    }

    public static Range k(Comparable r3, Comparable r4) {
        return o(Cut.i(r3), Cut.i(r4));
    }

    static int m(Comparable r3, Comparable r4) {
        return r3.compareTo(r4);
    }

    static Range o(Cut r3, Cut r4) {
        return new Range(r3, r4);
    }

    public static Range p(Comparable r3, BoundType r4) {
        int r5 = AnonymousClass1.f36936a[r4.ordinal()];
        if (r5 == 1) goto L11;
        if (r5 != 2) goto L9;
        return g(r3);
    L9:
        throw new AssertionError();
    L11:
        return r(r3);
    }

    public static Range r(Comparable r3) {
        return o(Cut.f(r3), Cut.d());
    }

    public static Range x(Comparable r3) {
        return o(Cut.h(), Cut.i(r3));
    }

    static Function y() {
        return LowerBoundFn.f36937a;
    }

    public Comparable A() {
        return this.f36934a.t();
    }

    public BoundType G() {
        return this.f36935b.z();
    }

    public Comparable H() {
        return this.f36935b.t();
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object r3) {
        return f((Comparable) r3);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(Object r4) {
        if ((r4 instanceof Range) == false) goto L10;
        Range r5 = (Range) r4;
        if (this.f36934a.equals(r5.f36934a) == false) goto L10;
        if (this.f36935b.equals(r5.f36935b) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean f(Comparable r3) {
        return n(r3);
    }

    public int hashCode() {
        return (this.f36934a.hashCode() * 31) + this.f36935b.hashCode();
    }

    public Range i(DiscreteDomain r3) {
        Preconditions.t(r3);
        Cut r4 = this.f36934a.k(r3);
        Cut r5 = this.f36935b.k(r3);
        if (r4 != this.f36934a) goto L8;
        if (r5 != this.f36935b) goto L8;
        return this;
    L8:
        return o(r4, r5);
    }

    public boolean n(Comparable r3) {
        Preconditions.t(r3);
        if (this.f36934a.v(r3) == true) goto L5;
        return false;
    L5:
        if (this.f36935b.v(r3) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean q(Range r3) {
        if (this.f36934a.o(r3.f36934a) <= 0) goto L5;
        return false;
    L5:
        if (this.f36935b.o(r3.f36935b) < 0) goto L10;
        return true;
    L10:
        return false;
    }

    Object readResolve() {
        if (equals(f36933c) == true) goto L5;
        return this;
    L5:
        return d();
    }

    public boolean s() {
        if (this.f36934a == Cut.h()) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean t() {
        if (this.f36935b == Cut.d()) goto L6;
        return true;
    L6:
        return false;
    }

    public String toString() {
        return D(this.f36934a, this.f36935b);
    }

    public Range u(Range r5) {
        int r3 = this.f36934a.o(r5.f36934a);
        int r4 = this.f36935b.o(r5.f36935b);
        if (r3 < 0) goto L6;
        if (r4 > 0) goto L6;
        return this;
    L6:
        if (r3 > 0) goto L9;
        if (r4 < 0) goto L9;
        return r5;
    L9:
        if (r3 < 0) goto L11;
        Cut r6 = this.f36934a;
    L12:
        if (r4 > 0) goto L14;
        Cut r7 = this.f36935b;
    L16:
        if (r6.o(r7) > 0) goto L18;
        boolean r8 = true;
    L19:
        Preconditions.n(r8, "intersection is undefined for disconnected ranges %s and %s", this, r5);
        return o(r6, r7);
    L18:
        r8 = false;
        goto L19
    L14:
        r7 = r5.f36935b;
        goto L16
    L11:
        r6 = r5.f36934a;
        goto L12
    }

    public boolean v(Range r3) {
        if (this.f36934a.o(r3.f36935b) <= 0) goto L5;
        return false;
    L5:
        if (r3.f36934a.o(this.f36935b) > 0) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean w() {
        return this.f36934a.equals(this.f36935b);
    }

    public BoundType z() {
        return this.f36934a.x();
    }
}
