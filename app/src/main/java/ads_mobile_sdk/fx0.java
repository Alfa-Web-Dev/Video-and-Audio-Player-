package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class fx0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5172a;

    public fx0(n03 r3) {
        this.f5172a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        u4 r3 = (u4) this.f5172a.get();
        Intrinsics.h(r3, "adMetadataGmsgHandler");
        return new c70(r3);
    }
}
