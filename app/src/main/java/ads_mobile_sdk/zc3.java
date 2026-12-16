package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zc3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f19824a;

    public zc3(n03 r3) {
        this.f19824a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        yb3 r3 = (yb3) this.f19824a.get();
        Intrinsics.h(r3, "rewardedAdRenderer");
        return (m2) ou2.c(r3);
    }
}
