package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public abstract class ou2 {
    public static Object a(Object r3) {
        r3.getClass();
        return r3;
    }

    public static void b(Object r3, Class r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalStateException(r4.getCanonicalName() + " must be set");
    }

    public static Object c(Object r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("Cannot return null from a non- @Provides method");
    }
}
