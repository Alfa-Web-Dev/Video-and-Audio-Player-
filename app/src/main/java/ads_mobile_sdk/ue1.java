package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ue1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f15999a;

    public ue1(qn0 r3) {
        this.f15999a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f15999a;
        Intrinsics.h(r3, "webViewProfileWrapper");
        return new kt2(r3);
    }
}
