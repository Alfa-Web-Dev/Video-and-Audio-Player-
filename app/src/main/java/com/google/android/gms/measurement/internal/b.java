package com.google.android.gms.measurement.internal;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ Set a(Object[] r5) {
        HashSet r3 = new HashSet(r5.length);
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L10;
        Object r7 = r5[r6];
        Objects.requireNonNull(r7);
        if (r3.add(r7) == false) goto L8;
        r6 = r6 + 1;
        goto L3
    L8:
        throw new IllegalArgumentException("duplicate element: " + r7);
    L10:
        return Collections.unmodifiableSet(r3);
    }
}
