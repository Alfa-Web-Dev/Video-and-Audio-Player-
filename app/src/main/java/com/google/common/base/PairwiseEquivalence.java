package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class PairwiseEquivalence<E, T extends E> extends Equivalence<Iterable<T>> implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Equivalence f35747a;

    @Override // com.google.common.base.Equivalence
    protected /* bridge */ /* synthetic */ boolean a(Object r3, Object r4) {
        return i((Iterable) r3, (Iterable) r4);
    }

    @Override // com.google.common.base.Equivalence
    protected /* bridge */ /* synthetic */ int b(Object r3) {
        return j((Iterable) r3);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof PairwiseEquivalence) == true) goto L5;
        return false;
    L5:
        return this.f35747a.equals(((PairwiseEquivalence) r3).f35747a);
    }

    public int hashCode() {
        return this.f35747a.hashCode() ^ 1185147655;
    }

    protected boolean i(Iterable r5, Iterable r6) {
        Iterator r7 = r5.iterator();
        Iterator r8 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        if (r8.hasNext() == false) goto L11;
        if (this.f35747a.f(r7.next(), r8.next()) == true) goto L4;
        return false;
    L11:
        if (r7.hasNext() == false) goto L13;
    L16:
        return false;
    L13:
        if (r8.hasNext() == true) goto L16;
        return true;
    }

    protected int j(Iterable r4) {
        Iterator r5 = r4.iterator();
        int r3 = 78721;
    L4:
        if (r5.hasNext() == false) goto L6;
        Object r6 = r5.next();
        r3 = (r3 * 24943) + this.f35747a.g(r6);
        goto L4
    L6:
        return r3;
    }

    public String toString() {
        return this.f35747a + ".pairwise()";
    }
}
