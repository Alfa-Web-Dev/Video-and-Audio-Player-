package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class CollectPreconditions {
    static void a(Object r3, Object r4) {
        if (r3 == null) goto L8;
        if (r4 == null) goto L6;
        return;
    L6:
        throw new NullPointerException("null value in entry: " + r3 + "=null");
    L8:
        throw new NullPointerException("null key in entry: null=" + r4);
    }

    static int b(int r3, String r4) {
        if (r3 < 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(r4 + " cannot be negative but was: " + r3);
    }

    static long c(long r3, String r4) {
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(r4 + " cannot be negative but was: " + r3);
    }

    static void d(int r3, String r4) {
        if (r3 <= 0) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r4 + " must be positive but was: " + r3);
    }

    static void e(boolean r3) {
        Preconditions.A(r3, "no calls to next() since the last call to remove()");
    }
}
