package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e70 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f3497a;

    public e70(n03 r3) {
        this.f3497a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        xk r3 = (xk) this.f3497a.get();
        Intrinsics.h(r3, "appEventGmsgHandler");
        return new c70(r3);
    }
}
