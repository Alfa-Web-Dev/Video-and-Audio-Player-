package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ReverseOrdering<T> extends Ordering<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Ordering f36998a;

    ReverseOrdering(Ordering r3) {
        this.f36998a = (Ordering) Preconditions.t(r3);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object r3, Object r4) {
        return this.f36998a.compare(r4, r3);
    }

    @Override // com.google.common.collect.Ordering
    public Object d(Object r3, Object r4) {
        return this.f36998a.f(r3, r4);
    }

    @Override // java.util.Comparator
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof ReverseOrdering) == true) goto L8;
        return false;
    L8:
        return this.f36998a.equals(((ReverseOrdering) r3).f36998a);
    }

    @Override // com.google.common.collect.Ordering
    public Object f(Object r3, Object r4) {
        return this.f36998a.d(r3, r4);
    }

    public int hashCode() {
        return -this.f36998a.hashCode();
    }

    @Override // com.google.common.collect.Ordering
    public Ordering m() {
        return this.f36998a;
    }

    public String toString() {
        return this.f36998a + ".reverse()";
    }
}
