package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q64 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i80 f12882a;

    public q64(i80 r3) {
        Intrinsics.h(r3, "creativeWebViewViewabilityMonitor");
        this.f12882a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        this.f12882a.f6854g.getAndSet(false);
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.E;
    }
}
