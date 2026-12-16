package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p54 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f12106a;

    public p54(n03 r3) {
        this.f12106a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        za1 r3 = (za1) this.f12106a.get();
        Intrinsics.h(r3, "httpTrackGmsgHandler");
        return new g54(r3);
    }
}
