package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class nk3 extends ef3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ok3 f11005b;

    public nk3(ok3 r3) {
        this.f11005b = r3;
    }

    @Override // ads_mobile_sdk.ef3
    public final void a() {
        pk3 r3 = this.f11005b.f11739a;
        r3.f12431b.a("unlinkToDeath", new Object[0]);
        r3.f12443n.asBinder().unlinkToDeath(r3.f12440k, 0);
        pk3 r4 = this.f11005b.f11739a;
        r4.f12443n = null;
        r4.f12436g = false;
    }
}
