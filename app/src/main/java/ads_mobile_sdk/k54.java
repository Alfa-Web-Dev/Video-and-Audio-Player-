package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k54 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f8399a;

    public k54(n03 r3) {
        this.f8399a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        mz r3 = (mz) this.f8399a.get();
        Intrinsics.h(r3, "closeGmsgHandler");
        return new g54(r3);
    }
}
