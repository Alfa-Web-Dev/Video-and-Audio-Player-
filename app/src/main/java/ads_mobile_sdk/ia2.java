package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ia2 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6904a;

    public ia2(n03 r3) {
        this.f6904a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        d84 r3 = (d84) this.f6904a.get();
        Intrinsics.h(r3, "videoMetadataGmsgHandler");
        return new ba2(r3);
    }
}
