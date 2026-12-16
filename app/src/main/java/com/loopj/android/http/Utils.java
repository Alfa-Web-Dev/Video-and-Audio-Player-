package com.loopj.android.http;

/* JADX INFO: loaded from: classes5.dex */
class Utils {
    private Utils() {
    }

    public static void asserts(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new AssertionError(r4);
    }

    public static <T> T notNull(T r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(r4 + " should not be null!");
    }
}
