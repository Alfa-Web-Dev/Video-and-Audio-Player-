package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class zd1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f19828a;

    public zd1(n03 r3) {
        this.f19828a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f19828a;
        Intrinsics.h(r3, "chromeVariationsProvider");
        return new kt2(r3);
    }
}
