package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hm2 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h63 f6365a;

    public hm2(h63 r3) {
        Intrinsics.h(r3, "recursiveAdData");
        this.f6365a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.M;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        return new u21(new gm2(this.f6365a));
    }
}
