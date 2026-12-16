package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class yd1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f18976a;

    public yd1(n03 r3) {
        this.f18976a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f18976a;
        Intrinsics.h(r3, "batterySignalSource");
        return new kt2(r3);
    }
}
