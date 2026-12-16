package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class lv1 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f9765a;

    public lv1(n r3) {
        Intrinsics.h(r3, "activeJsEngine");
        this.f9765a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.H;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        return new u21(new kv1(this.f9765a.f10550a.getNumber()));
    }
}
