package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class oa3 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ol2 f11522a;

    public oa3(ol2 r3) {
        Intrinsics.h(r3, "paidLifecycleWrapper");
        this.f11522a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        this.f11522a.a();
        this.f11522a.b();
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18740z;
    }
}
