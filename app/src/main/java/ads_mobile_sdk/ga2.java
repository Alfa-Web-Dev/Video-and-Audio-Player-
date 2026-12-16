package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ga2 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5437a;

    public ga2(n03 r3) {
        this.f5437a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        xq2 r3 = (xq2) this.f5437a.get();
        Intrinsics.h(r3, "persistentSdkCoreDataGmsgHandler");
        return new ba2(r3);
    }
}
