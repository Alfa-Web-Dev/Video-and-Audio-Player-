package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class gx0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5842a;

    public gx0(n03 r3) {
        this.f5842a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        kb3 r3 = (kb3) this.f5842a.get();
        Intrinsics.h(r3, "rewardGmsgHandler");
        return new c70(r3);
    }
}
