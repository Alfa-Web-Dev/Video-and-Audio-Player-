package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n54 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f10650a;

    public n54(n03 r3) {
        this.f10650a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        nn0 r3 = (nn0) this.f10650a.get();
        Intrinsics.h(r3, "delayPageLoadedGmsgHandler");
        return new g54(r3);
    }
}
