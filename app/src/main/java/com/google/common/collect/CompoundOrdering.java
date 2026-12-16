package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class CompoundOrdering<T> extends Ordering<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator[] f36255a;

    CompoundOrdering(Comparator r3, Comparator r4) {
        this.f36255a = new Comparator[]{r3, r4};
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object r5, Object r6) {
        int r3 = 0;
    L3:
        Comparator[] r4 = this.f36255a;
        if (r3 >= r4.length) goto L9;
        int r7 = r4[r3].compare(r5, r6);
        if (r7 != 0) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return r7;
    L9:
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof CompoundOrdering) == true) goto L8;
        return false;
    L8:
        return Arrays.equals(this.f36255a, ((CompoundOrdering) r3).f36255a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f36255a);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f36255a) + ")";
    }
}
