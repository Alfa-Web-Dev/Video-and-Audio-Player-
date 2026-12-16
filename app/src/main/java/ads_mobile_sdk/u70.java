package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15871a;

    public u70(n03 r3) {
        this.f15871a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        zk3 r3 = (zk3) this.f15871a.get();
        Intrinsics.h(r3, "paidPersonalizationEnabledGmsgHandler");
        return new c70(r3);
    }
}
