package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class gu1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f5800a;

    public gu1(ux1 r3) {
        this.f5800a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        Map r3 = (Map) this.f5800a.get();
        Intrinsics.h(r3, "gmsgHandlers");
        return new cu1(r3);
    }
}
