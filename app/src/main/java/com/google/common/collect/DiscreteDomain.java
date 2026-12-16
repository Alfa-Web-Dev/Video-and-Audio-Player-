package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.Comparable;
import java.math.BigInteger;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class DiscreteDomain<C extends Comparable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f36297a;

    /* JADX INFO: renamed from: com.google.common.collect.DiscreteDomain$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class BigIntegerDomain extends DiscreteDomain<BigInteger> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final BigIntegerDomain f36298b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final BigInteger f36299c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final BigInteger f36300d = null;
        private static final long serialVersionUID = 0;

        static {
            f36298b = new BigIntegerDomain();
            f36299c = BigInteger.valueOf(Long.MIN_VALUE);
            f36300d = BigInteger.valueOf(Long.MAX_VALUE);
        }

        BigIntegerDomain() {
            super(true, null);
        }

        private Object readResolve() {
            return f36298b;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ long a(Comparable r3, Comparable r4) {
            return k((BigInteger) r3, (BigInteger) r4);
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable h(Comparable r3) {
            return m((BigInteger) r3);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* bridge */ /* synthetic */ Comparable i(Comparable r3, long r4) {
            return n((BigInteger) r3, r4);
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable j(Comparable r3) {
            return o((BigInteger) r3);
        }

        public long k(BigInteger r3, BigInteger r4) {
            return r4.subtract(r3).max(f36299c).min(f36300d).longValue();
        }

        public BigInteger m(BigInteger r3) {
            return r3.add(BigInteger.ONE);
        }

        BigInteger n(BigInteger r3, long r4) {
            CollectPreconditions.c(r4, "distance");
            return r3.add(BigInteger.valueOf(r4));
        }

        public BigInteger o(BigInteger r3) {
            return r3.subtract(BigInteger.ONE);
        }

        public String toString() {
            return "DiscreteDomain.bigIntegers()";
        }
    }

    private static final class IntegerDomain extends DiscreteDomain<Integer> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final IntegerDomain f36301b = null;
        private static final long serialVersionUID = 0;

        static {
            f36301b = new IntegerDomain();
        }

        IntegerDomain() {
            super(true, null);
        }

        private Object readResolve() {
            return f36301b;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ long a(Comparable r3, Comparable r4) {
            return k((Integer) r3, (Integer) r4);
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable d() {
            return m();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable g() {
            return n();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable h(Comparable r3) {
            return o((Integer) r3);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* bridge */ /* synthetic */ Comparable i(Comparable r3, long r4) {
            return p((Integer) r3, r4);
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable j(Comparable r3) {
            return q((Integer) r3);
        }

        public long k(Integer r3, Integer r4) {
            return ((long) r4.intValue()) - ((long) r3.intValue());
        }

        public Integer m() {
            return Integer.MAX_VALUE;
        }

        public Integer n() {
            return Integer.MIN_VALUE;
        }

        public Integer o(Integer r3) {
            int r4 = r3.intValue();
            if (r4 != Integer.MAX_VALUE) goto L7;
            return null;
        L7:
            return Integer.valueOf(r4 + 1);
        }

        Integer p(Integer r3, long r4) {
            CollectPreconditions.c(r4, "distance");
            return Integer.valueOf(Ints.d(r3.longValue() + r4));
        }

        public Integer q(Integer r3) {
            int r4 = r3.intValue();
            if (r4 != Integer.MIN_VALUE) goto L7;
            return null;
        L7:
            return Integer.valueOf(r4 - 1);
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }
    }

    private static final class LongDomain extends DiscreteDomain<Long> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final LongDomain f36302b = null;
        private static final long serialVersionUID = 0;

        static {
            f36302b = new LongDomain();
        }

        LongDomain() {
            super(true, null);
        }

        private Object readResolve() {
            return f36302b;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ long a(Comparable r3, Comparable r4) {
            return k((Long) r3, (Long) r4);
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable d() {
            return m();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable g() {
            return n();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable h(Comparable r3) {
            return o((Long) r3);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* bridge */ /* synthetic */ Comparable i(Comparable r3, long r4) {
            return p((Long) r3, r4);
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable j(Comparable r3) {
            return q((Long) r3);
        }

        public long k(Long r8, Long r9) {
            long r3 = r9.longValue() - r8.longValue();
            if (r9.longValue() <= r8.longValue()) goto L9;
            if (r3 >= 0) goto L9;
            return Long.MAX_VALUE;
        L9:
            if (r9.longValue() < r8.longValue()) goto L11;
        L14:
            return r3;
        L11:
            if (r3 <= 0) goto L14;
            return Long.MIN_VALUE;
        }

        public Long m() {
            return Long.MAX_VALUE;
        }

        public Long n() {
            return Long.MIN_VALUE;
        }

        public Long o(Long r5) {
            long r3 = r5.longValue();
            if (r3 != Long.MAX_VALUE) goto L7;
            return null;
        L7:
            return Long.valueOf(r3 + 1);
        }

        Long p(Long r5, long r6) {
            CollectPreconditions.c(r6, "distance");
            long r3 = r5.longValue() + r6;
            if (r3 >= 0) goto L10;
            if (r5.longValue() >= 0) goto L7;
            boolean r7 = true;
        L8:
            Preconditions.e(r7, "overflow");
            goto L10
        L7:
            r7 = false;
        L10:
            return Long.valueOf(r3);
        }

        public Long q(Long r5) {
            long r3 = r5.longValue();
            if (r3 != Long.MIN_VALUE) goto L7;
            return null;
        L7:
            return Long.valueOf(r3 - 1);
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }
    }

    /* synthetic */ DiscreteDomain(boolean r3, AnonymousClass1 r4) {
        this(r3);
    }

    public abstract long a(Comparable r3, Comparable r4);

    public Comparable d() {
        throw new NoSuchElementException();
    }

    public Comparable g() {
        throw new NoSuchElementException();
    }

    public abstract Comparable h(Comparable r3);

    Comparable i(Comparable r6, long r7) {
        CollectPreconditions.c(r7, "distance");
        long r3 = 0;
        Comparable r4 = r6;
    L4:
        if (r3 >= r7) goto L10;
        r4 = h(r4);
        if (r4 == null) goto L9;
        r3 = r3 + 1;
        goto L4
    L9:
        throw new IllegalArgumentException("overflowed computing offset(" + r6 + ", " + r7 + ")");
    L10:
        return r4;
    }

    public abstract Comparable j(Comparable r3);

    protected DiscreteDomain() {
        this(false);
    }

    private DiscreteDomain(boolean r3) {
        this.f36297a = r3;
    }
}
