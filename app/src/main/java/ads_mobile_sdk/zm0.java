package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zm0 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lo f20128a;

    public zm0(lo r3) {
        Intrinsics.h(r3, "appState");
        this.f20128a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2515w;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r4) {
        Object r3 = this.f20128a.f9620g.get();
        Intrinsics.g(r3, "get(...)");
        return new u21(new ym0((String) r3, this.f20128a.f9621h.get()));
    }
}
