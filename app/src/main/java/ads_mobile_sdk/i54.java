package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i54 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6810a;

    public i54(n03 r3) {
        this.f6810a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        xk r3 = (xk) this.f6810a.get();
        Intrinsics.h(r3, "appEventGmsgHandler");
        return new g54(r3);
    }
}
