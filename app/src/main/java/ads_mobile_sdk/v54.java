package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v54 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f16503a;

    public v54(n03 r3) {
        this.f16503a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        k1 r3 = (k1) this.f16503a.get();
        Intrinsics.h(r3, "backButtonGmsgHandler");
        return new g54(r3);
    }
}
