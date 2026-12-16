package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class pe1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f12298a;

    public pe1(mj3 r3) {
        this.f12298a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f12298a;
        Intrinsics.h(r3, "sdkCorePostInitializationTask");
        return new kt2(r3);
    }
}
