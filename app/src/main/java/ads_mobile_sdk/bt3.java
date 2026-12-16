package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class bt3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f1522a;

    public bt3(n03 r3) {
        this.f1522a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        vv r3 = (vv) this.f1522a.get();
        Intrinsics.h(r3, "canOpenAppGmsgHandler");
        return new zs3(r3);
    }
}
