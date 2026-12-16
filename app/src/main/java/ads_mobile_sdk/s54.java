package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s54 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f14209a;

    public s54(n03 r3) {
        this.f14209a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        xq2 r3 = (xq2) this.f14209a.get();
        Intrinsics.h(r3, "persistentSdkCoreDataGmsgHandler");
        return new g54(r3);
    }
}
