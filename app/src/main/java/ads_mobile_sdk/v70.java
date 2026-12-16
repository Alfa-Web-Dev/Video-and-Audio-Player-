package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f16519a;

    public v70(n03 r3) {
        this.f16519a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        xq2 r3 = (xq2) this.f16519a.get();
        Intrinsics.h(r3, "persistentSdkCoreDataGmsgHandler");
        return new c70(r3);
    }
}
