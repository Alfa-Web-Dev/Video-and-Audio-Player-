package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Count implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f36267a;

    public boolean equals(Object r3) {
        if ((r3 instanceof Count) == true) goto L5;
        return false;
    L5:
        if (((Count) r3).f36267a != this.f36267a) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return this.f36267a;
    }

    public String toString() {
        return Integer.toString(this.f36267a);
    }
}
