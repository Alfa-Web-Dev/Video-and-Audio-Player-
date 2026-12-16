package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s93 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14301a;

    public s93(String r3) {
        Intrinsics.h(r3, "requestId");
        this.f14301a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.R;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        return new u21(new r93(this.f14301a));
    }
}
