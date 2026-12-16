package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ss3 implements n03 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f14768c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile n03 f14769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f14770b;

    static {
        f14768c = new Object();
    }

    public ss3(gt0 r3) {
        this.f14770b = f14768c;
        this.f14769a = r3;
    }

    public static n03 a(gt0 r3) {
        if ((r3 instanceof ss3) == false) goto L5;
    L9:
        return r3;
    L5:
        if ((r3 instanceof gq0) == true) goto L9;
        return new ss3(r3);
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        Object r3 = this.f14770b;
        if (r3 != f14768c) goto L10;
        n03 r4 = this.f14769a;
        if (r4 == null) goto L7;
        Object r5 = r4.get();
        this.f14770b = r5;
        this.f14769a = null;
        return r5;
    L7:
        return this.f14770b;
    L10:
        return r3;
    }
}
