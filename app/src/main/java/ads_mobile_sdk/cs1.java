package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class cs1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f2291a;

    public cs1(n03 r3) {
        this.f2291a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        pr1 r3 = (pr1) this.f2291a.get();
        Intrinsics.h(r3, "interstitialAdRenderer");
        return (m2) ou2.c(r3);
    }
}
