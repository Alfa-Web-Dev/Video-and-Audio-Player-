package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ws0 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rk3 f17860a;

    public ws0(rk3 r3) {
        Intrinsics.h(r3, "sessionExperimentIds");
        this.f17860a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.A;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        return new u21(new vs0(this.f17860a.a()));
    }
}
