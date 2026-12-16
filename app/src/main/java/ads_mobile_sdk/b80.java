package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b80 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f1002a;

    public b80(n03 r3) {
        this.f1002a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        be r3 = (be) this.f1002a.get();
        Intrinsics.h(r3, "adViewabilityMonitor");
        return new n60(r3);
    }
}
