package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ja2 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7650a;

    public ja2(n03 r3) {
        this.f7650a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        f84 r3 = (f84) this.f7650a.get();
        Intrinsics.h(r3, "viewLocationGmsgHandler");
        return new ba2(r3);
    }
}
