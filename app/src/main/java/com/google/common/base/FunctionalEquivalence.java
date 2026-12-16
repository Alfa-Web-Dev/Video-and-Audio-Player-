package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class FunctionalEquivalence<F, T> extends Equivalence<F> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function f35711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Equivalence f35712b;

    @Override // com.google.common.base.Equivalence
    protected boolean a(Object r3, Object r4) {
        return this.f35712b.f(this.f35711a.apply(r3), this.f35711a.apply(r4));
    }

    @Override // com.google.common.base.Equivalence
    protected int b(Object r3) {
        return this.f35712b.g(this.f35711a.apply(r3));
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FunctionalEquivalence) == false) goto L12;
        FunctionalEquivalence r6 = (FunctionalEquivalence) r5;
        if (this.f35711a.equals(r6.f35711a) == false) goto L12;
        if (this.f35712b.equals(r6.f35712b) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return Objects.b(new Object[]{this.f35711a, this.f35712b});
    }

    public String toString() {
        return this.f35712b + ".onResultOf(" + this.f35711a + ")";
    }
}
