package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Comparators {
    public static Comparator a(Comparator r3) {
        return new LexicographicalOrdering((Comparator) Preconditions.t(r3));
    }

    public static Comparable b(Comparable r3, Comparable r4) {
        if (r3.compareTo(r4) < 0) goto L5;
        return r3;
    L5:
        return r4;
    }
}
