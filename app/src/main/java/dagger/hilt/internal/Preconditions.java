package dagger.hilt.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class Preconditions {
    public static Object a(Object r3) {
        r3.getClass();
        return r3;
    }

    public static Object b(Object r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }

    public static void c(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.format(r4, r5));
    }
}
