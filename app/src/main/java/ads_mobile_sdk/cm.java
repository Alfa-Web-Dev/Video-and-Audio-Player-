package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class cm implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f2196a;

    public cm(n03 r3) {
        this.f2196a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        ol r3 = (ol) this.f2196a.get();
        Intrinsics.h(r3, "appOpenAdRenderer");
        return (m2) ou2.c(r3);
    }
}
