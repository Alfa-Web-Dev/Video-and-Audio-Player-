package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class fu1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5143a;

    public fu1(n03 r3) {
        this.f5143a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        t64 r3 = (t64) this.f5143a.get();
        Intrinsics.h(r3, "updateConsentAllowlistGmsgHandler");
        return new du1(r3);
    }
}
