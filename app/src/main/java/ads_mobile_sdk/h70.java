package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6006a;

    public h70() {
        this.f6006a = hw.f6611a;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        gw r3 = (gw) this.f6006a.get();
        Intrinsics.h(r3, "canOpenUrlsGmsgHandler");
        return new c70(r3);
    }
}
