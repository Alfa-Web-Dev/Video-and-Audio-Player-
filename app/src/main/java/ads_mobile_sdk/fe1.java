package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class fe1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f4564a;

    public fe1(n03 r3) {
        this.f4564a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f4564a;
        return md1.a(r3, "deviceProperties", r3, false);
    }
}
