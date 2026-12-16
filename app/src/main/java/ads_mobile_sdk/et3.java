package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class et3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f4094a;

    public et3(n03 r3) {
        this.f4094a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        tw1 r3 = (tw1) this.f4094a.get();
        Intrinsics.h(r3, "logGmsgHandler");
        return new zs3(r3);
    }
}
