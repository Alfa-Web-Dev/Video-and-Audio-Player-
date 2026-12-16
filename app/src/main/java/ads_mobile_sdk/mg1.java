package ads_mobile_sdk;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class mg1 implements d71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gp f10254a;

    public mg1(gp r3) {
        Intrinsics.h(r3, "backButtonStateDelegate");
        this.f10254a = r3;
    }

    @Override // ads_mobile_sdk.d71
    public final Object a(d61 r3, Map r4, Continuation r5) {
        String r6 = (String) r4.get("disabled");
        if (r6 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        ((hp) this.f10254a).f6407a.set(!r7);
        return Unit.f86163a;
    L5:
        if (Boolean.parseBoolean(r6) != true) goto L7;
        r7 = true;
        goto L8
    }

    @Override // ads_mobile_sdk.d71
    public final y31 g() {
        return y31.f18732r;
    }
}
