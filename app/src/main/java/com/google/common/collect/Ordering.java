package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Ordering<T> implements Comparator<T> {

    @VisibleForTesting
    @J2ktIncompatible
    static class ArbitraryOrdering extends Ordering<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f36929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ConcurrentMap f36930b;

        ArbitraryOrdering() {
            this.f36929a = new AtomicInteger(0);
            this.f36930b = Platform.i(new MapMaker()).i();
        }

        private Integer o(Object r3) {
            Integer r4 = (Integer) this.f36930b.get(r3);
            if (r4 != null) goto L7;
            r4 = Integer.valueOf(this.f36929a.getAndIncrement());
            Integer r5 = (Integer) this.f36930b.putIfAbsent(r3, r4);
            if (r5 == null) goto L7;
            return r5;
        L7:
            return r4;
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public int compare(Object r5, Object r6) {
            if (r5 != r6) goto L6;
            return 0;
        L6:
            if (r5 != null) goto L9;
            return -1;
        L9:
            if (r6 != null) goto L11;
            return 1;
        L11:
            int r3 = p(r5);
            int r4 = p(r6);
            if (r3 == r4) goto L16;
            if (r3 >= r4) goto L15;
            return -1;
        L15:
            return 1;
        L16:
            int r7 = o(r5).compareTo(o(r6));
            if (r7 == 0) goto L20;
            return r7;
        L20:
            throw new AssertionError();
        }

        int p(Object r3) {
            return System.identityHashCode(r3);
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    @J2ktIncompatible
    private static class ArbitraryOrderingHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Ordering f36931a = null;

        static {
            f36931a = new ArbitraryOrdering();
        }
    }

    @VisibleForTesting
    static class IncomparableValueException extends ClassCastException {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f36932a;

        IncomparableValueException(Object r3) {
            super("Cannot compare value: " + r3);
            this.f36932a = r3;
        }
    }

    protected Ordering() {
    }

    public static Ordering b(Comparator r3) {
        if ((r3 instanceof Ordering) == false) goto L7;
        return (Ordering) r3;
    L7:
        return new ComparatorOrdering(r3);
    }

    public static Ordering g() {
        return NaturalOrdering.f36910c;
    }

    public Ordering a(Comparator r3) {
        return new CompoundOrdering(this, (Comparator) Preconditions.t(r3));
    }

    public ImmutableList c(Iterable r3) {
        return ImmutableList.W(this, r3);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object r3, Object r4);

    public Object d(Object r3, Object r4) {
        if (compare(r3, r4) < 0) goto L5;
        return r3;
    L5:
        return r4;
    }

    public Object f(Object r3, Object r4) {
        if (compare(r3, r4) > 0) goto L5;
        return r3;
    L5:
        return r4;
    }

    public Ordering h() {
        return new NullsFirstOrdering(this);
    }

    public Ordering i() {
        return new NullsLastOrdering(this);
    }

    Ordering j() {
        return k(Maps.x());
    }

    public Ordering k(Function r3) {
        return new ByFunctionOrdering(r3, this);
    }

    public Ordering m() {
        return new ReverseOrdering(this);
    }

    public List n(Iterable r3) {
        Object[] r4 = Iterables.t(r3);
        Arrays.sort(r4, this);
        return Lists.j(Arrays.asList(r4));
    }
}
