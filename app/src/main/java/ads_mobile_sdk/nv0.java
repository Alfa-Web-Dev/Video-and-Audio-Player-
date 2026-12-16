package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class nv0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f11211a;

    public nv0(ok1 r3) {
        this.f11211a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        j83 r3 = (j83) this.f11211a.get();
        Intrinsics.h(r3, "refreshListener");
        return new lv0(r3);
    }
}
