package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ni1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f10869a;

    public ni1(n03 r3) {
        this.f10869a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        mg1 r3 = (mg1) this.f10869a.get();
        Intrinsics.h(r3, "backButtonGmsgHandler");
        return new fi1(r3);
    }
}
