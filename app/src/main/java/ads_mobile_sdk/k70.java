package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f8414a;

    public k70(n03 r3) {
        this.f8414a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        qz0 r3 = (qz0) this.f8414a.get();
        Intrinsics.h(r3, "fluidHeightGmsgHandler");
        return new c70(r3);
    }
}
