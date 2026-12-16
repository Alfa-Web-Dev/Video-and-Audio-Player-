package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f10671a;

    public n70(n03 r3) {
        this.f10671a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        f84 r3 = (f84) this.f10671a.get();
        Intrinsics.h(r3, "locationGmsgHandler");
        return new c70(r3);
    }
}
