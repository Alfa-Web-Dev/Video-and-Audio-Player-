package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a22 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f95a;

    public a22(n03 r3) {
        this.f95a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        t02 r3 = (t02) this.f95a.get();
        Intrinsics.h(r3, "mraidAdEventListener");
        return (tk1) ou2.c(r3);
    }
}
