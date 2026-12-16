package org.jacoco.core.internal.analysis;

import org.jacoco.core.analysis.ICounter;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CounterImpl implements ICounter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final CounterImpl[][] f98907c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CounterImpl f98908d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CounterImpl f98909e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CounterImpl f98910f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f98911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f98912b;

    /* JADX INFO: renamed from: org.jacoco.core.internal.analysis.CounterImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f98913a = null;

        static {
            int[] r3 = new int[ICounter.CounterValue.values().length];
            f98913a = r3;
            r3[ICounter.CounterValue.f98876a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            f98913a[ICounter.CounterValue.f98877b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            f98913a[ICounter.CounterValue.f98878c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            f98913a[ICounter.CounterValue.f98879d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            f98913a[ICounter.CounterValue.f98880e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    private static class Fix extends CounterImpl {
        public Fix(int r3, int r4) {
            super(r3, r4);
        }
    }

    private static class Var extends CounterImpl {
        public Var(int r3, int r4) {
            super(r3, r4);
        }
    }

    static {
        f98907c = new CounterImpl[31][];
        int r3 = 0;
    L4:
        if (r3 > 30) goto L9;
        f98907c[r3] = new CounterImpl[31];
        int r4 = 0;
    L6:
        if (r4 > 30) goto L8;
        f98907c[r3][r4] = new Fix(r3, r4);
        r4 = r4 + 1;
        goto L6
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        CounterImpl[][] r5 = f98907c;
        CounterImpl[] r6 = r5[0];
        f98908d = r6[0];
        f98909e = r5[1][0];
        f98910f = r6[1];
    }

    protected CounterImpl(int r3, int r4) {
        this.f98911a = r3;
        this.f98912b = r4;
    }

    public static CounterImpl e(int r3, int r4) {
        if (r3 > 30) goto L8;
        if (r4 > 30) goto L8;
        return f98907c[r3][r4];
    L8:
        return new Var(r3, r4);
    }

    @Override // org.jacoco.core.analysis.ICounter
    public int a() {
        return this.f98911a;
    }

    @Override // org.jacoco.core.analysis.ICounter
    public int b() {
        return this.f98912b;
    }

    @Override // org.jacoco.core.analysis.ICounter
    public double c(ICounter.CounterValue r3) {
        int r4 = AnonymousClass1.f98913a[r3.ordinal()];
        if (r4 != 1) goto L5;
        int r5 = g();
    L20:
        return r5;
    L5:
        if (r4 != 2) goto L7;
        r5 = a();
        goto L20
    L7:
        if (r4 != 3) goto L9;
        r5 = b();
        goto L20
    L9:
        if (r4 == 4) goto L17;
        if (r4 != 5) goto L15;
        return d();
    L15:
        throw new AssertionError(r3);
    L17:
        return f();
    }

    public double d() {
        int r3 = this.f98912b;
        return ((double) r3) / ((double) (this.f98911a + r3));
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof ICounter) == false) goto L10;
        ICounter r5 = (ICounter) r4;
        if (this.f98911a != r5.a()) goto L10;
        if (this.f98912b != r5.b()) goto L10;
        return true;
    L10:
        return false;
    }

    public double f() {
        int r3 = this.f98911a;
        return ((double) r3) / ((double) (r3 + this.f98912b));
    }

    public int g() {
        return this.f98911a + this.f98912b;
    }

    public int hashCode() {
        return this.f98911a ^ (this.f98912b * 17);
    }

    public String toString() {
        return "Counter[" + a() + '/' + b() + ']';
    }
}
