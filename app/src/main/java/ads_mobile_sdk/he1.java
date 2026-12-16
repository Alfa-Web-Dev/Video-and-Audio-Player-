package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class he1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6122a;

    public he1(n03 r3) {
        this.f6122a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f6122a;
        return md1.a(r3, "nativeAdSettingsDataStore", r3, false);
    }
}
