package org.jacoco.core.analysis;

import org.jacoco.core.internal.analysis.CounterImpl;

/* JADX INFO: loaded from: classes7.dex */
public class CoverageNodeImpl implements ICoverageNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ICoverageNode.ElementType f98867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f98868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected CounterImpl f98869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected CounterImpl f98870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected CounterImpl f98871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected CounterImpl f98872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected CounterImpl f98873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected CounterImpl f98874h;

    /* JADX INFO: renamed from: org.jacoco.core.analysis.CoverageNodeImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f98875a = null;

        static {
            int[] r3 = new int[ICoverageNode.CounterEntity.values().length];
            f98875a = r3;
            r3[ICoverageNode.CounterEntity.f98882a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            f98875a[ICoverageNode.CounterEntity.f98883b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            f98875a[ICoverageNode.CounterEntity.f98884c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            f98875a[ICoverageNode.CounterEntity.f98885d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            f98875a[ICoverageNode.CounterEntity.f98886e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            f98875a[ICoverageNode.CounterEntity.f98887f.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    @Override // org.jacoco.core.analysis.ICoverageNode
    public ICounter a(ICoverageNode.CounterEntity r3) {
        switch(AnonymousClass1.f98875a[r3.ordinal()]) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        throw new AssertionError(r3);
    L7:
        return c();
    L9:
        return g();
    L11:
        return d();
    L13:
        return f();
    L15:
        return b();
    L17:
        return e();
    }

    public ICounter b() {
        return this.f98869c;
    }

    public ICounter c() {
        return this.f98874h;
    }

    public ICounter d() {
        return this.f98872f;
    }

    public ICounter e() {
        return this.f98870d;
    }

    public ICounter f() {
        return this.f98871e;
    }

    public ICounter g() {
        return this.f98873g;
    }

    public String toString() {
        return this.f98868b + " [" + this.f98867a + "]";
    }
}
