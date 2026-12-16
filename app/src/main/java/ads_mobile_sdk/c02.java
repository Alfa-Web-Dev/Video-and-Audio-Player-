package ads_mobile_sdk;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c02 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lo f1627a;

    public c02(lo r3) {
        Intrinsics.h(r3, "appState");
        this.f1627a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.I;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r9) {
        Runtime r10 = Runtime.getRuntime();
        return new u21(new b02(r10.freeMemory(), r10.maxMemory(), r10.totalMemory(), ((dw1) this.f1627a.f9614a).f3240c));
    }
}
