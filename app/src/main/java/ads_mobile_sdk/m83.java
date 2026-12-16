package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m83 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f10096a;

    public m83(n03 r3) {
        this.f10096a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        d73 r3 = (d73) this.f10096a.get();
        Intrinsics.h(r3, "refreshGmsgHandler");
        return new c70(r3);
    }
}
