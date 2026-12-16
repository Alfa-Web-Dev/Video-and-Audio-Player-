package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f18150a;

    public x70(n03 r3) {
        this.f18150a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        d84 r3 = (d84) this.f18150a.get();
        Intrinsics.h(r3, "videoMetadataGmsgHandler");
        return new c70(r3);
    }
}
