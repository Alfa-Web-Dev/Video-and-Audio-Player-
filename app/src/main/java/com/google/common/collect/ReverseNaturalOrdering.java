package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ReverseNaturalOrdering extends Ordering<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ReverseNaturalOrdering f36997a = null;
    private static final long serialVersionUID = 0;

    static {
        f36997a = new ReverseNaturalOrdering();
    }

    private ReverseNaturalOrdering() {
    }

    private Object readResolve() {
        return f36997a;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
        return o((Comparable) r3, (Comparable) r4);
    }

    @Override // com.google.common.collect.Ordering
    public /* bridge */ /* synthetic */ Object d(Object r3, Object r4) {
        return p((Comparable) r3, (Comparable) r4);
    }

    @Override // com.google.common.collect.Ordering
    public /* bridge */ /* synthetic */ Object f(Object r3, Object r4) {
        return q((Comparable) r3, (Comparable) r4);
    }

    @Override // com.google.common.collect.Ordering
    public Ordering m() {
        return Ordering.g();
    }

    public int o(Comparable r3, Comparable r4) {
        Preconditions.t(r3);
        if (r3 != r4) goto L7;
        return 0;
    L7:
        return r4.compareTo(r3);
    }

    public Comparable p(Comparable r3, Comparable r4) {
        return (Comparable) NaturalOrdering.f36910c.f(r3, r4);
    }

    public Comparable q(Comparable r3, Comparable r4) {
        return (Comparable) NaturalOrdering.f36910c.d(r3, r4);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
