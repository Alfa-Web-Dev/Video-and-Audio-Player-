package com.google.firebase.components;

/* JADX INFO: loaded from: classes4.dex */
public final class Preconditions {
    public static void a(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r4);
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

    public static void d(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r4);
    }
}
