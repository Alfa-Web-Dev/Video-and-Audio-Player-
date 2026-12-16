package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ka2 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f8472a;

    public ka2(ux1 r3) {
        this.f8472a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        Map r3 = (Map) this.f8472a.get();
        Intrinsics.h(r3, "modifiers");
        return new y92(r3);
    }
}
