package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h34 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i80 f5955a;

    public h34(i80 r3) {
        Intrinsics.h(r3, "creativeWebViewViewabilityMonitor");
        this.f5955a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        i80 r6 = this.f5955a;
        r6.f6854g.getAndSet(true);
        Object r7 = r6.b(r5);
        if (r7 == IntrinsicsKt.g()) goto L7;
        r7 = Unit.f86163a;
    L7:
        if (r7 != IntrinsicsKt.g()) goto L10;
        return r7;
    L10:
        return Unit.f86163a;
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.D;
    }
}
