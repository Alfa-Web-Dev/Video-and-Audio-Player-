package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ki1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f8637a;

    public ki1(n03 r3) {
        this.f8637a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        dj1 r3 = (dj1) this.f8637a.get();
        Intrinsics.h(r3, "inspectorSetApplicationStateGmsgHandler");
        return new fi1(r3);
    }
}
