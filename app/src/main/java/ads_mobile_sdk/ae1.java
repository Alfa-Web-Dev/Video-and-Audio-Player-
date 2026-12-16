package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ae1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f361a;

    public ae1(n03 r3) {
        this.f361a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f361a;
        Intrinsics.h(r3, "coarseLocationSignalSource");
        return new kt2(r3);
    }
}
