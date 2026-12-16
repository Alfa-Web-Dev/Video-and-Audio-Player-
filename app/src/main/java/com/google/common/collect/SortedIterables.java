package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SortedIterables {
    public static Comparator a(SortedSet r3) {
        Comparator r4 = r3.comparator();
        if (r4 == null) goto L5;
        return r4;
    L5:
        return Ordering.g();
    }

    public static boolean b(Comparator r3, Iterable r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        if ((r4 instanceof SortedSet) == false) goto L6;
        Comparator r5 = a((SortedSet) r4);
    L9:
        return r3.equals(r5);
    L6:
        if ((r4 instanceof SortedIterable) == false) goto L10;
        r5 = ((SortedIterable) r4).comparator();
        goto L9
    L10:
        return false;
    }
}
