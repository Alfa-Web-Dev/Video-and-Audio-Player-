package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hs1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6561a;

    public hs1(n03 r3) {
        this.f6561a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        nd3 r3 = (nd3) this.f6561a.get();
        Intrinsics.h(r3, "renderer");
        return (m2) ou2.c(r3);
    }
}
