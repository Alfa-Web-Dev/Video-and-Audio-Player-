package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7589a;

    public j70(n03 r3) {
        this.f7589a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        nn0 r3 = (nn0) this.f7589a.get();
        Intrinsics.h(r3, "delayPageLoadedGmsgHandler");
        return new c70(r3);
    }
}
