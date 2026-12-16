package ads_mobile_sdk;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zs3 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d71 f20210a;

    public zs3(d71 r3) {
        Intrinsics.h(r3, "gmsgHandler");
        this.f20210a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        return this.f20210a.a(r3, r4, r5);
    }

    @Override // ads_mobile_sdk.d71
    public final d71 f() {
        return this.f20210a.f();
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return this.f20210a.g();
    }

    @Override // ads_mobile_sdk.d71
    public final boolean i() {
        return this.f20210a.i();
    }

    @Override // ads_mobile_sdk.d71
    public final String k() {
        return this.f20210a.k();
    }

    @Override // ads_mobile_sdk.d71
    public final void a(String r3) {
        Intrinsics.h(r3, "adKey");
        this.f20210a.a(r3);
    }
}
