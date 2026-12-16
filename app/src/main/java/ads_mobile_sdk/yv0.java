package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class yv0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f19388a;

    public yv0(n03 r3) {
        this.f19388a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        vr1 r3 = (vr1) this.f19388a.get();
        Intrinsics.h(r3, "interstitialPropertiesGmsgHandler");
        return new c70(r3);
    }
}
