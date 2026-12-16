package org.jacoco.core.internal.analysis;

import org.jacoco.core.analysis.ICounter;
import org.jacoco.core.analysis.ILine;

/* JADX INFO: loaded from: classes7.dex */
public abstract class LineImpl implements ILine {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LineImpl[][][][] f98914c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LineImpl f98915d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected CounterImpl f98916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected CounterImpl f98917b;

    /* JADX INFO: renamed from: org.jacoco.core.internal.analysis.LineImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class Fix extends LineImpl {
        public Fix(int r3, int r4, int r5, int r6) {
            super(CounterImpl.e(r3, r4), CounterImpl.e(r5, r6), null);
        }
    }

    private static final class Var extends LineImpl {
    }

    static {
        f98914c = new LineImpl[9][][][];
        int r3 = 0;
    L4:
        if (r3 > 8) goto L16;
        f98914c[r3] = new LineImpl[9][][];
        int r4 = 0;
    L6:
        if (r4 > 8) goto L15;
        f98914c[r3][r4] = new LineImpl[5][];
        int r5 = 0;
    L9:
        if (r5 > 4) goto L14;
        f98914c[r3][r4][r5] = new LineImpl[5];
        int r8 = 0;
    L11:
        if (r8 > 4) goto L13;
        f98914c[r3][r4][r5][r8] = new Fix(r3, r4, r5, r8);
        r8 = r8 + 1;
        goto L11
    L13:
        r5 = r5 + 1;
        goto L9
    L14:
        r4 = r4 + 1;
        goto L6
    L15:
        r3 = r3 + 1;
        goto L4
    L16:
        f98915d = f98914c[0][0][0][0];
    }

    /* synthetic */ LineImpl(CounterImpl r3, CounterImpl r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // org.jacoco.core.analysis.ILine
    public ICounter a() {
        return this.f98917b;
    }

    @Override // org.jacoco.core.analysis.ILine
    public ICounter b() {
        return this.f98916a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof ILine) == false) goto L10;
        ILine r5 = (ILine) r4;
        if (this.f98916a.equals(r5.b()) == false) goto L10;
        if (this.f98917b.equals(r5.a()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return (this.f98916a.hashCode() * 23) ^ this.f98917b.hashCode();
    }

    private LineImpl(CounterImpl r3, CounterImpl r4) {
        this.f98916a = r3;
        this.f98917b = r4;
    }
}
