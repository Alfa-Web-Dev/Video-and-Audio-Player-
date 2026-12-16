package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ComparisonChain {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ComparisonChain f36251a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ComparisonChain f36252b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ComparisonChain f36253c = null;

    private static final class InactiveComparisonChain extends ComparisonChain {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f36254d;

        InactiveComparisonChain(int r3) {
            super(null);
            this.f36254d = r3;
        }

        @Override // com.google.common.collect.ComparisonChain
        public ComparisonChain d(int r3, int r4) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public ComparisonChain e(long r3, long r4) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public ComparisonChain f(Comparable r3, Comparable r4) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public ComparisonChain g(Object r3, Object r4, Comparator r5) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public ComparisonChain h(boolean r3, boolean r4) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public ComparisonChain i(boolean r3, boolean r4) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public int j() {
            return this.f36254d;
        }
    }

    static {
        f36251a = new AnonymousClass1();
        f36252b = new InactiveComparisonChain(-1);
        f36253c = new InactiveComparisonChain(1);
    }

    /* synthetic */ ComparisonChain(AnonymousClass1 r3) {
        this();
    }

    static /* synthetic */ ComparisonChain a() {
        return f36252b;
    }

    static /* synthetic */ ComparisonChain b() {
        return f36253c;
    }

    static /* synthetic */ ComparisonChain c() {
        return f36251a;
    }

    public static ComparisonChain k() {
        return f36251a;
    }

    public abstract ComparisonChain d(int r3, int r4);

    public abstract ComparisonChain e(long r3, long r4);

    public abstract ComparisonChain f(Comparable r3, Comparable r4);

    public abstract ComparisonChain g(Object r3, Object r4, Comparator r5);

    public abstract ComparisonChain h(boolean r3, boolean r4);

    public abstract ComparisonChain i(boolean r3, boolean r4);

    public abstract int j();

    private ComparisonChain() {
    }
}
