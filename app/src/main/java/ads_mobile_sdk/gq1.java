package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class gq1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5767a;

    public gq1(n03 r3) {
        this.f5767a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        lb4 r3 = (lb4) this.f5767a.get();
        Intrinsics.h(r3, "webViewPrefetchAdRequestListener");
        return (zl1) ou2.c(r3);
    }
}
