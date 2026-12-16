package ads_mobile_sdk;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t02 implements tk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o22 f14982a;

    public t02(o22 r3) {
        Intrinsics.h(r3, "mraidResizeHandler");
        this.f14982a = r3;
    }

    @Override // ads_mobile_sdk.tk1
    public final Object a(Continuation r3) {
        this.f14982a.a(true);
        return Unit.f86163a;
    }
}
