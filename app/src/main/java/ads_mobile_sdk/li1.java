package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class li1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f9447a;

    public li1(n03 r3) {
        this.f9447a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        ml3 r3 = (ml3) this.f9447a.get();
        Intrinsics.h(r3, "shareSheetGmsgHandler");
        return new fi1(r3);
    }
}
