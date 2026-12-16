package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class LexicographicalOrdering<T> extends Ordering<Iterable<T>> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator f36598a;

    LexicographicalOrdering(Comparator r3) {
        this.f36598a = r3;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
        return o((Iterable) r3, (Iterable) r4);
    }

    @Override // java.util.Comparator
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof LexicographicalOrdering) == true) goto L8;
        return false;
    L8:
        return this.f36598a.equals(((LexicographicalOrdering) r3).f36598a);
    }

    public int hashCode() {
        return this.f36598a.hashCode() ^ 2075626741;
    }

    public int o(Iterable r4, Iterable r5) {
        Iterator<T> r6 = r4.iterator();
        Iterator<T> r7 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L13;
        if (r7.hasNext() == false) goto L7;
        int r3 = this.f36598a.compare(r6.next(), r7.next());
        if (r3 == 0) goto L4;
        return r3;
    L7:
        return 1;
    L13:
        if (r7.hasNext() == false) goto L16;
        return -1;
    L16:
        return 0;
    }

    public String toString() {
        return this.f36598a + ".lexicographical()";
    }
}
