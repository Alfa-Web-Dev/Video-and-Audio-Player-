package com.google.api.client.repackaged.com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
public final class Throwables {
    public static RuntimeException a(Throwable r3) {
        c((Throwable) Preconditions.e(r3));
        throw new RuntimeException(r3);
    }

    public static void b(Throwable r3, Class r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r4.isInstance(r3) == true) goto L7;
        return;
    L7:
        throw ((Throwable) r4.cast(r3));
    }

    public static void c(Throwable r3) {
        b(r3, Error.class);
        b(r3, RuntimeException.class);
    }
}
