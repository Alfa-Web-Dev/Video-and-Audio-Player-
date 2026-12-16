package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ApproximationBounds<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f90536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f90537b;

    public ApproximationBounds(Object r3, Object r4) {
        this.f90536a = r3;
        this.f90537b = r4;
    }

    public final Object a() {
        return this.f90536a;
    }

    public final Object b() {
        return this.f90537b;
    }

    public final Object c() {
        return this.f90536a;
    }

    public final Object d() {
        return this.f90537b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApproximationBounds) == true) goto L8;
        return false;
    L8:
        ApproximationBounds r6 = (ApproximationBounds) r5;
        if (Intrinsics.c(this.f90536a, r6.f90536a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f90537b, r6.f90537b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        Object r3 = this.f90536a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Object r7 = this.f90537b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f90536a + ", upper=" + this.f90537b + ')';
    }
}
