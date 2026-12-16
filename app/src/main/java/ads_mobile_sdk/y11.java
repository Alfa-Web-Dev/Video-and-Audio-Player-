package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
class y11 implements f02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y11 f18663a = null;

    static {
        f18663a = new y11();
    }

    private y11() {
    }

    public static y11 a() {
        return f18663a;
    }

    @Override // ads_mobile_sdk.f02
    public e02 a(Class<?> r5) {
        if (z11.class.isAssignableFrom(r5) == false) goto L10;
        return (e02) z11.a(r5.asSubclass(z11.class)).d();
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for " + r5.getName(), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: " + r5.getName());
    }
}
