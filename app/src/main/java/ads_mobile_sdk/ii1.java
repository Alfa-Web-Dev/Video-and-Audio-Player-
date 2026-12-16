package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ii1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7065a;

    public ii1(n03 r3) {
        this.f7065a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        he0 r3 = (he0) this.f7065a.get();
        Intrinsics.h(r3, "customCloseGmsgHandler");
        return new fi1(r3);
    }
}
