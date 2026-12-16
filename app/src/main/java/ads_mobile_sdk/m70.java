package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f10075a;

    public m70(n03 r3) {
        this.f10075a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        za1 r3 = (za1) this.f10075a.get();
        Intrinsics.h(r3, "httpTrackGmsgHandler");
        return new c70(r3);
    }
}
