package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class Cut<C extends Comparable> implements Comparable<Cut<C>>, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparable f36268a;

    /* JADX INFO: renamed from: com.google.common.collect.Cut$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f36269a = null;

        static {
            int[] r3 = new int[BoundType.values().length];
            f36269a = r3;
            r3[BoundType.f36187c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f36269a[BoundType.f36186b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static final class AboveAll extends Cut<Comparable<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final AboveAll f36270b = null;
        private static final long serialVersionUID = 0;

        static {
            f36270b = new AboveAll();
        }

        private AboveAll() {
            super("");
        }

        static /* synthetic */ AboveAll C() {
            return f36270b;
        }

        private Object readResolve() {
            return f36270b;
        }

        @Override // com.google.common.collect.Cut
        Cut A(BoundType r3, DiscreteDomain r4) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        Cut B(BoundType r3, DiscreteDomain r4) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return o((Cut) r3);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        public int o(Cut r3) {
            if (r3 != this) goto L5;
            return 0;
        L5:
            return 1;
        }

        @Override // com.google.common.collect.Cut
        void p(StringBuilder r3) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        void s(StringBuilder r3) {
            r3.append("+∞)");
        }

        @Override // com.google.common.collect.Cut
        Comparable t() {
            throw new IllegalStateException("range unbounded on this side");
        }

        public String toString() {
            return "+∞";
        }

        @Override // com.google.common.collect.Cut
        Comparable u(DiscreteDomain r3) {
            return r3.d();
        }

        @Override // com.google.common.collect.Cut
        boolean v(Comparable r3) {
            return false;
        }

        @Override // com.google.common.collect.Cut
        Comparable w(DiscreteDomain r3) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        BoundType x() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        BoundType z() {
            throw new IllegalStateException();
        }
    }

    private static final class AboveValue<C extends Comparable> extends Cut<C> {
        private static final long serialVersionUID = 0;

        AboveValue(Comparable r3) {
            super((Comparable) Preconditions.t(r3));
        }

        @Override // com.google.common.collect.Cut
        Cut A(BoundType r3, DiscreteDomain r4) {
            int r5 = AnonymousClass1.f36269a[r3.ordinal()];
            if (r5 != 1) goto L5;
            Comparable r6 = r4.h(this.f36268a);
            if (r6 != null) goto L14;
            return Cut.h();
        L14:
            return Cut.i(r6);
        L5:
            if (r5 != 2) goto L8;
            return this;
        L8:
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        Cut B(BoundType r3, DiscreteDomain r4) {
            int r5 = AnonymousClass1.f36269a[r3.ordinal()];
            if (r5 != 1) goto L5;
            return this;
        L5:
            if (r5 != 2) goto L13;
            Comparable r6 = r4.h(this.f36268a);
            if (r6 != null) goto L11;
            return Cut.d();
        L11:
            return Cut.i(r6);
        L13:
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return super.o((Cut) r3);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return ~this.f36268a.hashCode();
        }

        @Override // com.google.common.collect.Cut
        Cut k(DiscreteDomain r3) {
            Comparable r4 = w(r3);
            if (r4 == null) goto L7;
            return Cut.i(r4);
        L7:
            return Cut.d();
        }

        @Override // com.google.common.collect.Cut
        void p(StringBuilder r3) {
            r3.append('(');
            r3.append(this.f36268a);
        }

        @Override // com.google.common.collect.Cut
        void s(StringBuilder r3) {
            r3.append(this.f36268a);
            r3.append(']');
        }

        public String toString() {
            return "/" + this.f36268a + "\\";
        }

        @Override // com.google.common.collect.Cut
        Comparable u(DiscreteDomain r3) {
            return this.f36268a;
        }

        @Override // com.google.common.collect.Cut
        boolean v(Comparable r3) {
            if (Range.m(this.f36268a, r3) >= 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.collect.Cut
        Comparable w(DiscreteDomain r3) {
            return r3.h(this.f36268a);
        }

        @Override // com.google.common.collect.Cut
        BoundType x() {
            return BoundType.f36186b;
        }

        @Override // com.google.common.collect.Cut
        BoundType z() {
            return BoundType.f36187c;
        }
    }

    private static final class BelowAll extends Cut<Comparable<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final BelowAll f36271b = null;
        private static final long serialVersionUID = 0;

        static {
            f36271b = new BelowAll();
        }

        private BelowAll() {
            super("");
        }

        static /* synthetic */ BelowAll C() {
            return f36271b;
        }

        private Object readResolve() {
            return f36271b;
        }

        @Override // com.google.common.collect.Cut
        Cut A(BoundType r3, DiscreteDomain r4) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        Cut B(BoundType r3, DiscreteDomain r4) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return o((Cut) r3);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        Cut k(DiscreteDomain r3) {
            return Cut.i(r3.g());
        L4:
            return this;
        }

        @Override // com.google.common.collect.Cut
        public int o(Cut r3) {
            if (r3 != this) goto L5;
            return 0;
        L5:
            return -1;
        }

        @Override // com.google.common.collect.Cut
        void p(StringBuilder r3) {
            r3.append("(-∞");
        }

        @Override // com.google.common.collect.Cut
        void s(StringBuilder r3) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        Comparable t() {
            throw new IllegalStateException("range unbounded on this side");
        }

        public String toString() {
            return "-∞";
        }

        @Override // com.google.common.collect.Cut
        Comparable u(DiscreteDomain r3) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        boolean v(Comparable r3) {
            return true;
        }

        @Override // com.google.common.collect.Cut
        Comparable w(DiscreteDomain r3) {
            return r3.g();
        }

        @Override // com.google.common.collect.Cut
        BoundType x() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        BoundType z() {
            throw new AssertionError("this statement should be unreachable");
        }
    }

    private static final class BelowValue<C extends Comparable> extends Cut<C> {
        private static final long serialVersionUID = 0;

        BelowValue(Comparable r3) {
            super((Comparable) Preconditions.t(r3));
        }

        @Override // com.google.common.collect.Cut
        Cut A(BoundType r3, DiscreteDomain r4) {
            int r5 = AnonymousClass1.f36269a[r3.ordinal()];
            if (r5 != 1) goto L5;
            return this;
        L5:
            if (r5 != 2) goto L13;
            Comparable r6 = r4.j(this.f36268a);
            if (r6 != null) goto L11;
            return Cut.h();
        L11:
            return new AboveValue(r6);
        L13:
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        Cut B(BoundType r3, DiscreteDomain r4) {
            int r5 = AnonymousClass1.f36269a[r3.ordinal()];
            if (r5 != 1) goto L5;
            Comparable r6 = r4.j(this.f36268a);
            if (r6 != null) goto L14;
            return Cut.d();
        L14:
            return new AboveValue(r6);
        L5:
            if (r5 != 2) goto L8;
            return this;
        L8:
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r3) {
            return super.o((Cut) r3);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return this.f36268a.hashCode();
        }

        @Override // com.google.common.collect.Cut
        void p(StringBuilder r3) {
            r3.append('[');
            r3.append(this.f36268a);
        }

        @Override // com.google.common.collect.Cut
        void s(StringBuilder r3) {
            r3.append(this.f36268a);
            r3.append(')');
        }

        public String toString() {
            return "\\" + this.f36268a + "/";
        }

        @Override // com.google.common.collect.Cut
        Comparable u(DiscreteDomain r3) {
            return r3.j(this.f36268a);
        }

        @Override // com.google.common.collect.Cut
        boolean v(Comparable r3) {
            if (Range.m(this.f36268a, r3) > 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.collect.Cut
        Comparable w(DiscreteDomain r3) {
            return this.f36268a;
        }

        @Override // com.google.common.collect.Cut
        BoundType x() {
            return BoundType.f36187c;
        }

        @Override // com.google.common.collect.Cut
        BoundType z() {
            return BoundType.f36186b;
        }
    }

    Cut(Comparable r3) {
        this.f36268a = r3;
    }

    static Cut d() {
        return AboveAll.C();
    }

    static Cut f(Comparable r3) {
        return new AboveValue(r3);
    }

    static Cut h() {
        return BelowAll.C();
    }

    static Cut i(Comparable r3) {
        return new BelowValue(r3);
    }

    abstract Cut A(BoundType r3, DiscreteDomain r4);

    abstract Cut B(BoundType r3, DiscreteDomain r4);

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r3) {
        return o((Cut) r3);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Cut) == true) goto L11;
    L9:
        return false;
    L11:
        if (o((Cut) r3) != 0) goto L9;
        return true;
    }

    public abstract int hashCode();

    Cut k(DiscreteDomain r3) {
        return this;
    }

    public int o(Cut r3) {
        if (r3 != h()) goto L7;
        return 1;
    L7:
        if (r3 != d()) goto L10;
        return -1;
    L10:
        int r4 = Range.m(this.f36268a, r3.f36268a);
        if (r4 == 0) goto L14;
        return r4;
    L14:
        return Booleans.c(this instanceof AboveValue, r3 instanceof AboveValue);
    }

    abstract void p(StringBuilder r3);

    abstract void s(StringBuilder r3);

    Comparable t() {
        return this.f36268a;
    }

    abstract Comparable u(DiscreteDomain r3);

    abstract boolean v(Comparable r3);

    abstract Comparable w(DiscreteDomain r3);

    abstract BoundType x();

    abstract BoundType z();
}
