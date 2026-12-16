package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f18842a;

    public y70(n03 r3) {
        this.f18842a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        ww1 r3 = (ww1) this.f18842a.get();
        Intrinsics.h(r3, "logScionEventGmsgHandler");
        return new c70(r3);
    }
}
