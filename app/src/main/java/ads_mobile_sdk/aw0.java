package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class aw0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f763a;

    public aw0(ok1 r3) {
        this.f763a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        p00 r3 = (p00) this.f763a.get();
        Intrinsics.h(r3, "commonConfiguration");
        return new rv0(r3);
    }
}
