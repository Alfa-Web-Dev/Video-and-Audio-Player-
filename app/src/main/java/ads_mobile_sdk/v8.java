package ads_mobile_sdk;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v8 implements u8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f16528a;

    public v8(Map r3) {
        Intrinsics.h(r3, "rendererMap");
        this.f16528a = r3;
    }

    @Override // ads_mobile_sdk.u8
    public final m2 a(String r3) {
        Intrinsics.h(r3, "name");
        return (m2) this.f16528a.get(r3);
    }
}
