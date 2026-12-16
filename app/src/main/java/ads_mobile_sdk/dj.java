package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
abstract class dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f2831a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f2832b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f2833c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f2834d = false;

    static {
        if (f2831a == false) goto L5;
        Class<a02> r3 = a02.class;
    L6:
        f2833c = r3;
        if (f2831a == false) goto L9;
    L11:
        boolean r4 = false;
    L12:
        f2834d = r4;
        return;
    L9:
        if (a("org.robolectric.Robolectric") == null) goto L11;
        r4 = true;
        goto L12
    L5:
        r3 = a("libcore.io.Memory");
        goto L6
    }

    private static <T> Class<T> a(String r3) {
        return (Class<T>) Class.forName(r3);
    L4:
        return null;
    }

    public static boolean b() {
        if (f2831a == false) goto L5;
        return true;
    L5:
        if (f2833c != null) goto L7;
        return false;
    L7:
        if (f2834d == false) goto L14;
        return false;
    L14:
        return true;
    }

    public static Class<?> a() {
        return f2833c;
    }
}
