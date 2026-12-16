package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class wq implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f17843a;

    public wq(n03 r3) {
        this.f17843a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        nd3 r3 = (nd3) this.f17843a.get();
        Intrinsics.h(r3, "renderer");
        return (m2) ou2.c(r3);
    }
}
