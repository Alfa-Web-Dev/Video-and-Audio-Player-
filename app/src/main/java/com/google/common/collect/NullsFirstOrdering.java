package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class NullsFirstOrdering<T> extends Ordering<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Ordering f36913a;

    NullsFirstOrdering(Ordering r3) {
        this.f36913a = r3;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object r3, Object r4) {
        if (r3 != r4) goto L5;
        return 0;
    L5:
        if (r3 != null) goto L8;
        return -1;
    L8:
        if (r4 != null) goto L12;
        return 1;
    L12:
        return this.f36913a.compare(r3, r4);
    }

    @Override // java.util.Comparator
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof NullsFirstOrdering) == true) goto L8;
        return false;
    L8:
        return this.f36913a.equals(((NullsFirstOrdering) r3).f36913a);
    }

    @Override // com.google.common.collect.Ordering
    public Ordering h() {
        return this;
    }

    public int hashCode() {
        return this.f36913a.hashCode() ^ 957692532;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering i() {
        return this.f36913a.i();
    }

    @Override // com.google.common.collect.Ordering
    public Ordering m() {
        return this.f36913a.m().i();
    }

    public String toString() {
        return this.f36913a + ".nullsFirst()";
    }
}
