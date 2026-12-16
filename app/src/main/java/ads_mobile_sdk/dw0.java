package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class dw0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f3235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f3236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f3237c;

    public dw0(ok1 r3, n03 r4, n03 r5) {
        this.f3235a = r3;
        this.f3236b = r4;
        this.f3237c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        p00 r3 = (p00) this.f3235a.get();
        n03 r4 = this.f3236b;
        n03 r5 = this.f3237c;
        Intrinsics.h(r3, "commonConfiguration");
        Intrinsics.h(r4, "firstPartyFullscreenAdPresenter");
        Intrinsics.h(r5, "firstPartyAppOpenAdViewPresenter");
        if (r3.f11993u == false) goto L5;
        Object r6 = r5.get();
        Intrinsics.e(r6);
        d01 r7 = (d01) r6;
    L7:
        return (d01) ou2.c(r7);
    L5:
        Object r8 = r4.get();
        Intrinsics.e(r8);
        r7 = (d01) r8;
        goto L7
    }
}
