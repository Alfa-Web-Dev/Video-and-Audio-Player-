package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zv0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f20229a;

    public zv0(n03 r3) {
        this.f20229a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        k1 r3 = (k1) this.f20229a.get();
        Intrinsics.h(r3, "backButtonGmsgHandler");
        return new c70(r3);
    }
}
