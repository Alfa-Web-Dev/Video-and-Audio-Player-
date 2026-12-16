package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class Preconditions {
    public static void a(Object r3, Class r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalStateException(r4.getCanonicalName() + " must be set");
    }

    public static Object b(Object r3) {
        r3.getClass();
        return r3;
    }

    public static Object c(Object r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }

    public static Object d(Object r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
