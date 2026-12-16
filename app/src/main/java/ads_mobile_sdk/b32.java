package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b32 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m12 f875a;

    public b32(m12 r3) {
        Intrinsics.h(r3, "mraidEventEmitter");
        this.f875a = r3;
    }

    public final Unit a(p12 r3) {
        Object r4 = this.f875a.e(r3);
        if (r4 == IntrinsicsKt.g()) goto L7;
        r4 = Unit.f86163a;
    L7:
        return (Unit) r4;
    }
}
