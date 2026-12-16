package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class vv0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f17117a;

    public vv0(n03 r3) {
        this.f17117a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        mz r3 = (mz) this.f17117a.get();
        Intrinsics.h(r3, "closeGmsgHandler");
        return new c70(r3);
    }
}
