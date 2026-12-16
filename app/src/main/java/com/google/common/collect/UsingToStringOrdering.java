package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class UsingToStringOrdering extends Ordering<Object> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final UsingToStringOrdering f37241a = null;
    private static final long serialVersionUID = 0;

    static {
        f37241a = new UsingToStringOrdering();
    }

    private UsingToStringOrdering() {
    }

    private Object readResolve() {
        return f37241a;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object r3, Object r4) {
        return r3.toString().compareTo(r4.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}
