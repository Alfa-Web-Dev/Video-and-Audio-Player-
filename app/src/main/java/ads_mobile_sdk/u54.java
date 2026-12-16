package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u54 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15850a;

    public u54(n03 r3) {
        this.f15850a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        d84 r3 = (d84) this.f15850a.get();
        Intrinsics.h(r3, "videoMetadataGmsgHandler");
        return new g54(r3);
    }
}
