package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ht3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6581a;

    public ht3(n03 r3) {
        this.f6581a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        zk3 r3 = (zk3) this.f6581a.get();
        Intrinsics.h(r3, "paidPersonalizationEnabledGmsgHandler");
        return new zs3(r3);
    }
}
