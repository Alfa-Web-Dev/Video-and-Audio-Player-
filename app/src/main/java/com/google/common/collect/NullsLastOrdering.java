package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class NullsLastOrdering<T> extends Ordering<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Ordering f36914a;

    NullsLastOrdering(Ordering r3) {
        this.f36914a = r3;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object r3, Object r4) {
        if (r3 != r4) goto L5;
        return 0;
    L5:
        if (r3 != null) goto L8;
        return 1;
    L8:
        if (r4 != null) goto L12;
        return -1;
    L12:
        return this.f36914a.compare(r3, r4);
    }

    @Override // java.util.Comparator
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof NullsLastOrdering) == true) goto L8;
        return false;
    L8:
        return this.f36914a.equals(((NullsLastOrdering) r3).f36914a);
    }

    @Override // com.google.common.collect.Ordering
    public Ordering h() {
        return this.f36914a.h();
    }

    public int hashCode() {
        return this.f36914a.hashCode() ^ (-921210296);
    }

    @Override // com.google.common.collect.Ordering
    public Ordering i() {
        return this;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering m() {
        return this.f36914a.m().h();
    }

    public String toString() {
        return this.f36914a + ".nullsLast()";
    }
}
