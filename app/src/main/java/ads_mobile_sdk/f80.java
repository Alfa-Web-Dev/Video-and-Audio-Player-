package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f80 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f4385a;

    public f80(n03 r3) {
        this.f4385a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        ad4 r3 = (ad4) this.f4385a.get();
        Intrinsics.h(r3, "webViewViewabilityMonitor");
        return new w60(r3);
    }
}
