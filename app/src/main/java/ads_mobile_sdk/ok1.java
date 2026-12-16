package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ok1 implements gt0, wv1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ok1 f11736b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11737a;

    static {
        f11736b = new ok1(null);
    }

    public ok1(Object r3) {
        this.f11737a = r3;
    }

    public static ok1 a(Object r3) {
        if (r3 == null) goto L7;
        return new ok1(r3);
    L7:
        throw new NullPointerException("instance cannot be null");
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return this.f11737a;
    }
}
