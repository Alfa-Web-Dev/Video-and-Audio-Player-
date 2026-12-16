package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j00 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7467a;

    public j00(ok1 r3) {
        this.f7467a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        ma3 r3 = (ma3) this.f7467a.get();
        Intrinsics.h(r3, "requestType");
        return (ma3) ou2.c(r3);
    }
}
