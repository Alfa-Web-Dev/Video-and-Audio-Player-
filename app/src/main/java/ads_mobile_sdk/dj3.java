package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class dj3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f2893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f2894b;

    public dj3(n03 r3, n03 r4) {
        this.f2893a = r3;
        this.f2894b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new cj3(gq0.a(this.f2893a), (zy) this.f2894b.get());
    }
}
