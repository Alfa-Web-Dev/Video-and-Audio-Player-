package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ComparatorOrdering<T> extends Ordering<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator f36250a;

    ComparatorOrdering(Comparator r3) {
        this.f36250a = (Comparator) Preconditions.t(r3);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object r3, Object r4) {
        return this.f36250a.compare(r3, r4);
    }

    @Override // java.util.Comparator
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof ComparatorOrdering) == true) goto L8;
        return false;
    L8:
        return this.f36250a.equals(((ComparatorOrdering) r3).f36250a);
    }

    public int hashCode() {
        return this.f36250a.hashCode();
    }

    public String toString() {
        return this.f36250a.toString();
    }
}
