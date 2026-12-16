package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ft3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5036a;

    public ft3(n03 r3) {
        this.f5036a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        oa3 r3 = (oa3) this.f5036a.get();
        Intrinsics.h(r3, "resetPaidGmsgHandler");
        return new zs3(r3);
    }
}
