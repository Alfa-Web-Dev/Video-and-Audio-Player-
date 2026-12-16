package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f11450a;

    public o70(n03 r3) {
        this.f11450a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        tw1 r3 = (tw1) this.f11450a.get();
        Intrinsics.h(r3, "logGmsgHandler");
        return new c70(r3);
    }
}
