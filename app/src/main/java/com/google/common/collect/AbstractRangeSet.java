package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractRangeSet<C extends Comparable> implements RangeSet<C> {
    AbstractRangeSet() {
    }

    public boolean a(Comparable r3) {
        if (b(r3) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public abstract Range b(Comparable r3);

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof RangeSet) == true) goto L8;
        return false;
    L8:
        return d().equals(((RangeSet) r3).d());
    }

    public final int hashCode() {
        return d().hashCode();
    }

    public final String toString() {
        return d().toString();
    }
}
