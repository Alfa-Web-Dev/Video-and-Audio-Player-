package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f4368a;

    public f70(n03 r3) {
        this.f4368a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        vv r3 = (vv) this.f4368a.get();
        Intrinsics.h(r3, "canOpenAppGmsgHandler");
        return new c70(r3);
    }
}
