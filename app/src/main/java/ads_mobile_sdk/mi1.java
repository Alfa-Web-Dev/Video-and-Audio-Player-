package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class mi1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f10307a;

    public mi1(n03 r3) {
        this.f10307a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        sj1 r3 = (sj1) this.f10307a.get();
        Intrinsics.h(r3, "inspectorStorageGmsgHandler");
        return new fi1(r3);
    }
}
