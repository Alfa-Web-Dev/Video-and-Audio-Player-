package com.google.android.datatransport.runtime.retries;

/* JADX INFO: loaded from: classes3.dex */
public final class Retries {
    public static Object a(int r3, Object r4, Function r5, RetryStrategy r6) {
        if (r3 < 1) goto L5;
    L6:
        Object r7 = r5.apply(r4);
        r4 = r6.a(r4, r7);
        if (r4 == null) goto L10;
        r3 = r3 - 1;
        if (r3 >= 1) goto L6;
    L10:
        return r7;
    L5:
        return r5.apply(r4);
    }
}
