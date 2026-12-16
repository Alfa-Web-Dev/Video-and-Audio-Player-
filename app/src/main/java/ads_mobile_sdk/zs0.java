package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
abstract class zs0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class<?> f20208a = null;

    static {
        f20208a = c();
    }

    public static bt0 a() {
        bt0 r3 = a("getEmptyRegistry");
        if (r3 == null) goto L6;
        return r3;
    L6:
        return bt0.f1509f;
    }

    public static bt0 b() {
        bt0 r3 = a("loadGeneratedRegistry");
        if (r3 == null) goto L5;
        return r3;
    L5:
        bt0 r4 = bt0.d();
        if (r4 == null) goto L9;
        return r4;
    L9:
        return a();
    }

    public static Class<?> c() {
        return Class.forName("com.google.protobuf.ExtensionRegistry");
    L4:
        return null;
    }

    private static final bt0 a(String r3) {
        Class<?> r4 = f20208a;
        if (r4 != null) goto L8;
        return null;
    L8:
        return (bt0) r4.getDeclaredMethod(r3, null).invoke(null, null);
    L7:
        return null;
    }
}
