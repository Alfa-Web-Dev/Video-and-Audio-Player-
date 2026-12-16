package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class mu1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f10475a;

    public mu1(n03 r3) {
        this.f10475a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        nc1 r3 = (nc1) this.f10475a.get();
        Intrinsics.h(r3, "inMemorySdkCoreDataGmsgHandler");
        return new du1(r3);
    }
}
