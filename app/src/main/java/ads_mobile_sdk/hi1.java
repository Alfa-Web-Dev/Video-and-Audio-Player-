package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class hi1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6243a;

    public hi1(n03 r3) {
        this.f6243a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        mz r3 = (mz) this.f6243a.get();
        Intrinsics.h(r3, "closeGmsgHandler");
        return new fi1(r3);
    }
}
